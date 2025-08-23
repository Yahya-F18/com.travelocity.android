package jh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nh1.LXPriceViewData;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ljh1/l;", "Lnh1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljh1/l;)Lnh1/a;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.h */
/* loaded from: classes18.dex */
public final class C36641h {
    @NotNull
    /* renamed from: a */
    public static final LXPriceViewData m109523a(@NotNull LXPrice lXPrice) {
        Intrinsics.checkNotNullParameter(lXPrice, "<this>");
        return new LXPriceViewData(lXPrice.m109532f(), lXPrice.getLockupPrice(), lXPrice.getStrikeThroughPrice(), lXPrice.getHeader(), lXPrice.getDisclaimerMessage(), lXPrice.getAccessibility(), lXPrice.getStrikeThroughAccessibility(), lXPrice.m109531e());
    }
}
