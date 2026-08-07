package com.etdon.commons.trait.impl.string;

import com.etdon.commons.trait.Trait;
import org.jetbrains.annotations.Nullable;

/**
 * {@link Trait} that is eligible for character sequences containing both upper and lower case characters. <code>null</code>
 * or 0-length inputs are accepted but always return <code>false</code>. The {@link MixedCaseStringTrait#isEligible(CharSequence)}
 * implementation returns immediately once an upper and lower case character have been found in the input sequence.
 */
public final class MixedCaseStringTrait implements Trait<CharSequence> {

    @Override
    public boolean isEligible(@Nullable final CharSequence input) {

        if (input == null || input.length() == 0)
            return false;

        boolean upperCase = false, lowerCase = false;
        for (int i = 0; i < input.length(); i++) {
            final char c = input.charAt(i);
            if (Character.isUpperCase(c))
                upperCase = true;
            if (Character.isLowerCase(c))
                lowerCase = true;
            if (upperCase && lowerCase)
                return true;
        }

        return false;

    }

}
