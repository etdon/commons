package com.etdon.commons.trait.impl.string;

import com.etdon.commons.util.Strings;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @see LowerCaseStringTrait
 */
public class LowerCaseStringTraitTest {

    @Test
    public void isEligible_FullyLowerCase_True() {

        assertTrue(Strings.checkTraits("hello world!", StringTrait.LOWER_CASE));

    }

    @Test
    public void isEligible_NoLowerCase_False() {

        assertFalse(Strings.checkTraits("HELLO WORLD!", StringTrait.LOWER_CASE));

    }

}
