package com.vladislav.constants;

import static com.vladislav.constants.MessageConstant.PHARMACY_CHAIN_NOT_FOUND_MESSAGE;

import java.util.UUID;

public final class MessageService {

  private MessageService() {
  }

  public static String pharmacyChainIdNotFound(UUID pharmacyChainId) {
    return String.format(PHARMACY_CHAIN_NOT_FOUND_MESSAGE, pharmacyChainId);
  }

}
