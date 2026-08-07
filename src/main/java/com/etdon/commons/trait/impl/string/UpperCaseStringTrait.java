package com.etdon.commons.trait.impl.string;

import com.etdon.commons.trait.Trait;
import org.jetbrains.annotations.Nullable;

/**
 * {@link Trait} that is eligible for character sequences containing upper case characters. <code>null</code> or
 * 0-length inputs are accepted but always return <code>false</code>.
 */
public final class UpperCaseStringTrait implements Trait<CharSequence> {

    @Override
    public boolean isEligible(@Nullable final CharSequence input) {

        if (input == null || input.length() == 0)
            return false;

        for (int i = 0; i < input.length(); i++) {
            final char c = input.charAt(i);
            if (Character.isLowerCase(c))
                return false;
        }

        return true;

    }

}
