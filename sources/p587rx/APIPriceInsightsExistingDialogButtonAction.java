package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsExistingDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u0002 #BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012¨\u0006-"}, m122960d2 = {"Lrx/x2;", "Lma/m0;", "", "priceShown", "subscriptionId", "Lrx/x2$a;", "analytics", "Lrx/x2$b;", "clientSideErrorRepresentationDialog", "", "timeSeriesTierShown", "priceTrend", "", "lowestPredictedPrice", "lowestPredictedPriceDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrx/x2$a;Lrx/x2$b;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "g", PhoneLaunchActivity.TAG, "Lrx/x2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/x2$a;", "Lrx/x2$b;", "b", "()Lrx/x2$b;", "h", "I", "i", "j", "Ljava/lang/Double;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Double;", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.x2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsExistingDialogButtonAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceShown;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int timeSeriesTierShown;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String priceTrend;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Double lowestPredictedPrice;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String lowestPredictedPriceDate;

    /* compiled from: APIPriceInsightsExistingDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/x2$a;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x2$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public Analytics(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.linkName, analytics.linkName) && Intrinsics.m123810e(this.referrerId, analytics.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightsExistingDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x2$b;", "", "", "__typename", "Lrx/e;", "aPIClientSideErrorRepresentationDialog", "<init>", "(Ljava/lang/String;Lrx/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/e;", "()Lrx/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x2$b, reason: from toString */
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

    public APIPriceInsightsExistingDialogButtonAction(@NotNull String priceShown, @NotNull String subscriptionId, @NotNull Analytics analytics, ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog, int i14, String str, Double d14, String str2) {
        Intrinsics.checkNotNullParameter(priceShown, "priceShown");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.priceShown = priceShown;
        this.subscriptionId = subscriptionId;
        this.analytics = analytics;
        this.clientSideErrorRepresentationDialog = clientSideErrorRepresentationDialog;
        this.timeSeriesTierShown = i14;
        this.priceTrend = str;
        this.lowestPredictedPrice = d14;
        this.lowestPredictedPriceDate = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideErrorRepresentationDialog getClientSideErrorRepresentationDialog() {
        return this.clientSideErrorRepresentationDialog;
    }

    /* renamed from: c, reason: from getter */
    public final Double getLowestPredictedPrice() {
        return this.lowestPredictedPrice;
    }

    /* renamed from: d, reason: from getter */
    public final String getLowestPredictedPriceDate() {
        return this.lowestPredictedPriceDate;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPriceShown() {
        return this.priceShown;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsExistingDialogButtonAction)) {
            return false;
        }
        APIPriceInsightsExistingDialogButtonAction aPIPriceInsightsExistingDialogButtonAction = (APIPriceInsightsExistingDialogButtonAction) other;
        return Intrinsics.m123810e(this.priceShown, aPIPriceInsightsExistingDialogButtonAction.priceShown) && Intrinsics.m123810e(this.subscriptionId, aPIPriceInsightsExistingDialogButtonAction.subscriptionId) && Intrinsics.m123810e(this.analytics, aPIPriceInsightsExistingDialogButtonAction.analytics) && Intrinsics.m123810e(this.clientSideErrorRepresentationDialog, aPIPriceInsightsExistingDialogButtonAction.clientSideErrorRepresentationDialog) && this.timeSeriesTierShown == aPIPriceInsightsExistingDialogButtonAction.timeSeriesTierShown && Intrinsics.m123810e(this.priceTrend, aPIPriceInsightsExistingDialogButtonAction.priceTrend) && Intrinsics.m123810e(this.lowestPredictedPrice, aPIPriceInsightsExistingDialogButtonAction.lowestPredictedPrice) && Intrinsics.m123810e(this.lowestPredictedPriceDate, aPIPriceInsightsExistingDialogButtonAction.lowestPredictedPriceDate);
    }

    /* renamed from: f, reason: from getter */
    public final String getPriceTrend() {
        return this.priceTrend;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    /* renamed from: h, reason: from getter */
    public final int getTimeSeriesTierShown() {
        return this.timeSeriesTierShown;
    }

    public int hashCode() {
        int iHashCode = ((((this.priceShown.hashCode() * 31) + this.subscriptionId.hashCode()) * 31) + this.analytics.hashCode()) * 31;
        ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = this.clientSideErrorRepresentationDialog;
        int iHashCode2 = (((iHashCode + (clientSideErrorRepresentationDialog == null ? 0 : clientSideErrorRepresentationDialog.hashCode())) * 31) + Integer.hashCode(this.timeSeriesTierShown)) * 31;
        String str = this.priceTrend;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d14 = this.lowestPredictedPrice;
        int iHashCode4 = (iHashCode3 + (d14 == null ? 0 : d14.hashCode())) * 31;
        String str2 = this.lowestPredictedPriceDate;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsExistingDialogButtonAction(priceShown=" + this.priceShown + ", subscriptionId=" + this.subscriptionId + ", analytics=" + this.analytics + ", clientSideErrorRepresentationDialog=" + this.clientSideErrorRepresentationDialog + ", timeSeriesTierShown=" + this.timeSeriesTierShown + ", priceTrend=" + this.priceTrend + ", lowestPredictedPrice=" + this.lowestPredictedPrice + ", lowestPredictedPriceDate=" + this.lowestPredictedPriceDate + ")";
    }
}
