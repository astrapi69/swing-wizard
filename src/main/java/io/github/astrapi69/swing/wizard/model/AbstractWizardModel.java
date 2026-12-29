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

import java.util.Objects;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The abstract class {@link AbstractWizardModel} acts as a base wizard model.
 */
@Getter
@Setter
@ToString
public abstract class AbstractWizardModel
{

	/**
	 * The flag that signals if cancel is valid or not.
	 *
	 * @param validCancel
	 *            true, if cancel is valid
	 * @return true, if cancel is valid
	 */
	private boolean validCancel;

	/**
	 * The flag that signals if finish is valid or not.
	 *
	 * @param validFinish
	 *            true, if finish is valid
	 * @return true, if finish is valid
	 */
	private boolean validFinish;

	/**
	 * The flag that signals if next is valid or not.
	 *
	 * @param validNext
	 *            true, if next is valid
	 * @return true, if next is valid
	 */
	private boolean validNext;

	/**
	 * The flag that signals if previous is valid or not.
	 *
	 * @param validPrevious
	 *            true, if previous is valid
	 * @return true, if previous is valid
	 */
	private boolean validPrevious;

	/**
	 * Instantiates a new {@link AbstractWizardModel} that allows no step.
	 */
	public AbstractWizardModel()
	{
	}

	/**
	 * Instantiates a new {@link AbstractWizardModel}.
	 *
	 * @param validCancel
	 *            true, if cancel is valid
	 * @param validFinish
	 *            true, if finish is valid
	 * @param validNext
	 *            true, if next is valid
	 * @param validPrevious
	 *            true, if previous is valid
	 */
	public AbstractWizardModel(final boolean validCancel, final boolean validFinish,
		final boolean validNext, final boolean validPrevious)
	{
		this.validCancel = validCancel;
		this.validFinish = validFinish;
		this.validNext = validNext;
		this.validPrevious = validPrevious;
	}

	/**
	 * Tells if the given object can be equal to this one. A subclass that compares more than the
	 * flags overrides it, so that it equals no {@link AbstractWizardModel} that has only the flags.
	 *
	 * @param other
	 *            the other object
	 * @return true, if the given object can be equal to this one
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof AbstractWizardModel;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object object)
	{
		if (this == object)
		{
			return true;
		}
		if (!(object instanceof AbstractWizardModel))
		{
			return false;
		}
		final AbstractWizardModel other = (AbstractWizardModel)object;
		return other.canEqual(this) && isValidCancel() == other.isValidCancel()
			&& isValidFinish() == other.isValidFinish() && isValidNext() == other.isValidNext()
			&& isValidPrevious() == other.isValidPrevious();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(isValidCancel(), isValidFinish(), isValidNext(), isValidPrevious());
	}

	/**
	 * Reset all flags to false.
	 */
	public void reset()
	{
		validNext = false;
		validPrevious = false;
		validCancel = false;
		validFinish = false;
	}

	/**
	 * Sets the flags for next, previous and cancel to true. The flag for finish stays as it is,
	 * since a wizard decides on its own when it can finish; {@link #setValidFinish(boolean)} sets
	 * it.
	 */
	public void setAllValid()
	{
		validNext = true;
		validPrevious = true;
		validCancel = true;
	}
}
