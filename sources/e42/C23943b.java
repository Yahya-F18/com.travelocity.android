package e42;

import aw3.InterfaceC5604i;
import c42.AbstractC7505e;
import c42.AbstractC7507g;
import c42.SeatDetailsUpdateInput;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.FlightsInfoSiteAncillaryInput;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;

/* compiled from: SeatDetailsUseCase.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t0\b2\u0006\u0010\u0007\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Le42/b;", "", "Le42/a;", "seatDetailsRepository", "<init>", "(Le42/a;)V", "Lg42/b;", "input", "Law3/i;", "Luz2/d;", "Lc42/e;", "b", "(Lg42/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc42/f;", "Lc42/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc42/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lro/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le42/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e42.b */
/* loaded from: classes19.dex */
public final class C23943b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23942a seatDetailsRepository;

    public C23943b(@NotNull InterfaceC23942a seatDetailsRepository) {
        Intrinsics.checkNotNullParameter(seatDetailsRepository, "seatDetailsRepository");
        this.seatDetailsRepository = seatDetailsRepository;
    }

    /* renamed from: a */
    public final Object m70414a(@NotNull FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>>> continuation) {
        return this.seatDetailsRepository.mo31418a(flightsInfoSiteAncillaryInput, continuation);
    }

    /* renamed from: b */
    public final Object m70415b(@NotNull FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC7505e>>> continuation) {
        return this.seatDetailsRepository.mo31419b(flightsInfoSiteAncillaryInput, continuation);
    }

    /* renamed from: c */
    public final Object m70416c(@NotNull SeatDetailsUpdateInput seatDetailsUpdateInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC7507g>>> continuation) {
        return this.seatDetailsRepository.mo31420c(seatDetailsUpdateInput, continuation);
    }
}
