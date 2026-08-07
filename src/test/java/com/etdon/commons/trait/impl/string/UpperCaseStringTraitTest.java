package com.etdon.commons.trait.impl.string;

import com.etdon.commons.util.Strings;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @see UpperCaseStringTrait
 */
public class UpperCaseStringTraitTest {

    @Test
    public void isEligible_FullyUpperCase_True() {

        assertTrue(Strings.checkTraits("HELLO WORLD!", StringTrait.UPPER_CASE));

    }

    @Test
    public void isEligible_NoUpperCase_False() {

        assertFalse(Strings.checkTraits("hello world!", StringTrait.UPPER_CASE));

    }

}
