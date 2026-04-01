package com.vladislav.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.exception.NotFoundCrmException;
import com.vladislav.mapper.PharmacyMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyRepository;
import com.vladislav.service.impl.PharmacyServiceImpl;
import java.util.Optional;
import java.util.UUID;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PharmacyServiceImplTest {


  private UUID id;
  private Long inn;

  @Mock
  private PharmacyRepository pharmacyRepository;
  @Mock
  private PharmacyChainRepository pharmacyChainRepository;
  @Mock
  private PharmacyMapper pharmacyMapper;
  @Mock
  private UserService userService;

  @InjectMocks
  private PharmacyServiceImpl pharmacyServiceImpl;

  @BeforeEach
  void setup() {
    this.id = UUID.randomUUID();
    this.inn = 1255231512L;
  }

  @Test
  void saveTest() {
    PharmacyRq pharmacyRq = new PharmacyRq();
    pharmacyRq.setPharmacyChainId(id);
    pharmacyRq.setInn(inn);
    PharmacyChain pharmacyChain = new PharmacyChain();
    pharmacyChain.setId(id);
    UserInfoRs userInfoRs = new UserInfoRs();
    userInfoRs.setUserName("Ben Laden");
    Pharmacy pharmacy = new Pharmacy();
    Pharmacy savedPharmacy = new Pharmacy();
    PharmacyRs pharmacyRs = new PharmacyRs();
    Mockito.when(pharmacyChainRepository.findById(pharmacyRq.getPharmacyChainId()))
        .thenReturn(Optional.of(pharmacyChain));
    Mockito.when(userService.getUserToken(pharmacyRq.getInn())).thenReturn("random-token");
    Mockito.when(userService.getUserInfo("random-token")).thenReturn(userInfoRs);
    Mockito.when(pharmacyMapper.fromDtoToEntity(pharmacyRq, pharmacyChain, userInfoRs))
        .thenReturn(pharmacy);
    Mockito.when(pharmacyRepository.save(pharmacy)).thenReturn(savedPharmacy);
    Mockito.when(pharmacyMapper.fromEntityToDto(savedPharmacy)).thenReturn(pharmacyRs);
    PharmacyRs save = pharmacyServiceImpl.save(pharmacyRq);
    assertEquals(pharmacyRs, save);
    verify(pharmacyRepository).save(pharmacy);
  }

  @Test
  void saveWhenPharmacyChainIdNotFoundTest() {
    PharmacyRq pharmacyRq = new PharmacyRq();
    pharmacyRq.setPharmacyChainId(id);
    when(pharmacyChainRepository.findById(pharmacyRq.getPharmacyChainId())).thenReturn(
        Optional.empty());
    assertThrows(NotFoundCrmException.class, () -> pharmacyServiceImpl.save(pharmacyRq));
  }

  @Test
  void findByIdTest() {
    Pharmacy pharmacy = new Pharmacy();
    PharmacyRs pharmacyRs = new PharmacyRs();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.of(pharmacy));
    when(pharmacyMapper.fromEntityToDto(pharmacy)).thenReturn(pharmacyRs);
    PharmacyRs byId = pharmacyServiceImpl.findById(id);
    assertEquals(pharmacyRs, byId);
    verify(pharmacyRepository).findById(id);
  }

  @Test
  void findByIdWhenPharmacyIdNotFoundTest() {
    when(pharmacyRepository.findById(id)).thenReturn(Optional.empty());
    assertThrows(NotFoundCrmException.class, () -> pharmacyServiceImpl.findById(id));
  }

  @Test
  void updateTest() {
    UpdatedPharmacyRq updatedPharmacyRq = new UpdatedPharmacyRq();
    Pharmacy pharmacy = new Pharmacy();
    Pharmacy savedPharmacy = new Pharmacy();
    PharmacyRs pharmacyRs = new PharmacyRs();

    when(pharmacyRepository.findById(id)).thenReturn(Optional.of(pharmacy));
    when(pharmacyRepository.save(pharmacy)).thenReturn(savedPharmacy);
    when(pharmacyMapper.fromEntityToDto(savedPharmacy)).thenReturn(pharmacyRs);

    PharmacyRs update = pharmacyServiceImpl.update(id, updatedPharmacyRq);

    assertEquals(pharmacyRs, update);

    verify(pharmacyMapper).updatePharmacyFromDto(updatedPharmacyRq, pharmacy);
  }

  @Test
  @SneakyThrows
  void updateWhenPharmacyIdNotFoundTest() {
    when(pharmacyRepository.findById(id)).thenReturn(Optional.empty());
    assertThrows(NotFoundCrmException.class,
        () -> pharmacyServiceImpl.update(id, new UpdatedPharmacyRq()));
  }

  @Test
  void deleteTest() {
    Pharmacy pharmacy = new Pharmacy();
    when(pharmacyRepository.findById(id)).thenReturn(Optional.of(pharmacy));
    pharmacyServiceImpl.delete(id);
    verify(pharmacyRepository).deleteById(id);
  }

  @Test
  void deleteWhenPharmacyIdNotFoundTest() {
    when(pharmacyRepository.findById(id)).thenReturn(Optional.empty());
    assertThrows(NotFoundCrmException.class, () -> pharmacyServiceImpl.delete(id));
  }


}
