/**
 * The MIT License
 *
 * Copyright (C) 2021 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.swing.wizard.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * The unit test class for the enum {@link NavigationState}
 */
class NavigationStateTest
{

	/**
	 * Each state allows exactly the steps its name lists; {@link NavigationState#RESET} allows none
	 *
	 * @param state
	 *            the state
	 * @param previous
	 *            if the state allows to go back
	 * @param next
	 *            if the state allows to go on
	 * @param cancel
	 *            if the state allows to cancel
	 * @param finish
	 *            if the state allows to finish
	 */
	@ParameterizedTest(name = "{0}")
	@CsvSource(textBlock = """
		CANCEL,                      false, false, true,  false
		CANCEL_FINISH,               false, false, true,  true
		NEXT_CANCEL_FINISH,          false, true,  true,  true
		PREVIOUS_NEXT_CANCEL_FINISH, true,  true,  true,  true
		RESET,                       false, false, false, false
		""")
	@DisplayName("a state allows exactly the steps its name lists")
	void aStateAllowsExactlyTheStepsItsNameLists(NavigationState state, boolean previous,
		boolean next, boolean cancel, boolean finish)
	{
		assertAll(state.name(), () -> assertEquals(previous, state.isValidPrevious(), "previous"),
			() -> assertEquals(next, state.isValidNext(), "next"),
			() -> assertEquals(cancel, state.isValidCancel(), "cancel"),
			() -> assertEquals(finish, state.isValidFinish(), "finish"));
	}
}
