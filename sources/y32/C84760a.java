package y32;

import aw3.InterfaceC5604i;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import w32.AbstractC78809a;
import w32.AbstractC78813e;

/* compiled from: BagDetailsUseCase.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ly32/a;", "", "Ly32/b;", "bagsDetailRepository", "<init>", "(Ly32/b;)V", "", "journeyContinuationId", FlightsConstants.UPSELL_OFFER_TOKEN, "Law3/i;", "Luz2/d;", "Lw32/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly32/c;", "mutationData", "Lw32/e;", "b", "(Ly32/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly32/b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y32.a */
/* loaded from: classes19.dex */
public final class C84760a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84761b bagsDetailRepository;

    public C84760a(@NotNull InterfaceC84761b bagsDetailRepository) {
        Intrinsics.checkNotNullParameter(bagsDetailRepository, "bagsDetailRepository");
        this.bagsDetailRepository = bagsDetailRepository;
    }

    /* renamed from: a */
    public final Object m266783a(@NotNull String str, String str2, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC78809a>>> continuation) {
        return this.bagsDetailRepository.mo247512a(str, str2, continuation);
    }

    /* renamed from: b */
    public final Object m266784b(@NotNull BagsMutationTravelerData bagsMutationTravelerData, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC78813e>>> continuation) {
        return this.bagsDetailRepository.mo247513b(bagsMutationTravelerData, continuation);
    }
}
