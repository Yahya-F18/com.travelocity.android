package m42;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsSwitchToggle;

/* compiled from: PriceDropProtectionResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b%\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b&\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b'\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R+\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b(\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b \u0010\u0015¨\u00061"}, m122960d2 = {"Lm42/c;", "", "", "header", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "body", AppsFlyerConstants.PRICE, "learnMoreText", "learnMoreAccessibility", "Llq/of;", "flightsSwitchToggle", "", "Lkotlin/Pair;", "displayAnalytics", "Lke/l;", "learnMoreClickAnalytics", "dialogId", "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llq/of;Ljava/util/List;Lke/l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "e", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "h", PhoneLaunchActivity.TAG, "g", "Llq/of;", "()Llq/of;", "Ljava/util/List;", "getDisplayAnalytics", "()Ljava/util/List;", "Lke/l;", "()Lke/l;", "j", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m42.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceDropProtectionToggleCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String body;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String price;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String learnMoreText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String learnMoreAccessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSwitchToggle flightsSwitchToggle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Pair<String, String>> displayAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics learnMoreClickAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String dialogId;

    public PriceDropProtectionToggleCard(@NotNull String header, Icon icon, String str, @NotNull String price, @NotNull String learnMoreText, String str2, @NotNull FlightsSwitchToggle flightsSwitchToggle, List<Pair<String, String>> list, ClientSideAnalytics clientSideAnalytics, String str3) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(learnMoreText, "learnMoreText");
        Intrinsics.checkNotNullParameter(flightsSwitchToggle, "flightsSwitchToggle");
        this.header = header;
        this.icon = icon;
        this.body = str;
        this.price = price;
        this.learnMoreText = learnMoreText;
        this.learnMoreAccessibility = str2;
        this.flightsSwitchToggle = flightsSwitchToggle;
        this.displayAnalytics = list;
        this.learnMoreClickAnalytics = clientSideAnalytics;
        this.dialogId = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: b, reason: from getter */
    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsSwitchToggle getFlightsSwitchToggle() {
        return this.flightsSwitchToggle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: e, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDropProtectionToggleCard)) {
            return false;
        }
        PriceDropProtectionToggleCard priceDropProtectionToggleCard = (PriceDropProtectionToggleCard) other;
        return Intrinsics.m123810e(this.header, priceDropProtectionToggleCard.header) && Intrinsics.m123810e(this.icon, priceDropProtectionToggleCard.icon) && Intrinsics.m123810e(this.body, priceDropProtectionToggleCard.body) && Intrinsics.m123810e(this.price, priceDropProtectionToggleCard.price) && Intrinsics.m123810e(this.learnMoreText, priceDropProtectionToggleCard.learnMoreText) && Intrinsics.m123810e(this.learnMoreAccessibility, priceDropProtectionToggleCard.learnMoreAccessibility) && Intrinsics.m123810e(this.flightsSwitchToggle, priceDropProtectionToggleCard.flightsSwitchToggle) && Intrinsics.m123810e(this.displayAnalytics, priceDropProtectionToggleCard.displayAnalytics) && Intrinsics.m123810e(this.learnMoreClickAnalytics, priceDropProtectionToggleCard.learnMoreClickAnalytics) && Intrinsics.m123810e(this.dialogId, priceDropProtectionToggleCard.dialogId);
    }

    /* renamed from: f, reason: from getter */
    public final String getLearnMoreAccessibility() {
        return this.learnMoreAccessibility;
    }

    /* renamed from: g, reason: from getter */
    public final ClientSideAnalytics getLearnMoreClickAnalytics() {
        return this.learnMoreClickAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getLearnMoreText() {
        return this.learnMoreText;
    }

    public int hashCode() {
        int iHashCode = this.header.hashCode() * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        String str = this.body;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.price.hashCode()) * 31) + this.learnMoreText.hashCode()) * 31;
        String str2 = this.learnMoreAccessibility;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.flightsSwitchToggle.hashCode()) * 31;
        List<Pair<String, String>> list = this.displayAnalytics;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.learnMoreClickAnalytics;
        int iHashCode6 = (iHashCode5 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        String str3 = this.dialogId;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public String toString() {
        return "PriceDropProtectionToggleCard(header=" + this.header + ", icon=" + this.icon + ", body=" + this.body + ", price=" + this.price + ", learnMoreText=" + this.learnMoreText + ", learnMoreAccessibility=" + this.learnMoreAccessibility + ", flightsSwitchToggle=" + this.flightsSwitchToggle + ", displayAnalytics=" + this.displayAnalytics + ", learnMoreClickAnalytics=" + this.learnMoreClickAnalytics + ", dialogId=" + this.dialogId + ")";
    }
}
