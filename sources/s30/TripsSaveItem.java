package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveItem.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u0016#!%(<BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015Jr\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b!\u0010;¨\u0006="}, m122960d2 = {"Ls30/zj;", "Lma/m0;", "Ls30/zj$a;", C20314k.a.f69536h, "", "initialChecked", "", "itemId", "Ls30/zj$c;", "remove", "Ls30/zj$d;", "save", "Lmd0/zl2;", "source", "Ls30/zj$e;", "subscriptionAttributes", "Ls30/zj$f;", "viewType", "Ls30/zj$b;", "coachmark", "<init>", "(Ls30/zj$a;ZLjava/lang/String;Ls30/zj$c;Ls30/zj$d;Lmd0/zl2;Ls30/zj$e;Ls30/zj$f;Ls30/zj$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/zj$a;ZLjava/lang/String;Ls30/zj$c;Ls30/zj$d;Lmd0/zl2;Ls30/zj$e;Ls30/zj$f;Ls30/zj$b;)Ls30/zj;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/zj$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/zj$a;", "e", "Z", "()Z", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Ls30/zj$c;", "()Ls30/zj$c;", "h", "Ls30/zj$d;", "()Ls30/zj$d;", "i", "Lmd0/zl2;", "()Lmd0/zl2;", "j", "Ls30/zj$e;", "()Ls30/zj$e;", "k", "Ls30/zj$f;", "()Ls30/zj$f;", "l", "Ls30/zj$b;", "()Ls30/zj$b;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.zj, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsSaveItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Attributes attributes;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean initialChecked;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Remove remove;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Save save;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 source;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SubscriptionAttributes subscriptionAttributes;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ViewType viewType;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Coachmark coachmark;

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b\u001c\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b#\u0010)¨\u0006*"}, m122960d2 = {"Ls30/zj$a;", "", "", "__typename", "Ls30/mj;", "tripsSaveActivityAttributes", "Ls30/ml;", "tripsSaveStayAttributes", "Ls30/wj;", "tripsSaveFlightSearchAttributes", "Ls30/pj;", "tripsSaveCarOfferAttributes", "Ls30/kl;", "tripsSavePackageAttributes", "<init>", "(Ljava/lang/String;Ls30/mj;Ls30/ml;Ls30/wj;Ls30/pj;Ls30/kl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Ls30/mj;", "()Ls30/mj;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls30/ml;", "e", "()Ls30/ml;", "d", "Ls30/wj;", "()Ls30/wj;", "Ls30/pj;", "()Ls30/pj;", "Ls30/kl;", "()Ls30/kl;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zj$a, reason: from toString */
    public static final /* data */ class Attributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsSaveActivityAttributes tripsSaveActivityAttributes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsSaveStayAttributes tripsSaveStayAttributes;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsSaveFlightSearchAttributes tripsSaveFlightSearchAttributes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final TripsSavePackageAttributes tripsSavePackageAttributes;

        public Attributes(@NotNull String __typename, TripsSaveActivityAttributes tripsSaveActivityAttributes, TripsSaveStayAttributes tripsSaveStayAttributes, TripsSaveFlightSearchAttributes tripsSaveFlightSearchAttributes, TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes, TripsSavePackageAttributes tripsSavePackageAttributes) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsSaveActivityAttributes = tripsSaveActivityAttributes;
            this.tripsSaveStayAttributes = tripsSaveStayAttributes;
            this.tripsSaveFlightSearchAttributes = tripsSaveFlightSearchAttributes;
            this.tripsSaveCarOfferAttributes = tripsSaveCarOfferAttributes;
            this.tripsSavePackageAttributes = tripsSavePackageAttributes;
        }

        /* renamed from: a, reason: from getter */
        public final TripsSaveActivityAttributes getTripsSaveActivityAttributes() {
            return this.tripsSaveActivityAttributes;
        }

        /* renamed from: b, reason: from getter */
        public final TripsSaveCarOfferAttributes getTripsSaveCarOfferAttributes() {
            return this.tripsSaveCarOfferAttributes;
        }

        /* renamed from: c, reason: from getter */
        public final TripsSaveFlightSearchAttributes getTripsSaveFlightSearchAttributes() {
            return this.tripsSaveFlightSearchAttributes;
        }

        /* renamed from: d, reason: from getter */
        public final TripsSavePackageAttributes getTripsSavePackageAttributes() {
            return this.tripsSavePackageAttributes;
        }

        /* renamed from: e, reason: from getter */
        public final TripsSaveStayAttributes getTripsSaveStayAttributes() {
            return this.tripsSaveStayAttributes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attributes)) {
                return false;
            }
            Attributes attributes = (Attributes) other;
            return Intrinsics.m123810e(this.__typename, attributes.__typename) && Intrinsics.m123810e(this.tripsSaveActivityAttributes, attributes.tripsSaveActivityAttributes) && Intrinsics.m123810e(this.tripsSaveStayAttributes, attributes.tripsSaveStayAttributes) && Intrinsics.m123810e(this.tripsSaveFlightSearchAttributes, attributes.tripsSaveFlightSearchAttributes) && Intrinsics.m123810e(this.tripsSaveCarOfferAttributes, attributes.tripsSaveCarOfferAttributes) && Intrinsics.m123810e(this.tripsSavePackageAttributes, attributes.tripsSavePackageAttributes);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsSaveActivityAttributes tripsSaveActivityAttributes = this.tripsSaveActivityAttributes;
            int iHashCode2 = (iHashCode + (tripsSaveActivityAttributes == null ? 0 : tripsSaveActivityAttributes.hashCode())) * 31;
            TripsSaveStayAttributes tripsSaveStayAttributes = this.tripsSaveStayAttributes;
            int iHashCode3 = (iHashCode2 + (tripsSaveStayAttributes == null ? 0 : tripsSaveStayAttributes.hashCode())) * 31;
            TripsSaveFlightSearchAttributes tripsSaveFlightSearchAttributes = this.tripsSaveFlightSearchAttributes;
            int iHashCode4 = (iHashCode3 + (tripsSaveFlightSearchAttributes == null ? 0 : tripsSaveFlightSearchAttributes.hashCode())) * 31;
            TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes = this.tripsSaveCarOfferAttributes;
            int iHashCode5 = (iHashCode4 + (tripsSaveCarOfferAttributes == null ? 0 : tripsSaveCarOfferAttributes.hashCode())) * 31;
            TripsSavePackageAttributes tripsSavePackageAttributes = this.tripsSavePackageAttributes;
            return iHashCode5 + (tripsSavePackageAttributes != null ? tripsSavePackageAttributes.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Attributes(__typename=" + this.__typename + ", tripsSaveActivityAttributes=" + this.tripsSaveActivityAttributes + ", tripsSaveStayAttributes=" + this.tripsSaveStayAttributes + ", tripsSaveFlightSearchAttributes=" + this.tripsSaveFlightSearchAttributes + ", tripsSaveCarOfferAttributes=" + this.tripsSaveCarOfferAttributes + ", tripsSavePackageAttributes=" + this.tripsSavePackageAttributes + ")";
        }
    }

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/zj$b;", "", "", "__typename", "Ls30/w4;", "tripsCoachmark", "<init>", "(Ljava/lang/String;Ls30/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/w4;", "()Ls30/w4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zj$b, reason: from toString */
    public static final /* data */ class Coachmark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsCoachmark tripsCoachmark;

        public Coachmark(@NotNull String __typename, @NotNull TripsCoachmark tripsCoachmark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsCoachmark, "tripsCoachmark");
            this.__typename = __typename;
            this.tripsCoachmark = tripsCoachmark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsCoachmark getTripsCoachmark() {
            return this.tripsCoachmark;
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
            if (!(other instanceof Coachmark)) {
                return false;
            }
            Coachmark coachmark = (Coachmark) other;
            return Intrinsics.m123810e(this.__typename, coachmark.__typename) && Intrinsics.m123810e(this.tripsCoachmark, coachmark.tripsCoachmark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsCoachmark.hashCode();
        }

        @NotNull
        public String toString() {
            return "Coachmark(__typename=" + this.__typename + ", tripsCoachmark=" + this.tripsCoachmark + ")";
        }
    }

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/zj$c;", "", "", "__typename", "Ls30/mk;", "tripsSaveItemProperties", "<init>", "(Ljava/lang/String;Ls30/mk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/mk;", "()Ls30/mk;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zj$c, reason: from toString */
    public static final /* data */ class Remove {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSaveItemProperties tripsSaveItemProperties;

        public Remove(@NotNull String __typename, @NotNull TripsSaveItemProperties tripsSaveItemProperties) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSaveItemProperties, "tripsSaveItemProperties");
            this.__typename = __typename;
            this.tripsSaveItemProperties = tripsSaveItemProperties;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSaveItemProperties getTripsSaveItemProperties() {
            return this.tripsSaveItemProperties;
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
            if (!(other instanceof Remove)) {
                return false;
            }
            Remove remove = (Remove) other;
            return Intrinsics.m123810e(this.__typename, remove.__typename) && Intrinsics.m123810e(this.tripsSaveItemProperties, remove.tripsSaveItemProperties);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSaveItemProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "Remove(__typename=" + this.__typename + ", tripsSaveItemProperties=" + this.tripsSaveItemProperties + ")";
        }
    }

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/zj$d;", "", "", "__typename", "Ls30/mk;", "tripsSaveItemProperties", "<init>", "(Ljava/lang/String;Ls30/mk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/mk;", "()Ls30/mk;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zj$d, reason: from toString */
    public static final /* data */ class Save {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSaveItemProperties tripsSaveItemProperties;

        public Save(@NotNull String __typename, @NotNull TripsSaveItemProperties tripsSaveItemProperties) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSaveItemProperties, "tripsSaveItemProperties");
            this.__typename = __typename;
            this.tripsSaveItemProperties = tripsSaveItemProperties;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSaveItemProperties getTripsSaveItemProperties() {
            return this.tripsSaveItemProperties;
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
            if (!(other instanceof Save)) {
                return false;
            }
            Save save = (Save) other;
            return Intrinsics.m123810e(this.__typename, save.__typename) && Intrinsics.m123810e(this.tripsSaveItemProperties, save.tripsSaveItemProperties);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSaveItemProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "Save(__typename=" + this.__typename + ", tripsSaveItemProperties=" + this.tripsSaveItemProperties + ")";
        }
    }

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ls30/zj$e;", "", "", "anchorPrice", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zj$e, reason: from toString */
    public static final /* data */ class SubscriptionAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String anchorPrice;

        public SubscriptionAttributes(String str) {
            this.anchorPrice = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAnchorPrice() {
            return this.anchorPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubscriptionAttributes) && Intrinsics.m123810e(this.anchorPrice, ((SubscriptionAttributes) other).anchorPrice);
        }

        public int hashCode() {
            String str = this.anchorPrice;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubscriptionAttributes(anchorPrice=" + this.anchorPrice + ")";
        }
    }

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ls30/zj$f;", "", "", "__typename", "Ls30/dk;", "tripsSaveItemHeartView", "Ls30/ak;", "tripsSaveItemButtonView", "<init>", "(Ljava/lang/String;Ls30/dk;Ls30/ak;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ls30/dk;", "()Ls30/dk;", "Ls30/ak;", "()Ls30/ak;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zj$f, reason: from toString */
    public static final /* data */ class ViewType {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsSaveItemHeartView tripsSaveItemHeartView;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsSaveItemButtonView tripsSaveItemButtonView;

        public ViewType(@NotNull String __typename, TripsSaveItemHeartView tripsSaveItemHeartView, TripsSaveItemButtonView c67193ak) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsSaveItemHeartView = tripsSaveItemHeartView;
            this.tripsSaveItemButtonView = c67193ak;
        }

        /* renamed from: a, reason: from getter */
        public final TripsSaveItemButtonView getTripsSaveItemButtonView() {
            return this.tripsSaveItemButtonView;
        }

        /* renamed from: b, reason: from getter */
        public final TripsSaveItemHeartView getTripsSaveItemHeartView() {
            return this.tripsSaveItemHeartView;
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
            if (!(other instanceof ViewType)) {
                return false;
            }
            ViewType viewType = (ViewType) other;
            return Intrinsics.m123810e(this.__typename, viewType.__typename) && Intrinsics.m123810e(this.tripsSaveItemHeartView, viewType.tripsSaveItemHeartView) && Intrinsics.m123810e(this.tripsSaveItemButtonView, viewType.tripsSaveItemButtonView);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsSaveItemHeartView tripsSaveItemHeartView = this.tripsSaveItemHeartView;
            int iHashCode2 = (iHashCode + (tripsSaveItemHeartView == null ? 0 : tripsSaveItemHeartView.hashCode())) * 31;
            TripsSaveItemButtonView c67193ak = this.tripsSaveItemButtonView;
            return iHashCode2 + (c67193ak != null ? c67193ak.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ViewType(__typename=" + this.__typename + ", tripsSaveItemHeartView=" + this.tripsSaveItemHeartView + ", tripsSaveItemButtonView=" + this.tripsSaveItemButtonView + ")";
        }
    }

    public TripsSaveItem(Attributes attributes, boolean z14, @NotNull String itemId, @NotNull Remove remove, @NotNull Save save, @NotNull zl2 source, SubscriptionAttributes subscriptionAttributes, ViewType viewType, Coachmark coachmark) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(source, "source");
        this.attributes = attributes;
        this.initialChecked = z14;
        this.itemId = itemId;
        this.remove = remove;
        this.save = save;
        this.source = source;
        this.subscriptionAttributes = subscriptionAttributes;
        this.viewType = viewType;
        this.coachmark = coachmark;
    }

    /* renamed from: b */
    public static /* synthetic */ TripsSaveItem m213079b(TripsSaveItem tripsSaveItem, Attributes attributes, boolean z14, String str, Remove remove, Save save, zl2 zl2Var, SubscriptionAttributes subscriptionAttributes, ViewType viewType, Coachmark coachmark, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            attributes = tripsSaveItem.attributes;
        }
        if ((i14 & 2) != 0) {
            z14 = tripsSaveItem.initialChecked;
        }
        if ((i14 & 4) != 0) {
            str = tripsSaveItem.itemId;
        }
        if ((i14 & 8) != 0) {
            remove = tripsSaveItem.remove;
        }
        if ((i14 & 16) != 0) {
            save = tripsSaveItem.save;
        }
        if ((i14 & 32) != 0) {
            zl2Var = tripsSaveItem.source;
        }
        if ((i14 & 64) != 0) {
            subscriptionAttributes = tripsSaveItem.subscriptionAttributes;
        }
        if ((i14 & 128) != 0) {
            viewType = tripsSaveItem.viewType;
        }
        if ((i14 & 256) != 0) {
            coachmark = tripsSaveItem.coachmark;
        }
        ViewType viewType2 = viewType;
        Coachmark coachmark2 = coachmark;
        zl2 zl2Var2 = zl2Var;
        SubscriptionAttributes subscriptionAttributes2 = subscriptionAttributes;
        Save save2 = save;
        String str2 = str;
        return tripsSaveItem.m213080a(attributes, z14, str2, remove, save2, zl2Var2, subscriptionAttributes2, viewType2, coachmark2);
    }

    @NotNull
    /* renamed from: a */
    public final TripsSaveItem m213080a(Attributes attributes, boolean initialChecked, @NotNull String itemId, @NotNull Remove remove, @NotNull Save save, @NotNull zl2 source, SubscriptionAttributes subscriptionAttributes, ViewType viewType, Coachmark coachmark) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(source, "source");
        return new TripsSaveItem(attributes, initialChecked, itemId, remove, save, source, subscriptionAttributes, viewType, coachmark);
    }

    /* renamed from: c, reason: from getter */
    public final Attributes getAttributes() {
        return this.attributes;
    }

    /* renamed from: d, reason: from getter */
    public final Coachmark getCoachmark() {
        return this.coachmark;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getInitialChecked() {
        return this.initialChecked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSaveItem)) {
            return false;
        }
        TripsSaveItem tripsSaveItem = (TripsSaveItem) other;
        return Intrinsics.m123810e(this.attributes, tripsSaveItem.attributes) && this.initialChecked == tripsSaveItem.initialChecked && Intrinsics.m123810e(this.itemId, tripsSaveItem.itemId) && Intrinsics.m123810e(this.remove, tripsSaveItem.remove) && Intrinsics.m123810e(this.save, tripsSaveItem.save) && this.source == tripsSaveItem.source && Intrinsics.m123810e(this.subscriptionAttributes, tripsSaveItem.subscriptionAttributes) && Intrinsics.m123810e(this.viewType, tripsSaveItem.viewType) && Intrinsics.m123810e(this.coachmark, tripsSaveItem.coachmark);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Remove getRemove() {
        return this.remove;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Save getSave() {
        return this.save;
    }

    public int hashCode() {
        Attributes attributes = this.attributes;
        int iHashCode = (((((((((((attributes == null ? 0 : attributes.hashCode()) * 31) + Boolean.hashCode(this.initialChecked)) * 31) + this.itemId.hashCode()) * 31) + this.remove.hashCode()) * 31) + this.save.hashCode()) * 31) + this.source.hashCode()) * 31;
        SubscriptionAttributes subscriptionAttributes = this.subscriptionAttributes;
        int iHashCode2 = (iHashCode + (subscriptionAttributes == null ? 0 : subscriptionAttributes.hashCode())) * 31;
        ViewType viewType = this.viewType;
        int iHashCode3 = (iHashCode2 + (viewType == null ? 0 : viewType.hashCode())) * 31;
        Coachmark coachmark = this.coachmark;
        return iHashCode3 + (coachmark != null ? coachmark.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final zl2 getSource() {
        return this.source;
    }

    /* renamed from: j, reason: from getter */
    public final SubscriptionAttributes getSubscriptionAttributes() {
        return this.subscriptionAttributes;
    }

    /* renamed from: k, reason: from getter */
    public final ViewType getViewType() {
        return this.viewType;
    }

    @NotNull
    public String toString() {
        return "TripsSaveItem(attributes=" + this.attributes + ", initialChecked=" + this.initialChecked + ", itemId=" + this.itemId + ", remove=" + this.remove + ", save=" + this.save + ", source=" + this.source + ", subscriptionAttributes=" + this.subscriptionAttributes + ", viewType=" + this.viewType + ", coachmark=" + this.coachmark + ")";
    }
}
