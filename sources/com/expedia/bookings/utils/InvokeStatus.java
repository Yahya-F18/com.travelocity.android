package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: InvokeStatus.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0000\"\u0004\b\u0001\u0010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00060\bH&\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/InvokeStatus;", "T", "", "<init>", "()V", "mapping", "R", "mapper", "Lkotlin/Function1;", "Lcom/expedia/bookings/utils/InvokeError;", "Lcom/expedia/bookings/utils/InvokeStarted;", "Lcom/expedia/bookings/utils/InvokeSuccess;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class InvokeStatus<T> {
    public static final int $stable = 0;

    public /* synthetic */ InvokeStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract <R> InvokeStatus<R> mapping(@NotNull Function1<? super T, ? extends R> mapper);

    private InvokeStatus() {
    }
}
