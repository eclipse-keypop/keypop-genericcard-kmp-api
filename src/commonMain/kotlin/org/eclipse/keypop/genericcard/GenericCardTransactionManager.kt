/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.genericcard

import org.eclipse.keypop.reader.transaction.spi.IsoCardTransactionManager

/**
 * [Normative definition -- Terminal Generic Card API 2.0, Generic Card Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#type_GenericCardTransactionManager)
 *
 * @since 2.0.0
 */
public interface GenericCardTransactionManager : IsoCardTransactionManager {
  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Prepare
   * Command](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardTransactionManager_prepareCommand)
   *
   * @since 2.0.0
   */
  public fun prepareCommand(apdu: ByteArray): GenericCardTransactionManager

  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Prepare Command With
   * ID](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardTransactionManager_prepareCommandWithId)
   *
   * @since 2.0.0
   */
  public fun prepareCommandWithId(commandId: Int, apdu: ByteArray): GenericCardTransactionManager

  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Prepare Command With Max
   * Duration](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardTransactionManager_prepareCommandWithMaxDuration)
   *
   * @since 2.0.0
   */
  public fun prepareCommandWithMaxDuration(
      commandId: Int,
      apdu: ByteArray,
      maxDurationUs: Long
  ): GenericCardTransactionManager

  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Get Last Execution
   * Response](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardTransactionManager_getLastExecutionResponse)
   *
   * @since 2.0.0
   */
  public fun getLastExecutionResponse(commandId: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Get Last Execution
   * Responses](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardTransactionManager_getLastExecutionResponses)
   *
   * @since 2.0.0
   */
  public fun getLastExecutionResponses(): List<ByteArray>
}
