package yw1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import ww1.InterfaceC80998a;

/* compiled from: DealListingUseCase.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n0\t2\u0006\u0010\b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lyw1/e;", "", "Lyw1/d;", "Lyw1/c;", "Lww1/a;", "dealListingRepository", "<init>", "(Lww1/a;)V", "input", "Law3/i;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyw1/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lww1/a;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yw1.e */
/* loaded from: classes18.dex */
public final class C86247e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC80998a dealListingRepository;

    public C86247e(@NotNull InterfaceC80998a dealListingRepository) {
        Intrinsics.checkNotNullParameter(dealListingRepository, "dealListingRepository");
        this.dealListingRepository = dealListingRepository;
    }

    /* renamed from: a */
    public Object m270729a(@NotNull DealDiscoveryResultInput dealDiscoveryResultInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC86245c>>> continuation) {
        return this.dealListingRepository.mo256205a(dealDiscoveryResultInput, continuation);
    }
}
