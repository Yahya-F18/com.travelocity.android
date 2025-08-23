package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsTrackingView.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0019\u001d\u0017&B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0017\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lrx/x5;", "Lma/m0;", "Lrx/x5$b;", "priceTrackingToggle", "Lrx/x5$c;", "retryTrackingDialog", "Lrx/x5$d;", "trackingDialog", "Lrx/x5$a;", "priceInsightsTrackingToast", "<init>", "(Lrx/x5$b;Lrx/x5$c;Lrx/x5$d;Lrx/x5$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/x5$b;", "b", "()Lrx/x5$b;", "e", "Lrx/x5$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/x5$c;", "getRetryTrackingDialog$annotations", "()V", PhoneLaunchActivity.TAG, "Lrx/x5$d;", "()Lrx/x5$d;", "g", "Lrx/x5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/x5$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.x5, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsTrackingView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PriceTrackingToggle priceTrackingToggle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final RetryTrackingDialog retryTrackingDialog;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TrackingDialog trackingDialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PriceInsightsTrackingToast priceInsightsTrackingToast;

    /* compiled from: APIPriceInsightsTrackingView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x5$a;", "", "", "__typename", "Lrx/pb;", "priceInsightsTrackingToast", "<init>", "(Ljava/lang/String;Lrx/pb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/pb;", "()Lrx/pb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x5$a, reason: from toString */
    public static final /* data */ class PriceInsightsTrackingToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p587rx.PriceInsightsTrackingToast priceInsightsTrackingToast;

        public PriceInsightsTrackingToast(@NotNull String __typename, @NotNull p587rx.PriceInsightsTrackingToast priceInsightsTrackingToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceInsightsTrackingToast, "priceInsightsTrackingToast");
            this.__typename = __typename;
            this.priceInsightsTrackingToast = priceInsightsTrackingToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p587rx.PriceInsightsTrackingToast getPriceInsightsTrackingToast() {
            return this.priceInsightsTrackingToast;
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
            if (!(other instanceof PriceInsightsTrackingToast)) {
                return false;
            }
            PriceInsightsTrackingToast priceInsightsTrackingToast = (PriceInsightsTrackingToast) other;
            return Intrinsics.m123810e(this.__typename, priceInsightsTrackingToast.__typename) && Intrinsics.m123810e(this.priceInsightsTrackingToast, priceInsightsTrackingToast.priceInsightsTrackingToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceInsightsTrackingToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsightsTrackingToast(__typename=" + this.__typename + ", priceInsightsTrackingToast=" + this.priceInsightsTrackingToast + ")";
        }
    }

    /* compiled from: APIPriceInsightsTrackingView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x5$b;", "", "", "__typename", "Lrx/r5;", "aPIPriceInsightsTrackingToggle", "<init>", "(Ljava/lang/String;Lrx/r5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/r5;", "()Lrx/r5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x5$b, reason: from toString */
    public static final /* data */ class PriceTrackingToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle;

        public PriceTrackingToggle(@NotNull String __typename, @NotNull APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsTrackingToggle, "aPIPriceInsightsTrackingToggle");
            this.__typename = __typename;
            this.aPIPriceInsightsTrackingToggle = aPIPriceInsightsTrackingToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsTrackingToggle getAPIPriceInsightsTrackingToggle() {
            return this.aPIPriceInsightsTrackingToggle;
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
            if (!(other instanceof PriceTrackingToggle)) {
                return false;
            }
            PriceTrackingToggle priceTrackingToggle = (PriceTrackingToggle) other;
            return Intrinsics.m123810e(this.__typename, priceTrackingToggle.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsTrackingToggle, priceTrackingToggle.aPIPriceInsightsTrackingToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsTrackingToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceTrackingToggle(__typename=" + this.__typename + ", aPIPriceInsightsTrackingToggle=" + this.aPIPriceInsightsTrackingToggle + ")";
        }
    }

    /* compiled from: APIPriceInsightsTrackingView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x5$c;", "", "", "__typename", "Lrx/d6;", "aPIRetryTrackingDialog", "<init>", "(Ljava/lang/String;Lrx/d6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/d6;", "()Lrx/d6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x5$c, reason: from toString */
    public static final /* data */ class RetryTrackingDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIRetryTrackingDialog aPIRetryTrackingDialog;

        public RetryTrackingDialog(@NotNull String __typename, @NotNull APIRetryTrackingDialog aPIRetryTrackingDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIRetryTrackingDialog, "aPIRetryTrackingDialog");
            this.__typename = __typename;
            this.aPIRetryTrackingDialog = aPIRetryTrackingDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIRetryTrackingDialog getAPIRetryTrackingDialog() {
            return this.aPIRetryTrackingDialog;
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
            if (!(other instanceof RetryTrackingDialog)) {
                return false;
            }
            RetryTrackingDialog retryTrackingDialog = (RetryTrackingDialog) other;
            return Intrinsics.m123810e(this.__typename, retryTrackingDialog.__typename) && Intrinsics.m123810e(this.aPIRetryTrackingDialog, retryTrackingDialog.aPIRetryTrackingDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIRetryTrackingDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "RetryTrackingDialog(__typename=" + this.__typename + ", aPIRetryTrackingDialog=" + this.aPIRetryTrackingDialog + ")";
        }
    }

    /* compiled from: APIPriceInsightsTrackingView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x5$d;", "", "", "__typename", "Lrx/sa;", "priceInsightsDialog", "<init>", "(Ljava/lang/String;Lrx/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/sa;", "()Lrx/sa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x5$d, reason: from toString */
    public static final /* data */ class TrackingDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PriceInsightsDialog priceInsightsDialog;

        public TrackingDialog(@NotNull String __typename, PriceInsightsDialog priceInsightsDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.priceInsightsDialog = priceInsightsDialog;
        }

        /* renamed from: a, reason: from getter */
        public final PriceInsightsDialog getPriceInsightsDialog() {
            return this.priceInsightsDialog;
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
            if (!(other instanceof TrackingDialog)) {
                return false;
            }
            TrackingDialog trackingDialog = (TrackingDialog) other;
            return Intrinsics.m123810e(this.__typename, trackingDialog.__typename) && Intrinsics.m123810e(this.priceInsightsDialog, trackingDialog.priceInsightsDialog);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PriceInsightsDialog priceInsightsDialog = this.priceInsightsDialog;
            return iHashCode + (priceInsightsDialog == null ? 0 : priceInsightsDialog.hashCode());
        }

        @NotNull
        public String toString() {
            return "TrackingDialog(__typename=" + this.__typename + ", priceInsightsDialog=" + this.priceInsightsDialog + ")";
        }
    }

    public APIPriceInsightsTrackingView(PriceTrackingToggle priceTrackingToggle, RetryTrackingDialog retryTrackingDialog, TrackingDialog trackingDialog, PriceInsightsTrackingToast priceInsightsTrackingToast) {
        this.priceTrackingToggle = priceTrackingToggle;
        this.retryTrackingDialog = retryTrackingDialog;
        this.trackingDialog = trackingDialog;
        this.priceInsightsTrackingToast = priceInsightsTrackingToast;
    }

    /* renamed from: a, reason: from getter */
    public final PriceInsightsTrackingToast getPriceInsightsTrackingToast() {
        return this.priceInsightsTrackingToast;
    }

    /* renamed from: b, reason: from getter */
    public final PriceTrackingToggle getPriceTrackingToggle() {
        return this.priceTrackingToggle;
    }

    /* renamed from: c, reason: from getter */
    public final RetryTrackingDialog getRetryTrackingDialog() {
        return this.retryTrackingDialog;
    }

    /* renamed from: d, reason: from getter */
    public final TrackingDialog getTrackingDialog() {
        return this.trackingDialog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsTrackingView)) {
            return false;
        }
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView = (APIPriceInsightsTrackingView) other;
        return Intrinsics.m123810e(this.priceTrackingToggle, aPIPriceInsightsTrackingView.priceTrackingToggle) && Intrinsics.m123810e(this.retryTrackingDialog, aPIPriceInsightsTrackingView.retryTrackingDialog) && Intrinsics.m123810e(this.trackingDialog, aPIPriceInsightsTrackingView.trackingDialog) && Intrinsics.m123810e(this.priceInsightsTrackingToast, aPIPriceInsightsTrackingView.priceInsightsTrackingToast);
    }

    public int hashCode() {
        PriceTrackingToggle priceTrackingToggle = this.priceTrackingToggle;
        int iHashCode = (priceTrackingToggle == null ? 0 : priceTrackingToggle.hashCode()) * 31;
        RetryTrackingDialog retryTrackingDialog = this.retryTrackingDialog;
        int iHashCode2 = (iHashCode + (retryTrackingDialog == null ? 0 : retryTrackingDialog.hashCode())) * 31;
        TrackingDialog trackingDialog = this.trackingDialog;
        int iHashCode3 = (iHashCode2 + (trackingDialog == null ? 0 : trackingDialog.hashCode())) * 31;
        PriceInsightsTrackingToast priceInsightsTrackingToast = this.priceInsightsTrackingToast;
        return iHashCode3 + (priceInsightsTrackingToast != null ? priceInsightsTrackingToast.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsTrackingView(priceTrackingToggle=" + this.priceTrackingToggle + ", retryTrackingDialog=" + this.retryTrackingDialog + ", trackingDialog=" + this.trackingDialog + ", priceInsightsTrackingToast=" + this.priceInsightsTrackingToast + ")";
    }
}
