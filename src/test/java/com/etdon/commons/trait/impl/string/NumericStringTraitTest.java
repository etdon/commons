package com.etdon.commons.trait.impl.string;

import com.etdon.commons.util.Strings;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @see NumericStringTrait
 */
public class NumericStringTraitTest {

    @Test
    public void isEligible_FullyNumeric_True() {

        assertTrue(Strings.checkTraits("123456789", StringTrait.NUMERIC));

    }

    @Test
    public void isEligible_InvertFullyNumeric_False() {

        assertFalse(Strings.checkTraits("123456789", StringTrait.NUMERIC.invert()));

    }

    @Test
    public void isEligible_NonNumeric_False() {

        assertFalse(Strings.checkTraits("123abc", StringTrait.NUMERIC));

    }

    @Test
    public void isEligible_InvertNonNumeric_True() {

        assertTrue(Strings.checkTraits("123abc", StringTrait.NUMERIC.invert()));

    }

}
