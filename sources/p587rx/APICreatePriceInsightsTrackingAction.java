package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APICreatePriceInsightsTrackingAction.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u0004.\u001e\"+Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001e\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u0010\u0018R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001f\u001a\u0004\b)\u0010\u0016R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b!\u00105R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\u001f\u001a\u0004\b#\u0010\u0016¨\u00067"}, m122960d2 = {"Lrx/q;", "Lma/m0;", "", "priceShown", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lrx/q$c;", "existingTrackingDialog", "Lrx/q$d;", "systemNotificationPermissionsDisabledAction", "Lrx/q$a;", "analytics", "Lrx/q$b;", "clientSideErrorRepresentationDialog", "", "timeSeriesTierShown", "priceTrend", "", "lowestPredictedPrice", "lowestPredictedPriceDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrx/q$c;Lrx/q$d;Lrx/q$a;Lrx/q$b;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lrx/q$c;", "()Lrx/q$c;", "Lrx/q$d;", "i", "()Lrx/q$d;", "h", "Lrx/q$a;", "b", "()Lrx/q$a;", "Lrx/q$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/q$b;", "j", "I", "k", "l", "Ljava/lang/Double;", "()Ljava/lang/Double;", "m", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.q, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APICreatePriceInsightsTrackingAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceShown;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ExistingTrackingDialog existingTrackingDialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SystemNotificationPermissionsDisabledAction systemNotificationPermissionsDisabledAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int timeSeriesTierShown;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String priceTrend;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Double lowestPredictedPrice;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String lowestPredictedPriceDate;

    /* compiled from: APICreatePriceInsightsTrackingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/q$a;", "", "", "__typename", "Lrx/c;", "aPIClientAnalytics", "<init>", "(Ljava/lang/String;Lrx/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/c;", "()Lrx/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.q$a, reason: from toString */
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

    /* compiled from: APICreatePriceInsightsTrackingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/q$b;", "", "", "__typename", "Lrx/e;", "aPIClientSideErrorRepresentationDialog", "<init>", "(Ljava/lang/String;Lrx/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/e;", "()Lrx/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.q$b, reason: from toString */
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

    /* compiled from: APICreatePriceInsightsTrackingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/q$c;", "", "", "__typename", "Lrx/z;", "aPIExistingTrackingDialog", "<init>", "(Ljava/lang/String;Lrx/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/z;", "()Lrx/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.q$c, reason: from toString */
    public static final /* data */ class ExistingTrackingDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIExistingTrackingDialog aPIExistingTrackingDialog;

        public ExistingTrackingDialog(@NotNull String __typename, @NotNull APIExistingTrackingDialog aPIExistingTrackingDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIExistingTrackingDialog, "aPIExistingTrackingDialog");
            this.__typename = __typename;
            this.aPIExistingTrackingDialog = aPIExistingTrackingDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIExistingTrackingDialog getAPIExistingTrackingDialog() {
            return this.aPIExistingTrackingDialog;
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
            if (!(other instanceof ExistingTrackingDialog)) {
                return false;
            }
            ExistingTrackingDialog existingTrackingDialog = (ExistingTrackingDialog) other;
            return Intrinsics.m123810e(this.__typename, existingTrackingDialog.__typename) && Intrinsics.m123810e(this.aPIExistingTrackingDialog, existingTrackingDialog.aPIExistingTrackingDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIExistingTrackingDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExistingTrackingDialog(__typename=" + this.__typename + ", aPIExistingTrackingDialog=" + this.aPIExistingTrackingDialog + ")";
        }
    }

    /* compiled from: APICreatePriceInsightsTrackingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/q$d;", "", "", "__typename", "Lrx/j6;", "aPISystemNotificationPermissionsDisabledAction", "<init>", "(Ljava/lang/String;Lrx/j6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/j6;", "()Lrx/j6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.q$d, reason: from toString */
    public static final /* data */ class SystemNotificationPermissionsDisabledAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APISystemNotificationPermissionsDisabledAction aPISystemNotificationPermissionsDisabledAction;

        public SystemNotificationPermissionsDisabledAction(@NotNull String __typename, @NotNull APISystemNotificationPermissionsDisabledAction aPISystemNotificationPermissionsDisabledAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPISystemNotificationPermissionsDisabledAction, "aPISystemNotificationPermissionsDisabledAction");
            this.__typename = __typename;
            this.aPISystemNotificationPermissionsDisabledAction = aPISystemNotificationPermissionsDisabledAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APISystemNotificationPermissionsDisabledAction getAPISystemNotificationPermissionsDisabledAction() {
            return this.aPISystemNotificationPermissionsDisabledAction;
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
            if (!(other instanceof SystemNotificationPermissionsDisabledAction)) {
                return false;
            }
            SystemNotificationPermissionsDisabledAction systemNotificationPermissionsDisabledAction = (SystemNotificationPermissionsDisabledAction) other;
            return Intrinsics.m123810e(this.__typename, systemNotificationPermissionsDisabledAction.__typename) && Intrinsics.m123810e(this.aPISystemNotificationPermissionsDisabledAction, systemNotificationPermissionsDisabledAction.aPISystemNotificationPermissionsDisabledAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPISystemNotificationPermissionsDisabledAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "SystemNotificationPermissionsDisabledAction(__typename=" + this.__typename + ", aPISystemNotificationPermissionsDisabledAction=" + this.aPISystemNotificationPermissionsDisabledAction + ")";
        }
    }

    public APICreatePriceInsightsTrackingAction(@NotNull String priceShown, String str, ExistingTrackingDialog existingTrackingDialog, @NotNull SystemNotificationPermissionsDisabledAction systemNotificationPermissionsDisabledAction, @NotNull Analytics analytics, ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog, int i14, String str2, Double d14, String str3) {
        Intrinsics.checkNotNullParameter(priceShown, "priceShown");
        Intrinsics.checkNotNullParameter(systemNotificationPermissionsDisabledAction, "systemNotificationPermissionsDisabledAction");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.priceShown = priceShown;
        this.accessibility = str;
        this.existingTrackingDialog = existingTrackingDialog;
        this.systemNotificationPermissionsDisabledAction = systemNotificationPermissionsDisabledAction;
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
    public final ExistingTrackingDialog getExistingTrackingDialog() {
        return this.existingTrackingDialog;
    }

    /* renamed from: e, reason: from getter */
    public final Double getLowestPredictedPrice() {
        return this.lowestPredictedPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APICreatePriceInsightsTrackingAction)) {
            return false;
        }
        APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction = (APICreatePriceInsightsTrackingAction) other;
        return Intrinsics.m123810e(this.priceShown, aPICreatePriceInsightsTrackingAction.priceShown) && Intrinsics.m123810e(this.accessibility, aPICreatePriceInsightsTrackingAction.accessibility) && Intrinsics.m123810e(this.existingTrackingDialog, aPICreatePriceInsightsTrackingAction.existingTrackingDialog) && Intrinsics.m123810e(this.systemNotificationPermissionsDisabledAction, aPICreatePriceInsightsTrackingAction.systemNotificationPermissionsDisabledAction) && Intrinsics.m123810e(this.analytics, aPICreatePriceInsightsTrackingAction.analytics) && Intrinsics.m123810e(this.clientSideErrorRepresentationDialog, aPICreatePriceInsightsTrackingAction.clientSideErrorRepresentationDialog) && this.timeSeriesTierShown == aPICreatePriceInsightsTrackingAction.timeSeriesTierShown && Intrinsics.m123810e(this.priceTrend, aPICreatePriceInsightsTrackingAction.priceTrend) && Intrinsics.m123810e(this.lowestPredictedPrice, aPICreatePriceInsightsTrackingAction.lowestPredictedPrice) && Intrinsics.m123810e(this.lowestPredictedPriceDate, aPICreatePriceInsightsTrackingAction.lowestPredictedPriceDate);
    }

    /* renamed from: f, reason: from getter */
    public final String getLowestPredictedPriceDate() {
        return this.lowestPredictedPriceDate;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getPriceShown() {
        return this.priceShown;
    }

    /* renamed from: h, reason: from getter */
    public final String getPriceTrend() {
        return this.priceTrend;
    }

    public int hashCode() {
        int iHashCode = this.priceShown.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ExistingTrackingDialog existingTrackingDialog = this.existingTrackingDialog;
        int iHashCode3 = (((((iHashCode2 + (existingTrackingDialog == null ? 0 : existingTrackingDialog.hashCode())) * 31) + this.systemNotificationPermissionsDisabledAction.hashCode()) * 31) + this.analytics.hashCode()) * 31;
        ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = this.clientSideErrorRepresentationDialog;
        int iHashCode4 = (((iHashCode3 + (clientSideErrorRepresentationDialog == null ? 0 : clientSideErrorRepresentationDialog.hashCode())) * 31) + Integer.hashCode(this.timeSeriesTierShown)) * 31;
        String str2 = this.priceTrend;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d14 = this.lowestPredictedPrice;
        int iHashCode6 = (iHashCode5 + (d14 == null ? 0 : d14.hashCode())) * 31;
        String str3 = this.lowestPredictedPriceDate;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final SystemNotificationPermissionsDisabledAction getSystemNotificationPermissionsDisabledAction() {
        return this.systemNotificationPermissionsDisabledAction;
    }

    /* renamed from: j, reason: from getter */
    public final int getTimeSeriesTierShown() {
        return this.timeSeriesTierShown;
    }

    @NotNull
    public String toString() {
        return "APICreatePriceInsightsTrackingAction(priceShown=" + this.priceShown + ", accessibility=" + this.accessibility + ", existingTrackingDialog=" + this.existingTrackingDialog + ", systemNotificationPermissionsDisabledAction=" + this.systemNotificationPermissionsDisabledAction + ", analytics=" + this.analytics + ", clientSideErrorRepresentationDialog=" + this.clientSideErrorRepresentationDialog + ", timeSeriesTierShown=" + this.timeSeriesTierShown + ", priceTrend=" + this.priceTrend + ", lowestPredictedPrice=" + this.lowestPredictedPrice + ", lowestPredictedPriceDate=" + this.lowestPredictedPriceDate + ")";
    }
}
