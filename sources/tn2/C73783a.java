package tn2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j30.TravellerSearchQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l30.PrimaryButton;
import l30.TravellerSearchSummary;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: TravelerQAAISectionExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lj30/b$d;", "Ll30/l2$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj30/b$d;)Ll30/l2$h;", "Ll30/h0;", "Lre/kx;", "b", "(Ll30/h0;)Lre/kx;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lj30/b$d;)Ljava/lang/String;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tn2.a */
/* loaded from: classes2.dex */
public final class C73783a {
    /* renamed from: a */
    public static final TravellerSearchSummary.TravellerSearchFeedback m232626a(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Content content;
        TravellerSearchSummary travellerSearchSummary;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (content = travellerSearch.getContent()) == null || (travellerSearchSummary = content.getTravellerSearchSummary()) == null) {
            return null;
        }
        return travellerSearchSummary.getTravellerSearchFeedback();
    }

    /* renamed from: b */
    public static final IconFragment m232627b(@NotNull PrimaryButton primaryButton) {
        Intrinsics.checkNotNullParameter(primaryButton, "<this>");
        PrimaryButton.Icon icon = primaryButton.getIcon();
        if (icon != null) {
            return icon.getIconFragment();
        }
        return null;
    }

    /* renamed from: c */
    public static final String m232628c(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null) {
            return null;
        }
        return travellerSearch.getNoResultsMessage();
    }
}
