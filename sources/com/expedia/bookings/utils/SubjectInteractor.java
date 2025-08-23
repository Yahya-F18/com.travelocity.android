package com.expedia.bookings.utils;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: NetworkInteractor.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010\u0006\u001a\u00028\u0000H$¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/utils/SubjectInteractor;", "", "P", "T", "<init>", "()V", Navigation.CAR_SEARCH_PARAMS, "", "invoke", "(Ljava/lang/Object;)V", "Law3/i;", "createObservable", "(Ljava/lang/Object;)Law3/i;", "Law3/d0;", "paramState", "Law3/d0;", CancelUrlParams.flow, "Law3/i;", "getFlow", "()Law3/i;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class SubjectInteractor<P, T> {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5604i<T> flow;

    @NotNull
    private final InterfaceC5595d0<P> paramState;

    public SubjectInteractor() {
        InterfaceC5595d0<P> interfaceC5595d0M25714a = C5609k0.m25714a(1, 1, EnumC88742a.f367005e);
        this.paramState = interfaceC5595d0M25714a;
        this.flow = C5608k.m25697k0(interfaceC5595d0M25714a, new SubjectInteractor$special$$inlined$flatMapLatest$1(null, this));
    }

    @NotNull
    public abstract InterfaceC5604i<T> createObservable(@NotNull P params);

    @NotNull
    public final InterfaceC5604i<T> getFlow() {
        return this.flow;
    }

    public final void invoke(@NotNull P params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.paramState.mo25601h(params);
    }
}
