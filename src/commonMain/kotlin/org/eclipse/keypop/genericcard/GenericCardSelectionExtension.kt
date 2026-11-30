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

import org.eclipse.keypop.reader.selection.spi.IsoCardSelectionExtension

/**
 * [Normative definition -- Terminal Generic Card API 2.0, Generic Card Selection
 * Extension](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#type_GenericCardSelectionExtension)
 *
 * @since 2.0.0
 */
public interface GenericCardSelectionExtension : IsoCardSelectionExtension {
  /**
   * [Normative definition -- Terminal Generic Card API 2.0, Add Successful Status
   * Word](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#op_GenericCardSelectionExtension_addSuccessfulStatusWord)
   *
   * @since 2.0.0
   */
  public fun addSuccessfulStatusWord(statusWord: Int): GenericCardSelectionExtension
}
