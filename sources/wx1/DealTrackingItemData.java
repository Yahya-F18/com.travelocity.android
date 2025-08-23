package wx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import ge.EgdsStandardBadge;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealTrackingInsightsData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b \u00101\u001a\u0004\b*\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b3\u0010\u0017R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b\u001e\u0010\u0017R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b!\u0010$R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b%\u0010$¨\u00064"}, m122960d2 = {"Lwx1/e;", "", "", "primary", "", "secondaries", "subscriptionId", "Lge/r7;", "dealsBadge", "", "showNotification", "Lwx1/a;", "priceSection", "Lwx1/f;", "displayEgcsAnalytics", "redirectionUrl", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lke/l;", "clickAnalytics", "clickEgcsAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lge/r7;ZLwx1/a;Lwx1/f;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Ljava/util/List;", "i", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "d", "Lge/r7;", "()Lge/r7;", "e", "Z", "j", "()Z", PhoneLaunchActivity.TAG, "Lwx1/a;", "()Lwx1/a;", "Lwx1/f;", "()Lwx1/f;", "h", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wx1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealTrackingItemData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge dealsBadge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showNotification;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealPriceInformation priceSection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsClickStreamEvent displayEgcsAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String redirectionUrl;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> clickAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DealsClickStreamEvent> clickEgcsAnalytics;

    public DealTrackingItemData(String str, @NotNull List<String> secondaries, @NotNull String subscriptionId, EgdsStandardBadge egdsStandardBadge, boolean z14, @NotNull DealPriceInformation priceSection, @NotNull DealsClickStreamEvent displayEgcsAnalytics, String str2, @NotNull String accessibilityLabel, @NotNull List<ClientSideAnalytics> clickAnalytics, @NotNull List<DealsClickStreamEvent> clickEgcsAnalytics) {
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(priceSection, "priceSection");
        Intrinsics.checkNotNullParameter(displayEgcsAnalytics, "displayEgcsAnalytics");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        Intrinsics.checkNotNullParameter(clickEgcsAnalytics, "clickEgcsAnalytics");
        this.primary = str;
        this.secondaries = secondaries;
        this.subscriptionId = subscriptionId;
        this.dealsBadge = egdsStandardBadge;
        this.showNotification = z14;
        this.priceSection = priceSection;
        this.displayEgcsAnalytics = displayEgcsAnalytics;
        this.redirectionUrl = str2;
        this.accessibilityLabel = accessibilityLabel;
        this.clickAnalytics = clickAnalytics;
        this.clickEgcsAnalytics = clickEgcsAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: b */
    public final List<ClientSideAnalytics> m256294b() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<DealsClickStreamEvent> m256295c() {
        return this.clickEgcsAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsStandardBadge getDealsBadge() {
        return this.dealsBadge;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final DealsClickStreamEvent getDisplayEgcsAnalytics() {
        return this.displayEgcsAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealTrackingItemData)) {
            return false;
        }
        DealTrackingItemData dealTrackingItemData = (DealTrackingItemData) other;
        return Intrinsics.m123810e(this.primary, dealTrackingItemData.primary) && Intrinsics.m123810e(this.secondaries, dealTrackingItemData.secondaries) && Intrinsics.m123810e(this.subscriptionId, dealTrackingItemData.subscriptionId) && Intrinsics.m123810e(this.dealsBadge, dealTrackingItemData.dealsBadge) && this.showNotification == dealTrackingItemData.showNotification && Intrinsics.m123810e(this.priceSection, dealTrackingItemData.priceSection) && Intrinsics.m123810e(this.displayEgcsAnalytics, dealTrackingItemData.displayEgcsAnalytics) && Intrinsics.m123810e(this.redirectionUrl, dealTrackingItemData.redirectionUrl) && Intrinsics.m123810e(this.accessibilityLabel, dealTrackingItemData.accessibilityLabel) && Intrinsics.m123810e(this.clickAnalytics, dealTrackingItemData.clickAnalytics) && Intrinsics.m123810e(this.clickEgcsAnalytics, dealTrackingItemData.clickEgcsAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final DealPriceInformation getPriceSection() {
        return this.priceSection;
    }

    /* renamed from: g, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: h, reason: from getter */
    public final String getRedirectionUrl() {
        return this.redirectionUrl;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31;
        EgdsStandardBadge egdsStandardBadge = this.dealsBadge;
        int iHashCode2 = (((((((iHashCode + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode())) * 31) + Boolean.hashCode(this.showNotification)) * 31) + this.priceSection.hashCode()) * 31) + this.displayEgcsAnalytics.hashCode()) * 31;
        String str2 = this.redirectionUrl;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.accessibilityLabel.hashCode()) * 31) + this.clickAnalytics.hashCode()) * 31) + this.clickEgcsAnalytics.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final List<String> m256301i() {
        return this.secondaries;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getShowNotification() {
        return this.showNotification;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    public String toString() {
        return "DealTrackingItemData(primary=" + this.primary + ", secondaries=" + this.secondaries + ", subscriptionId=" + this.subscriptionId + ", dealsBadge=" + this.dealsBadge + ", showNotification=" + this.showNotification + ", priceSection=" + this.priceSection + ", displayEgcsAnalytics=" + this.displayEgcsAnalytics + ", redirectionUrl=" + this.redirectionUrl + ", accessibilityLabel=" + this.accessibilityLabel + ", clickAnalytics=" + this.clickAnalytics + ", clickEgcsAnalytics=" + this.clickEgcsAnalytics + ")";
    }
}
