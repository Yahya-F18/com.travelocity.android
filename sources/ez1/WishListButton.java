package ez1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lez1/j;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ldn/k2;", "analytics", TextNodeElement.JSON_PROPERTY_TEXT, TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_KEY, "deeplinkAnalytics", "<init>", "(Ljava/lang/String;Ldn/k2;Ljava/lang/String;Ljava/lang/String;Ldn/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Ldn/k2;", "()Ldn/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.j, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class WishListButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String deeplinkAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics deeplinkAnalytics;

    public WishListButton(String str, DestinationRecommendationAnalytics destinationRecommendationAnalytics, String str2, String str3, DestinationRecommendationAnalytics destinationRecommendationAnalytics2) {
        this.accessibility = str;
        this.analytics = destinationRecommendationAnalytics;
        this.text = str2;
        this.deeplinkAction = str3;
        this.deeplinkAnalytics = destinationRecommendationAnalytics2;
    }

    /* renamed from: a, reason: from getter */
    public final DestinationRecommendationAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getDeeplinkAction() {
        return this.deeplinkAction;
    }

    /* renamed from: c, reason: from getter */
    public final DestinationRecommendationAnalytics getDeeplinkAnalytics() {
        return this.deeplinkAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishListButton)) {
            return false;
        }
        WishListButton wishListButton = (WishListButton) other;
        return Intrinsics.m123810e(this.accessibility, wishListButton.accessibility) && Intrinsics.m123810e(this.analytics, wishListButton.analytics) && Intrinsics.m123810e(this.text, wishListButton.text) && Intrinsics.m123810e(this.deeplinkAction, wishListButton.deeplinkAction) && Intrinsics.m123810e(this.deeplinkAnalytics, wishListButton.deeplinkAnalytics);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.analytics;
        int iHashCode2 = (iHashCode + (destinationRecommendationAnalytics == null ? 0 : destinationRecommendationAnalytics.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deeplinkAction;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DestinationRecommendationAnalytics destinationRecommendationAnalytics2 = this.deeplinkAnalytics;
        return iHashCode4 + (destinationRecommendationAnalytics2 != null ? destinationRecommendationAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WishListButton(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", text=" + this.text + ", deeplinkAction=" + this.deeplinkAction + ", deeplinkAnalytics=" + this.deeplinkAnalytics + ")";
    }

    public /* synthetic */ WishListButton(String str, DestinationRecommendationAnalytics destinationRecommendationAnalytics, String str2, String str3, DestinationRecommendationAnalytics destinationRecommendationAnalytics2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, destinationRecommendationAnalytics, str2, str3, (i14 & 16) != 0 ? null : destinationRecommendationAnalytics2);
    }
}
