package p714wr;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsBadge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.FlightsTextSection;

/* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001:\u00125<&$)=,ABC:.028>DEBw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b$\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b.\u00107R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b2\u0010;R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b5\u0010;R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b8\u0010@¨\u0006F"}, m122960d2 = {"Lwr/ee;", "Lma/m0;", "Lwr/ee$i;", "fareDetails", "Lwr/ee$k;", "flightsJourneyInformation", "Lwr/ee$e;", "changeFlight", "Lwr/ee$d;", "changeFare", "Lwr/ee$f;", "changeFlightDialog", "Lwr/ee$l;", "flightsJourneyPolicies", "", "Lwr/ee$c;", "badges", "Lwr/ee$n;", "journeyHighlights", "Lwr/ee$p;", "onViewedAnalyticsList", "Lwr/ee$r;", "upsellFareUpdatedMessage", "<init>", "(Lwr/ee$i;Lwr/ee$k;Lwr/ee$e;Lwr/ee$d;Lwr/ee$f;Lwr/ee$l;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lwr/ee$r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/ee$i;", "e", "()Lwr/ee$i;", "Lwr/ee$k;", PhoneLaunchActivity.TAG, "()Lwr/ee$k;", "Lwr/ee$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/ee$e;", "g", "Lwr/ee$d;", "b", "()Lwr/ee$d;", "h", "Lwr/ee$f;", "()Lwr/ee$f;", "i", "Lwr/ee$l;", "()Lwr/ee$l;", "j", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "k", "l", "m", "Lwr/ee$r;", "()Lwr/ee$r;", "n", "p", "r", "o", "q", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.ee, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsStandardFareSelectedJourneyDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FareDetails fareDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsJourneyInformation flightsJourneyInformation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ChangeFlight changeFlight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ChangeFare changeFare;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ChangeFlightDialog changeFlightDialog;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsJourneyPolicies flightsJourneyPolicies;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<Badge> badges;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyHighlight> journeyHighlights;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<OnViewedAnalyticsList> onViewedAnalyticsList;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final UpsellFareUpdatedMessage upsellFareUpdatedMessage;

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwr/ee$a;", "", "", "onCompletion", "usage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$a, reason: from toString */
    public static final /* data */ class AccessibilityActionMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String onCompletion;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String usage;

        public AccessibilityActionMessage(String str, String str2) {
            this.onCompletion = str;
            this.usage = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getOnCompletion() {
            return this.onCompletion;
        }

        /* renamed from: b, reason: from getter */
        public final String getUsage() {
            return this.usage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessibilityActionMessage)) {
                return false;
            }
            AccessibilityActionMessage accessibilityActionMessage = (AccessibilityActionMessage) other;
            return Intrinsics.m123810e(this.onCompletion, accessibilityActionMessage.onCompletion) && Intrinsics.m123810e(this.usage, accessibilityActionMessage.usage);
        }

        public int hashCode() {
            String str = this.onCompletion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.usage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AccessibilityActionMessage(onCompletion=" + this.onCompletion + ", usage=" + this.usage + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$b;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public Action(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.flightsAction, action.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$c;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$c, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBadge egdsBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsBadge egdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBadge, "egdsBadge");
            this.__typename = __typename;
            this.egdsBadge = egdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBadge getEgdsBadge() {
            return this.egdsBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsBadge, badge.egdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsBadge=" + this.egdsBadge + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lwr/ee$d;", "", "", "__typename", "Lwr/ee$a;", "accessibilityActionMessage", "", "Lwr/ee$g;", "clientSideAnalyticsList", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Lwr/ee$a;Ljava/util/List;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lwr/ee$a;", "()Lwr/ee$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Llq/p1;", "()Llq/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$d, reason: from toString */
    public static final /* data */ class ChangeFare {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AccessibilityActionMessage accessibilityActionMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<ClientSideAnalyticsList> clientSideAnalyticsList;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public ChangeFare(@NotNull String __typename, AccessibilityActionMessage accessibilityActionMessage, List<ClientSideAnalyticsList> list, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.accessibilityActionMessage = accessibilityActionMessage;
            this.clientSideAnalyticsList = list;
            this.flightsAction = flightsAction;
        }

        /* renamed from: a, reason: from getter */
        public final AccessibilityActionMessage getAccessibilityActionMessage() {
            return this.accessibilityActionMessage;
        }

        /* renamed from: b */
        public final List<ClientSideAnalyticsList> m254080b() {
            return this.clientSideAnalyticsList;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangeFare)) {
                return false;
            }
            ChangeFare changeFare = (ChangeFare) other;
            return Intrinsics.m123810e(this.__typename, changeFare.__typename) && Intrinsics.m123810e(this.accessibilityActionMessage, changeFare.accessibilityActionMessage) && Intrinsics.m123810e(this.clientSideAnalyticsList, changeFare.clientSideAnalyticsList) && Intrinsics.m123810e(this.flightsAction, changeFare.flightsAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AccessibilityActionMessage accessibilityActionMessage = this.accessibilityActionMessage;
            int iHashCode2 = (iHashCode + (accessibilityActionMessage == null ? 0 : accessibilityActionMessage.hashCode())) * 31;
            List<ClientSideAnalyticsList> list = this.clientSideAnalyticsList;
            return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeFare(__typename=" + this.__typename + ", accessibilityActionMessage=" + this.accessibilityActionMessage + ", clientSideAnalyticsList=" + this.clientSideAnalyticsList + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$e;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$e, reason: from toString */
    public static final /* data */ class ChangeFlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public ChangeFlight(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof ChangeFlight)) {
                return false;
            }
            ChangeFlight changeFlight = (ChangeFlight) other;
            return Intrinsics.m123810e(this.__typename, changeFlight.__typename) && Intrinsics.m123810e(this.flightsAction, changeFlight.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeFlight(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lwr/ee$f;", "", "", "Lwr/ee$b;", "actions", "", GrowthMobileProviderImpl.MESSAGE, "Lwr/ee$h;", "displayedAnalytics", "<init>", "(Ljava/util/List;Ljava/lang/String;Lwr/ee$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/ee$h;", "()Lwr/ee$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$f, reason: from toString */
    public static final /* data */ class ChangeFlightDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Action> actions;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String message;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DisplayedAnalytics displayedAnalytics;

        public ChangeFlightDialog(@NotNull List<Action> actions, String str, DisplayedAnalytics displayedAnalytics) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.actions = actions;
            this.message = str;
            this.displayedAnalytics = displayedAnalytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<Action> m254085a() {
            return this.actions;
        }

        /* renamed from: b, reason: from getter */
        public final DisplayedAnalytics getDisplayedAnalytics() {
            return this.displayedAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangeFlightDialog)) {
                return false;
            }
            ChangeFlightDialog changeFlightDialog = (ChangeFlightDialog) other;
            return Intrinsics.m123810e(this.actions, changeFlightDialog.actions) && Intrinsics.m123810e(this.message, changeFlightDialog.message) && Intrinsics.m123810e(this.displayedAnalytics, changeFlightDialog.displayedAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.actions.hashCode() * 31;
            String str = this.message;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            DisplayedAnalytics displayedAnalytics = this.displayedAnalytics;
            return iHashCode2 + (displayedAnalytics != null ? displayedAnalytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ChangeFlightDialog(actions=" + this.actions + ", message=" + this.message + ", displayedAnalytics=" + this.displayedAnalytics + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$g;", "", "", "__typename", "Llq/p;", "clientSideAnalyticsList", "<init>", "(Ljava/lang/String;Llq/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p;", "()Llq/p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$g, reason: from toString */
    public static final /* data */ class ClientSideAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p415lq.ClientSideAnalyticsList clientSideAnalyticsList;

        public ClientSideAnalyticsList(@NotNull String __typename, @NotNull p415lq.ClientSideAnalyticsList clientSideAnalyticsList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalyticsList, "clientSideAnalyticsList");
            this.__typename = __typename;
            this.clientSideAnalyticsList = clientSideAnalyticsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p415lq.ClientSideAnalyticsList getClientSideAnalyticsList() {
            return this.clientSideAnalyticsList;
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
            if (!(other instanceof ClientSideAnalyticsList)) {
                return false;
            }
            ClientSideAnalyticsList clientSideAnalyticsList = (ClientSideAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsList, clientSideAnalyticsList.clientSideAnalyticsList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalyticsList(__typename=" + this.__typename + ", clientSideAnalyticsList=" + this.clientSideAnalyticsList + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$h;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$h, reason: from toString */
    public static final /* data */ class DisplayedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public DisplayedAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof DisplayedAnalytics)) {
                return false;
            }
            DisplayedAnalytics displayedAnalytics = (DisplayedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, displayedAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, displayedAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayedAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$i;", "", "", "__typename", "Lwr/j1;", "fareDetailsFragment", "<init>", "(Ljava/lang/String;Lwr/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/j1;", "()Lwr/j1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$i, reason: from toString */
    public static final /* data */ class FareDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FareDetailsFragment fareDetailsFragment;

        public FareDetails(@NotNull String __typename, @NotNull FareDetailsFragment fareDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fareDetailsFragment, "fareDetailsFragment");
            this.__typename = __typename;
            this.fareDetailsFragment = fareDetailsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FareDetailsFragment getFareDetailsFragment() {
            return this.fareDetailsFragment;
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
            if (!(other instanceof FareDetails)) {
                return false;
            }
            FareDetails fareDetails = (FareDetails) other;
            return Intrinsics.m123810e(this.__typename, fareDetails.__typename) && Intrinsics.m123810e(this.fareDetailsFragment, fareDetails.fareDetailsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fareDetailsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FareDetails(__typename=" + this.__typename + ", fareDetailsFragment=" + this.fareDetailsFragment + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$j;", "", "", "__typename", "Llq/u9;", "flightsJourneyHeaders", "<init>", "(Ljava/lang/String;Llq/u9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/u9;", "()Llq/u9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$j, reason: from toString */
    public static final /* data */ class FlightsJourneyHeaders {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p415lq.FlightsJourneyHeaders flightsJourneyHeaders;

        public FlightsJourneyHeaders(@NotNull String __typename, @NotNull p415lq.FlightsJourneyHeaders flightsJourneyHeaders) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyHeaders, "flightsJourneyHeaders");
            this.__typename = __typename;
            this.flightsJourneyHeaders = flightsJourneyHeaders;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p415lq.FlightsJourneyHeaders getFlightsJourneyHeaders() {
            return this.flightsJourneyHeaders;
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
            if (!(other instanceof FlightsJourneyHeaders)) {
                return false;
            }
            FlightsJourneyHeaders flightsJourneyHeaders = (FlightsJourneyHeaders) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyHeaders.__typename) && Intrinsics.m123810e(this.flightsJourneyHeaders, flightsJourneyHeaders.flightsJourneyHeaders);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyHeaders.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyHeaders(__typename=" + this.__typename + ", flightsJourneyHeaders=" + this.flightsJourneyHeaders + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$k;", "", "", "__typename", "Lwr/t9;", "flightsJourneySummaryJourneyInformationFragment", "<init>", "(Ljava/lang/String;Lwr/t9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/t9;", "()Lwr/t9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$k, reason: from toString */
    public static final /* data */ class FlightsJourneyInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySummaryJourneyInformationFragment flightsJourneySummaryJourneyInformationFragment;

        public FlightsJourneyInformation(@NotNull String __typename, @NotNull FlightsJourneySummaryJourneyInformationFragment flightsJourneySummaryJourneyInformationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySummaryJourneyInformationFragment, "flightsJourneySummaryJourneyInformationFragment");
            this.__typename = __typename;
            this.flightsJourneySummaryJourneyInformationFragment = flightsJourneySummaryJourneyInformationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneySummaryJourneyInformationFragment getFlightsJourneySummaryJourneyInformationFragment() {
            return this.flightsJourneySummaryJourneyInformationFragment;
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
            if (!(other instanceof FlightsJourneyInformation)) {
                return false;
            }
            FlightsJourneyInformation flightsJourneyInformation = (FlightsJourneyInformation) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyInformation.__typename) && Intrinsics.m123810e(this.flightsJourneySummaryJourneyInformationFragment, flightsJourneyInformation.flightsJourneySummaryJourneyInformationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySummaryJourneyInformationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyInformation(__typename=" + this.__typename + ", flightsJourneySummaryJourneyInformationFragment=" + this.flightsJourneySummaryJourneyInformationFragment + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$l;", "", "", "__typename", "Llq/tf;", "flightsTextSection", "<init>", "(Ljava/lang/String;Llq/tf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/tf;", "()Llq/tf;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$l, reason: from toString */
    public static final /* data */ class FlightsJourneyPolicies {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsTextSection flightsTextSection;

        public FlightsJourneyPolicies(@NotNull String __typename, @NotNull FlightsTextSection flightsTextSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsTextSection, "flightsTextSection");
            this.__typename = __typename;
            this.flightsTextSection = flightsTextSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsTextSection getFlightsTextSection() {
            return this.flightsTextSection;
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
            if (!(other instanceof FlightsJourneyPolicies)) {
                return false;
            }
            FlightsJourneyPolicies flightsJourneyPolicies = (FlightsJourneyPolicies) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyPolicies.__typename) && Intrinsics.m123810e(this.flightsTextSection, flightsJourneyPolicies.flightsTextSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsTextSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyPolicies(__typename=" + this.__typename + ", flightsTextSection=" + this.flightsTextSection + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$m;", "", "", "__typename", "Llq/qa;", "flightsJourneySummary", "<init>", "(Ljava/lang/String;Llq/qa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/qa;", "()Llq/qa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$m, reason: from toString */
    public static final /* data */ class FlightsJourneySummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p415lq.FlightsJourneySummary flightsJourneySummary;

        public FlightsJourneySummary(@NotNull String __typename, @NotNull p415lq.FlightsJourneySummary flightsJourneySummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySummary, "flightsJourneySummary");
            this.__typename = __typename;
            this.flightsJourneySummary = flightsJourneySummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p415lq.FlightsJourneySummary getFlightsJourneySummary() {
            return this.flightsJourneySummary;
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
            if (!(other instanceof FlightsJourneySummary)) {
                return false;
            }
            FlightsJourneySummary flightsJourneySummary = (FlightsJourneySummary) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneySummary.__typename) && Intrinsics.m123810e(this.flightsJourneySummary, flightsJourneySummary.flightsJourneySummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneySummary(__typename=" + this.__typename + ", flightsJourneySummary=" + this.flightsJourneySummary + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lwr/ee$n;", "", "Lwr/ee$j;", "flightsJourneyHeaders", "Lwr/ee$m;", "flightsJourneySummary", "<init>", "(Lwr/ee$j;Lwr/ee$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/ee$j;", "()Lwr/ee$j;", "b", "Lwr/ee$m;", "()Lwr/ee$m;", "getFlightsJourneySummary$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$n, reason: from toString */
    public static final /* data */ class JourneyHighlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyHeaders flightsJourneyHeaders;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySummary flightsJourneySummary;

        public JourneyHighlight(@NotNull FlightsJourneyHeaders flightsJourneyHeaders, @NotNull FlightsJourneySummary flightsJourneySummary) {
            Intrinsics.checkNotNullParameter(flightsJourneyHeaders, "flightsJourneyHeaders");
            Intrinsics.checkNotNullParameter(flightsJourneySummary, "flightsJourneySummary");
            this.flightsJourneyHeaders = flightsJourneyHeaders;
            this.flightsJourneySummary = flightsJourneySummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyHeaders getFlightsJourneyHeaders() {
            return this.flightsJourneyHeaders;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightsJourneySummary getFlightsJourneySummary() {
            return this.flightsJourneySummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneyHighlight)) {
                return false;
            }
            JourneyHighlight journeyHighlight = (JourneyHighlight) other;
            return Intrinsics.m123810e(this.flightsJourneyHeaders, journeyHighlight.flightsJourneyHeaders) && Intrinsics.m123810e(this.flightsJourneySummary, journeyHighlight.flightsJourneySummary);
        }

        public int hashCode() {
            return (this.flightsJourneyHeaders.hashCode() * 31) + this.flightsJourneySummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyHighlight(flightsJourneyHeaders=" + this.flightsJourneyHeaders + ", flightsJourneySummary=" + this.flightsJourneySummary + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$o;", "", "", "accessibilityMessage", "Lwr/ee$q;", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Lwr/ee$q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ee$q;", "()Lwr/ee$q;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$o, reason: from toString */
    public static final /* data */ class OnTextWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibilityMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Text text;

        public OnTextWrapper(String str, @NotNull Text text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.accessibilityMessage = str;
            this.text = text;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Text getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTextWrapper)) {
                return false;
            }
            OnTextWrapper onTextWrapper = (OnTextWrapper) other;
            return Intrinsics.m123810e(this.accessibilityMessage, onTextWrapper.accessibilityMessage) && Intrinsics.m123810e(this.text, onTextWrapper.text);
        }

        public int hashCode() {
            String str = this.accessibilityMessage;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTextWrapper(accessibilityMessage=" + this.accessibilityMessage + ", text=" + this.text + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$p;", "", "", "__typename", "Llq/p;", "clientSideAnalyticsList", "<init>", "(Ljava/lang/String;Llq/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p;", "()Llq/p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$p, reason: from toString */
    public static final /* data */ class OnViewedAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p415lq.ClientSideAnalyticsList clientSideAnalyticsList;

        public OnViewedAnalyticsList(@NotNull String __typename, @NotNull p415lq.ClientSideAnalyticsList clientSideAnalyticsList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalyticsList, "clientSideAnalyticsList");
            this.__typename = __typename;
            this.clientSideAnalyticsList = clientSideAnalyticsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p415lq.ClientSideAnalyticsList getClientSideAnalyticsList() {
            return this.clientSideAnalyticsList;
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
            if (!(other instanceof OnViewedAnalyticsList)) {
                return false;
            }
            OnViewedAnalyticsList onViewedAnalyticsList = (OnViewedAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, onViewedAnalyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsList, onViewedAnalyticsList.clientSideAnalyticsList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnViewedAnalyticsList(__typename=" + this.__typename + ", clientSideAnalyticsList=" + this.clientSideAnalyticsList + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwr/ee$q;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$q, reason: from toString */
    public static final /* data */ class Text {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Text(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.m123810e(this.text, ((Text) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Text(text=" + this.text + ")";
        }
    }

    /* compiled from: FlightsStandardFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/ee$r;", "", "", "__typename", "Lwr/ee$o;", "onTextWrapper", "<init>", "(Ljava/lang/String;Lwr/ee$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ee$o;", "()Lwr/ee$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.ee$r, reason: from toString */
    public static final /* data */ class UpsellFareUpdatedMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnTextWrapper onTextWrapper;

        public UpsellFareUpdatedMessage(@NotNull String __typename, @NotNull OnTextWrapper onTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onTextWrapper, "onTextWrapper");
            this.__typename = __typename;
            this.onTextWrapper = onTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnTextWrapper getOnTextWrapper() {
            return this.onTextWrapper;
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
            if (!(other instanceof UpsellFareUpdatedMessage)) {
                return false;
            }
            UpsellFareUpdatedMessage upsellFareUpdatedMessage = (UpsellFareUpdatedMessage) other;
            return Intrinsics.m123810e(this.__typename, upsellFareUpdatedMessage.__typename) && Intrinsics.m123810e(this.onTextWrapper, upsellFareUpdatedMessage.onTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpsellFareUpdatedMessage(__typename=" + this.__typename + ", onTextWrapper=" + this.onTextWrapper + ")";
        }
    }

    public FlightsStandardFareSelectedJourneyDetails(@NotNull FareDetails fareDetails, FlightsJourneyInformation flightsJourneyInformation, @NotNull ChangeFlight changeFlight, ChangeFare changeFare, ChangeFlightDialog changeFlightDialog, FlightsJourneyPolicies flightsJourneyPolicies, List<Badge> list, @NotNull List<JourneyHighlight> journeyHighlights, List<OnViewedAnalyticsList> list2, UpsellFareUpdatedMessage upsellFareUpdatedMessage) {
        Intrinsics.checkNotNullParameter(fareDetails, "fareDetails");
        Intrinsics.checkNotNullParameter(changeFlight, "changeFlight");
        Intrinsics.checkNotNullParameter(journeyHighlights, "journeyHighlights");
        this.fareDetails = fareDetails;
        this.flightsJourneyInformation = flightsJourneyInformation;
        this.changeFlight = changeFlight;
        this.changeFare = changeFare;
        this.changeFlightDialog = changeFlightDialog;
        this.flightsJourneyPolicies = flightsJourneyPolicies;
        this.badges = list;
        this.journeyHighlights = journeyHighlights;
        this.onViewedAnalyticsList = list2;
        this.upsellFareUpdatedMessage = upsellFareUpdatedMessage;
    }

    /* renamed from: a */
    public final List<Badge> m254063a() {
        return this.badges;
    }

    /* renamed from: b, reason: from getter */
    public final ChangeFare getChangeFare() {
        return this.changeFare;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ChangeFlight getChangeFlight() {
        return this.changeFlight;
    }

    /* renamed from: d, reason: from getter */
    public final ChangeFlightDialog getChangeFlightDialog() {
        return this.changeFlightDialog;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final FareDetails getFareDetails() {
        return this.fareDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsStandardFareSelectedJourneyDetails)) {
            return false;
        }
        FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails = (FlightsStandardFareSelectedJourneyDetails) other;
        return Intrinsics.m123810e(this.fareDetails, flightsStandardFareSelectedJourneyDetails.fareDetails) && Intrinsics.m123810e(this.flightsJourneyInformation, flightsStandardFareSelectedJourneyDetails.flightsJourneyInformation) && Intrinsics.m123810e(this.changeFlight, flightsStandardFareSelectedJourneyDetails.changeFlight) && Intrinsics.m123810e(this.changeFare, flightsStandardFareSelectedJourneyDetails.changeFare) && Intrinsics.m123810e(this.changeFlightDialog, flightsStandardFareSelectedJourneyDetails.changeFlightDialog) && Intrinsics.m123810e(this.flightsJourneyPolicies, flightsStandardFareSelectedJourneyDetails.flightsJourneyPolicies) && Intrinsics.m123810e(this.badges, flightsStandardFareSelectedJourneyDetails.badges) && Intrinsics.m123810e(this.journeyHighlights, flightsStandardFareSelectedJourneyDetails.journeyHighlights) && Intrinsics.m123810e(this.onViewedAnalyticsList, flightsStandardFareSelectedJourneyDetails.onViewedAnalyticsList) && Intrinsics.m123810e(this.upsellFareUpdatedMessage, flightsStandardFareSelectedJourneyDetails.upsellFareUpdatedMessage);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsJourneyInformation getFlightsJourneyInformation() {
        return this.flightsJourneyInformation;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsJourneyPolicies getFlightsJourneyPolicies() {
        return this.flightsJourneyPolicies;
    }

    @NotNull
    /* renamed from: h */
    public final List<JourneyHighlight> m254070h() {
        return this.journeyHighlights;
    }

    public int hashCode() {
        int iHashCode = this.fareDetails.hashCode() * 31;
        FlightsJourneyInformation flightsJourneyInformation = this.flightsJourneyInformation;
        int iHashCode2 = (((iHashCode + (flightsJourneyInformation == null ? 0 : flightsJourneyInformation.hashCode())) * 31) + this.changeFlight.hashCode()) * 31;
        ChangeFare changeFare = this.changeFare;
        int iHashCode3 = (iHashCode2 + (changeFare == null ? 0 : changeFare.hashCode())) * 31;
        ChangeFlightDialog changeFlightDialog = this.changeFlightDialog;
        int iHashCode4 = (iHashCode3 + (changeFlightDialog == null ? 0 : changeFlightDialog.hashCode())) * 31;
        FlightsJourneyPolicies flightsJourneyPolicies = this.flightsJourneyPolicies;
        int iHashCode5 = (iHashCode4 + (flightsJourneyPolicies == null ? 0 : flightsJourneyPolicies.hashCode())) * 31;
        List<Badge> list = this.badges;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.journeyHighlights.hashCode()) * 31;
        List<OnViewedAnalyticsList> list2 = this.onViewedAnalyticsList;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        UpsellFareUpdatedMessage upsellFareUpdatedMessage = this.upsellFareUpdatedMessage;
        return iHashCode7 + (upsellFareUpdatedMessage != null ? upsellFareUpdatedMessage.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<OnViewedAnalyticsList> m254071i() {
        return this.onViewedAnalyticsList;
    }

    /* renamed from: j, reason: from getter */
    public final UpsellFareUpdatedMessage getUpsellFareUpdatedMessage() {
        return this.upsellFareUpdatedMessage;
    }

    @NotNull
    public String toString() {
        return "FlightsStandardFareSelectedJourneyDetails(fareDetails=" + this.fareDetails + ", flightsJourneyInformation=" + this.flightsJourneyInformation + ", changeFlight=" + this.changeFlight + ", changeFare=" + this.changeFare + ", changeFlightDialog=" + this.changeFlightDialog + ", flightsJourneyPolicies=" + this.flightsJourneyPolicies + ", badges=" + this.badges + ", journeyHighlights=" + this.journeyHighlights + ", onViewedAnalyticsList=" + this.onViewedAnalyticsList + ", upsellFareUpdatedMessage=" + this.upsellFareUpdatedMessage + ")";
    }
}
