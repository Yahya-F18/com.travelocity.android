package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsToggleOffAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d#BY\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001c\u001a\u0004\b!\u0010\u0013R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001b\u0010-R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013¨\u0006/"}, m122960d2 = {"Lrx/n5;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "subscriptionId", "priceShown", "Lrx/n5$a;", "analytics", "Lrx/n5$b;", "clientSideErrorRepresentationDialog", "", "timeSeriesTierShown", "priceTrend", "", "lowestPredictedPrice", "lowestPredictedPriceDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrx/n5$a;Lrx/n5$b;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "h", PhoneLaunchActivity.TAG, "g", "Lrx/n5$a;", "b", "()Lrx/n5$a;", "Lrx/n5$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/n5$b;", "i", "I", "j", "k", "Ljava/lang/Double;", "()Ljava/lang/Double;", "l", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.n5, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsToggleOffAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceShown;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int timeSeriesTierShown;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String priceTrend;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Double lowestPredictedPrice;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String lowestPredictedPriceDate;

    /* compiled from: APIPriceInsightsToggleOffAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/n5$a;", "", "", "__typename", "Lrx/c;", "aPIClientAnalytics", "<init>", "(Ljava/lang/String;Lrx/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/c;", "()Lrx/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.n5$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAnalytics aPIClientAnalytics;

        public Analytics(@NotNull String __typename, @NotNull APIClientAnalytics aPIClientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAnalytics, "aPIClientAnalytics");
            this.__typename = __typename;
            this.aPIClientAnalytics = aPIClientAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAnalytics getAPIClientAnalytics() {
            return this.aPIClientAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.aPIClientAnalytics, analytics.aPIClientAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", aPIClientAnalytics=" + this.aPIClientAnalytics + ")";
        }
    }

    /* compiled from: APIPriceInsightsToggleOffAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/n5$b;", "", "", "__typename", "Lrx/e;", "aPIClientSideErrorRepresentationDialog", "<init>", "(Ljava/lang/String;Lrx/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/e;", "()Lrx/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.n5$b, reason: from toString */
    public static final /* data */ class ClientSideErrorRepresentationDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientSideErrorRepresentationDialog aPIClientSideErrorRepresentationDialog;

        public ClientSideErrorRepresentationDialog(@NotNull String __typename, @NotNull APIClientSideErrorRepresentationDialog aPIClientSideErrorRepresentationDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientSideErrorRepresentationDialog, "aPIClientSideErrorRepresentationDialog");
            this.__typename = __typename;
            this.aPIClientSideErrorRepresentationDialog = aPIClientSideErrorRepresentationDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientSideErrorRepresentationDialog getAPIClientSideErrorRepresentationDialog() {
            return this.aPIClientSideErrorRepresentationDialog;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideErrorRepresentationDialog)) {
                return false;
            }
            ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = (ClientSideErrorRepresentationDialog) other;
            return Intrinsics.m123810e(this.__typename, clientSideErrorRepresentationDialog.__typename) && Intrinsics.m123810e(this.aPIClientSideErrorRepresentationDialog, clientSideErrorRepresentationDialog.aPIClientSideErrorRepresentationDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientSideErrorRepresentationDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideErrorRepresentationDialog(__typename=" + this.__typename + ", aPIClientSideErrorRepresentationDialog=" + this.aPIClientSideErrorRepresentationDialog + ")";
        }
    }

    public APIPriceInsightsToggleOffAction(String str, @NotNull String subscriptionId, @NotNull String priceShown, @NotNull Analytics analytics, ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog, int i14, String str2, Double d14, String str3) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(priceShown, "priceShown");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.accessibility = str;
        this.subscriptionId = subscriptionId;
        this.priceShown = priceShown;
        this.analytics = analytics;
        this.clientSideErrorRepresentationDialog = clientSideErrorRepresentationDialog;
        this.timeSeriesTierShown = i14;
        this.priceTrend = str2;
        this.lowestPredictedPrice = d14;
        this.lowestPredictedPriceDate = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideErrorRepresentationDialog getClientSideErrorRepresentationDialog() {
        return this.clientSideErrorRepresentationDialog;
    }

    /* renamed from: d, reason: from getter */
    public final Double getLowestPredictedPrice() {
        return this.lowestPredictedPrice;
    }

    /* renamed from: e, reason: from getter */
    public final String getLowestPredictedPriceDate() {
        return this.lowestPredictedPriceDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsToggleOffAction)) {
            return false;
        }
        APIPriceInsightsToggleOffAction aPIPriceInsightsToggleOffAction = (APIPriceInsightsToggleOffAction) other;
        return Intrinsics.m123810e(this.accessibility, aPIPriceInsightsToggleOffAction.accessibility) && Intrinsics.m123810e(this.subscriptionId, aPIPriceInsightsToggleOffAction.subscriptionId) && Intrinsics.m123810e(this.priceShown, aPIPriceInsightsToggleOffAction.priceShown) && Intrinsics.m123810e(this.analytics, aPIPriceInsightsToggleOffAction.analytics) && Intrinsics.m123810e(this.clientSideErrorRepresentationDialog, aPIPriceInsightsToggleOffAction.clientSideErrorRepresentationDialog) && this.timeSeriesTierShown == aPIPriceInsightsToggleOffAction.timeSeriesTierShown && Intrinsics.m123810e(this.priceTrend, aPIPriceInsightsToggleOffAction.priceTrend) && Intrinsics.m123810e(this.lowestPredictedPrice, aPIPriceInsightsToggleOffAction.lowestPredictedPrice) && Intrinsics.m123810e(this.lowestPredictedPriceDate, aPIPriceInsightsToggleOffAction.lowestPredictedPriceDate);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPriceShown() {
        return this.priceShown;
    }

    /* renamed from: g, reason: from getter */
    public final String getPriceTrend() {
        return this.priceTrend;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31) + this.priceShown.hashCode()) * 31) + this.analytics.hashCode()) * 31;
        ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = this.clientSideErrorRepresentationDialog;
        int iHashCode2 = (((iHashCode + (clientSideErrorRepresentationDialog == null ? 0 : clientSideErrorRepresentationDialog.hashCode())) * 31) + Integer.hashCode(this.timeSeriesTierShown)) * 31;
        String str2 = this.priceTrend;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d14 = this.lowestPredictedPrice;
        int iHashCode4 = (iHashCode3 + (d14 == null ? 0 : d14.hashCode())) * 31;
        String str3 = this.lowestPredictedPriceDate;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getTimeSeriesTierShown() {
        return this.timeSeriesTierShown;
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsToggleOffAction(accessibility=" + this.accessibility + ", subscriptionId=" + this.subscriptionId + ", priceShown=" + this.priceShown + ", analytics=" + this.analytics + ", clientSideErrorRepresentationDialog=" + this.clientSideErrorRepresentationDialog + ", timeSeriesTierShown=" + this.timeSeriesTierShown + ", priceTrend=" + this.priceTrend + ", lowestPredictedPrice=" + this.lowestPredictedPrice + ", lowestPredictedPriceDate=" + this.lowestPredictedPriceDate + ")";
    }
}
