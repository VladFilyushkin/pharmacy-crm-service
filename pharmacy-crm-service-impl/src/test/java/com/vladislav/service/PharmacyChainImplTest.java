package com.vladislav.service;

import static com.vladislav.TestData.getPharmacyChainForUnit;
import static com.vladislav.TestData.getPharmacyChainRqForUnit;
import static com.vladislav.TestData.getPharmacyChainRsForUnit;
import static com.vladislav.TestData.getUserInfoRsForUnit;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.service.impl.PharmacyChainServiceImpl;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PharmacyChainImplTest {

  @Mock
  private PharmacyChainRepository pharmacyChainRepository;
  @Mock
  private PharmacyChainMapper pharmacyChainMapper;
  @Mock
  private UserService userService;

  @InjectMocks
  private PharmacyChainServiceImpl pharmacyChainServiceImpl;


  @Test
  @DisplayName("Успешное сохранение аптечной сети")
  void saveTest() {
    var pharmacyChainRq = getPharmacyChainRqForUnit();
    var userInfoRs = getUserInfoRsForUnit();
    var pharmacyChain = getPharmacyChainForUnit();
    var pharmacyChainRs = getPharmacyChainRsForUnit();
    when(pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())).thenReturn(
        Optional.empty());
    when(userService.getUserToken(pharmacyChainRq.getInn())).thenReturn("random-token");
    when(userService.getUserInfo("random-token")).thenReturn(userInfoRs);
    when(pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq, userInfoRs)).thenReturn(
        pharmacyChain);
    when(pharmacyChainRepository.save(pharmacyChain)).thenReturn(pharmacyChain);
    when(pharmacyChainMapper.fromEntityToDto(pharmacyChain)).thenReturn(pharmacyChainRs);
    var save = pharmacyChainServiceImpl.save(pharmacyChainRq);
    assertEquals(pharmacyChainRs.getAddress(), save.getAddress());
    assertEquals(pharmacyChainRs.getLocale(), save.getLocale());
    assertEquals(pharmacyChainRs.getInn(), save.getInn());
    assertEquals(pharmacyChainRs.getShortName(), save.getShortName());
    assertEquals(pharmacyChainRs.getJuridicalName(), save.getJuridicalName());
    assertEquals(pharmacyChainRs.getJuridicalForm(), save.getJuridicalForm());
    verify(pharmacyChainRepository, times(1)).save(pharmacyChain);
  }

  @Test
  @DisplayName("Сохранение аптечной сети когда shortName уже существует")
  void saveWhenPharmacyChainShortNameIsAlreadyExistTest() {
    var pharmacyChainRq = getPharmacyChainRqForUnit();
    var pharmacyChain = getPharmacyChainForUnit();
    var pharmacyChainRs = getPharmacyChainRsForUnit();
    when(pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())).thenReturn(
        Optional.of(pharmacyChain));
    when(pharmacyChainMapper.fromEntityToDto(pharmacyChain)).thenReturn(pharmacyChainRs);
    var result = pharmacyChainServiceImpl.save(pharmacyChainRq);
    assertEquals(pharmacyChainRs.getShortName(), result.getShortName());
    assertEquals(pharmacyChainRs.getInn(), result.getInn());
    assertEquals(pharmacyChainRs.getJuridicalForm(), result.getJuridicalForm());
    assertEquals(pharmacyChainRs.getLocale(), result.getLocale());
    assertEquals(pharmacyChainRs.getAddress(), result.getAddress());
    assertEquals(pharmacyChainRs.getLocale(), result.getLocale());
    verify(userService, times(0)).getUserToken(any());
    verify(userService, times(0)).getUserInfo(any());
    verify(pharmacyChainRepository, times(0)).save(any());
  }


  @Test
  @DisplayName("Получение списка всех апетчных сетей")
  void findAllTest() {
    var pharmacyChain = getPharmacyChainForUnit();
    var pharmacyChainRs = getPharmacyChainRsForUnit();
    var pharmacyChainsList = List.of(pharmacyChain);
    var pharmacyChainRsList = List.of(pharmacyChainRs);
    when(pharmacyChainRepository.findAll()).thenReturn(pharmacyChainsList);
    when(pharmacyChainMapper.fromEntityListToDtoList(pharmacyChainsList)).thenReturn(
        pharmacyChainRsList);
    var result = pharmacyChainServiceImpl.findAll();
    assertEquals(pharmacyChainRsList.size(), result.size());
    assertEquals(pharmacyChainRs.getShortName(), result.getFirst().getShortName());
    assertEquals(pharmacyChainRs.getInn(), result.getFirst().getInn());
    verify(pharmacyChainRepository, times(1)).findAll();
  }

  @Test
  @DisplayName("Получение списка всех апетчных сетей когда список пустой")
  void findAllWhenRepositoryReturnsEmptyListTest() {
    when(pharmacyChainRepository.findAll()).thenReturn(Collections.emptyList());
    when(pharmacyChainMapper.fromEntityListToDtoList(Collections.emptyList())).thenReturn(
        Collections.emptyList());
    var result = pharmacyChainServiceImpl.findAll();
    assertTrue(result.isEmpty());
    verify(pharmacyChainRepository, times(1)).findAll();
  }

}
