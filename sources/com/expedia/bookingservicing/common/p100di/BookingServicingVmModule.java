package com.expedia.bookingservicing.common.p100di;

import a62.InterfaceC0299d;
import a62.InterfaceC0303h;
import fm1.C27547a;
import gm1.InterfaceC30345b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wl1.C80026a;
import xl1.InterfaceC83213b;
import z52.C86868a;
import z52.C86869b;

/* compiled from: BookingServicingVmModule.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H'¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookingservicing/common/di/BookingServicingVmModule;", "", "<init>", "()V", "Lz52/b;", "impl", "La62/h;", "providesFlightListingsLoadingRepo", "(Lz52/b;)La62/h;", "Lz52/a;", "La62/d;", "providesFlightListingsLoadedRepo", "(Lz52/a;)La62/d;", "Lwl1/a;", "bookingServicingReviewRepo", "Lxl1/b;", "providesBookingServicingReviewRepo", "(Lwl1/a;)Lxl1/b;", "Lfm1/a;", "bookingServicingFlightSortAndFilterRepo", "Lgm1/b;", "providesBookingServicingFlightSortAndFilterRepo", "(Lfm1/a;)Lgm1/b;", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class BookingServicingVmModule {
    public static final int $stable = 0;

    @NotNull
    public abstract InterfaceC30345b providesBookingServicingFlightSortAndFilterRepo(@NotNull C27547a bookingServicingFlightSortAndFilterRepo);

    @NotNull
    public abstract InterfaceC83213b providesBookingServicingReviewRepo(@NotNull C80026a bookingServicingReviewRepo);

    @NotNull
    public abstract InterfaceC0299d providesFlightListingsLoadedRepo(@NotNull C86868a impl);

    @NotNull
    public abstract InterfaceC0303h providesFlightListingsLoadingRepo(@NotNull C86869b impl);
}
