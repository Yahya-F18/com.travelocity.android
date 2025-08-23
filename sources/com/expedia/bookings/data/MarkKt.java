package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.Badge;

/* compiled from: Mark.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Loy/s$b;", "Lcom/expedia/bookings/data/Mark;", "getMark", "(Loy/s$b;)Lcom/expedia/bookings/data/Mark;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MarkKt {
    @NotNull
    public static final Mark getMark(@NotNull Badge.Mark mark) {
        Intrinsics.checkNotNullParameter(mark, "<this>");
        return new Mark(mark.getMark().getDescription(), mark.getMark().getToken());
    }
}
