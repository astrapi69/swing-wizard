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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The unit test class for the class {@link AbstractWizardModel}
 */
class AbstractWizardModelTest
{

	/** A model with the flags alone */
	private static class Flags extends AbstractWizardModel
	{
		Flags(boolean validCancel, boolean validFinish, boolean validNext, boolean validPrevious)
		{
			super(validCancel, validFinish, validNext, validPrevious);
		}
	}

	/** A model that compares more than the flags, so it equals no model that has only them */
	private static class NamedFlags extends Flags
	{
		NamedFlags(boolean validCancel, boolean validFinish, boolean validNext,
			boolean validPrevious)
		{
			super(validCancel, validFinish, validNext, validPrevious);
		}

		@Override
		protected boolean canEqual(Object other)
		{
			return other instanceof NamedFlags;
		}

		@Override
		public boolean equals(Object object)
		{
			return object instanceof NamedFlags && super.equals(object);
		}

		@Override
		public int hashCode()
		{
			return super.hashCode();
		}
	}

	/**
	 * Every flag reaches its own getter, and a model equals another one exactly when all four flags
	 * are the same
	 *
	 * @param cancel
	 *            the flag for cancel
	 * @param finish
	 *            the flag for finish
	 * @param next
	 *            the flag for next
	 * @param previous
	 *            the flag for previous
	 */
	@ParameterizedTest(name = "cancel={0}, finish={1}, next={2}, previous={3}")
	@CsvSource({ "true, false, false, false", "false, true, false, false",
			"false, false, true, false", "false, false, false, true", "true, true, true, true" })
	@DisplayName("a model equals another one exactly when all four flags are the same")
	void aModelEqualsAnotherOneExactlyWhenAllFlagsAreTheSame(boolean cancel, boolean finish,
		boolean next, boolean previous)
	{
		AbstractWizardModel model = new Flags(cancel, finish, next, previous);

		assertEquals(cancel, model.isValidCancel(), "cancel");
		assertEquals(finish, model.isValidFinish(), "finish");
		assertEquals(next, model.isValidNext(), "next");
		assertEquals(previous, model.isValidPrevious(), "previous");
		assertEquals(new Flags(cancel, finish, next, previous), model);
		assertEquals(new Flags(cancel, finish, next, previous).hashCode(), model.hashCode());
		assertNotEquals(new AbstractWizardModel()
		{
		}, model, "a new model allows no step");
	}

	/**
	 * A model equals neither something else nor a model that compares more than the flags
	 */
	@Test
	@DisplayName("a model equals neither something else nor a model that compares more")
	void aModelEqualsNoOtherKindOfObject()
	{
		AbstractWizardModel model = new Flags(true, true, true, true);

		assertEquals(model, model);
		assertNotEquals(null, model);
		assertNotEquals("a text", model);
		assertNotEquals(new NamedFlags(true, true, true, true), model);
		assertNotEquals(model, new NamedFlags(true, true, true, true));
	}

	/**
	 * Test method for {@link AbstractWizardModel#setAllValid()}
	 *
	 * @param validFinish
	 *            the flag for finish before the call
	 */
	@ParameterizedTest(name = "finish was {0}")
	@ValueSource(booleans = { false, true })
	@DisplayName("setAllValid allows next, previous and cancel and leaves finish as it is")
	void setAllValidLeavesFinishAsItIs(boolean validFinish)
	{
		AbstractWizardModel model = new AbstractWizardModel()
		{
		};
		model.setValidFinish(validFinish);

		model.setAllValid();

		assertTrue(model.isValidNext(), "next");
		assertTrue(model.isValidPrevious(), "previous");
		assertTrue(model.isValidCancel(), "cancel");
		assertEquals(validFinish, model.isValidFinish(), "finish");
	}
}
