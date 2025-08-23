package com.expedia.flights.search.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSearchCriteriaInputExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/ge3;", "", "isAnyFieldPresent", "(Lmd0/ge3;)Z", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShoppingSearchCriteriaInputExtensionsKt {
    public static final boolean isAnyFieldPresent(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "<this>");
        return (shoppingSearchCriteriaInput.m150478c() instanceof AbstractC46506w0.Present) || (shoppingSearchCriteriaInput.m150479d() instanceof AbstractC46506w0.Present) || (shoppingSearchCriteriaInput.m150480e() instanceof AbstractC46506w0.Present) || (shoppingSearchCriteriaInput.m150481f() instanceof AbstractC46506w0.Present) || (shoppingSearchCriteriaInput.m150482g() instanceof AbstractC46506w0.Present);
    }
}
