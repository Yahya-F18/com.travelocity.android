package p90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItemEnrichedPrice.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c \u001e.\u001aBC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lp90/q;", "Lma/m0;", "Lp90/q$a;", "action", "", "lead", "Lp90/q$c;", "leadPrice", "Lp90/q$e;", "strikethrough", "", "secondaries", "Lp90/q$b;", "availability", "<init>", "(Lp90/q$a;Ljava/lang/String;Lp90/q$c;Lp90/q$e;Ljava/util/List;Lp90/q$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lp90/q$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp90/q$a;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getLead$annotations", "()V", PhoneLaunchActivity.TAG, "Lp90/q$c;", "()Lp90/q$c;", "g", "Lp90/q$e;", "()Lp90/q$e;", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "Lp90/q$b;", "b", "()Lp90/q$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p90.q, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsItemEnrichedPrice implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lead;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LeadPrice leadPrice;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Strikethrough strikethrough;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Availability availability;

    /* compiled from: TripsItemEnrichedPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp90/q$a;", "", "", "__typename", "Lp90/b1;", "tripsUIItemPriceAction", "<init>", "(Ljava/lang/String;Lp90/b1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/b1;", "()Lp90/b1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.q$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItemPriceAction tripsUIItemPriceAction;

        public Action(@NotNull String __typename, @NotNull TripsUIItemPriceAction tripsUIItemPriceAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItemPriceAction, "tripsUIItemPriceAction");
            this.__typename = __typename;
            this.tripsUIItemPriceAction = tripsUIItemPriceAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItemPriceAction getTripsUIItemPriceAction() {
            return this.tripsUIItemPriceAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.tripsUIItemPriceAction, action.tripsUIItemPriceAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItemPriceAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", tripsUIItemPriceAction=" + this.tripsUIItemPriceAction + ")";
        }
    }

    /* compiled from: TripsItemEnrichedPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp90/q$b;", "", "", "__typename", "Lp90/q$d;", "onEGDSPlainText", "<init>", "(Ljava/lang/String;Lp90/q$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/q$d;", "()Lp90/q$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.q$b, reason: from toString */
    public static final /* data */ class Availability {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSPlainText onEGDSPlainText;

        public Availability(@NotNull String __typename, @NotNull OnEGDSPlainText onEGDSPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSPlainText, "onEGDSPlainText");
            this.__typename = __typename;
            this.onEGDSPlainText = onEGDSPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGDSPlainText getOnEGDSPlainText() {
            return this.onEGDSPlainText;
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
            if (!(other instanceof Availability)) {
                return false;
            }
            Availability availability = (Availability) other;
            return Intrinsics.m123810e(this.__typename, availability.__typename) && Intrinsics.m123810e(this.onEGDSPlainText, availability.onEGDSPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGDSPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Availability(__typename=" + this.__typename + ", onEGDSPlainText=" + this.onEGDSPlainText + ")";
        }
    }

    /* compiled from: TripsItemEnrichedPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp90/q$c;", "", "", "__typename", "Lp90/x;", "tripsItemLeadPrice", "<init>", "(Ljava/lang/String;Lp90/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/x;", "()Lp90/x;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.q$c, reason: from toString */
    public static final /* data */ class LeadPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemLeadPrice tripsItemLeadPrice;

        public LeadPrice(@NotNull String __typename, @NotNull TripsItemLeadPrice tripsItemLeadPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsItemLeadPrice, "tripsItemLeadPrice");
            this.__typename = __typename;
            this.tripsItemLeadPrice = tripsItemLeadPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemLeadPrice getTripsItemLeadPrice() {
            return this.tripsItemLeadPrice;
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
            if (!(other instanceof LeadPrice)) {
                return false;
            }
            LeadPrice leadPrice = (LeadPrice) other;
            return Intrinsics.m123810e(this.__typename, leadPrice.__typename) && Intrinsics.m123810e(this.tripsItemLeadPrice, leadPrice.tripsItemLeadPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsItemLeadPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeadPrice(__typename=" + this.__typename + ", tripsItemLeadPrice=" + this.tripsItemLeadPrice + ")";
        }
    }

    /* compiled from: TripsItemEnrichedPrice.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lp90/q$d;", "", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lge/p6;", "egdsPlainText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lge/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/p6;", "()Lge/p6;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.q$d, reason: from toString */
    public static final /* data */ class OnEGDSPlainText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPlainText egdsPlainText;

        public OnEGDSPlainText(@NotNull String __typename, String str, @NotNull EgdsPlainText egdsPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPlainText, "egdsPlainText");
            this.__typename = __typename;
            this.accessibility = str;
            this.egdsPlainText = egdsPlainText;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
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
            if (!(other instanceof OnEGDSPlainText)) {
                return false;
            }
            OnEGDSPlainText onEGDSPlainText = (OnEGDSPlainText) other;
            return Intrinsics.m123810e(this.__typename, onEGDSPlainText.__typename) && Intrinsics.m123810e(this.accessibility, onEGDSPlainText.accessibility) && Intrinsics.m123810e(this.egdsPlainText, onEGDSPlainText.egdsPlainText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.accessibility;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.egdsPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", egdsPlainText=" + this.egdsPlainText + ")";
        }
    }

    /* compiled from: TripsItemEnrichedPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp90/q$e;", "", "", "__typename", "Lp90/f0;", "tripsItemStrikethroughPrice", "<init>", "(Ljava/lang/String;Lp90/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/f0;", "()Lp90/f0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.q$e, reason: from toString */
    public static final /* data */ class Strikethrough {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemStrikethroughPrice tripsItemStrikethroughPrice;

        public Strikethrough(@NotNull String __typename, @NotNull TripsItemStrikethroughPrice tripsItemStrikethroughPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsItemStrikethroughPrice, "tripsItemStrikethroughPrice");
            this.__typename = __typename;
            this.tripsItemStrikethroughPrice = tripsItemStrikethroughPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemStrikethroughPrice getTripsItemStrikethroughPrice() {
            return this.tripsItemStrikethroughPrice;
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
            if (!(other instanceof Strikethrough)) {
                return false;
            }
            Strikethrough strikethrough = (Strikethrough) other;
            return Intrinsics.m123810e(this.__typename, strikethrough.__typename) && Intrinsics.m123810e(this.tripsItemStrikethroughPrice, strikethrough.tripsItemStrikethroughPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsItemStrikethroughPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "Strikethrough(__typename=" + this.__typename + ", tripsItemStrikethroughPrice=" + this.tripsItemStrikethroughPrice + ")";
        }
    }

    public TripsItemEnrichedPrice(Action action, @NotNull String lead, @NotNull LeadPrice leadPrice, Strikethrough strikethrough, @NotNull List<String> secondaries, Availability availability) {
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(leadPrice, "leadPrice");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.action = action;
        this.lead = lead;
        this.leadPrice = leadPrice;
        this.strikethrough = strikethrough;
        this.secondaries = secondaries;
        this.availability = availability;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final Availability getAvailability() {
        return this.availability;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLead() {
        return this.lead;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final LeadPrice getLeadPrice() {
        return this.leadPrice;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m186798e() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsItemEnrichedPrice)) {
            return false;
        }
        TripsItemEnrichedPrice tripsItemEnrichedPrice = (TripsItemEnrichedPrice) other;
        return Intrinsics.m123810e(this.action, tripsItemEnrichedPrice.action) && Intrinsics.m123810e(this.lead, tripsItemEnrichedPrice.lead) && Intrinsics.m123810e(this.leadPrice, tripsItemEnrichedPrice.leadPrice) && Intrinsics.m123810e(this.strikethrough, tripsItemEnrichedPrice.strikethrough) && Intrinsics.m123810e(this.secondaries, tripsItemEnrichedPrice.secondaries) && Intrinsics.m123810e(this.availability, tripsItemEnrichedPrice.availability);
    }

    /* renamed from: f, reason: from getter */
    public final Strikethrough getStrikethrough() {
        return this.strikethrough;
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (((((action == null ? 0 : action.hashCode()) * 31) + this.lead.hashCode()) * 31) + this.leadPrice.hashCode()) * 31;
        Strikethrough strikethrough = this.strikethrough;
        int iHashCode2 = (((iHashCode + (strikethrough == null ? 0 : strikethrough.hashCode())) * 31) + this.secondaries.hashCode()) * 31;
        Availability availability = this.availability;
        return iHashCode2 + (availability != null ? availability.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsItemEnrichedPrice(action=" + this.action + ", lead=" + this.lead + ", leadPrice=" + this.leadPrice + ", strikethrough=" + this.strikethrough + ", secondaries=" + this.secondaries + ", availability=" + this.availability + ")";
    }
}
