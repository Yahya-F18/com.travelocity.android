package kc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.v13;
import org.jetbrains.annotations.NotNull;
import sy.Offer;

/* compiled from: OfferExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lsy/ca;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/ca;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc2.a */
/* loaded from: classes19.dex */
public final class C40106a {
    /* renamed from: a */
    public static final boolean m120426a(@NotNull Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "<this>");
        return offer.getLodgingPrepareCheckout() != null;
    }

    /* renamed from: b */
    public static final boolean m120427b(@NotNull Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "<this>");
        return offer.getPaymentModel() == v13.f202595g || offer.getPaymentModel() == v13.f202596h;
    }

    /* renamed from: c */
    public static final boolean m120428c(@NotNull Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "<this>");
        return offer.getPaymentModel() == v13.f202597i || offer.getPaymentModel() == null;
    }
}
