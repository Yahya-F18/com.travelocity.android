package com.expedia.bookings.androidcommon.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80832a0;
import xs3.InterfaceC83962c;

/* compiled from: NoOpObserver.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/util/NoOpObserver;", "", "T", "Lws3/a0;", "<init>", "()V", "Lxs3/c;", "d", "", "onSubscribe", "(Lxs3/c;)V", "t", "onSuccess", "(Ljava/lang/Object;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NoOpObserver<T> implements InterfaceC80832a0<T> {
    public static final int $stable = 0;

    @Override // ws3.InterfaceC80832a0
    public void onError(@NotNull Throwable e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
    }

    @Override // ws3.InterfaceC80832a0
    public void onSubscribe(@NotNull InterfaceC83962c d14) {
        Intrinsics.checkNotNullParameter(d14, "d");
    }

    @Override // ws3.InterfaceC80832a0
    public void onSuccess(@NotNull T t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
    }
}
