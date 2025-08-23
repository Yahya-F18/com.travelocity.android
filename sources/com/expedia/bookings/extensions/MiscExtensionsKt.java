package com.expedia.bookings.extensions;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MiscExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\b2\u0006\u0010\t\u001a\u0002H\u0007¢\u0006\u0002\u0010\n\"\u001b\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u0002H\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, m122960d2 = {"exhaustive", "T", "getExhaustive", "(Ljava/lang/Object;)Ljava/lang/Object;", "indexesOf", "", "", "E", "", "e", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class MiscExtensionsKt {
    @NotNull
    public static final <E> List<Integer> indexesOf(@NotNull Iterable<? extends E> iterable, E e14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (E e15 : iterable) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Integer numValueOf = Integer.valueOf(i14);
            if (!Intrinsics.m123810e(e15, e14)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
            i14 = i15;
        }
        return arrayList;
    }

    public static final <T> T getExhaustive(T t14) {
        return t14;
    }
}
