package xy1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationTravelGuideRecommendationData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0003\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0019\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b \u0010\u000f¨\u0006#"}, m122960d2 = {"Lxy1/i1;", "", "", "isSaved", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "buttonEnable", "buttonDisable", "Lke/l;", "analytics", "clickAnalytics", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "<init>", "(ZLcom/bex/graphqlmodels/egds/fragment/Icon;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lke/l;Lke/l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "d", "Lke/l;", "()Lke/l;", "e", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xy1.i1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class WishlistButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isSaved;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Icon buttonEnable;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Icon buttonDisable;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clickAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeId;

    public WishlistButton(boolean z14, Icon icon, Icon icon2, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, @NotNull String placeId) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        this.isSaved = z14;
        this.buttonEnable = icon;
        this.buttonDisable = icon2;
        this.analytics = clientSideAnalytics;
        this.clickAnalytics = clientSideAnalytics2;
        this.placeId = placeId;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final Icon getButtonDisable() {
        return this.buttonDisable;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getButtonEnable() {
        return this.buttonEnable;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishlistButton)) {
            return false;
        }
        WishlistButton wishlistButton = (WishlistButton) other;
        return this.isSaved == wishlistButton.isSaved && Intrinsics.m123810e(this.buttonEnable, wishlistButton.buttonEnable) && Intrinsics.m123810e(this.buttonDisable, wishlistButton.buttonDisable) && Intrinsics.m123810e(this.analytics, wishlistButton.analytics) && Intrinsics.m123810e(this.clickAnalytics, wishlistButton.clickAnalytics) && Intrinsics.m123810e(this.placeId, wishlistButton.placeId);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSaved) * 31;
        Icon icon = this.buttonEnable;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.buttonDisable;
        int iHashCode3 = (iHashCode2 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.clickAnalytics;
        return ((iHashCode4 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0)) * 31) + this.placeId.hashCode();
    }

    @NotNull
    public String toString() {
        return "WishlistButton(isSaved=" + this.isSaved + ", buttonEnable=" + this.buttonEnable + ", buttonDisable=" + this.buttonDisable + ", analytics=" + this.analytics + ", clickAnalytics=" + this.clickAnalytics + ", placeId=" + this.placeId + ")";
    }
}
