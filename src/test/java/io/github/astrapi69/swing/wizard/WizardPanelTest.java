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
package io.github.astrapi69.swing.wizard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;

import org.junit.jupiter.api.Test;

/**
 * The unit test class for a wizard that is used through its buttons, on the class path that a
 * consumer of this library gets
 */
class WizardPanelTest
{

	/**
	 * The buttons lead from the first step to the last and back, each step shows its own panel, and
	 * a button that leads nowhere is disabled
	 */
	@Test
	void theButtonsLeadThroughTheStepsAndBack()
	{
		final WizardPanel wizard = new WizardPanel();

		assertStep(wizard, FirstStepPanel.class, false, true);
		button(wizard, "Next").doClick();
		assertStep(wizard, SecondStepPanel.class, true, true);
		button(wizard, "Next").doClick();
		assertStep(wizard, ThirdStepPanel.class, true, false);
		button(wizard, "Previous").doClick();
		assertStep(wizard, SecondStepPanel.class, true, true);
		button(wizard, "Previous").doClick();
		assertStep(wizard, FirstStepPanel.class, false, true);
	}

	/**
	 * Nothing here uses SwingX, so a consumer does not get it either
	 */
	@Test
	void theLibraryBringsNoSwingX()
	{
		assertThrows(ClassNotFoundException.class,
			() -> Class.forName("org.jdesktop.swingx.JXPanel"));
	}

	private static void assertStep(final WizardPanel wizard, final Class<?> expectedStep,
		final boolean previous, final boolean next)
	{
		final Container steps = all(wizard, WizardContentPanel.class).get(0);
		final List<Component> shown = new ArrayList<>();
		for (final Component step : steps.getComponents())
		{
			if (step.isVisible())
			{
				shown.add(step);
			}
		}
		assertEquals(1, shown.size());
		assertInstanceOf(expectedStep, shown.get(0));
		assertEquals(previous, button(wizard, "Previous").isEnabled());
		assertEquals(next, button(wizard, "Next").isEnabled());
	}

	private static JButton button(final Container container, final String text)
	{
		return all(container, JButton.class).stream()
			.filter(button -> text.equals(button.getText())).findFirst().orElseThrow();
	}

	private static <T extends Component> List<T> all(final Container container, final Class<T> type)
	{
		final List<T> found = new ArrayList<>();
		for (final Component component : container.getComponents())
		{
			if (type.isInstance(component))
			{
				found.add(type.cast(component));
			}
			if (component instanceof Container)
			{
				found.addAll(all((Container)component, type));
			}
		}
		return found;
	}
}
