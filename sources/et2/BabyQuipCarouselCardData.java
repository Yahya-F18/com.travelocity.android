package et2;

import c60.TripsUIThirdPartyConsentSheet;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BabyQuipCarouselCardData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b\u001f\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b\u001c\u0010&R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u0018\u0010\u0010¨\u0006'"}, m122960d2 = {"Let2/f;", "", "Let2/j0;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", PillElement.JSON_PROPERTY_LABEL, "", "secondaries", "Lc60/a;", "consentSheet", "Lk50/c;", "analytics", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Let2/j0;Ljava/lang/String;Ljava/util/List;Lc60/a;Lk50/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Let2/j0;", "d", "()Let2/j0;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Lc60/a;", "()Lc60/a;", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: et2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class BabyQuipCarouselCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Image image;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUIThirdPartyConsentSheet consentSheet;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUIClickstreamAnalytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    public BabyQuipCarouselCardData(@NotNull Image image, @NotNull String label, @NotNull List<String> secondaries, @NotNull TripsUIThirdPartyConsentSheet consentSheet, @NotNull TripsUIClickstreamAnalytics analytics, @NotNull String accessibilityLabel) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(consentSheet, "consentSheet");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        this.image = image;
        this.label = label;
        this.secondaries = secondaries;
        this.consentSheet = consentSheet;
        this.analytics = analytics;
        this.accessibilityLabel = accessibilityLabel;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripsUIClickstreamAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TripsUIThirdPartyConsentSheet getConsentSheet() {
        return this.consentSheet;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BabyQuipCarouselCardData)) {
            return false;
        }
        BabyQuipCarouselCardData babyQuipCarouselCardData = (BabyQuipCarouselCardData) other;
        return Intrinsics.m123810e(this.image, babyQuipCarouselCardData.image) && Intrinsics.m123810e(this.label, babyQuipCarouselCardData.label) && Intrinsics.m123810e(this.secondaries, babyQuipCarouselCardData.secondaries) && Intrinsics.m123810e(this.consentSheet, babyQuipCarouselCardData.consentSheet) && Intrinsics.m123810e(this.analytics, babyQuipCarouselCardData.analytics) && Intrinsics.m123810e(this.accessibilityLabel, babyQuipCarouselCardData.accessibilityLabel);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m76192f() {
        return this.secondaries;
    }

    public int hashCode() {
        return (((((((((this.image.hashCode() * 31) + this.label.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.consentSheet.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.accessibilityLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "BabyQuipCarouselCardData(image=" + this.image + ", label=" + this.label + ", secondaries=" + this.secondaries + ", consentSheet=" + this.consentSheet + ", analytics=" + this.analytics + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }
}
