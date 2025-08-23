package gm1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p061cj.AndroidBookingServicingFlightsSortAndFilterQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: GetBookingServicingFlightSortAndFilterUseCase.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lgm1/c;", "", "Lgm1/b;", "bookingServicingFlightSortAndFilterRepo", "<init>", "(Lgm1/b;)V", "Lgm1/a;", "inputs", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Law3/i;", "Luz2/d;", "Lcj/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgm1/a;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgm1/b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm1.c */
/* loaded from: classes18.dex */
public final class C30346c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC30345b bookingServicingFlightSortAndFilterRepo;

    public C30346c(@NotNull InterfaceC30345b bookingServicingFlightSortAndFilterRepo) {
        Intrinsics.checkNotNullParameter(bookingServicingFlightSortAndFilterRepo, "bookingServicingFlightSortAndFilterRepo");
        this.bookingServicingFlightSortAndFilterRepo = bookingServicingFlightSortAndFilterRepo;
    }

    /* renamed from: a */
    public final Object m90673a(@NotNull BookingServicingFlightSortAndFilterInputs bookingServicingFlightSortAndFilterInputs, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>>> continuation) {
        return this.bookingServicingFlightSortAndFilterRepo.mo81886a(bookingServicingFlightSortAndFilterInputs, enumC81214a, enumC76865f, continuation);
    }
}
