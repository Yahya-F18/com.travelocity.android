package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InvokeStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\"\u0004\b\u0000\u0010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00060\bH\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/InvokeStarted;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "<init>", "()V", "mapping", "R", "mapper", "Lkotlin/Function1;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InvokeStarted extends InvokeStatus {
    public static final int $stable = 0;

    @NotNull
    public static final InvokeStarted INSTANCE = new InvokeStarted();

    private InvokeStarted() {
        super(null);
    }

    @Override // com.expedia.bookings.utils.InvokeStatus
    @NotNull
    public <R> InvokeStatus<R> mapping(@NotNull Function1<?, ? extends R> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return INSTANCE;
    }
}
