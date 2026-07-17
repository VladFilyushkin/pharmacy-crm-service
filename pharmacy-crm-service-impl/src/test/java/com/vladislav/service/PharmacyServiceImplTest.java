package com.vladislav.service;

import static com.vladislav.TestData.getPharmacyChainForUnit;
import static com.vladislav.TestData.getPharmacyForUnit;
import static com.vladislav.TestData.getPharmacyRqForUnit;
import static com.vladislav.TestData.getPharmacyRsForUnit;
import static com.vladislav.TestData.getUpdatedPharmacyRqForUnit;
import static com.vladislav.TestData.getUserInfoRsForUnit;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.vladislav.dto.event.PharmacyStateEvent;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.exception.NotFoundCrmException;
import com.vladislav.mapper.PharmacyMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyRepository;
import com.vladislav.service.impl.PharmacyEventService;
import com.vladislav.service.impl.PharmacyServiceImpl;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PharmacyServiceImplTest {

  @Mock
  private PharmacyRepository pharmacyRepository;
  @Mock
  private PharmacyChainRepository pharmacyChainRepository;
  @Mock
  private PharmacyMapper pharmacyMapper;
  @Mock
  private UserService userService;
  @Mock
  private PharmacyEventService kafkaProducer;

  @InjectMocks
  private PharmacyServiceImpl pharmacyServiceImpl;

  @Test
  @DisplayName("Успешное сохранение аптеки")
  void saveTest() {
    var pharmacyRq = getPharmacyRqForUnit();
    var pharmacyChain = getPharmacyChainForUnit();
    pharmacyRq.setPharmacyChainId(pharmacyChain.getId());
    var userInfoRs = getUserInfoRsForUnit();
    var pharmacy = getPharmacyForUnit();
    var pharmacyRs = getPharmacyRsForUnit();
    Mockito.when(pharmacyChainRepository.findById(pharmacyRq.getPharmacyChainId()))
        .thenReturn(Optional.of(pharmacyChain));
    Mockito.when(userService.getUserToken(pharmacyRq.getInn())).thenReturn("random-token");
    Mockito.when(userService.getUserInfo("random-token")).thenReturn(userInfoRs);
    Mockito.when(pharmacyMapper.fromDtoToEntity(pharmacyRq, pharmacyChain, userInfoRs))
        .thenReturn(pharmacy);
    Mockito.when(pharmacyRepository.save(pharmacy)).thenReturn(pharmacy);
    Mockito.when(pharmacyMapper.fromEntityToDto(pharmacy)).thenReturn(pharmacyRs);
    var result = pharmacyServiceImpl.save(pharmacyRq);
    ArgumentCaptor<PharmacyStateEvent> eventCaptor = ArgumentCaptor.forClass(PharmacyStateEvent.class);
    verify(kafkaProducer, times(1)).sendEvent(eventCaptor.capture());
    assertEquals(pharmacyRs.getAddress(), result.getAddress());
    assertEquals(pharmacyRs.getName(), result.getName());
    assertEquals(pharmacyRs.getInn(), result.getInn());
    assertEquals(pharmacyRs.getCategory(), result.getCategory());
    assertEquals(pharmacyRs.getJuridicalForm(), result.getJuridicalForm());
    verify(pharmacyRepository, times(1)).save(pharmacy);
  }


  @Test
  @DisplayName("Сохранение апетки когда апетчная сеть не найдена")
  void saveWhenPharmacyChainIdNotFoundTest() {
    var pharmacyRq = getPharmacyRqForUnit();
    pharmacyRq.setPharmacyChainId(UUID.randomUUID());
    when(pharmacyChainRepository.findById(pharmacyRq.getPharmacyChainId())).thenReturn(
        Optional.empty());
    assertThrows(NotFoundCrmException.class, () -> pharmacyServiceImpl.save(pharmacyRq));
  }


  @Test
  @DisplayName("Успешное получение аптеки по id")
  void findByIdTest() {
    var pharmacy = getPharmacyForUnit();
    var pharmacyRs = getPharmacyRsForUnit();
    var id = UUID.randomUUID();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.of(pharmacy));
    when(pharmacyMapper.fromEntityToDto(pharmacy)).thenReturn(pharmacyRs);
    var result = pharmacyServiceImpl.findById(id);
    assertEquals(pharmacyRs.getAddress(), result.getAddress());
    assertEquals(pharmacyRs.getName(), result.getName());
    assertEquals(pharmacyRs.getInn(), result.getInn());
    verify(pharmacyRepository, times(1)).findById(id);
  }

  @Test
  @DisplayName("Получение аптеки по id когда аптека не найдена")
  void findByIdWhenPharmacyIdNotFoundTest() {
    var id = UUID.randomUUID();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.empty());
    assertThrows(NotFoundCrmException.class, () -> pharmacyServiceImpl.findById(id));
  }

  @Test
  @DisplayName("Успешное обновление аптеки")
  void updateTest() {
    var id = UUID.randomUUID();
    var updatedPharmacyRq = getUpdatedPharmacyRqForUnit();
    var pharmacy = getPharmacyForUnit();
    var pharmacyRs = PharmacyRs.builder()
        .address("updated test address")
        .name("updated test name")
        .inn(1255231512L)
        .category("B")
        .juridicalForm("OAO")
        .build();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.of(pharmacy));
    when(pharmacyRepository.save(pharmacy)).thenReturn(pharmacy);
    when(pharmacyMapper.fromEntityToDto(pharmacy)).thenReturn(pharmacyRs);
    var result = pharmacyServiceImpl.update(id, updatedPharmacyRq);
    assertEquals(updatedPharmacyRq.getAddress(), result.getAddress());
    assertEquals(updatedPharmacyRq.getName(), result.getName());
    assertEquals(updatedPharmacyRq.getCategory(), result.getCategory());
    assertEquals(updatedPharmacyRq.getJuridicalForm(), result.getJuridicalForm());
    verify(pharmacyMapper, times(1)).updatePharmacyFromDto(updatedPharmacyRq, pharmacy);
    verify(pharmacyRepository, times(1)).save(pharmacy);
  }

  @Test
  @DisplayName("Обновление аптеки когда аптека не найдена")
  void updateWhenPharmacyIdNotFoundTest() {
    var id = UUID.randomUUID();
    var updatedPharmacyRq = getUpdatedPharmacyRqForUnit();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.empty());

    assertThrows(NotFoundCrmException.class,
        () -> pharmacyServiceImpl.update(id, updatedPharmacyRq));
  }


  @Test
  @DisplayName("Успешное удаление аптеки")
  void deleteTest() {
    var id = UUID.randomUUID();
    var pharmacy = getPharmacyForUnit();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.of(pharmacy));
    pharmacyServiceImpl.delete(id);
    verify(pharmacyRepository, times(1)).deleteById(id);
  }

  @Test
  @DisplayName("Удаление аптеки когда аптека не найдена")
  void deleteWhenPharmacyIdNotFoundTest() {
    var id = UUID.randomUUID();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.empty());
    assertThrows(NotFoundCrmException.class, () -> pharmacyServiceImpl.delete(id));
  }


}
