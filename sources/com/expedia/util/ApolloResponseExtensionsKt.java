package com.expedia.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloResponseExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lma/e;", "", "hasApolloException", "(Lma/e;)Z", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ApolloResponseExtensionsKt {
    public static final boolean hasApolloException(@NotNull C46469e<?> c46469e) {
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        return c46469e.data == 0 && c46469e.exception != null;
    }
}
