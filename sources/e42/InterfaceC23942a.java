package e42;

import aw3.InterfaceC5604i;
import c42.AbstractC7505e;
import c42.AbstractC7507g;
import c42.SeatDetailsUpdateInput;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.FlightsInfoSiteAncillaryInput;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;

/* compiled from: SeatDetailsRepository.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, m122960d2 = {"Le42/a;", "", "Lg42/b;", "input", "Law3/i;", "Luz2/d;", "Lc42/e;", "b", "(Lg42/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc42/f;", "Lc42/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc42/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lro/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e42.a */
/* loaded from: classes19.dex */
public interface InterfaceC23942a {
    /* renamed from: a */
    Object mo31418a(@NotNull FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>>> continuation);

    /* renamed from: b */
    Object mo31419b(@NotNull FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC7505e>>> continuation);

    /* renamed from: c */
    Object mo31420c(@NotNull SeatDetailsUpdateInput seatDetailsUpdateInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC7507g>>> continuation);
}
