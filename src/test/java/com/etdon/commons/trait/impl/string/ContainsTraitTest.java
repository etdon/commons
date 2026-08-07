package com.etdon.commons.trait.impl.string;

import com.etdon.commons.util.Strings;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @see ContainsTrait
 */
public class ContainsTraitTest {

    private static final String INPUT = "Hello World!";

    @Test
    public void isEligible_Present_True() {

        assertTrue(Strings.checkTraits(INPUT, StringTrait.contains("World")));

    }

    @Test
    public void isEligible_IgnoreCaseExample_True() {

        assertTrue(Strings.checkTraits(INPUT, StringTrait.contains("world", true)));

    }

    @Test
    public void isEligible_NotPresent_False() {

        assertFalse(Strings.checkTraits(INPUT, StringTrait.contains("Planet")));

    }

    @Test
    public void isEligible_CaseMismatch_False() {

        assertFalse(Strings.checkTraits(INPUT, StringTrait.contains("world")));

    }

    @Test
    public void isEligible_Beginning_True() {

        assertTrue(Strings.checkTraits(INPUT, StringTrait.contains("He")));

    }

    @Test
    public void isEligible_Ending_True() {

        assertTrue(Strings.checkTraits(INPUT, StringTrait.contains("d!")));

    }

    @Test
    public void isEligible_FullMatch_True() {

        assertTrue(Strings.checkTraits(INPUT, StringTrait.contains(INPUT)));

    }

}
