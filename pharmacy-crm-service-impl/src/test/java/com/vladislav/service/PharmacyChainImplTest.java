package com.vladislav.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.exception.AlreadyExistsCrmException;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.service.impl.PharmacyChainServiceImpl;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PharmacyChainImplTest {

  private String shortName;
  private Long inn;

  @Mock
  private PharmacyChainRepository pharmacyChainRepository;
  @Mock
  private PharmacyChainMapper pharmacyChainMapper;
  @Mock
  private UserService userService;

  @InjectMocks
  private PharmacyChainServiceImpl pharmacyChainServiceImpl;

  @BeforeEach
  void setUp() {
    this.inn = 15241512L;
    this.shortName = "asfasgf";


  }

  @Test
  void saveTest() {
    PharmacyChainRq pharmacyChainRq = new PharmacyChainRq();
    pharmacyChainRq.setShortName(shortName);
    pharmacyChainRq.setInn(inn);
    UserInfoRs userInfoRs = new UserInfoRs();
    userInfoRs.setUserName("Ben Laden");
    PharmacyChain pharmacyChain = new PharmacyChain();
    PharmacyChain savedPharmacyChain = new PharmacyChain();
    PharmacyChainRs pharmacyChainRs = new PharmacyChainRs();
    when(pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())).thenReturn(
        Optional.empty());
    when(userService.getUserToken(pharmacyChainRq.getInn())).thenReturn("random-token");
    when(userService.getUserInfo("random-token")).thenReturn(userInfoRs);
    when(pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq, userInfoRs)).thenReturn(
        pharmacyChain);
    when(pharmacyChainRepository.save(pharmacyChain)).thenReturn(savedPharmacyChain);
    when(pharmacyChainMapper.fromEntityToDto(savedPharmacyChain)).thenReturn(pharmacyChainRs);
    PharmacyChainRs save = pharmacyChainServiceImpl.save(pharmacyChainRq);
    assertEquals(pharmacyChainRs, save);
    verify(pharmacyChainRepository).save(pharmacyChain);

  }

  @Test
  void saveWhenPharmacyChainShortNameIsAlreadyExistTest() {
    PharmacyChainRq pharmacyChainRq = new PharmacyChainRq();
    pharmacyChainRq.setShortName(shortName);
    PharmacyChain pharmacyChain = new PharmacyChain();
    when(pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())).thenReturn(
        Optional.of(pharmacyChain));
    assertThrows(AlreadyExistsCrmException.class, () -> pharmacyChainServiceImpl.save(pharmacyChainRq));
  }

  @Test
  void findAllTest() {
    List<PharmacyChain> pharmacyChainsList = List.of(new PharmacyChain());
    List<PharmacyChainRs> pharmacyChainRsList = List.of(new PharmacyChainRs());
    when(pharmacyChainRepository.findAll()).thenReturn(pharmacyChainsList);
    when(pharmacyChainMapper.fromEntityListToDtoList(pharmacyChainsList)).thenReturn(
        pharmacyChainRsList);
    List<PharmacyChainRs> result = pharmacyChainServiceImpl.findAll();
    assertEquals(pharmacyChainRsList, result);
    verify(pharmacyChainRepository).findAll();
  }

  @Test
  void findAllWhenRepositoryReturnsEmptyListTest() {
    when(pharmacyChainRepository.findAll()).thenReturn(Collections.emptyList());
    when(pharmacyChainMapper.fromEntityListToDtoList(Collections.emptyList())).thenReturn(
        Collections.emptyList());
    List<PharmacyChainRs> all = pharmacyChainServiceImpl.findAll();
    assertTrue(all.isEmpty());
    verify(pharmacyChainRepository).findAll();
  }

}
