package ce2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fd2.LodgingPropertiesCarouselData;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re2.ShoppingRangeIndicatorCardData;

/* compiled from: NestedListingExpandoCardContainerData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\u001e\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b'\u0010,¨\u0006-"}, m122960d2 = {"Lce2/a;", "", "Lce2/l;", "layout", "", "isExpandedByDefault", "Lke/n;", "impressionAnalytics", "Lke/l;", "expandAnalytics", "collapseAnalytics", "Lre2/a;", "shoppingRangeIndicatorCardData", "Lfd2/f;", "lodgingPropertiesCarouselData", "<init>", "(Lce2/l;Ljava/lang/Boolean;Lke/n;Lke/l;Lke/l;Lre2/a;Lfd2/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lce2/l;", "d", "()Lce2/l;", "b", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/n;", "()Lke/n;", "Lke/l;", "()Lke/l;", "e", PhoneLaunchActivity.TAG, "Lre2/a;", "()Lre2/a;", "Lfd2/f;", "()Lfd2/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ce2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class NestedListingExpandoCardContainerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final NestedListingExpandoLayout layout;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean isExpandedByDefault;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionEventAnalytics impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics expandAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics collapseAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LodgingPropertiesCarouselData lodgingPropertiesCarouselData;

    public NestedListingExpandoCardContainerData(@NotNull NestedListingExpandoLayout layout, Boolean bool, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData, LodgingPropertiesCarouselData lodgingPropertiesCarouselData) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.layout = layout;
        this.isExpandedByDefault = bool;
        this.impressionAnalytics = clientSideImpressionEventAnalytics;
        this.expandAnalytics = clientSideAnalytics;
        this.collapseAnalytics = clientSideAnalytics2;
        this.shoppingRangeIndicatorCardData = shoppingRangeIndicatorCardData;
        this.lodgingPropertiesCarouselData = lodgingPropertiesCarouselData;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getCollapseAnalytics() {
        return this.collapseAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getExpandAnalytics() {
        return this.expandAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideImpressionEventAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final NestedListingExpandoLayout getLayout() {
        return this.layout;
    }

    /* renamed from: e, reason: from getter */
    public final LodgingPropertiesCarouselData getLodgingPropertiesCarouselData() {
        return this.lodgingPropertiesCarouselData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NestedListingExpandoCardContainerData)) {
            return false;
        }
        NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData = (NestedListingExpandoCardContainerData) other;
        return Intrinsics.m123810e(this.layout, nestedListingExpandoCardContainerData.layout) && Intrinsics.m123810e(this.isExpandedByDefault, nestedListingExpandoCardContainerData.isExpandedByDefault) && Intrinsics.m123810e(this.impressionAnalytics, nestedListingExpandoCardContainerData.impressionAnalytics) && Intrinsics.m123810e(this.expandAnalytics, nestedListingExpandoCardContainerData.expandAnalytics) && Intrinsics.m123810e(this.collapseAnalytics, nestedListingExpandoCardContainerData.collapseAnalytics) && Intrinsics.m123810e(this.shoppingRangeIndicatorCardData, nestedListingExpandoCardContainerData.shoppingRangeIndicatorCardData) && Intrinsics.m123810e(this.lodgingPropertiesCarouselData, nestedListingExpandoCardContainerData.lodgingPropertiesCarouselData);
    }

    /* renamed from: f, reason: from getter */
    public final ShoppingRangeIndicatorCardData getShoppingRangeIndicatorCardData() {
        return this.shoppingRangeIndicatorCardData;
    }

    /* renamed from: g, reason: from getter */
    public final Boolean getIsExpandedByDefault() {
        return this.isExpandedByDefault;
    }

    public int hashCode() {
        int iHashCode = this.layout.hashCode() * 31;
        Boolean bool = this.isExpandedByDefault;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideImpressionEventAnalytics == null ? 0 : clientSideImpressionEventAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.expandAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.collapseAnalytics;
        int iHashCode5 = (iHashCode4 + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData = this.shoppingRangeIndicatorCardData;
        int iHashCode6 = (iHashCode5 + (shoppingRangeIndicatorCardData == null ? 0 : shoppingRangeIndicatorCardData.hashCode())) * 31;
        LodgingPropertiesCarouselData lodgingPropertiesCarouselData = this.lodgingPropertiesCarouselData;
        return iHashCode6 + (lodgingPropertiesCarouselData != null ? lodgingPropertiesCarouselData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NestedListingExpandoCardContainerData(layout=" + this.layout + ", isExpandedByDefault=" + this.isExpandedByDefault + ", impressionAnalytics=" + this.impressionAnalytics + ", expandAnalytics=" + this.expandAnalytics + ", collapseAnalytics=" + this.collapseAnalytics + ", shoppingRangeIndicatorCardData=" + this.shoppingRangeIndicatorCardData + ", lodgingPropertiesCarouselData=" + this.lodgingPropertiesCarouselData + ")";
    }
}
