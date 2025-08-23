package cd2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingSelectableImageCard;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcd2/j3;", "", "", "headerText", "", "Luv/h0;", Constants.DEEPLINK_CATEGORIES_KEY, "Luv/g$c;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Luv/g$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getHeaderText", "b", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luv/g$c;", "getClickstreamAnalytics", "()Luv/g$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.j3, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ThematicSearchCategoryCarouselData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String headerText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShoppingSelectableImageCard> categories;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics;

    public ThematicSearchCategoryCarouselData(String str, @NotNull List<ShoppingSelectableImageCard> categories, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.headerText = str;
        this.categories = categories;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThematicSearchCategoryCarouselData)) {
            return false;
        }
        ThematicSearchCategoryCarouselData thematicSearchCategoryCarouselData = (ThematicSearchCategoryCarouselData) other;
        return Intrinsics.m123810e(this.headerText, thematicSearchCategoryCarouselData.headerText) && Intrinsics.m123810e(this.categories, thematicSearchCategoryCarouselData.categories) && Intrinsics.m123810e(this.clickstreamAnalytics, thematicSearchCategoryCarouselData.clickstreamAnalytics);
    }

    public int hashCode() {
        String str = this.headerText;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.categories.hashCode()) * 31;
        ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode + (clickstreamAnalytics != null ? clickstreamAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ThematicSearchCategoryCarouselData(headerText=" + this.headerText + ", categories=" + this.categories + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}
