package p649up;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.InsuranceCriteriaInput;
import md0.i91;
import md0.mc1;
import md0.p01;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAirlineAmenityGroup;
import p415lq.FlightsTextSection;
import p677vp.C78172n;
import p677vp.C78183y;
import p712wp.FlightsMessagingCardsFragment;
import p784yp.C85866b;
import p818zp.FlightInfoSiteErrorFragment;
import qa.InterfaceC62145g;

/* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u001056789:43;<=>?,/1BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b3\u00102R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b/\u00102R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b4\u00102¨\u0006@"}, m122960d2 = {"Lup/b;", "Lma/y0;", "Lup/b$f;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/hq1;", "insuranceCriteria", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "e", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "h", "m", "g", "p", "i", "l", "j", "n", "o", "k", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: up.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsInfoSiteMessagingCardQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f308604g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria;

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$a;", "", "", "__typename", "Llq/m2;", "flightsAirlineAmenityGroup", "<init>", "(Ljava/lang/String;Llq/m2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m2;", "()Llq/m2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$a, reason: from toString */
    public static final /* data */ class AirlineAmenityGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAirlineAmenityGroup flightsAirlineAmenityGroup;

        public AirlineAmenityGroup(@NotNull String __typename, @NotNull FlightsAirlineAmenityGroup flightsAirlineAmenityGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAirlineAmenityGroup, "flightsAirlineAmenityGroup");
            this.__typename = __typename;
            this.flightsAirlineAmenityGroup = flightsAirlineAmenityGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAirlineAmenityGroup getFlightsAirlineAmenityGroup() {
            return this.flightsAirlineAmenityGroup;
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
            if (!(other instanceof AirlineAmenityGroup)) {
                return false;
            }
            AirlineAmenityGroup airlineAmenityGroup = (AirlineAmenityGroup) other;
            return Intrinsics.m123810e(this.__typename, airlineAmenityGroup.__typename) && Intrinsics.m123810e(this.flightsAirlineAmenityGroup, airlineAmenityGroup.flightsAirlineAmenityGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAirlineAmenityGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "AirlineAmenityGroup(__typename=" + this.__typename + ", flightsAirlineAmenityGroup=" + this.flightsAirlineAmenityGroup + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$b;", "", "", "__typename", "Llq/tf;", "flightsTextSection", "<init>", "(Ljava/lang/String;Llq/tf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/tf;", "()Llq/tf;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$b, reason: from toString */
    public static final /* data */ class AmenitiesAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsTextSection flightsTextSection;

        public AmenitiesAction(@NotNull String __typename, @NotNull FlightsTextSection flightsTextSection) {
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
            if (!(other instanceof AmenitiesAction)) {
                return false;
            }
            AmenitiesAction amenitiesAction = (AmenitiesAction) other;
            return Intrinsics.m123810e(this.__typename, amenitiesAction.__typename) && Intrinsics.m123810e(this.flightsTextSection, amenitiesAction.flightsTextSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsTextSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "AmenitiesAction(__typename=" + this.__typename + ", flightsTextSection=" + this.flightsTextSection + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$c;", "", "", "__typename", "Lwp/e;", "flightsMessagingCardsFragment", "<init>", "(Ljava/lang/String;Lwp/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwp/e;", "()Lwp/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$c, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMessagingCardsFragment flightsMessagingCardsFragment;

        public Banner(@NotNull String __typename, @NotNull FlightsMessagingCardsFragment flightsMessagingCardsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsMessagingCardsFragment, "flightsMessagingCardsFragment");
            this.__typename = __typename;
            this.flightsMessagingCardsFragment = flightsMessagingCardsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMessagingCardsFragment getFlightsMessagingCardsFragment() {
            return this.flightsMessagingCardsFragment;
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
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.flightsMessagingCardsFragment, banner.flightsMessagingCardsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsMessagingCardsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", flightsMessagingCardsFragment=" + this.flightsMessagingCardsFragment + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$d;", "", "", "__typename", "Llq/tf;", "flightsTextSection", "<init>", "(Ljava/lang/String;Llq/tf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/tf;", "()Llq/tf;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$d, reason: from toString */
    public static final /* data */ class BrandPolicies {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsTextSection flightsTextSection;

        public BrandPolicies(@NotNull String __typename, @NotNull FlightsTextSection flightsTextSection) {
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
            if (!(other instanceof BrandPolicies)) {
                return false;
            }
            BrandPolicies brandPolicies = (BrandPolicies) other;
            return Intrinsics.m123810e(this.__typename, brandPolicies.__typename) && Intrinsics.m123810e(this.flightsTextSection, brandPolicies.flightsTextSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsTextSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "BrandPolicies(__typename=" + this.__typename + ", flightsTextSection=" + this.flightsTextSection + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lup/b$e;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$e, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m238358a() {
            return "query FlightsInfoSiteMessagingCardQuery($context: ContextInput!, $queryState: FlightsQueryState, $flightsDetailCriteria: FlightsDetailCriteriaInput, $flightsDetailComponentsCriteria: FlightsDetailComponentsCriteriaInput, $insuranceCriteria: InsuranceCriteriaInput) { flightsDetail(queryState: $queryState, context: $context, flightsDetailCriteria: $flightsDetailCriteria, flightsDetailComponentsCriteria: $flightsDetailComponentsCriteria, insuranceCriteria: $insuranceCriteria) { __typename ... on FlightsInformationResponse { flightsClientMetadata { uiComponentsMetadata { flightsPrefetchSteps flightsSupportedAncillaries { ancillaryTypes journeyContinuationId } } } brandPolicies { __typename ...flightsTextSection } banners { __typename ...FlightsMessagingCardsFragment } messagingCards { __typename ...FlightsMessagingCardsFragment } freeCancellation { __typename ...FlightsMessagingCardsFragment } separateTicketBanner { __typename ...FlightsMessagingCardsFragment } serverErrorMessaging { __typename ...FlightInfoSiteErrorFragment } hygieneAmenitiesPresentation { airlineAmenityGroups { __typename ...flightsAirlineAmenityGroup } disclaimerMessage amenitiesAction { __typename ...flightsTextSection } } } } }  fragment FlightsAnalytics on FlightsAnalytics { referrerId linkName }  fragment icon on Icon { id description size token theme title spotLight }  fragment FlightsToggle on FlightsToggle { expandActionable { accessibilityMessage action analytics { __typename ...FlightsAnalytics } icon { __typename ...icon } } collapseActionable { accessibilityMessage action analytics { __typename ...FlightsAnalytics } icon { __typename ...icon } } }  fragment flightsTextSection on FlightsTextSection { displayAction { __typename ...FlightsToggle } messages { completeText } }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment FlightsAction on FlightsAction { displayAnalytics { __typename ...FlightsAnalytics } accessibilityMessage analyticsList { __typename ...FlightsAnalytics } displayAction flightsDetailCriteria { journeyContinuationId } journeySearchCriteria { __typename ...flightsJourneySearchCriteria } type displayType stepIndicator { journeyContinuationId } shoppingContext { __typename ...shoppingContext } relativeURI { relativePath value __typename } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsMessagingCardPlacardFields on FlightsPlacard { heading message actions { __typename ...FlightsAction } backgroundTheme onViewedAnalyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment FlightsIconFragment on Icon { description id size theme title token withBackground }  fragment egdsParagraph on EGDSParagraph { text style }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment FlightsMoreInfoLinkFragment on FlightsMoreInfoLink { text { text } sheet { __typename ... on FlightsExpandableBottomSheet { title content { __typename ...egdsParagraph } collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } } } }  fragment EGDSHeadingFragment on EGDSHeading { accessibility text headingType __typename }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment FlightsMessagingCardsFragment on FlightsPlacard { __typename ...FlightsMessagingCardPlacardFields ... on FlightsIconPlacard { icon { __typename ...FlightsIconFragment } headingWithMoreInfo { __typename ...FlightsMoreInfoLinkFragment } placardHeading { __typename ...EGDSHeadingFragment } } ... on FlightsImagePlacard { image { url } } ... on FlightsMarkPlacard { mark { __typename ...mark } } ... on FlightsBadgePlacard { badge { __typename ...egdsStandardBadge } headingWithMoreInfo { __typename ...FlightsMoreInfoLinkFragment } } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment ClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment EGAnalyticsTrackingFragment on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalyticsFragment on FlightsClickStreamAnalytics { event { __typename ...EGAnalyticsTrackingFragment } payload }  fragment FlightsResourceLinkAction on FlightsResourceLinkAction { __typename analyticsList { linkName referrerId } }  fragment FlightsClientActionFragment on FlightsClientAction { __typename accessibility ... on FlightsCreditSelectionAction { originalBookingId } ...FlightsResourceLinkAction }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment FlightsStepperActionFragment on FlightsStepperAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } nextStep }  fragment FlightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } resource { value } }  fragment FlightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsExperienceActionButtonFragment on FlightsExperienceActionButton { accessibility analytics { __typename ...ClientSideAnalyticsFragment } clientAction { __typename ...FlightsClientActionFragment ...FlightsSelectionActionFragment ...FlightsStepperActionFragment ...FlightResourceLinkActionFragment ...FlightsTriggerDialogOrSheetAction ...FlightClickActionFragment } disabled icon { __typename ...FlightsIconFragment } iconPosition egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } primary style width }  fragment FlightInfoSiteErrorFragment on FlightsErrorMessagingPresentation { __typename icon { __typename ...iconFragment } title message displayAnalytics { __typename ...ClientSideAnalyticsFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } ... on FlightsCriticalErrorMessaging { primaryAction { __typename ...FlightsExperienceActionButtonFragment } secondaryAction { __typename ...FlightsExperienceActionButtonFragment } } }  fragment flightsAirlineAmenityGroup on FlightsAirlineAmenityGroup { headerText amenities { icon { id } label subLabel accessibility } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lup/b$f;", "Lma/y0$a;", "Lup/b$h;", "flightsDetail", "<init>", "(Lup/b$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lup/b$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lup/b$h;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$f, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetail flightsDetail;

        public Data(@NotNull FlightsDetail flightsDetail) {
            Intrinsics.checkNotNullParameter(flightsDetail, "flightsDetail");
            this.flightsDetail = flightsDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetail getFlightsDetail() {
            return this.flightsDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsDetail, ((Data) other).flightsDetail);
        }

        public int hashCode() {
            return this.flightsDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsDetail=" + this.flightsDetail + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lup/b$g;", "", "Lup/b$p;", "uiComponentsMetadata", "<init>", "(Lup/b$p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lup/b$p;", "()Lup/b$p;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$g, reason: from toString */
    public static final /* data */ class FlightsClientMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final UiComponentsMetadata uiComponentsMetadata;

        public FlightsClientMetadata(UiComponentsMetadata uiComponentsMetadata) {
            this.uiComponentsMetadata = uiComponentsMetadata;
        }

        /* renamed from: a, reason: from getter */
        public final UiComponentsMetadata getUiComponentsMetadata() {
            return this.uiComponentsMetadata;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsClientMetadata) && Intrinsics.m123810e(this.uiComponentsMetadata, ((FlightsClientMetadata) other).uiComponentsMetadata);
        }

        public int hashCode() {
            UiComponentsMetadata uiComponentsMetadata = this.uiComponentsMetadata;
            if (uiComponentsMetadata == null) {
                return 0;
            }
            return uiComponentsMetadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsClientMetadata(uiComponentsMetadata=" + this.uiComponentsMetadata + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$h;", "", "", "__typename", "Lup/b$m;", "onFlightsInformationResponse", "<init>", "(Ljava/lang/String;Lup/b$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lup/b$m;", "()Lup/b$m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$h, reason: from toString */
    public static final /* data */ class FlightsDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnFlightsInformationResponse onFlightsInformationResponse;

        public FlightsDetail(@NotNull String __typename, @NotNull OnFlightsInformationResponse onFlightsInformationResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onFlightsInformationResponse, "onFlightsInformationResponse");
            this.__typename = __typename;
            this.onFlightsInformationResponse = onFlightsInformationResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnFlightsInformationResponse getOnFlightsInformationResponse() {
            return this.onFlightsInformationResponse;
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
            if (!(other instanceof FlightsDetail)) {
                return false;
            }
            FlightsDetail flightsDetail = (FlightsDetail) other;
            return Intrinsics.m123810e(this.__typename, flightsDetail.__typename) && Intrinsics.m123810e(this.onFlightsInformationResponse, flightsDetail.onFlightsInformationResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onFlightsInformationResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetail(__typename=" + this.__typename + ", onFlightsInformationResponse=" + this.onFlightsInformationResponse + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lup/b$i;", "", "", "Lmd0/p01;", "ancillaryTypes", "", "journeyContinuationId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$i, reason: from toString */
    public static final /* data */ class FlightsSupportedAncillaries {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<p01> ancillaryTypes;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String journeyContinuationId;

        /* JADX WARN: Multi-variable type inference failed */
        public FlightsSupportedAncillaries(@NotNull List<? extends p01> ancillaryTypes, @NotNull String journeyContinuationId) {
            Intrinsics.checkNotNullParameter(ancillaryTypes, "ancillaryTypes");
            Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
            this.ancillaryTypes = ancillaryTypes;
            this.journeyContinuationId = journeyContinuationId;
        }

        @NotNull
        /* renamed from: a */
        public final List<p01> m238363a() {
            return this.ancillaryTypes;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getJourneyContinuationId() {
            return this.journeyContinuationId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsSupportedAncillaries)) {
                return false;
            }
            FlightsSupportedAncillaries flightsSupportedAncillaries = (FlightsSupportedAncillaries) other;
            return Intrinsics.m123810e(this.ancillaryTypes, flightsSupportedAncillaries.ancillaryTypes) && Intrinsics.m123810e(this.journeyContinuationId, flightsSupportedAncillaries.journeyContinuationId);
        }

        public int hashCode() {
            return (this.ancillaryTypes.hashCode() * 31) + this.journeyContinuationId.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsSupportedAncillaries(ancillaryTypes=" + this.ancillaryTypes + ", journeyContinuationId=" + this.journeyContinuationId + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$j;", "", "", "__typename", "Lwp/e;", "flightsMessagingCardsFragment", "<init>", "(Ljava/lang/String;Lwp/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwp/e;", "()Lwp/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$j, reason: from toString */
    public static final /* data */ class FreeCancellation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMessagingCardsFragment flightsMessagingCardsFragment;

        public FreeCancellation(@NotNull String __typename, @NotNull FlightsMessagingCardsFragment flightsMessagingCardsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsMessagingCardsFragment, "flightsMessagingCardsFragment");
            this.__typename = __typename;
            this.flightsMessagingCardsFragment = flightsMessagingCardsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMessagingCardsFragment getFlightsMessagingCardsFragment() {
            return this.flightsMessagingCardsFragment;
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
            if (!(other instanceof FreeCancellation)) {
                return false;
            }
            FreeCancellation freeCancellation = (FreeCancellation) other;
            return Intrinsics.m123810e(this.__typename, freeCancellation.__typename) && Intrinsics.m123810e(this.flightsMessagingCardsFragment, freeCancellation.flightsMessagingCardsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsMessagingCardsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FreeCancellation(__typename=" + this.__typename + ", flightsMessagingCardsFragment=" + this.flightsMessagingCardsFragment + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lup/b$k;", "", "", "Lup/b$a;", "airlineAmenityGroups", "", "disclaimerMessage", "Lup/b$b;", "amenitiesAction", "<init>", "(Ljava/util/List;Ljava/lang/String;Lup/b$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lup/b$b;", "()Lup/b$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$k, reason: from toString */
    public static final /* data */ class HygieneAmenitiesPresentation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AirlineAmenityGroup> airlineAmenityGroups;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disclaimerMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AmenitiesAction amenitiesAction;

        public HygieneAmenitiesPresentation(@NotNull List<AirlineAmenityGroup> airlineAmenityGroups, @NotNull String disclaimerMessage, AmenitiesAction amenitiesAction) {
            Intrinsics.checkNotNullParameter(airlineAmenityGroups, "airlineAmenityGroups");
            Intrinsics.checkNotNullParameter(disclaimerMessage, "disclaimerMessage");
            this.airlineAmenityGroups = airlineAmenityGroups;
            this.disclaimerMessage = disclaimerMessage;
            this.amenitiesAction = amenitiesAction;
        }

        @NotNull
        /* renamed from: a */
        public final List<AirlineAmenityGroup> m238367a() {
            return this.airlineAmenityGroups;
        }

        /* renamed from: b, reason: from getter */
        public final AmenitiesAction getAmenitiesAction() {
            return this.amenitiesAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getDisclaimerMessage() {
            return this.disclaimerMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HygieneAmenitiesPresentation)) {
                return false;
            }
            HygieneAmenitiesPresentation hygieneAmenitiesPresentation = (HygieneAmenitiesPresentation) other;
            return Intrinsics.m123810e(this.airlineAmenityGroups, hygieneAmenitiesPresentation.airlineAmenityGroups) && Intrinsics.m123810e(this.disclaimerMessage, hygieneAmenitiesPresentation.disclaimerMessage) && Intrinsics.m123810e(this.amenitiesAction, hygieneAmenitiesPresentation.amenitiesAction);
        }

        public int hashCode() {
            int iHashCode = ((this.airlineAmenityGroups.hashCode() * 31) + this.disclaimerMessage.hashCode()) * 31;
            AmenitiesAction amenitiesAction = this.amenitiesAction;
            return iHashCode + (amenitiesAction == null ? 0 : amenitiesAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "HygieneAmenitiesPresentation(airlineAmenityGroups=" + this.airlineAmenityGroups + ", disclaimerMessage=" + this.disclaimerMessage + ", amenitiesAction=" + this.amenitiesAction + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$l;", "", "", "__typename", "Lwp/e;", "flightsMessagingCardsFragment", "<init>", "(Ljava/lang/String;Lwp/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwp/e;", "()Lwp/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$l, reason: from toString */
    public static final /* data */ class MessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMessagingCardsFragment flightsMessagingCardsFragment;

        public MessagingCard(@NotNull String __typename, @NotNull FlightsMessagingCardsFragment flightsMessagingCardsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsMessagingCardsFragment, "flightsMessagingCardsFragment");
            this.__typename = __typename;
            this.flightsMessagingCardsFragment = flightsMessagingCardsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMessagingCardsFragment getFlightsMessagingCardsFragment() {
            return this.flightsMessagingCardsFragment;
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
            if (!(other instanceof MessagingCard)) {
                return false;
            }
            MessagingCard messagingCard = (MessagingCard) other;
            return Intrinsics.m123810e(this.__typename, messagingCard.__typename) && Intrinsics.m123810e(this.flightsMessagingCardsFragment, messagingCard.flightsMessagingCardsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsMessagingCardsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessagingCard(__typename=" + this.__typename + ", flightsMessagingCardsFragment=" + this.flightsMessagingCardsFragment + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b\u001f\u0010'R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b*\u00104¨\u00065"}, m122960d2 = {"Lup/b$m;", "", "Lup/b$g;", "flightsClientMetadata", "Lup/b$d;", "brandPolicies", "", "Lup/b$c;", "banners", "Lup/b$l;", "messagingCards", "Lup/b$j;", "freeCancellation", "Lup/b$n;", "separateTicketBanner", "Lup/b$o;", "serverErrorMessaging", "Lup/b$k;", "hygieneAmenitiesPresentation", "<init>", "(Lup/b$g;Lup/b$d;Ljava/util/List;Ljava/util/List;Lup/b$j;Lup/b$n;Lup/b$o;Lup/b$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lup/b$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lup/b$g;", "b", "Lup/b$d;", "()Lup/b$d;", "Ljava/util/List;", "()Ljava/util/List;", "d", PhoneLaunchActivity.TAG, "e", "Lup/b$j;", "()Lup/b$j;", "Lup/b$n;", "g", "()Lup/b$n;", "Lup/b$o;", "h", "()Lup/b$o;", "Lup/b$k;", "()Lup/b$k;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$m, reason: from toString */
    public static final /* data */ class OnFlightsInformationResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientMetadata flightsClientMetadata;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BrandPolicies brandPolicies;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Banner> banners;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<MessagingCard> messagingCards;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final FreeCancellation freeCancellation;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final SeparateTicketBanner separateTicketBanner;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ServerErrorMessaging serverErrorMessaging;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final HygieneAmenitiesPresentation hygieneAmenitiesPresentation;

        public OnFlightsInformationResponse(@NotNull FlightsClientMetadata flightsClientMetadata, BrandPolicies brandPolicies, List<Banner> list, List<MessagingCard> list2, FreeCancellation freeCancellation, SeparateTicketBanner separateTicketBanner, ServerErrorMessaging serverErrorMessaging, HygieneAmenitiesPresentation hygieneAmenitiesPresentation) {
            Intrinsics.checkNotNullParameter(flightsClientMetadata, "flightsClientMetadata");
            this.flightsClientMetadata = flightsClientMetadata;
            this.brandPolicies = brandPolicies;
            this.banners = list;
            this.messagingCards = list2;
            this.freeCancellation = freeCancellation;
            this.separateTicketBanner = separateTicketBanner;
            this.serverErrorMessaging = serverErrorMessaging;
            this.hygieneAmenitiesPresentation = hygieneAmenitiesPresentation;
        }

        /* renamed from: a */
        public final List<Banner> m238372a() {
            return this.banners;
        }

        /* renamed from: b, reason: from getter */
        public final BrandPolicies getBrandPolicies() {
            return this.brandPolicies;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FlightsClientMetadata getFlightsClientMetadata() {
            return this.flightsClientMetadata;
        }

        /* renamed from: d, reason: from getter */
        public final FreeCancellation getFreeCancellation() {
            return this.freeCancellation;
        }

        /* renamed from: e, reason: from getter */
        public final HygieneAmenitiesPresentation getHygieneAmenitiesPresentation() {
            return this.hygieneAmenitiesPresentation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsInformationResponse)) {
                return false;
            }
            OnFlightsInformationResponse onFlightsInformationResponse = (OnFlightsInformationResponse) other;
            return Intrinsics.m123810e(this.flightsClientMetadata, onFlightsInformationResponse.flightsClientMetadata) && Intrinsics.m123810e(this.brandPolicies, onFlightsInformationResponse.brandPolicies) && Intrinsics.m123810e(this.banners, onFlightsInformationResponse.banners) && Intrinsics.m123810e(this.messagingCards, onFlightsInformationResponse.messagingCards) && Intrinsics.m123810e(this.freeCancellation, onFlightsInformationResponse.freeCancellation) && Intrinsics.m123810e(this.separateTicketBanner, onFlightsInformationResponse.separateTicketBanner) && Intrinsics.m123810e(this.serverErrorMessaging, onFlightsInformationResponse.serverErrorMessaging) && Intrinsics.m123810e(this.hygieneAmenitiesPresentation, onFlightsInformationResponse.hygieneAmenitiesPresentation);
        }

        /* renamed from: f */
        public final List<MessagingCard> m238377f() {
            return this.messagingCards;
        }

        /* renamed from: g, reason: from getter */
        public final SeparateTicketBanner getSeparateTicketBanner() {
            return this.separateTicketBanner;
        }

        /* renamed from: h, reason: from getter */
        public final ServerErrorMessaging getServerErrorMessaging() {
            return this.serverErrorMessaging;
        }

        public int hashCode() {
            int iHashCode = this.flightsClientMetadata.hashCode() * 31;
            BrandPolicies brandPolicies = this.brandPolicies;
            int iHashCode2 = (iHashCode + (brandPolicies == null ? 0 : brandPolicies.hashCode())) * 31;
            List<Banner> list = this.banners;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<MessagingCard> list2 = this.messagingCards;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            FreeCancellation freeCancellation = this.freeCancellation;
            int iHashCode5 = (iHashCode4 + (freeCancellation == null ? 0 : freeCancellation.hashCode())) * 31;
            SeparateTicketBanner separateTicketBanner = this.separateTicketBanner;
            int iHashCode6 = (iHashCode5 + (separateTicketBanner == null ? 0 : separateTicketBanner.hashCode())) * 31;
            ServerErrorMessaging serverErrorMessaging = this.serverErrorMessaging;
            int iHashCode7 = (iHashCode6 + (serverErrorMessaging == null ? 0 : serverErrorMessaging.hashCode())) * 31;
            HygieneAmenitiesPresentation hygieneAmenitiesPresentation = this.hygieneAmenitiesPresentation;
            return iHashCode7 + (hygieneAmenitiesPresentation != null ? hygieneAmenitiesPresentation.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnFlightsInformationResponse(flightsClientMetadata=" + this.flightsClientMetadata + ", brandPolicies=" + this.brandPolicies + ", banners=" + this.banners + ", messagingCards=" + this.messagingCards + ", freeCancellation=" + this.freeCancellation + ", separateTicketBanner=" + this.separateTicketBanner + ", serverErrorMessaging=" + this.serverErrorMessaging + ", hygieneAmenitiesPresentation=" + this.hygieneAmenitiesPresentation + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$n;", "", "", "__typename", "Lwp/e;", "flightsMessagingCardsFragment", "<init>", "(Ljava/lang/String;Lwp/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwp/e;", "()Lwp/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$n, reason: from toString */
    public static final /* data */ class SeparateTicketBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMessagingCardsFragment flightsMessagingCardsFragment;

        public SeparateTicketBanner(@NotNull String __typename, @NotNull FlightsMessagingCardsFragment flightsMessagingCardsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsMessagingCardsFragment, "flightsMessagingCardsFragment");
            this.__typename = __typename;
            this.flightsMessagingCardsFragment = flightsMessagingCardsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMessagingCardsFragment getFlightsMessagingCardsFragment() {
            return this.flightsMessagingCardsFragment;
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
            if (!(other instanceof SeparateTicketBanner)) {
                return false;
            }
            SeparateTicketBanner separateTicketBanner = (SeparateTicketBanner) other;
            return Intrinsics.m123810e(this.__typename, separateTicketBanner.__typename) && Intrinsics.m123810e(this.flightsMessagingCardsFragment, separateTicketBanner.flightsMessagingCardsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsMessagingCardsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeparateTicketBanner(__typename=" + this.__typename + ", flightsMessagingCardsFragment=" + this.flightsMessagingCardsFragment + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lup/b$o;", "", "", "__typename", "Lzp/a;", "flightInfoSiteErrorFragment", "<init>", "(Ljava/lang/String;Lzp/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzp/a;", "()Lzp/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$o, reason: from toString */
    public static final /* data */ class ServerErrorMessaging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightInfoSiteErrorFragment flightInfoSiteErrorFragment;

        public ServerErrorMessaging(@NotNull String __typename, @NotNull FlightInfoSiteErrorFragment flightInfoSiteErrorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightInfoSiteErrorFragment, "flightInfoSiteErrorFragment");
            this.__typename = __typename;
            this.flightInfoSiteErrorFragment = flightInfoSiteErrorFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightInfoSiteErrorFragment getFlightInfoSiteErrorFragment() {
            return this.flightInfoSiteErrorFragment;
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
            if (!(other instanceof ServerErrorMessaging)) {
                return false;
            }
            ServerErrorMessaging serverErrorMessaging = (ServerErrorMessaging) other;
            return Intrinsics.m123810e(this.__typename, serverErrorMessaging.__typename) && Intrinsics.m123810e(this.flightInfoSiteErrorFragment, serverErrorMessaging.flightInfoSiteErrorFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightInfoSiteErrorFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerErrorMessaging(__typename=" + this.__typename + ", flightInfoSiteErrorFragment=" + this.flightInfoSiteErrorFragment + ")";
        }
    }

    /* compiled from: FlightsInfoSiteMessagingCardQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lup/b$p;", "", "", "Lmd0/mc1;", "flightsPrefetchSteps", "Lup/b$i;", "flightsSupportedAncillaries", "<init>", "(Ljava/util/List;Lup/b$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lup/b$i;", "()Lup/b$i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: up.b$p, reason: from toString */
    public static final /* data */ class UiComponentsMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<mc1> flightsPrefetchSteps;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsSupportedAncillaries flightsSupportedAncillaries;

        /* JADX WARN: Multi-variable type inference failed */
        public UiComponentsMetadata(List<? extends mc1> list, FlightsSupportedAncillaries flightsSupportedAncillaries) {
            this.flightsPrefetchSteps = list;
            this.flightsSupportedAncillaries = flightsSupportedAncillaries;
        }

        /* renamed from: a */
        public final List<mc1> m238384a() {
            return this.flightsPrefetchSteps;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsSupportedAncillaries getFlightsSupportedAncillaries() {
            return this.flightsSupportedAncillaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiComponentsMetadata)) {
                return false;
            }
            UiComponentsMetadata uiComponentsMetadata = (UiComponentsMetadata) other;
            return Intrinsics.m123810e(this.flightsPrefetchSteps, uiComponentsMetadata.flightsPrefetchSteps) && Intrinsics.m123810e(this.flightsSupportedAncillaries, uiComponentsMetadata.flightsSupportedAncillaries);
        }

        public int hashCode() {
            List<mc1> list = this.flightsPrefetchSteps;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            FlightsSupportedAncillaries flightsSupportedAncillaries = this.flightsSupportedAncillaries;
            return iHashCode + (flightsSupportedAncillaries != null ? flightsSupportedAncillaries.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UiComponentsMetadata(flightsPrefetchSteps=" + this.flightsPrefetchSteps + ", flightsSupportedAncillaries=" + this.flightsSupportedAncillaries + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsInfoSiteMessagingCardQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        this.context = context;
        this.queryState = queryState;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.insuranceCriteria = insuranceCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C78172n.f320203a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m238346b() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m238347c() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<InsuranceCriteriaInput> m238348d() {
        return this.insuranceCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m238358a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<i91> m238349e() {
        return this.queryState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInfoSiteMessagingCardQuery)) {
            return false;
        }
        FlightsInfoSiteMessagingCardQuery flightsInfoSiteMessagingCardQuery = (FlightsInfoSiteMessagingCardQuery) other;
        return Intrinsics.m123810e(this.context, flightsInfoSiteMessagingCardQuery.context) && Intrinsics.m123810e(this.queryState, flightsInfoSiteMessagingCardQuery.queryState) && Intrinsics.m123810e(this.flightsDetailCriteria, flightsInfoSiteMessagingCardQuery.flightsDetailCriteria) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsInfoSiteMessagingCardQuery.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.insuranceCriteria, flightsInfoSiteMessagingCardQuery.insuranceCriteria);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.queryState.hashCode()) * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.insuranceCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e6b10e5bfdfda1007e6465685fde2cd01d8ae7a01ac0906351d97906205c009b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsInfoSiteMessagingCardQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C85866b.f354118a.m269581a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C78183y.f320236a.m245583a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsInfoSiteMessagingCardQuery(context=" + this.context + ", queryState=" + this.queryState + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", insuranceCriteria=" + this.insuranceCriteria + ")";
    }
}
