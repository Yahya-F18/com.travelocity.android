package com.expedia.bookings.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.ReadablePartial;
import org.joda.time.base.AbstractPartial;

/* compiled from: JodaExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0006"}, m122960d2 = {"isBeforeOrEqual", "", "Lorg/joda/time/base/AbstractPartial;", "obj", "Lorg/joda/time/ReadablePartial;", "isAfterOrEqual", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class JodaExtensionsKt {
    public static final boolean isAfterOrEqual(@NotNull AbstractPartial abstractPartial, @NotNull ReadablePartial obj) {
        Intrinsics.checkNotNullParameter(abstractPartial, "<this>");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return abstractPartial.isAfter(obj) || abstractPartial.isEqual(obj);
    }

    public static final boolean isBeforeOrEqual(@NotNull AbstractPartial abstractPartial, @NotNull ReadablePartial obj) {
        Intrinsics.checkNotNullParameter(abstractPartial, "<this>");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return abstractPartial.isBefore(obj) || abstractPartial.isEqual(obj);
    }
}
