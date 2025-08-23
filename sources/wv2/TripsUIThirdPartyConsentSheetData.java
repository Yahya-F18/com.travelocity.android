package wv2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import ge.EgdsPlainText;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t50.TripsUILinkActionButton;
import t50.TripsUISheetToolbar;

/* compiled from: TripsUIThirdPartyConsentSheetData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0013R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b#\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b\u001f\u0010,R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b\u001b\u0010.¨\u0006/"}, m122960d2 = {"Lwv2/s;", "", "Lt50/g4;", "toolbar", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "primary", "", "Lge/p6;", "redirectInstructions", "footer", "Lt50/f3;", "consentButton", "Lk50/c;", "clickStreamAnalytics", "<init>", "(Lt50/g4;Lke/c2;Ljava/lang/String;Ljava/util/List;Lge/p6;Lt50/f3;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt50/g4;", "g", "()Lt50/g4;", "b", "Lke/c2;", "d", "()Lke/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Lge/p6;", "()Lge/p6;", "Lt50/f3;", "()Lt50/f3;", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wv2.s, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsUIThirdPartyConsentSheetData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUISheetToolbar toolbar;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Image image;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgdsPlainText> redirectInstructions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsPlainText footer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUILinkActionButton consentButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUIClickstreamAnalytics clickStreamAnalytics;

    public TripsUIThirdPartyConsentSheetData(@NotNull TripsUISheetToolbar toolbar, @NotNull Image image, @NotNull String primary, @NotNull List<EgdsPlainText> redirectInstructions, @NotNull EgdsPlainText footer, @NotNull TripsUILinkActionButton consentButton, @NotNull TripsUIClickstreamAnalytics clickStreamAnalytics) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(redirectInstructions, "redirectInstructions");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(consentButton, "consentButton");
        Intrinsics.checkNotNullParameter(clickStreamAnalytics, "clickStreamAnalytics");
        this.toolbar = toolbar;
        this.image = image;
        this.primary = primary;
        this.redirectInstructions = redirectInstructions;
        this.footer = footer;
        this.consentButton = consentButton;
        this.clickStreamAnalytics = clickStreamAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TripsUIClickstreamAnalytics getClickStreamAnalytics() {
        return this.clickStreamAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripsUILinkActionButton getConsentButton() {
        return this.consentButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EgdsPlainText getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIThirdPartyConsentSheetData)) {
            return false;
        }
        TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData = (TripsUIThirdPartyConsentSheetData) other;
        return Intrinsics.m123810e(this.toolbar, tripsUIThirdPartyConsentSheetData.toolbar) && Intrinsics.m123810e(this.image, tripsUIThirdPartyConsentSheetData.image) && Intrinsics.m123810e(this.primary, tripsUIThirdPartyConsentSheetData.primary) && Intrinsics.m123810e(this.redirectInstructions, tripsUIThirdPartyConsentSheetData.redirectInstructions) && Intrinsics.m123810e(this.footer, tripsUIThirdPartyConsentSheetData.footer) && Intrinsics.m123810e(this.consentButton, tripsUIThirdPartyConsentSheetData.consentButton) && Intrinsics.m123810e(this.clickStreamAnalytics, tripsUIThirdPartyConsentSheetData.clickStreamAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<EgdsPlainText> m256199f() {
        return this.redirectInstructions;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TripsUISheetToolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        return (((((((((((this.toolbar.hashCode() * 31) + this.image.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.redirectInstructions.hashCode()) * 31) + this.footer.hashCode()) * 31) + this.consentButton.hashCode()) * 31) + this.clickStreamAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIThirdPartyConsentSheetData(toolbar=" + this.toolbar + ", image=" + this.image + ", primary=" + this.primary + ", redirectInstructions=" + this.redirectInstructions + ", footer=" + this.footer + ", consentButton=" + this.consentButton + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ")";
    }
}
