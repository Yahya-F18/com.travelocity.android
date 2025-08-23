package ax1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import cx1.C20917d;
import cx1.FlightPriceSection;
import ge.EgdsBasicSectionHeading;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsOfferCardData.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010'\u001a\u0004\b(\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b)\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b2\u0010'\u001a\u0004\b#\u0010\u0016R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\b*\u00105R\u001a\u00107\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b6\u0010\u0016R\u001a\u0010<\u001a\u0002088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b\u001f\u0010;¨\u0006="}, m122960d2 = {"Lax1/p;", "Lax1/d;", "Lge/r7;", "badge", "Lge/r0;", "carrier", "", "dateText", "deeplinkUrl", "Lge/c9;", "footer", "Lcx1/b;", "priceSection", "Lcx1/d;", "flightTimeline", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "", "Lke/l;", "clickAnalytics", "<init>", "(Lge/r7;Lge/r0;Ljava/lang/String;Ljava/lang/String;Lge/c9;Lcx1/b;Lcx1/d;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/r7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/r7;", "b", "Lge/r0;", "d", "()Lge/r0;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "g", "e", "Lge/c9;", "i", "()Lge/c9;", "Lcx1/b;", "j", "()Lcx1/b;", "Lcx1/d;", "h", "()Lcx1/d;", "Ljava/util/List;", "()Ljava/util/List;", "getId", "id", "Lax1/m;", "k", "Lax1/m;", "()Lax1/m;", "itemType", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsFlightOfferCardData implements InterfaceC5655d {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge badge;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsBasicSectionHeading carrier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String deeplinkUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsStylizedText footer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightPriceSection priceSection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final C20917d flightTimeline;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> clickAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final EnumC5664m itemType;

    public DealsFlightOfferCardData(EgdsStandardBadge egdsStandardBadge, @NotNull EgdsBasicSectionHeading carrier, @NotNull String dateText, String str, @NotNull EgdsStylizedText footer, @NotNull FlightPriceSection priceSection, C20917d c20917d, String str2, @NotNull List<ClientSideAnalytics> clickAnalytics) {
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(dateText, "dateText");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(priceSection, "priceSection");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        this.badge = egdsStandardBadge;
        this.carrier = carrier;
        this.dateText = dateText;
        this.deeplinkUrl = str;
        this.footer = footer;
        this.priceSection = priceSection;
        this.flightTimeline = c20917d;
        this.accessibilityLabel = str2;
        this.clickAnalytics = clickAnalytics;
        this.id = "deal_offer_card";
        this.itemType = EnumC5664m.f30167d;
    }

    @Override // ax1.InterfaceC5666o
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC5664m getItemType() {
        return this.itemType;
    }

    /* renamed from: b, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsStandardBadge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EgdsBasicSectionHeading getCarrier() {
        return this.carrier;
    }

    @NotNull
    /* renamed from: e */
    public final List<ClientSideAnalytics> m25870e() {
        return this.clickAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsFlightOfferCardData)) {
            return false;
        }
        DealsFlightOfferCardData dealsFlightOfferCardData = (DealsFlightOfferCardData) other;
        return Intrinsics.m123810e(this.badge, dealsFlightOfferCardData.badge) && Intrinsics.m123810e(this.carrier, dealsFlightOfferCardData.carrier) && Intrinsics.m123810e(this.dateText, dealsFlightOfferCardData.dateText) && Intrinsics.m123810e(this.deeplinkUrl, dealsFlightOfferCardData.deeplinkUrl) && Intrinsics.m123810e(this.footer, dealsFlightOfferCardData.footer) && Intrinsics.m123810e(this.priceSection, dealsFlightOfferCardData.priceSection) && Intrinsics.m123810e(this.flightTimeline, dealsFlightOfferCardData.flightTimeline) && Intrinsics.m123810e(this.accessibilityLabel, dealsFlightOfferCardData.accessibilityLabel) && Intrinsics.m123810e(this.clickAnalytics, dealsFlightOfferCardData.clickAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getDateText() {
        return this.dateText;
    }

    /* renamed from: g, reason: from getter */
    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    /* renamed from: h, reason: from getter */
    public final C20917d getFlightTimeline() {
        return this.flightTimeline;
    }

    public int hashCode() {
        EgdsStandardBadge egdsStandardBadge = this.badge;
        int iHashCode = (((((egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode()) * 31) + this.carrier.hashCode()) * 31) + this.dateText.hashCode()) * 31;
        String str = this.deeplinkUrl;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.footer.hashCode()) * 31) + this.priceSection.hashCode()) * 31;
        C20917d c20917d = this.flightTimeline;
        int iHashCode3 = (iHashCode2 + (c20917d == null ? 0 : c20917d.hashCode())) * 31;
        String str2 = this.accessibilityLabel;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.clickAnalytics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final EgdsStylizedText getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final FlightPriceSection getPriceSection() {
        return this.priceSection;
    }

    @NotNull
    public String toString() {
        return "DealsFlightOfferCardData(badge=" + this.badge + ", carrier=" + this.carrier + ", dateText=" + this.dateText + ", deeplinkUrl=" + this.deeplinkUrl + ", footer=" + this.footer + ", priceSection=" + this.priceSection + ", flightTimeline=" + this.flightTimeline + ", accessibilityLabel=" + this.accessibilityLabel + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
