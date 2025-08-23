package s42;

import aw3.InterfaceC5604i;
import c32.AbstractC7476k;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q42.FlightInfoSitePriceSummaryInputParams;
import uz2.AbstractC76863d;

/* compiled from: PriceSummaryUseCase.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00030\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ls42/d;", "Lc32/k;", "Lq42/b;", "Law3/i;", "Luz2/d;", "Ls42/b;", "Ls42/c;", "priceSummaryRepository", "<init>", "(Ls42/c;)V", "input", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq42/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls42/c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s42.d */
/* loaded from: classes19.dex */
public final class C67910d extends AbstractC7476k<FlightInfoSitePriceSummaryInputParams, InterfaceC5604i<? extends AbstractC76863d<? extends PriceSummaryModel>>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC67909c priceSummaryRepository;

    public C67910d(@NotNull InterfaceC67909c priceSummaryRepository) {
        Intrinsics.checkNotNullParameter(priceSummaryRepository, "priceSummaryRepository");
        this.priceSummaryRepository = priceSummaryRepository;
    }

    /* renamed from: a */
    public Object m213187a(FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<PriceSummaryModel>>> continuation) {
        if (flightInfoSitePriceSummaryInputParams != null) {
            return this.priceSummaryRepository.mo193194a(flightInfoSitePriceSummaryInputParams, continuation);
        }
        throw new IllegalArgumentException("Price Summary input data cannot be null");
    }
}
