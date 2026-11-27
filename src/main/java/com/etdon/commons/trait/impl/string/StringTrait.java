package com.etdon.commons.trait.impl.string;

import com.etdon.commons.trait.Trait;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

/**
 * Contains string related trait implementation constants.
 */
public final class StringTrait {

    public static final Trait<CharSequence> NULL = Objects::isNull;
    public static final Trait<CharSequence> NOT_NULL = Objects::nonNull;
    public static final Trait<CharSequence> EMPTY = (input) -> input == null || input.length() == 0;
    public static final Trait<CharSequence> NOT_EMPTY = (input) -> input != null && input.length() > 0;
    public static final Trait<CharSequence> LOWER_CASE = new LowerCaseStringTrait();
    public static final Trait<CharSequence> UPPER_CASE = new UpperCaseStringTrait();
    public static final Trait<CharSequence> MIXED_CASE = new MixedCaseStringTrait();
    public static final Trait<CharSequence> NUMERIC = new NumericStringTrait();

    public static Trait<CharSequence> contains(@Nullable final CharSequence target) {

        return contains(target, false);

    }

    public static Trait<CharSequence> contains(@Nullable final CharSequence target, final boolean ignoreCase) {

        return ContainsTrait.of(target, ignoreCase);

    }

    private StringTrait() {

        throw new UnsupportedOperationException();

    }

}
