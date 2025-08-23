package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.d01;
import md0.j01;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsAncillarySummaryCardFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001b!%\u001f\u001d#BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b\u001b\u0010\"R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001f\u0010*R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b#\u0010\u0012¨\u0006-"}, m122960d2 = {"Llq/m3;", "Lma/m0;", "Llq/m3$d;", "ancillaryCard", "", "Llq/m3$a;", "accessibilityMessages", "Llq/m3$b;", "analytics", "Llq/m3$e;", "errorMessages", "Lmd0/d01;", "onDisplayAction", "", "__typename", "<init>", "(Llq/m3$d;Ljava/util/List;Llq/m3$b;Ljava/util/List;Lmd0/d01;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/m3$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/m3$d;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Llq/m3$b;", "b", "()Llq/m3$b;", "g", "h", "Lmd0/d01;", "()Lmd0/d01;", "i", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.m3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsAncillarySummaryCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AncillaryCard ancillaryCard;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AccessibilityMessage> accessibilityMessages;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ErrorMessage> errorMessages;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final d01 onDisplayAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsAncillarySummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Llq/m3$a;", "", "", "accessibilityMessage", "Lmd0/j01;", "id", "__typename", "<init>", "(Ljava/lang/String;Lmd0/j01;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/j01;", "()Lmd0/j01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.m3$a, reason: from toString */
    public static final /* data */ class AccessibilityMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final j01 id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public AccessibilityMessage(@NotNull String accessibilityMessage, @NotNull j01 id4, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.accessibilityMessage = accessibilityMessage;
            this.id = id4;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final j01 getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessibilityMessage)) {
                return false;
            }
            AccessibilityMessage accessibilityMessage = (AccessibilityMessage) other;
            return Intrinsics.m123810e(this.accessibilityMessage, accessibilityMessage.accessibilityMessage) && this.id == accessibilityMessage.id && Intrinsics.m123810e(this.__typename, accessibilityMessage.__typename);
        }

        public int hashCode() {
            return (((this.accessibilityMessage.hashCode() * 31) + this.id.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "AccessibilityMessage(accessibilityMessage=" + this.accessibilityMessage + ", id=" + this.id + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightsAncillarySummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\f¨\u0006\u001a"}, m122960d2 = {"Llq/m3$b;", "", "", "Llq/m3$c;", "analyticsList", "Llq/m3$f;", "scrollAnalyticsList", "", "__typename", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.m3$b, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList> analyticsList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ScrollAnalyticsList> scrollAnalyticsList;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Analytics(@NotNull List<AnalyticsList> analyticsList, @NotNull List<ScrollAnalyticsList> scrollAnalyticsList, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            Intrinsics.checkNotNullParameter(scrollAnalyticsList, "scrollAnalyticsList");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.analyticsList = analyticsList;
            this.scrollAnalyticsList = scrollAnalyticsList;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a */
        public final List<AnalyticsList> m141186a() {
            return this.analyticsList;
        }

        @NotNull
        /* renamed from: b */
        public final List<ScrollAnalyticsList> m141187b() {
            return this.scrollAnalyticsList;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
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
            return Intrinsics.m123810e(this.analyticsList, analytics.analyticsList) && Intrinsics.m123810e(this.scrollAnalyticsList, analytics.scrollAnalyticsList) && Intrinsics.m123810e(this.__typename, analytics.__typename);
        }

        public int hashCode() {
            return (((this.analyticsList.hashCode() * 31) + this.scrollAnalyticsList.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(analyticsList=" + this.analyticsList + ", scrollAnalyticsList=" + this.scrollAnalyticsList + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightsAncillarySummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/m3$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.m3$c, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public AnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analyticsList.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsAncillarySummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/m3$d;", "", "", "__typename", "Llq/s2;", "flightsAncillaryCardFragment", "<init>", "(Ljava/lang/String;Llq/s2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/s2;", "()Llq/s2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.m3$d, reason: from toString */
    public static final /* data */ class AncillaryCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillaryCardFragment flightsAncillaryCardFragment;

        public AncillaryCard(@NotNull String __typename, @NotNull FlightsAncillaryCardFragment flightsAncillaryCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAncillaryCardFragment, "flightsAncillaryCardFragment");
            this.__typename = __typename;
            this.flightsAncillaryCardFragment = flightsAncillaryCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAncillaryCardFragment getFlightsAncillaryCardFragment() {
            return this.flightsAncillaryCardFragment;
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
            if (!(other instanceof AncillaryCard)) {
                return false;
            }
            AncillaryCard ancillaryCard = (AncillaryCard) other;
            return Intrinsics.m123810e(this.__typename, ancillaryCard.__typename) && Intrinsics.m123810e(this.flightsAncillaryCardFragment, ancillaryCard.flightsAncillaryCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAncillaryCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AncillaryCard(__typename=" + this.__typename + ", flightsAncillaryCardFragment=" + this.flightsAncillaryCardFragment + ")";
        }
    }

    /* compiled from: FlightsAncillarySummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/m3$e;", "", "", "__typename", "Llq/b3;", "flightsAncillaryErrorMessageFragment", "<init>", "(Ljava/lang/String;Llq/b3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/b3;", "()Llq/b3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.m3$e, reason: from toString */
    public static final /* data */ class ErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillaryErrorMessageFragment flightsAncillaryErrorMessageFragment;

        public ErrorMessage(@NotNull String __typename, @NotNull FlightsAncillaryErrorMessageFragment flightsAncillaryErrorMessageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAncillaryErrorMessageFragment, "flightsAncillaryErrorMessageFragment");
            this.__typename = __typename;
            this.flightsAncillaryErrorMessageFragment = flightsAncillaryErrorMessageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAncillaryErrorMessageFragment getFlightsAncillaryErrorMessageFragment() {
            return this.flightsAncillaryErrorMessageFragment;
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
            if (!(other instanceof ErrorMessage)) {
                return false;
            }
            ErrorMessage errorMessage = (ErrorMessage) other;
            return Intrinsics.m123810e(this.__typename, errorMessage.__typename) && Intrinsics.m123810e(this.flightsAncillaryErrorMessageFragment, errorMessage.flightsAncillaryErrorMessageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAncillaryErrorMessageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorMessage(__typename=" + this.__typename + ", flightsAncillaryErrorMessageFragment=" + this.flightsAncillaryErrorMessageFragment + ")";
        }
    }

    /* compiled from: FlightsAncillarySummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/m3$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.m3$f, reason: from toString */
    public static final /* data */ class ScrollAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ScrollAnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ScrollAnalyticsList)) {
                return false;
            }
            ScrollAnalyticsList scrollAnalyticsList = (ScrollAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, scrollAnalyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, scrollAnalyticsList.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ScrollAnalyticsList(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public FlightsAncillarySummaryCardFragment(@NotNull AncillaryCard ancillaryCard, @NotNull List<AccessibilityMessage> accessibilityMessages, @NotNull Analytics analytics, List<ErrorMessage> list, @NotNull d01 onDisplayAction, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(ancillaryCard, "ancillaryCard");
        Intrinsics.checkNotNullParameter(accessibilityMessages, "accessibilityMessages");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(onDisplayAction, "onDisplayAction");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.ancillaryCard = ancillaryCard;
        this.accessibilityMessages = accessibilityMessages;
        this.analytics = analytics;
        this.errorMessages = list;
        this.onDisplayAction = onDisplayAction;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a */
    public final List<AccessibilityMessage> m141177a() {
        return this.accessibilityMessages;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AncillaryCard getAncillaryCard() {
        return this.ancillaryCard;
    }

    /* renamed from: d */
    public final List<ErrorMessage> m141180d() {
        return this.errorMessages;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final d01 getOnDisplayAction() {
        return this.onDisplayAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAncillarySummaryCardFragment)) {
            return false;
        }
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment = (FlightsAncillarySummaryCardFragment) other;
        return Intrinsics.m123810e(this.ancillaryCard, flightsAncillarySummaryCardFragment.ancillaryCard) && Intrinsics.m123810e(this.accessibilityMessages, flightsAncillarySummaryCardFragment.accessibilityMessages) && Intrinsics.m123810e(this.analytics, flightsAncillarySummaryCardFragment.analytics) && Intrinsics.m123810e(this.errorMessages, flightsAncillarySummaryCardFragment.errorMessages) && this.onDisplayAction == flightsAncillarySummaryCardFragment.onDisplayAction && Intrinsics.m123810e(this.__typename, flightsAncillarySummaryCardFragment.__typename);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((this.ancillaryCard.hashCode() * 31) + this.accessibilityMessages.hashCode()) * 31) + this.analytics.hashCode()) * 31;
        List<ErrorMessage> list = this.errorMessages;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.onDisplayAction.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsAncillarySummaryCardFragment(ancillaryCard=" + this.ancillaryCard + ", accessibilityMessages=" + this.accessibilityMessages + ", analytics=" + this.analytics + ", errorMessages=" + this.errorMessages + ", onDisplayAction=" + this.onDisplayAction + ", __typename=" + this.__typename + ")";
    }
}
