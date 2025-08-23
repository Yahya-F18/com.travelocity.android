package com.expedia.bookings.dagger;

import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: CoroutinesModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/dagger/CoroutinesModule;", "", "<init>", "()V", "Lxv3/k0;", "provideMainCoroutineDispatcher", "()Lxv3/k0;", "provideDefaultCoroutineDispatcher", "provideIoCoroutineDispatcher", "Lkotlin/coroutines/CoroutineContext;", "provideIoCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "provideDefaultCoroutineContext", "provideMainCoroutineContext", "Lxv3/o0;", "providesMainScope", "()Lxv3/o0;", "providesIOScope", "providesBackgroundCoroutineScope", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CoroutinesModule {
    public static final int $stable = 0;

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    public final CoroutineContext provideDefaultCoroutineContext() {
        return C84060e1.m264494a();
    }

    @NotNull
    public final AbstractC84087k0 provideDefaultCoroutineDispatcher() {
        return C84060e1.m264494a();
    }

    @BexDispatcher(BexDispatchers.f48983IO)
    @NotNull
    public final CoroutineContext provideIoCoroutineContext() {
        return C84060e1.m264495b();
    }

    @NotNull
    public final AbstractC84087k0 provideIoCoroutineDispatcher() {
        return C84060e1.m264495b();
    }

    @BexDispatcher(BexDispatchers.MAIN)
    @NotNull
    public final CoroutineContext provideMainCoroutineContext() {
        return C84060e1.m264496c();
    }

    @NotNull
    public final AbstractC84087k0 provideMainCoroutineDispatcher() {
        return C84060e1.m264496c();
    }

    @NotNull
    public final InterfaceC84103o0 providesBackgroundCoroutineScope() {
        return C84107p0.m264714a(C84060e1.m264494a());
    }

    @NotNull
    public final InterfaceC84103o0 providesIOScope() {
        return C84107p0.m264714a(C84060e1.m264495b());
    }

    @NotNull
    public final InterfaceC84103o0 providesMainScope() {
        return C84107p0.m264715b();
    }
}
