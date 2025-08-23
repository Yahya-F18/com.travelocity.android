package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightsOptOutDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0019\u001f\u001d&\u0017B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0017\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lrx/db;", "Lma/m0;", "Lrx/db$a;", "analytics", "Lrx/db$b;", "clientSideErrorRepresentationDialog", "Lrx/db$e;", "operationData", "Lrx/db$c;", "egcsAnalytics", "<init>", "(Lrx/db$a;Lrx/db$b;Lrx/db$e;Lrx/db$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/db$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/db$a;", "getAnalytics$annotations", "()V", "e", "Lrx/db$b;", "b", "()Lrx/db$b;", PhoneLaunchActivity.TAG, "Lrx/db$e;", "()Lrx/db$e;", "g", "Lrx/db$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/db$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.db, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PriceInsightsOptOutDialogButtonAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final OperationData operationData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgcsAnalytics egcsAnalytics;

    /* compiled from: PriceInsightsOptOutDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/db$a;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.db$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public Analytics(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, analytics.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: PriceInsightsOptOutDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/db$b;", "", "", "__typename", "Lrx/e;", "aPIClientSideErrorRepresentationDialog", "<init>", "(Ljava/lang/String;Lrx/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/e;", "()Lrx/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.db$b, reason: from toString */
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

    /* compiled from: PriceInsightsOptOutDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lrx/db$c;", "", "Lrx/db$d;", "event", "", "payload", "<init>", "(Lrx/db$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrx/db$d;", "()Lrx/db$d;", "b", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.db$c, reason: from toString */
    public static final /* data */ class EgcsAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Event event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public EgcsAnalytics(@NotNull Event event, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.event = event;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Event getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EgcsAnalytics)) {
                return false;
            }
            EgcsAnalytics egcsAnalytics = (EgcsAnalytics) other;
            return Intrinsics.m123810e(this.event, egcsAnalytics.event) && Intrinsics.m123810e(this.payload, egcsAnalytics.payload);
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsAnalytics(event=" + this.event + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: PriceInsightsOptOutDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/db$d;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.db$d, reason: from toString */
    public static final /* data */ class Event {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public Event(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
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
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            return Intrinsics.m123810e(this.__typename, event.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, event.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: PriceInsightsOptOutDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/db$e;", "", "", "__typename", "Lrx/kb;", "priceInsightsOptOutOperationData", "<init>", "(Ljava/lang/String;Lrx/kb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/kb;", "()Lrx/kb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.db$e, reason: from toString */
    public static final /* data */ class OperationData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceInsightsOptOutOperationData priceInsightsOptOutOperationData;

        public OperationData(@NotNull String __typename, @NotNull PriceInsightsOptOutOperationData priceInsightsOptOutOperationData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceInsightsOptOutOperationData, "priceInsightsOptOutOperationData");
            this.__typename = __typename;
            this.priceInsightsOptOutOperationData = priceInsightsOptOutOperationData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceInsightsOptOutOperationData getPriceInsightsOptOutOperationData() {
            return this.priceInsightsOptOutOperationData;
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
            if (!(other instanceof OperationData)) {
                return false;
            }
            OperationData operationData = (OperationData) other;
            return Intrinsics.m123810e(this.__typename, operationData.__typename) && Intrinsics.m123810e(this.priceInsightsOptOutOperationData, operationData.priceInsightsOptOutOperationData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceInsightsOptOutOperationData.hashCode();
        }

        @NotNull
        public String toString() {
            return "OperationData(__typename=" + this.__typename + ", priceInsightsOptOutOperationData=" + this.priceInsightsOptOutOperationData + ")";
        }
    }

    public PriceInsightsOptOutDialogButtonAction(Analytics analytics, ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog, @NotNull OperationData operationData, EgcsAnalytics egcsAnalytics) {
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        this.analytics = analytics;
        this.clientSideErrorRepresentationDialog = clientSideErrorRepresentationDialog;
        this.operationData = operationData;
        this.egcsAnalytics = egcsAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideErrorRepresentationDialog getClientSideErrorRepresentationDialog() {
        return this.clientSideErrorRepresentationDialog;
    }

    /* renamed from: c, reason: from getter */
    public final EgcsAnalytics getEgcsAnalytics() {
        return this.egcsAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final OperationData getOperationData() {
        return this.operationData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightsOptOutDialogButtonAction)) {
            return false;
        }
        PriceInsightsOptOutDialogButtonAction priceInsightsOptOutDialogButtonAction = (PriceInsightsOptOutDialogButtonAction) other;
        return Intrinsics.m123810e(this.analytics, priceInsightsOptOutDialogButtonAction.analytics) && Intrinsics.m123810e(this.clientSideErrorRepresentationDialog, priceInsightsOptOutDialogButtonAction.clientSideErrorRepresentationDialog) && Intrinsics.m123810e(this.operationData, priceInsightsOptOutDialogButtonAction.operationData) && Intrinsics.m123810e(this.egcsAnalytics, priceInsightsOptOutDialogButtonAction.egcsAnalytics);
    }

    public int hashCode() {
        Analytics analytics = this.analytics;
        int iHashCode = (analytics == null ? 0 : analytics.hashCode()) * 31;
        ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = this.clientSideErrorRepresentationDialog;
        int iHashCode2 = (((iHashCode + (clientSideErrorRepresentationDialog == null ? 0 : clientSideErrorRepresentationDialog.hashCode())) * 31) + this.operationData.hashCode()) * 31;
        EgcsAnalytics egcsAnalytics = this.egcsAnalytics;
        return iHashCode2 + (egcsAnalytics != null ? egcsAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceInsightsOptOutDialogButtonAction(analytics=" + this.analytics + ", clientSideErrorRepresentationDialog=" + this.clientSideErrorRepresentationDialog + ", operationData=" + this.operationData + ", egcsAnalytics=" + this.egcsAnalytics + ")";
    }
}
