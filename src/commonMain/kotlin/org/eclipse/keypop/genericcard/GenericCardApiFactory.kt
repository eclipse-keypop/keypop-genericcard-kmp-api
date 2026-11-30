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

import org.eclipse.keypop.reader.CardReader
import org.eclipse.keypop.reader.selection.spi.SmartCard

/**
 * [Normative definition -- Terminal Generic Card API 2.0, Generic Card API
 * Factory](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#type_GenericCardApiFactory)
 *
 * @since 2.0.0
 */
public interface GenericCardApiFactory {
  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Create Generic Card Selection
   * Extension](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardApiFactory_createGenericCardSelectionExtension)
   *
   * @since 2.0.0
   */
  public fun createGenericCardSelectionExtension(): GenericCardSelectionExtension

  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Create Generic Card Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardApiFactory_createGenericCardTransactionManager)
   *
   * @since 2.0.0
   */
  public fun createGenericCardTransactionManager(
      reader: CardReader,
      card: SmartCard
  ): GenericCardTransactionManager
}
