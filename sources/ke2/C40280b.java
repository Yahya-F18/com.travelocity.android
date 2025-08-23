package ke2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconRating;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497oy.LodgingCard;

/* compiled from: LodgingPropertyRatingData.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Loy/c1$p0;", "propertyRatingData", "Lke2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loy/c1$p0;)Lke2/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke2.b */
/* loaded from: classes19.dex */
public final class C40280b {
    /* renamed from: a */
    public static final LodgingPropertyRatingData m121011a(LodgingCard.ProductRating productRating) {
        LodgingCard.OnEGDSIconRating onEGDSIconRating;
        EgdsIconRating egdsIconRating;
        if (productRating == null || (onEGDSIconRating = productRating.getOnEGDSIconRating()) == null || (egdsIconRating = onEGDSIconRating.getEgdsIconRating()) == null) {
            return null;
        }
        return new LodgingPropertyRatingData(egdsIconRating.getAccessibility(), AbstractC40281c.INSTANCE.m121013a(egdsIconRating.getRating()), Intrinsics.m123810e(egdsIconRating.getIcon().getIcon().getId(), "alternate"));
    }
}
