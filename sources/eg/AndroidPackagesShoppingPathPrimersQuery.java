package eg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.fp3;
import md0.hs2;
import md0.jc3;
import md0.p01;
import md0.t11;
import md0.ud1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p241fg.C27153l0;
import p241fg.C27170o2;
import p318ig.C34207b;
import p755xw.FallbackErrorFragment;
import p755xw.FlightNaturalKey;
import p755xw.GroundTransfersNaturalKey;
import p755xw.PropertyNaturalKey;
import p813zj.Money;
import qa.InterfaceC62145g;

/* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bO\b\u0086\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:H,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUV*WXYZ[%\\(]^_`abcdefghijkl+mnoB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b(\u0010\u000b¨\u0006p"}, m122960d2 = {"Leg/b;", "Lma/y0;", "Leg/b$r;", "Lmd0/u40;", "context", "", "multiItemSessionId", "multiItemPriceToken", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "r", "n1", "s0", "x0", "y0", "o", "m0", "n", "w0", "h1", "t", "r1", "e0", "s", "w", "g0", "x", "p0", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "u0", "f1", "h", "m1", "i", "j1", "f0", "y", "p", "q", "j0", "e1", "s1", "t0", "i1", "a1", "a0", "c1", "c0", "e", "u", "m", "o0", "i0", "h0", "k1", "g", "k0", "d0", "l0", "r0", "l1", PhoneLaunchActivity.TAG, "v0", "n0", "g1", "q0", "o1", "p1", "j", "k", Defaults.ABLY_VERSION_PARAM, "z0", "z", "b1", "b0", "q1", "t1", "l", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eg.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidPackagesShoppingPathPrimersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String multiItemSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String multiItemPriceToken;

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$a;", "", "", "__typename", "Leg/b$l0;", "onMishopUIExternalLinkButton", "<init>", "(Ljava/lang/String;Leg/b$l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$l0;", "()Leg/b$l0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIExternalLinkButton onMishopUIExternalLinkButton;

        public Action1(@NotNull String __typename, OnMishopUIExternalLinkButton onMishopUIExternalLinkButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIExternalLinkButton = onMishopUIExternalLinkButton;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIExternalLinkButton getOnMishopUIExternalLinkButton() {
            return this.onMishopUIExternalLinkButton;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.onMishopUIExternalLinkButton, action1.onMishopUIExternalLinkButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIExternalLinkButton onMishopUIExternalLinkButton = this.onMishopUIExternalLinkButton;
            return iHashCode + (onMishopUIExternalLinkButton == null ? 0 : onMishopUIExternalLinkButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", onMishopUIExternalLinkButton=" + this.onMishopUIExternalLinkButton + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$a0;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$a0, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public Flight(@NotNull String __typename, @NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.__typename, flight.__typename) && Intrinsics.m123810e(this.flightNaturalKey, flight.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Leg/b$a1;", "", "", "Leg/b$a0;", "flights", "Leg/b$c1;", "properties", "Leg/b$c0;", "groundTransfers", "Leg/b$e;", "activities", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$a1, reason: from toString */
    public static final /* data */ class Products {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Flight> flights;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Property> properties;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<GroundTransfer> groundTransfers;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<Activity> activities;

        public Products(List<Flight> list, List<Property> list2, List<GroundTransfer> list3, List<Activity> list4) {
            this.flights = list;
            this.properties = list2;
            this.groundTransfers = list3;
            this.activities = list4;
        }

        /* renamed from: a */
        public final List<Activity> m73129a() {
            return this.activities;
        }

        /* renamed from: b */
        public final List<Flight> m73130b() {
            return this.flights;
        }

        /* renamed from: c */
        public final List<GroundTransfer> m73131c() {
            return this.groundTransfers;
        }

        /* renamed from: d */
        public final List<Property> m73132d() {
            return this.properties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Products)) {
                return false;
            }
            Products products = (Products) other;
            return Intrinsics.m123810e(this.flights, products.flights) && Intrinsics.m123810e(this.properties, products.properties) && Intrinsics.m123810e(this.groundTransfers, products.groundTransfers) && Intrinsics.m123810e(this.activities, products.activities);
        }

        public int hashCode() {
            List<Flight> list = this.flights;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Property> list2 = this.properties;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<GroundTransfer> list3 = this.groundTransfers;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<Activity> list4 = this.activities;
            return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Products(flights=" + this.flights + ", properties=" + this.properties + ", groundTransfers=" + this.groundTransfers + ", activities=" + this.activities + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$b;", "", "", "__typename", "Leg/b$r0;", "onMultiItemShoppingAction", "<init>", "(Ljava/lang/String;Leg/b$r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$r0;", "()Leg/b$r0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$b, reason: from toString */
    public static final /* data */ class Action2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMultiItemShoppingAction onMultiItemShoppingAction;

        public Action2(@NotNull String __typename, @NotNull OnMultiItemShoppingAction onMultiItemShoppingAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMultiItemShoppingAction, "onMultiItemShoppingAction");
            this.__typename = __typename;
            this.onMultiItemShoppingAction = onMultiItemShoppingAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMultiItemShoppingAction getOnMultiItemShoppingAction() {
            return this.onMultiItemShoppingAction;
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
            if (!(other instanceof Action2)) {
                return false;
            }
            Action2 action2 = (Action2) other;
            return Intrinsics.m123810e(this.__typename, action2.__typename) && Intrinsics.m123810e(this.onMultiItemShoppingAction, action2.onMultiItemShoppingAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMultiItemShoppingAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action2(__typename=" + this.__typename + ", onMultiItemShoppingAction=" + this.onMultiItemShoppingAction + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$b0;", "", "", "__typename", "Lxw/o;", "groundTransfersNaturalKey", "<init>", "(Ljava/lang/String;Lxw/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/o;", "()Lxw/o;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$b0, reason: from toString */
    public static final /* data */ class GroundTransfer1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final GroundTransfersNaturalKey groundTransfersNaturalKey;

        public GroundTransfer1(@NotNull String __typename, @NotNull GroundTransfersNaturalKey groundTransfersNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(groundTransfersNaturalKey, "groundTransfersNaturalKey");
            this.__typename = __typename;
            this.groundTransfersNaturalKey = groundTransfersNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GroundTransfersNaturalKey getGroundTransfersNaturalKey() {
            return this.groundTransfersNaturalKey;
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
            if (!(other instanceof GroundTransfer1)) {
                return false;
            }
            GroundTransfer1 groundTransfer1 = (GroundTransfer1) other;
            return Intrinsics.m123810e(this.__typename, groundTransfer1.__typename) && Intrinsics.m123810e(this.groundTransfersNaturalKey, groundTransfer1.groundTransfersNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.groundTransfersNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroundTransfer1(__typename=" + this.__typename + ", groundTransfersNaturalKey=" + this.groundTransfersNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$b1;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$b1, reason: from toString */
    public static final /* data */ class Property1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public Property1(@NotNull String __typename, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            if (!(other instanceof Property1)) {
                return false;
            }
            Property1 property1 = (Property1) other;
            return Intrinsics.m123810e(this.__typename, property1.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, property1.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property1(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$c;", "", "", "__typename", "Leg/b$h0;", "onDetailsMultiItemShoppingAction", "<init>", "(Ljava/lang/String;Leg/b$h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$h0;", "()Leg/b$h0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$c, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingAction;

        public Action(@NotNull String __typename, OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onDetailsMultiItemShoppingAction = onDetailsMultiItemShoppingAction;
        }

        /* renamed from: a, reason: from getter */
        public final OnDetailsMultiItemShoppingAction getOnDetailsMultiItemShoppingAction() {
            return this.onDetailsMultiItemShoppingAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.onDetailsMultiItemShoppingAction, action.onDetailsMultiItemShoppingAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingAction = this.onDetailsMultiItemShoppingAction;
            return iHashCode + (onDetailsMultiItemShoppingAction == null ? 0 : onDetailsMultiItemShoppingAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", onDetailsMultiItemShoppingAction=" + this.onDetailsMultiItemShoppingAction + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$c0;", "", "", "__typename", "Lxw/o;", "groundTransfersNaturalKey", "<init>", "(Ljava/lang/String;Lxw/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/o;", "()Lxw/o;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$c0, reason: from toString */
    public static final /* data */ class GroundTransfer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final GroundTransfersNaturalKey groundTransfersNaturalKey;

        public GroundTransfer(@NotNull String __typename, @NotNull GroundTransfersNaturalKey groundTransfersNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(groundTransfersNaturalKey, "groundTransfersNaturalKey");
            this.__typename = __typename;
            this.groundTransfersNaturalKey = groundTransfersNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GroundTransfersNaturalKey getGroundTransfersNaturalKey() {
            return this.groundTransfersNaturalKey;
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
            if (!(other instanceof GroundTransfer)) {
                return false;
            }
            GroundTransfer groundTransfer = (GroundTransfer) other;
            return Intrinsics.m123810e(this.__typename, groundTransfer.__typename) && Intrinsics.m123810e(this.groundTransfersNaturalKey, groundTransfer.groundTransfersNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.groundTransfersNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroundTransfer(__typename=" + this.__typename + ", groundTransfersNaturalKey=" + this.groundTransfersNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$c1;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$c1, reason: from toString */
    public static final /* data */ class Property {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public Property(@NotNull String __typename, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return Intrinsics.m123810e(this.__typename, property.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, property.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Leg/b$d;", "", "", "offerToken", "productToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$d, reason: from toString */
    public static final /* data */ class Activity1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String productToken;

        public Activity1(@NotNull String offerToken, @NotNull String productToken) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            Intrinsics.checkNotNullParameter(productToken, "productToken");
            this.offerToken = offerToken;
            this.productToken = productToken;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getProductToken() {
            return this.productToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Activity1)) {
                return false;
            }
            Activity1 activity1 = (Activity1) other;
            return Intrinsics.m123810e(this.offerToken, activity1.offerToken) && Intrinsics.m123810e(this.productToken, activity1.productToken);
        }

        public int hashCode() {
            return (this.offerToken.hashCode() * 31) + this.productToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "Activity1(offerToken=" + this.offerToken + ", productToken=" + this.productToken + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$d0;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$d0, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Icon(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon) && Intrinsics.m123810e(this.id, ((Icon) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Leg/b$d1;", "", "Leg/b$u0;", "primary", "", "Leg/b$f1;", "secondaries", "<init>", "(Leg/b$u0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$u0;", "()Leg/b$u0;", "b", "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$d1, reason: from toString */
    public static final /* data */ class PropertyContentHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary1 primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary1> secondaries;

        public PropertyContentHeader(@NotNull Primary1 primary, @NotNull List<Secondary1> secondaries) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.primary = primary;
            this.secondaries = secondaries;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary1 getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: b */
        public final List<Secondary1> m73149b() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyContentHeader)) {
                return false;
            }
            PropertyContentHeader propertyContentHeader = (PropertyContentHeader) other;
            return Intrinsics.m123810e(this.primary, propertyContentHeader.primary) && Intrinsics.m123810e(this.secondaries, propertyContentHeader.secondaries);
        }

        public int hashCode() {
            return (this.primary.hashCode() * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyContentHeader(primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Leg/b$e;", "", "", "offerToken", "productToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$e, reason: from toString */
    public static final /* data */ class Activity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String productToken;

        public Activity(@NotNull String offerToken, @NotNull String productToken) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            Intrinsics.checkNotNullParameter(productToken, "productToken");
            this.offerToken = offerToken;
            this.productToken = productToken;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getProductToken() {
            return this.productToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) other;
            return Intrinsics.m123810e(this.offerToken, activity.offerToken) && Intrinsics.m123810e(this.productToken, activity.productToken);
        }

        public int hashCode() {
            return (this.offerToken.hashCode() * 31) + this.productToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "Activity(offerToken=" + this.offerToken + ", productToken=" + this.productToken + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Leg/b$e0;", "", "", "origin", "destination", "Leg/b$s;", "departureDate", "Lmd0/t11;", "flightsCabinClass", "<init>", "(Ljava/lang/String;Ljava/lang/String;Leg/b$s;Lmd0/t11;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/b$s;", "()Leg/b$s;", "Lmd0/t11;", "()Lmd0/t11;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$e0, reason: from toString */
    public static final /* data */ class JourneyCriterium {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String origin;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String destination;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepartureDate departureDate;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final t11 flightsCabinClass;

        public JourneyCriterium(@NotNull String origin, @NotNull String destination, @NotNull DepartureDate departureDate, @NotNull t11 flightsCabinClass) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(departureDate, "departureDate");
            Intrinsics.checkNotNullParameter(flightsCabinClass, "flightsCabinClass");
            this.origin = origin;
            this.destination = destination;
            this.departureDate = departureDate;
            this.flightsCabinClass = flightsCabinClass;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DepartureDate getDepartureDate() {
            return this.departureDate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDestination() {
            return this.destination;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final t11 getFlightsCabinClass() {
            return this.flightsCabinClass;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getOrigin() {
            return this.origin;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneyCriterium)) {
                return false;
            }
            JourneyCriterium journeyCriterium = (JourneyCriterium) other;
            return Intrinsics.m123810e(this.origin, journeyCriterium.origin) && Intrinsics.m123810e(this.destination, journeyCriterium.destination) && Intrinsics.m123810e(this.departureDate, journeyCriterium.departureDate) && this.flightsCabinClass == journeyCriterium.flightsCabinClass;
        }

        public int hashCode() {
            return (((((this.origin.hashCode() * 31) + this.destination.hashCode()) * 31) + this.departureDate.hashCode()) * 31) + this.flightsCabinClass.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyCriterium(origin=" + this.origin + ", destination=" + this.destination + ", departureDate=" + this.departureDate + ", flightsCabinClass=" + this.flightsCabinClass + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/b$e1;", "", "Leg/b$s1;", "travelers", "<init>", "(Leg/b$s1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$s1;", "()Leg/b$s1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$e1, reason: from toString */
    public static final /* data */ class SearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Travelers travelers;

        public SearchContext(@NotNull Travelers travelers) {
            Intrinsics.checkNotNullParameter(travelers, "travelers");
            this.travelers = travelers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Travelers getTravelers() {
            return this.travelers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchContext) && Intrinsics.m123810e(this.travelers, ((SearchContext) other).travelers);
        }

        public int hashCode() {
            return this.travelers.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchContext(travelers=" + this.travelers + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$f, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics1.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$f0;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$f0, reason: from toString */
    public static final /* data */ class NaturalKey1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public NaturalKey1(@NotNull String __typename, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            if (!(other instanceof NaturalKey1)) {
                return false;
            }
            NaturalKey1 naturalKey1 = (NaturalKey1) other;
            return Intrinsics.m123810e(this.__typename, naturalKey1.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, naturalKey1.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "NaturalKey1(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$f1;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$f1, reason: from toString */
    public static final /* data */ class Secondary1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Secondary1(@NotNull String text) {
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
            return (other instanceof Secondary1) && Intrinsics.m123810e(this.text, ((Secondary1) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary1(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Leg/b$g;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$g, reason: from toString */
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

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$g0;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$g0, reason: from toString */
    public static final /* data */ class NaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public NaturalKey(@NotNull String __typename, @NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof NaturalKey)) {
                return false;
            }
            NaturalKey naturalKey = (NaturalKey) other;
            return Intrinsics.m123810e(this.__typename, naturalKey.__typename) && Intrinsics.m123810e(this.flightNaturalKey, naturalKey.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "NaturalKey(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$g1;", "", "", "__typename", "Leg/b$q0;", "onMishopUIText", "<init>", "(Ljava/lang/String;Leg/b$q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$q0;", "()Leg/b$q0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$g1, reason: from toString */
    public static final /* data */ class Secondary2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMishopUIText onMishopUIText;

        public Secondary2(@NotNull String __typename, @NotNull OnMishopUIText onMishopUIText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMishopUIText, "onMishopUIText");
            this.__typename = __typename;
            this.onMishopUIText = onMishopUIText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMishopUIText getOnMishopUIText() {
            return this.onMishopUIText;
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
            if (!(other instanceof Secondary2)) {
                return false;
            }
            Secondary2 secondary2 = (Secondary2) other;
            return Intrinsics.m123810e(this.__typename, secondary2.__typename) && Intrinsics.m123810e(this.onMishopUIText, secondary2.onMishopUIText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMishopUIText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary2(__typename=" + this.__typename + ", onMishopUIText=" + this.onMishopUIText + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/b$h;", "", "Leg/b$m1;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Leg/b$m1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$m1;", "()Leg/b$m1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$h, reason: from toString */
    public static final /* data */ class ChangePropertyAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext shoppingContext;

        public ChangePropertyAction(@NotNull ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext getShoppingContext() {
            return this.shoppingContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChangePropertyAction) && Intrinsics.m123810e(this.shoppingContext, ((ChangePropertyAction) other).shoppingContext);
        }

        public int hashCode() {
            return this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangePropertyAction(shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/b$h0;", "", "Leg/b$k1;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Leg/b$k1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$k1;", "()Leg/b$k1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$h0, reason: from toString */
    public static final /* data */ class OnDetailsMultiItemShoppingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext2 shoppingContext;

        public OnDetailsMultiItemShoppingAction(@NotNull ShoppingContext2 shoppingContext) {
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext2 getShoppingContext() {
            return this.shoppingContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnDetailsMultiItemShoppingAction) && Intrinsics.m123810e(this.shoppingContext, ((OnDetailsMultiItemShoppingAction) other).shoppingContext);
        }

        public int hashCode() {
            return this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDetailsMultiItemShoppingAction(shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$h1;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$h1, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Secondary(@NotNull String text) {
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
            return (other instanceof Secondary) && Intrinsics.m123810e(this.text, ((Secondary) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/b$i;", "", "Leg/b$j1;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Leg/b$j1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$j1;", "()Leg/b$j1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$i, reason: from toString */
    public static final /* data */ class ChangeRoomAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext1 shoppingContext;

        public ChangeRoomAction(@NotNull ShoppingContext1 shoppingContext) {
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext1 getShoppingContext() {
            return this.shoppingContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChangeRoomAction) && Intrinsics.m123810e(this.shoppingContext, ((ChangeRoomAction) other).shoppingContext);
        }

        public int hashCode() {
            return this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeRoomAction(shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Leg/b$i0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Leg/b$c;", "action", "Leg/b$g;", "analytics", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;Leg/b$c;Leg/b$g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$c;", "()Leg/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/b$g;", "()Leg/b$g;", "d", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$i0, reason: from toString */
    public static final /* data */ class OnMishopDetailsUIAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        public OnMishopDetailsUIAction(String str, @NotNull Action action, @NotNull Analytics analytics, @NotNull String label) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(label, "label");
            this.accessibility = str;
            this.action = action;
            this.analytics = analytics;
            this.label = label;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopDetailsUIAction)) {
                return false;
            }
            OnMishopDetailsUIAction onMishopDetailsUIAction = (OnMishopDetailsUIAction) other;
            return Intrinsics.m123810e(this.accessibility, onMishopDetailsUIAction.accessibility) && Intrinsics.m123810e(this.action, onMishopDetailsUIAction.action) && Intrinsics.m123810e(this.analytics, onMishopDetailsUIAction.analytics) && Intrinsics.m123810e(this.label, onMishopDetailsUIAction.label);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.action.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.label.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopDetailsUIAction(accessibility=" + this.accessibility + ", action=" + this.action + ", analytics=" + this.analytics + ", label=" + this.label + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Leg/b$i1;", "", "Leg/b$a1;", "products", "Lmd0/jc3;", "shoppingPath", "<init>", "(Leg/b$a1;Lmd0/jc3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$a1;", "()Leg/b$a1;", "b", "Lmd0/jc3;", "()Lmd0/jc3;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$i1, reason: from toString */
    public static final /* data */ class ShoppedProduct {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Products products;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final jc3 shoppingPath;

        public ShoppedProduct(@NotNull Products products, @NotNull jc3 shoppingPath) {
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
            this.products = products;
            this.shoppingPath = shoppingPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Products getProducts() {
            return this.products;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final jc3 getShoppingPath() {
            return this.shoppingPath;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShoppedProduct)) {
                return false;
            }
            ShoppedProduct shoppedProduct = (ShoppedProduct) other;
            return Intrinsics.m123810e(this.products, shoppedProduct.products) && this.shoppingPath == shoppedProduct.shoppingPath;
        }

        public int hashCode() {
            return (this.products.hashCode() * 31) + this.shoppingPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppedProduct(products=" + this.products + ", shoppingPath=" + this.shoppingPath + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b)\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,¨\u0006-"}, m122960d2 = {"Leg/b$j;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Leg/b$k;", "clickAnalytics", "Leg/b$v;", "errorAnalytics", "Leg/b$z0;", "products", "", "Lmd0/hs2;", "responseOptions", TextNodeElement.JSON_PROPERTY_TEXT, "Leg/b$q1;", "totalPrice", "<init>", "(Ljava/lang/String;Leg/b$k;Leg/b$v;Leg/b$z0;Ljava/util/List;Ljava/lang/String;Leg/b$q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$k;", "()Leg/b$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/b$v;", "()Leg/b$v;", "d", "Leg/b$z0;", "()Leg/b$z0;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "Leg/b$q1;", "()Leg/b$q1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$j, reason: from toString */
    public static final /* data */ class CheckoutButtonPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickAnalytics clickAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorAnalytics errorAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Products1 products;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<hs2> responseOptions;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final TotalPrice totalPrice;

        /* JADX WARN: Multi-variable type inference failed */
        public CheckoutButtonPrimer(@NotNull String accessibility, @NotNull ClickAnalytics clickAnalytics, @NotNull ErrorAnalytics errorAnalytics, @NotNull Products1 products, @NotNull List<? extends hs2> responseOptions, @NotNull String text, TotalPrice totalPrice) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
            Intrinsics.checkNotNullParameter(errorAnalytics, "errorAnalytics");
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(responseOptions, "responseOptions");
            Intrinsics.checkNotNullParameter(text, "text");
            this.accessibility = accessibility;
            this.clickAnalytics = clickAnalytics;
            this.errorAnalytics = errorAnalytics;
            this.products = products;
            this.responseOptions = responseOptions;
            this.text = text;
            this.totalPrice = totalPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ErrorAnalytics getErrorAnalytics() {
            return this.errorAnalytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Products1 getProducts() {
            return this.products;
        }

        @NotNull
        /* renamed from: e */
        public final List<hs2> m73182e() {
            return this.responseOptions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutButtonPrimer)) {
                return false;
            }
            CheckoutButtonPrimer checkoutButtonPrimer = (CheckoutButtonPrimer) other;
            return Intrinsics.m123810e(this.accessibility, checkoutButtonPrimer.accessibility) && Intrinsics.m123810e(this.clickAnalytics, checkoutButtonPrimer.clickAnalytics) && Intrinsics.m123810e(this.errorAnalytics, checkoutButtonPrimer.errorAnalytics) && Intrinsics.m123810e(this.products, checkoutButtonPrimer.products) && Intrinsics.m123810e(this.responseOptions, checkoutButtonPrimer.responseOptions) && Intrinsics.m123810e(this.text, checkoutButtonPrimer.text) && Intrinsics.m123810e(this.totalPrice, checkoutButtonPrimer.totalPrice);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: g, reason: from getter */
        public final TotalPrice getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.accessibility.hashCode() * 31) + this.clickAnalytics.hashCode()) * 31) + this.errorAnalytics.hashCode()) * 31) + this.products.hashCode()) * 31) + this.responseOptions.hashCode()) * 31) + this.text.hashCode()) * 31;
            TotalPrice totalPrice = this.totalPrice;
            return iHashCode + (totalPrice == null ? 0 : totalPrice.hashCode());
        }

        @NotNull
        public String toString() {
            return "CheckoutButtonPrimer(accessibility=" + this.accessibility + ", clickAnalytics=" + this.clickAnalytics + ", errorAnalytics=" + this.errorAnalytics + ", products=" + this.products + ", responseOptions=" + this.responseOptions + ", text=" + this.text + ", totalPrice=" + this.totalPrice + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/b$j0;", "", "Leg/b$e1;", "searchContext", "<init>", "(Leg/b$e1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$e1;", "()Leg/b$e1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$j0, reason: from toString */
    public static final /* data */ class OnMishopUIActivitiesCrossSellPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchContext searchContext;

        public OnMishopUIActivitiesCrossSellPrimer(@NotNull SearchContext searchContext) {
            Intrinsics.checkNotNullParameter(searchContext, "searchContext");
            this.searchContext = searchContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchContext getSearchContext() {
            return this.searchContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMishopUIActivitiesCrossSellPrimer) && Intrinsics.m123810e(this.searchContext, ((OnMishopUIActivitiesCrossSellPrimer) other).searchContext);
        }

        public int hashCode() {
            return this.searchContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIActivitiesCrossSellPrimer(searchContext=" + this.searchContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$j1;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$j1, reason: from toString */
    public static final /* data */ class ShoppingContext1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext1(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext1)) {
                return false;
            }
            ShoppingContext1 shoppingContext1 = (ShoppingContext1) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext1.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext1.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext1(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$k;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$k, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Leg/b$k0;", "", "Leg/b$d0;", IconElement.JSON_PROPERTY_ICON, "Leg/b$a;", "action", "Leg/b$v0;", "primary", "", "Leg/b$g1;", "secondaries", "<init>", "(Leg/b$d0;Leg/b$a;Leg/b$v0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$d0;", "b", "()Leg/b$d0;", "Leg/b$a;", "()Leg/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/b$v0;", "()Leg/b$v0;", "d", "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$k0, reason: from toString */
    public static final /* data */ class OnMishopUIEmptyStateErrorElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary2 primary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary2> secondaries;

        public OnMishopUIEmptyStateErrorElement(@NotNull Icon icon, @NotNull Action1 action, @NotNull Primary2 primary, @NotNull List<Secondary2> secondaries) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.icon = icon;
            this.action = action;
            this.primary = primary;
            this.secondaries = secondaries;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Primary2 getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: d */
        public final List<Secondary2> m73193d() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIEmptyStateErrorElement)) {
                return false;
            }
            OnMishopUIEmptyStateErrorElement onMishopUIEmptyStateErrorElement = (OnMishopUIEmptyStateErrorElement) other;
            return Intrinsics.m123810e(this.icon, onMishopUIEmptyStateErrorElement.icon) && Intrinsics.m123810e(this.action, onMishopUIEmptyStateErrorElement.action) && Intrinsics.m123810e(this.primary, onMishopUIEmptyStateErrorElement.primary) && Intrinsics.m123810e(this.secondaries, onMishopUIEmptyStateErrorElement.secondaries);
        }

        public int hashCode() {
            return (((((this.icon.hashCode() * 31) + this.action.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIEmptyStateErrorElement(icon=" + this.icon + ", action=" + this.action + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$k1;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$k1, reason: from toString */
    public static final /* data */ class ShoppingContext2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext2(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext2)) {
                return false;
            }
            ShoppingContext2 shoppingContext2 = (ShoppingContext2) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext2.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext2.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext2(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Leg/b$l;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$l, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m73196a() {
            return "query androidPackagesShoppingPathPrimers($context: ContextInput!, $multiItemSessionId: String!, $multiItemPriceToken: String!) { shoppingPathPrimers(context: $context, multiItemSessionId: $multiItemSessionId, multiItemPriceToken: $multiItemPriceToken) { __typename ... on ShoppingPathPrimersQuery { primers { productContentPrimer { contentPrimers { __typename ... on MishopUIFlightContentPrimer { contentHeader { primary { text } secondaries { text } } detailsCriteria { travelerDetails { ages count travelerType } journeyCriteria { origin destination departureDate { __typename ...date } flightsCabinClass } tripType } errorMessage { text } naturalKey { __typename ...FlightNaturalKey } supportedAncillaries upsellOfferToken fallbackError { __typename ...fallbackErrorFragment } } ... on MishopUIPropertyContentPrimer { propertyContentHeader { primary { text } secondaries { text } } changePropertyAction { shoppingContext { __typename ...shoppingContext } } changeRoomAction { shoppingContext { __typename ...shoppingContext } } naturalKey { __typename ...PropertyNaturalKey } fallbackErrorCard { __typename ...fallbackErrorFragment } relativeChangePropertyLink relativeChangeRoomLink } } } crossSellPrimer { crossSellProductPrimers { __typename ... on MishopUIActivitiesCrossSellPrimer { searchContext { travelers { adults childAges } } } } } pricingDetailsPrimer { shoppedProducts { products { flights { __typename ...FlightNaturalKey } properties { __typename ...PropertyNaturalKey } groundTransfers { __typename ...groundTransfersNaturalKey } activities { offerToken productToken } } shoppingPath } } error { content { __typename ... on MishopUIHeaderText { text } ... on MishopDetailsUIAction { accessibility action { __typename ... on DetailsMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } } } analytics { linkName referrerId } label } ... on MishopUIEmptyStateErrorElement { icon { id } action { __typename ... on MishopUIExternalLinkButton { action { __typename ... on MultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } } } analytics { __typename ...clientSideAnalytics } label } } primary { __typename ... on MishopUIHeaderText { text } } secondaries { __typename ... on MishopUIText { text } } } } } state { multiItemSessionId } stepIndicatorPrimer { multiItemSessionId } checkoutButtonPrimer { accessibility clickAnalytics { __typename ...clientSideAnalytics } errorAnalytics { __typename ...clientSideAnalytics } products { flights { __typename ...FlightNaturalKey } properties { __typename ...PropertyNaturalKey } groundTransfers { __typename ...groundTransfersNaturalKey } activities { offerToken productToken } } responseOptions text totalPrice { __typename ...money } } tripSaveItemPrimer { encodedItemId } } } } }  fragment date on Date { day month year }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsHeadingFragment on EGDSHeading { text headingType }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment fallbackErrorFragment on PackageUIMessagingCard { action { __typename ... on PackageUIButton { button { primary } action { __typename ...uiLinkAction } } } graphic { __typename ...iconFragment } primary { __typename ...egdsHeadingFragment } secondaries { __typename ...egdsTextWrapper } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment groundTransfersNaturalKey on GroundTransfersNaturalKey { offerToken }  fragment money on Money { amount currencyInfo { code symbol } formatted }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Leg/b$l0;", "", "Leg/b$b;", "action", "Leg/b$f;", "analytics", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Leg/b$b;Leg/b$f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$b;", "()Leg/b$b;", "b", "Leg/b$f;", "()Leg/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$l0, reason: from toString */
    public static final /* data */ class OnMishopUIExternalLinkButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action2 action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics1 analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        public OnMishopUIExternalLinkButton(@NotNull Action2 action, @NotNull Analytics1 analytics, @NotNull String label) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(label, "label");
            this.action = action;
            this.analytics = analytics;
            this.label = label;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action2 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics1 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIExternalLinkButton)) {
                return false;
            }
            OnMishopUIExternalLinkButton onMishopUIExternalLinkButton = (OnMishopUIExternalLinkButton) other;
            return Intrinsics.m123810e(this.action, onMishopUIExternalLinkButton.action) && Intrinsics.m123810e(this.analytics, onMishopUIExternalLinkButton.analytics) && Intrinsics.m123810e(this.label, onMishopUIExternalLinkButton.label);
        }

        public int hashCode() {
            return (((this.action.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.label.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIExternalLinkButton(action=" + this.action + ", analytics=" + this.analytics + ", label=" + this.label + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$l1;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$l1, reason: from toString */
    public static final /* data */ class ShoppingContext3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext3(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext3)) {
                return false;
            }
            ShoppingContext3 shoppingContext3 = (ShoppingContext3) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext3.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext3.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext3(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Leg/b$m;", "", "", "__typename", "Leg/b$o0;", "onMishopUIHeaderText", "Leg/b$i0;", "onMishopDetailsUIAction", "Leg/b$k0;", "onMishopUIEmptyStateErrorElement", "<init>", "(Ljava/lang/String;Leg/b$o0;Leg/b$i0;Leg/b$k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Leg/b$o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Leg/b$o0;", "Leg/b$i0;", "()Leg/b$i0;", "Leg/b$k0;", "()Leg/b$k0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$m, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIHeaderText onMishopUIHeaderText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMishopDetailsUIAction onMishopDetailsUIAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnMishopUIEmptyStateErrorElement onMishopUIEmptyStateErrorElement;

        public Content(@NotNull String __typename, OnMishopUIHeaderText onMishopUIHeaderText, OnMishopDetailsUIAction onMishopDetailsUIAction, OnMishopUIEmptyStateErrorElement onMishopUIEmptyStateErrorElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIHeaderText = onMishopUIHeaderText;
            this.onMishopDetailsUIAction = onMishopDetailsUIAction;
            this.onMishopUIEmptyStateErrorElement = onMishopUIEmptyStateErrorElement;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopDetailsUIAction getOnMishopDetailsUIAction() {
            return this.onMishopDetailsUIAction;
        }

        /* renamed from: b, reason: from getter */
        public final OnMishopUIEmptyStateErrorElement getOnMishopUIEmptyStateErrorElement() {
            return this.onMishopUIEmptyStateErrorElement;
        }

        /* renamed from: c, reason: from getter */
        public final OnMishopUIHeaderText getOnMishopUIHeaderText() {
            return this.onMishopUIHeaderText;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.onMishopUIHeaderText, content.onMishopUIHeaderText) && Intrinsics.m123810e(this.onMishopDetailsUIAction, content.onMishopDetailsUIAction) && Intrinsics.m123810e(this.onMishopUIEmptyStateErrorElement, content.onMishopUIEmptyStateErrorElement);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIHeaderText onMishopUIHeaderText = this.onMishopUIHeaderText;
            int iHashCode2 = (iHashCode + (onMishopUIHeaderText == null ? 0 : onMishopUIHeaderText.hashCode())) * 31;
            OnMishopDetailsUIAction onMishopDetailsUIAction = this.onMishopDetailsUIAction;
            int iHashCode3 = (iHashCode2 + (onMishopDetailsUIAction == null ? 0 : onMishopDetailsUIAction.hashCode())) * 31;
            OnMishopUIEmptyStateErrorElement onMishopUIEmptyStateErrorElement = this.onMishopUIEmptyStateErrorElement;
            return iHashCode3 + (onMishopUIEmptyStateErrorElement != null ? onMishopUIEmptyStateErrorElement.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", onMishopUIHeaderText=" + this.onMishopUIHeaderText + ", onMishopDetailsUIAction=" + this.onMishopDetailsUIAction + ", onMishopUIEmptyStateErrorElement=" + this.onMishopUIEmptyStateErrorElement + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b\"\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u0010\u0014R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b'\u00101¨\u00062"}, m122960d2 = {"Leg/b$m0;", "", "Leg/b$n;", "contentHeader", "Leg/b$t;", "detailsCriteria", "Leg/b$w;", "errorMessage", "Leg/b$g0;", "naturalKey", "", "Lmd0/p01;", "supportedAncillaries", "", FlightsConstants.UPSELL_OFFER_TOKEN, "Leg/b$x;", "fallbackError", "<init>", "(Leg/b$n;Leg/b$t;Leg/b$w;Leg/b$g0;Ljava/util/List;Ljava/lang/String;Leg/b$x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$n;", "()Leg/b$n;", "b", "Leg/b$t;", "()Leg/b$t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/b$w;", "()Leg/b$w;", "getErrorMessage$annotations", "()V", "d", "Leg/b$g0;", "e", "()Leg/b$g0;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Ljava/lang/String;", "g", "Leg/b$x;", "()Leg/b$x;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$m0, reason: from toString */
    public static final /* data */ class OnMishopUIFlightContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ContentHeader contentHeader;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailsCriteria detailsCriteria;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorMessage errorMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final NaturalKey naturalKey;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<p01> supportedAncillaries;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String upsellOfferToken;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final FallbackError fallbackError;

        /* JADX WARN: Multi-variable type inference failed */
        public OnMishopUIFlightContentPrimer(ContentHeader contentHeader, @NotNull DetailsCriteria detailsCriteria, @NotNull ErrorMessage errorMessage, @NotNull NaturalKey naturalKey, List<? extends p01> list, @NotNull String upsellOfferToken, @NotNull FallbackError fallbackError) {
            Intrinsics.checkNotNullParameter(detailsCriteria, "detailsCriteria");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(naturalKey, "naturalKey");
            Intrinsics.checkNotNullParameter(upsellOfferToken, "upsellOfferToken");
            Intrinsics.checkNotNullParameter(fallbackError, "fallbackError");
            this.contentHeader = contentHeader;
            this.detailsCriteria = detailsCriteria;
            this.errorMessage = errorMessage;
            this.naturalKey = naturalKey;
            this.supportedAncillaries = list;
            this.upsellOfferToken = upsellOfferToken;
            this.fallbackError = fallbackError;
        }

        /* renamed from: a, reason: from getter */
        public final ContentHeader getContentHeader() {
            return this.contentHeader;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DetailsCriteria getDetailsCriteria() {
            return this.detailsCriteria;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ErrorMessage getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final FallbackError getFallbackError() {
            return this.fallbackError;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final NaturalKey getNaturalKey() {
            return this.naturalKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIFlightContentPrimer)) {
                return false;
            }
            OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer = (OnMishopUIFlightContentPrimer) other;
            return Intrinsics.m123810e(this.contentHeader, onMishopUIFlightContentPrimer.contentHeader) && Intrinsics.m123810e(this.detailsCriteria, onMishopUIFlightContentPrimer.detailsCriteria) && Intrinsics.m123810e(this.errorMessage, onMishopUIFlightContentPrimer.errorMessage) && Intrinsics.m123810e(this.naturalKey, onMishopUIFlightContentPrimer.naturalKey) && Intrinsics.m123810e(this.supportedAncillaries, onMishopUIFlightContentPrimer.supportedAncillaries) && Intrinsics.m123810e(this.upsellOfferToken, onMishopUIFlightContentPrimer.upsellOfferToken) && Intrinsics.m123810e(this.fallbackError, onMishopUIFlightContentPrimer.fallbackError);
        }

        /* renamed from: f */
        public final List<p01> m73211f() {
            return this.supportedAncillaries;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getUpsellOfferToken() {
            return this.upsellOfferToken;
        }

        public int hashCode() {
            ContentHeader contentHeader = this.contentHeader;
            int iHashCode = (((((((contentHeader == null ? 0 : contentHeader.hashCode()) * 31) + this.detailsCriteria.hashCode()) * 31) + this.errorMessage.hashCode()) * 31) + this.naturalKey.hashCode()) * 31;
            List<p01> list = this.supportedAncillaries;
            return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.upsellOfferToken.hashCode()) * 31) + this.fallbackError.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIFlightContentPrimer(contentHeader=" + this.contentHeader + ", detailsCriteria=" + this.detailsCriteria + ", errorMessage=" + this.errorMessage + ", naturalKey=" + this.naturalKey + ", supportedAncillaries=" + this.supportedAncillaries + ", upsellOfferToken=" + this.upsellOfferToken + ", fallbackError=" + this.fallbackError + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$m1;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$m1, reason: from toString */
    public static final /* data */ class ShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext)) {
                return false;
            }
            ShoppingContext shoppingContext = (ShoppingContext) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Leg/b$n;", "", "Leg/b$w0;", "primary", "", "Leg/b$h1;", "secondaries", "<init>", "(Leg/b$w0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$w0;", "()Leg/b$w0;", "b", "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$n, reason: from toString */
    public static final /* data */ class ContentHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary> secondaries;

        public ContentHeader(@NotNull Primary primary, @NotNull List<Secondary> secondaries) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.primary = primary;
            this.secondaries = secondaries;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: b */
        public final List<Secondary> m73216b() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContentHeader)) {
                return false;
            }
            ContentHeader contentHeader = (ContentHeader) other;
            return Intrinsics.m123810e(this.primary, contentHeader.primary) && Intrinsics.m123810e(this.secondaries, contentHeader.secondaries);
        }

        public int hashCode() {
            return (this.primary.hashCode() * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentHeader(primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$n0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$n0, reason: from toString */
    public static final /* data */ class OnMishopUIHeaderText1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnMishopUIHeaderText1(@NotNull String text) {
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
            return (other instanceof OnMishopUIHeaderText1) && Intrinsics.m123810e(this.text, ((OnMishopUIHeaderText1) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIHeaderText1(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$n1;", "", "", "__typename", "Leg/b$s0;", "onShoppingPathPrimersQuery", "<init>", "(Ljava/lang/String;Leg/b$s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$s0;", "()Leg/b$s0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$n1, reason: from toString */
    public static final /* data */ class ShoppingPathPrimers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingPathPrimersQuery onShoppingPathPrimersQuery;

        public ShoppingPathPrimers(@NotNull String __typename, OnShoppingPathPrimersQuery onShoppingPathPrimersQuery) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingPathPrimersQuery = onShoppingPathPrimersQuery;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingPathPrimersQuery getOnShoppingPathPrimersQuery() {
            return this.onShoppingPathPrimersQuery;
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
            if (!(other instanceof ShoppingPathPrimers)) {
                return false;
            }
            ShoppingPathPrimers shoppingPathPrimers = (ShoppingPathPrimers) other;
            return Intrinsics.m123810e(this.__typename, shoppingPathPrimers.__typename) && Intrinsics.m123810e(this.onShoppingPathPrimersQuery, shoppingPathPrimers.onShoppingPathPrimersQuery);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingPathPrimersQuery onShoppingPathPrimersQuery = this.onShoppingPathPrimersQuery;
            return iHashCode + (onShoppingPathPrimersQuery == null ? 0 : onShoppingPathPrimersQuery.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShoppingPathPrimers(__typename=" + this.__typename + ", onShoppingPathPrimersQuery=" + this.onShoppingPathPrimersQuery + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Leg/b$o;", "", "", "__typename", "Leg/b$m0;", "onMishopUIFlightContentPrimer", "Leg/b$p0;", "onMishopUIPropertyContentPrimer", "<init>", "(Ljava/lang/String;Leg/b$m0;Leg/b$p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Leg/b$m0;", "()Leg/b$m0;", "Leg/b$p0;", "()Leg/b$p0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$o, reason: from toString */
    public static final /* data */ class ContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer;

        public ContentPrimer(@NotNull String __typename, OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer, OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIFlightContentPrimer = onMishopUIFlightContentPrimer;
            this.onMishopUIPropertyContentPrimer = onMishopUIPropertyContentPrimer;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIFlightContentPrimer getOnMishopUIFlightContentPrimer() {
            return this.onMishopUIFlightContentPrimer;
        }

        /* renamed from: b, reason: from getter */
        public final OnMishopUIPropertyContentPrimer getOnMishopUIPropertyContentPrimer() {
            return this.onMishopUIPropertyContentPrimer;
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
            if (!(other instanceof ContentPrimer)) {
                return false;
            }
            ContentPrimer contentPrimer = (ContentPrimer) other;
            return Intrinsics.m123810e(this.__typename, contentPrimer.__typename) && Intrinsics.m123810e(this.onMishopUIFlightContentPrimer, contentPrimer.onMishopUIFlightContentPrimer) && Intrinsics.m123810e(this.onMishopUIPropertyContentPrimer, contentPrimer.onMishopUIPropertyContentPrimer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer = this.onMishopUIFlightContentPrimer;
            int iHashCode2 = (iHashCode + (onMishopUIFlightContentPrimer == null ? 0 : onMishopUIFlightContentPrimer.hashCode())) * 31;
            OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer = this.onMishopUIPropertyContentPrimer;
            return iHashCode2 + (onMishopUIPropertyContentPrimer != null ? onMishopUIPropertyContentPrimer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ContentPrimer(__typename=" + this.__typename + ", onMishopUIFlightContentPrimer=" + this.onMishopUIFlightContentPrimer + ", onMishopUIPropertyContentPrimer=" + this.onMishopUIPropertyContentPrimer + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$o0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$o0, reason: from toString */
    public static final /* data */ class OnMishopUIHeaderText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnMishopUIHeaderText(@NotNull String text) {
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
            return (other instanceof OnMishopUIHeaderText) && Intrinsics.m123810e(this.text, ((OnMishopUIHeaderText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIHeaderText(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$o1;", "", "", "multiItemSessionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$o1, reason: from toString */
    public static final /* data */ class State {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String multiItemSessionId;

        public State(@NotNull String multiItemSessionId) {
            Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
            this.multiItemSessionId = multiItemSessionId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMultiItemSessionId() {
            return this.multiItemSessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof State) && Intrinsics.m123810e(this.multiItemSessionId, ((State) other).multiItemSessionId);
        }

        public int hashCode() {
            return this.multiItemSessionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "State(multiItemSessionId=" + this.multiItemSessionId + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Leg/b$p;", "", "", "Leg/b$q;", "crossSellProductPrimers", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$p, reason: from toString */
    public static final /* data */ class CrossSellPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<CrossSellProductPrimer> crossSellProductPrimers;

        public CrossSellPrimer(@NotNull List<CrossSellProductPrimer> crossSellProductPrimers) {
            Intrinsics.checkNotNullParameter(crossSellProductPrimers, "crossSellProductPrimers");
            this.crossSellProductPrimers = crossSellProductPrimers;
        }

        @NotNull
        /* renamed from: a */
        public final List<CrossSellProductPrimer> m73225a() {
            return this.crossSellProductPrimers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CrossSellPrimer) && Intrinsics.m123810e(this.crossSellProductPrimers, ((CrossSellPrimer) other).crossSellProductPrimers);
        }

        public int hashCode() {
            return this.crossSellProductPrimers.hashCode();
        }

        @NotNull
        public String toString() {
            return "CrossSellPrimer(crossSellProductPrimers=" + this.crossSellProductPrimers + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b!\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b+\u0010\u0012¨\u0006,"}, m122960d2 = {"Leg/b$p0;", "", "Leg/b$d1;", "propertyContentHeader", "Leg/b$h;", "changePropertyAction", "Leg/b$i;", "changeRoomAction", "Leg/b$f0;", "naturalKey", "Leg/b$y;", "fallbackErrorCard", "", "relativeChangePropertyLink", "relativeChangeRoomLink", "<init>", "(Leg/b$d1;Leg/b$h;Leg/b$i;Leg/b$f0;Leg/b$y;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$d1;", "e", "()Leg/b$d1;", "b", "Leg/b$h;", "()Leg/b$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/b$i;", "()Leg/b$i;", "d", "Leg/b$f0;", "()Leg/b$f0;", "Leg/b$y;", "()Leg/b$y;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$p0, reason: from toString */
    public static final /* data */ class OnMishopUIPropertyContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContentHeader propertyContentHeader;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChangePropertyAction changePropertyAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChangeRoomAction changeRoomAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final NaturalKey1 naturalKey;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final FallbackErrorCard fallbackErrorCard;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativeChangePropertyLink;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativeChangeRoomLink;

        public OnMishopUIPropertyContentPrimer(@NotNull PropertyContentHeader propertyContentHeader, @NotNull ChangePropertyAction changePropertyAction, @NotNull ChangeRoomAction changeRoomAction, @NotNull NaturalKey1 naturalKey, @NotNull FallbackErrorCard fallbackErrorCard, @NotNull String relativeChangePropertyLink, @NotNull String relativeChangeRoomLink) {
            Intrinsics.checkNotNullParameter(propertyContentHeader, "propertyContentHeader");
            Intrinsics.checkNotNullParameter(changePropertyAction, "changePropertyAction");
            Intrinsics.checkNotNullParameter(changeRoomAction, "changeRoomAction");
            Intrinsics.checkNotNullParameter(naturalKey, "naturalKey");
            Intrinsics.checkNotNullParameter(fallbackErrorCard, "fallbackErrorCard");
            Intrinsics.checkNotNullParameter(relativeChangePropertyLink, "relativeChangePropertyLink");
            Intrinsics.checkNotNullParameter(relativeChangeRoomLink, "relativeChangeRoomLink");
            this.propertyContentHeader = propertyContentHeader;
            this.changePropertyAction = changePropertyAction;
            this.changeRoomAction = changeRoomAction;
            this.naturalKey = naturalKey;
            this.fallbackErrorCard = fallbackErrorCard;
            this.relativeChangePropertyLink = relativeChangePropertyLink;
            this.relativeChangeRoomLink = relativeChangeRoomLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ChangePropertyAction getChangePropertyAction() {
            return this.changePropertyAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ChangeRoomAction getChangeRoomAction() {
            return this.changeRoomAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FallbackErrorCard getFallbackErrorCard() {
            return this.fallbackErrorCard;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final NaturalKey1 getNaturalKey() {
            return this.naturalKey;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final PropertyContentHeader getPropertyContentHeader() {
            return this.propertyContentHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIPropertyContentPrimer)) {
                return false;
            }
            OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer = (OnMishopUIPropertyContentPrimer) other;
            return Intrinsics.m123810e(this.propertyContentHeader, onMishopUIPropertyContentPrimer.propertyContentHeader) && Intrinsics.m123810e(this.changePropertyAction, onMishopUIPropertyContentPrimer.changePropertyAction) && Intrinsics.m123810e(this.changeRoomAction, onMishopUIPropertyContentPrimer.changeRoomAction) && Intrinsics.m123810e(this.naturalKey, onMishopUIPropertyContentPrimer.naturalKey) && Intrinsics.m123810e(this.fallbackErrorCard, onMishopUIPropertyContentPrimer.fallbackErrorCard) && Intrinsics.m123810e(this.relativeChangePropertyLink, onMishopUIPropertyContentPrimer.relativeChangePropertyLink) && Intrinsics.m123810e(this.relativeChangeRoomLink, onMishopUIPropertyContentPrimer.relativeChangeRoomLink);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getRelativeChangePropertyLink() {
            return this.relativeChangePropertyLink;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getRelativeChangeRoomLink() {
            return this.relativeChangeRoomLink;
        }

        public int hashCode() {
            return (((((((((((this.propertyContentHeader.hashCode() * 31) + this.changePropertyAction.hashCode()) * 31) + this.changeRoomAction.hashCode()) * 31) + this.naturalKey.hashCode()) * 31) + this.fallbackErrorCard.hashCode()) * 31) + this.relativeChangePropertyLink.hashCode()) * 31) + this.relativeChangeRoomLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIPropertyContentPrimer(propertyContentHeader=" + this.propertyContentHeader + ", changePropertyAction=" + this.changePropertyAction + ", changeRoomAction=" + this.changeRoomAction + ", naturalKey=" + this.naturalKey + ", fallbackErrorCard=" + this.fallbackErrorCard + ", relativeChangePropertyLink=" + this.relativeChangePropertyLink + ", relativeChangeRoomLink=" + this.relativeChangeRoomLink + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$p1;", "", "", "multiItemSessionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$p1, reason: from toString */
    public static final /* data */ class StepIndicatorPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String multiItemSessionId;

        public StepIndicatorPrimer(@NotNull String multiItemSessionId) {
            Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
            this.multiItemSessionId = multiItemSessionId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMultiItemSessionId() {
            return this.multiItemSessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StepIndicatorPrimer) && Intrinsics.m123810e(this.multiItemSessionId, ((StepIndicatorPrimer) other).multiItemSessionId);
        }

        public int hashCode() {
            return this.multiItemSessionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "StepIndicatorPrimer(multiItemSessionId=" + this.multiItemSessionId + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$q;", "", "", "__typename", "Leg/b$j0;", "onMishopUIActivitiesCrossSellPrimer", "<init>", "(Ljava/lang/String;Leg/b$j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$j0;", "()Leg/b$j0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$q, reason: from toString */
    public static final /* data */ class CrossSellProductPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIActivitiesCrossSellPrimer onMishopUIActivitiesCrossSellPrimer;

        public CrossSellProductPrimer(@NotNull String __typename, OnMishopUIActivitiesCrossSellPrimer onMishopUIActivitiesCrossSellPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIActivitiesCrossSellPrimer = onMishopUIActivitiesCrossSellPrimer;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIActivitiesCrossSellPrimer getOnMishopUIActivitiesCrossSellPrimer() {
            return this.onMishopUIActivitiesCrossSellPrimer;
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
            if (!(other instanceof CrossSellProductPrimer)) {
                return false;
            }
            CrossSellProductPrimer crossSellProductPrimer = (CrossSellProductPrimer) other;
            return Intrinsics.m123810e(this.__typename, crossSellProductPrimer.__typename) && Intrinsics.m123810e(this.onMishopUIActivitiesCrossSellPrimer, crossSellProductPrimer.onMishopUIActivitiesCrossSellPrimer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIActivitiesCrossSellPrimer onMishopUIActivitiesCrossSellPrimer = this.onMishopUIActivitiesCrossSellPrimer;
            return iHashCode + (onMishopUIActivitiesCrossSellPrimer == null ? 0 : onMishopUIActivitiesCrossSellPrimer.hashCode());
        }

        @NotNull
        public String toString() {
            return "CrossSellProductPrimer(__typename=" + this.__typename + ", onMishopUIActivitiesCrossSellPrimer=" + this.onMishopUIActivitiesCrossSellPrimer + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$q0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$q0, reason: from toString */
    public static final /* data */ class OnMishopUIText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnMishopUIText(@NotNull String text) {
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
            return (other instanceof OnMishopUIText) && Intrinsics.m123810e(this.text, ((OnMishopUIText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIText(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$q1;", "", "", "__typename", "Lzj/m3;", "money", "<init>", "(Ljava/lang/String;Lzj/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m3;", "()Lzj/m3;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$q1, reason: from toString */
    public static final /* data */ class TotalPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Money money;

        public TotalPrice(@NotNull String __typename, @NotNull Money money) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(money, "money");
            this.__typename = __typename;
            this.money = money;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Money getMoney() {
            return this.money;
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
            if (!(other instanceof TotalPrice)) {
                return false;
            }
            TotalPrice totalPrice = (TotalPrice) other;
            return Intrinsics.m123810e(this.__typename, totalPrice.__typename) && Intrinsics.m123810e(this.money, totalPrice.money);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.money.hashCode();
        }

        @NotNull
        public String toString() {
            return "TotalPrice(__typename=" + this.__typename + ", money=" + this.money + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Leg/b$r;", "Lma/y0$a;", "Leg/b$n1;", "shoppingPathPrimers", "<init>", "(Leg/b$n1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Leg/b$n1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Leg/b$n1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$r, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingPathPrimers shoppingPathPrimers;

        public Data(@NotNull ShoppingPathPrimers shoppingPathPrimers) {
            Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
            this.shoppingPathPrimers = shoppingPathPrimers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingPathPrimers getShoppingPathPrimers() {
            return this.shoppingPathPrimers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.shoppingPathPrimers, ((Data) other).shoppingPathPrimers);
        }

        public int hashCode() {
            return this.shoppingPathPrimers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(shoppingPathPrimers=" + this.shoppingPathPrimers + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/b$r0;", "", "Leg/b$l1;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Leg/b$l1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$l1;", "()Leg/b$l1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$r0, reason: from toString */
    public static final /* data */ class OnMultiItemShoppingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext3 shoppingContext;

        public OnMultiItemShoppingAction(@NotNull ShoppingContext3 shoppingContext) {
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext3 getShoppingContext() {
            return this.shoppingContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMultiItemShoppingAction) && Intrinsics.m123810e(this.shoppingContext, ((OnMultiItemShoppingAction) other).shoppingContext);
        }

        public int hashCode() {
            return this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMultiItemShoppingAction(shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Leg/b$r1;", "", "", "", "ages", "count", "Lmd0/fp3;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "<init>", "(Ljava/util/List;ILmd0/fp3;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/fp3;", "()Lmd0/fp3;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$r1, reason: from toString */
    public static final /* data */ class TravelerDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Integer> ages;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int count;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final fp3 travelerType;

        public TravelerDetail(List<Integer> list, int i14, @NotNull fp3 travelerType) {
            Intrinsics.checkNotNullParameter(travelerType, "travelerType");
            this.ages = list;
            this.count = i14;
            this.travelerType = travelerType;
        }

        /* renamed from: a */
        public final List<Integer> m73241a() {
            return this.ages;
        }

        /* renamed from: b, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final fp3 getTravelerType() {
            return this.travelerType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelerDetail)) {
                return false;
            }
            TravelerDetail travelerDetail = (TravelerDetail) other;
            return Intrinsics.m123810e(this.ages, travelerDetail.ages) && this.count == travelerDetail.count && this.travelerType == travelerDetail.travelerType;
        }

        public int hashCode() {
            List<Integer> list = this.ages;
            return ((((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.travelerType.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelerDetail(ages=" + this.ages + ", count=" + this.count + ", travelerType=" + this.travelerType + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$s;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$s, reason: from toString */
    public static final /* data */ class DepartureDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public DepartureDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof DepartureDate)) {
                return false;
            }
            DepartureDate departureDate = (DepartureDate) other;
            return Intrinsics.m123810e(this.__typename, departureDate.__typename) && Intrinsics.m123810e(this.date, departureDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "DepartureDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/b$s0;", "", "Leg/b$x0;", "primers", "<init>", "(Leg/b$x0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$x0;", "()Leg/b$x0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$s0, reason: from toString */
    public static final /* data */ class OnShoppingPathPrimersQuery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primers primers;

        public OnShoppingPathPrimersQuery(@NotNull Primers primers) {
            Intrinsics.checkNotNullParameter(primers, "primers");
            this.primers = primers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primers getPrimers() {
            return this.primers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnShoppingPathPrimersQuery) && Intrinsics.m123810e(this.primers, ((OnShoppingPathPrimersQuery) other).primers);
        }

        public int hashCode() {
            return this.primers.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingPathPrimersQuery(primers=" + this.primers + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$s1;", "", "", "adults", "", "childAges", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$s1, reason: from toString */
    public static final /* data */ class Travelers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int adults;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> childAges;

        public Travelers(int i14, @NotNull List<Integer> childAges) {
            Intrinsics.checkNotNullParameter(childAges, "childAges");
            this.adults = i14;
            this.childAges = childAges;
        }

        /* renamed from: a, reason: from getter */
        public final int getAdults() {
            return this.adults;
        }

        @NotNull
        /* renamed from: b */
        public final List<Integer> m73248b() {
            return this.childAges;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Travelers)) {
                return false;
            }
            Travelers travelers = (Travelers) other;
            return this.adults == travelers.adults && Intrinsics.m123810e(this.childAges, travelers.childAges);
        }

        public int hashCode() {
            return (Integer.hashCode(this.adults) * 31) + this.childAges.hashCode();
        }

        @NotNull
        public String toString() {
            return "Travelers(adults=" + this.adults + ", childAges=" + this.childAges + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Leg/b$t;", "", "", "Leg/b$r1;", "travelerDetails", "Leg/b$e0;", "journeyCriteria", "Lmd0/ud1;", "tripType", "<init>", "(Ljava/util/List;Ljava/util/List;Lmd0/ud1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ud1;", "()Lmd0/ud1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$t, reason: from toString */
    public static final /* data */ class DetailsCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TravelerDetail> travelerDetails;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<JourneyCriterium> journeyCriteria;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ud1 tripType;

        public DetailsCriteria(@NotNull List<TravelerDetail> travelerDetails, @NotNull List<JourneyCriterium> journeyCriteria, @NotNull ud1 tripType) {
            Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
            Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
            Intrinsics.checkNotNullParameter(tripType, "tripType");
            this.travelerDetails = travelerDetails;
            this.journeyCriteria = journeyCriteria;
            this.tripType = tripType;
        }

        @NotNull
        /* renamed from: a */
        public final List<JourneyCriterium> m73249a() {
            return this.journeyCriteria;
        }

        @NotNull
        /* renamed from: b */
        public final List<TravelerDetail> m73250b() {
            return this.travelerDetails;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ud1 getTripType() {
            return this.tripType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsCriteria)) {
                return false;
            }
            DetailsCriteria detailsCriteria = (DetailsCriteria) other;
            return Intrinsics.m123810e(this.travelerDetails, detailsCriteria.travelerDetails) && Intrinsics.m123810e(this.journeyCriteria, detailsCriteria.journeyCriteria) && this.tripType == detailsCriteria.tripType;
        }

        public int hashCode() {
            return (((this.travelerDetails.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31) + this.tripType.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsCriteria(travelerDetails=" + this.travelerDetails + ", journeyCriteria=" + this.journeyCriteria + ", tripType=" + this.tripType + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Leg/b$t0;", "", "", "Leg/b$i1;", "shoppedProducts", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$t0, reason: from toString */
    public static final /* data */ class PricingDetailsPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ShoppedProduct> shoppedProducts;

        public PricingDetailsPrimer(@NotNull List<ShoppedProduct> shoppedProducts) {
            Intrinsics.checkNotNullParameter(shoppedProducts, "shoppedProducts");
            this.shoppedProducts = shoppedProducts;
        }

        @NotNull
        /* renamed from: a */
        public final List<ShoppedProduct> m73252a() {
            return this.shoppedProducts;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PricingDetailsPrimer) && Intrinsics.m123810e(this.shoppedProducts, ((PricingDetailsPrimer) other).shoppedProducts);
        }

        public int hashCode() {
            return this.shoppedProducts.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingDetailsPrimer(shoppedProducts=" + this.shoppedProducts + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$t1;", "", "", "encodedItemId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$t1, reason: from toString */
    public static final /* data */ class TripSaveItemPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String encodedItemId;

        public TripSaveItemPrimer(@NotNull String encodedItemId) {
            Intrinsics.checkNotNullParameter(encodedItemId, "encodedItemId");
            this.encodedItemId = encodedItemId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEncodedItemId() {
            return this.encodedItemId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripSaveItemPrimer) && Intrinsics.m123810e(this.encodedItemId, ((TripSaveItemPrimer) other).encodedItemId);
        }

        public int hashCode() {
            return this.encodedItemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripSaveItemPrimer(encodedItemId=" + this.encodedItemId + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Leg/b$u;", "", "", "Leg/b$m;", "content", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$u, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> content;

        public Error(@NotNull List<Content> content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        @NotNull
        /* renamed from: a */
        public final List<Content> m73254a() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m123810e(this.content, ((Error) other).content);
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(content=" + this.content + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$u0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$u0, reason: from toString */
    public static final /* data */ class Primary1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Primary1(@NotNull String text) {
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
            return (other instanceof Primary1) && Intrinsics.m123810e(this.text, ((Primary1) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary1(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$v;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$v, reason: from toString */
    public static final /* data */ class ErrorAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ErrorAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ErrorAnalytics)) {
                return false;
            }
            ErrorAnalytics errorAnalytics = (ErrorAnalytics) other;
            return Intrinsics.m123810e(this.__typename, errorAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, errorAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$v0;", "", "", "__typename", "Leg/b$n0;", "onMishopUIHeaderText", "<init>", "(Ljava/lang/String;Leg/b$n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/b$n0;", "()Leg/b$n0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$v0, reason: from toString */
    public static final /* data */ class Primary2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMishopUIHeaderText1 onMishopUIHeaderText;

        public Primary2(@NotNull String __typename, @NotNull OnMishopUIHeaderText1 onMishopUIHeaderText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMishopUIHeaderText, "onMishopUIHeaderText");
            this.__typename = __typename;
            this.onMishopUIHeaderText = onMishopUIHeaderText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMishopUIHeaderText1 getOnMishopUIHeaderText() {
            return this.onMishopUIHeaderText;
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
            if (!(other instanceof Primary2)) {
                return false;
            }
            Primary2 primary2 = (Primary2) other;
            return Intrinsics.m123810e(this.__typename, primary2.__typename) && Intrinsics.m123810e(this.onMishopUIHeaderText, primary2.onMishopUIHeaderText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMishopUIHeaderText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary2(__typename=" + this.__typename + ", onMishopUIHeaderText=" + this.onMishopUIHeaderText + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$w;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$w, reason: from toString */
    public static final /* data */ class ErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public ErrorMessage(@NotNull String text) {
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
            return (other instanceof ErrorMessage) && Intrinsics.m123810e(this.text, ((ErrorMessage) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorMessage(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/b$w0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$w0, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Primary(@NotNull String text) {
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
            return (other instanceof Primary) && Intrinsics.m123810e(this.text, ((Primary) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(text=" + this.text + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$x;", "", "", "__typename", "Lxw/c;", "fallbackErrorFragment", "<init>", "(Ljava/lang/String;Lxw/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/c;", "()Lxw/c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$x, reason: from toString */
    public static final /* data */ class FallbackError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FallbackErrorFragment fallbackErrorFragment;

        public FallbackError(@NotNull String __typename, @NotNull FallbackErrorFragment fallbackErrorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fallbackErrorFragment, "fallbackErrorFragment");
            this.__typename = __typename;
            this.fallbackErrorFragment = fallbackErrorFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FallbackErrorFragment getFallbackErrorFragment() {
            return this.fallbackErrorFragment;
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
            if (!(other instanceof FallbackError)) {
                return false;
            }
            FallbackError fallbackError = (FallbackError) other;
            return Intrinsics.m123810e(this.__typename, fallbackError.__typename) && Intrinsics.m123810e(this.fallbackErrorFragment, fallbackError.fallbackErrorFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fallbackErrorFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FallbackError(__typename=" + this.__typename + ", fallbackErrorFragment=" + this.fallbackErrorFragment + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b\u001e\u00102R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105¨\u00066"}, m122960d2 = {"Leg/b$x0;", "", "Leg/b$y0;", "productContentPrimer", "Leg/b$p;", "crossSellPrimer", "Leg/b$t0;", "pricingDetailsPrimer", "Leg/b$u;", "error", "Leg/b$o1;", "state", "Leg/b$p1;", "stepIndicatorPrimer", "Leg/b$j;", "checkoutButtonPrimer", "Leg/b$t1;", "tripSaveItemPrimer", "<init>", "(Leg/b$y0;Leg/b$p;Leg/b$t0;Leg/b$u;Leg/b$o1;Leg/b$p1;Leg/b$j;Leg/b$t1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/b$y0;", "e", "()Leg/b$y0;", "b", "Leg/b$p;", "()Leg/b$p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/b$t0;", "d", "()Leg/b$t0;", "Leg/b$u;", "()Leg/b$u;", "Leg/b$o1;", PhoneLaunchActivity.TAG, "()Leg/b$o1;", "Leg/b$p1;", "g", "()Leg/b$p1;", "Leg/b$j;", "()Leg/b$j;", "h", "Leg/b$t1;", "()Leg/b$t1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$x0, reason: from toString */
    public static final /* data */ class Primers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ProductContentPrimer productContentPrimer;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CrossSellPrimer crossSellPrimer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PricingDetailsPrimer pricingDetailsPrimer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Error error;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final State state;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final StepIndicatorPrimer stepIndicatorPrimer;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final CheckoutButtonPrimer checkoutButtonPrimer;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final TripSaveItemPrimer tripSaveItemPrimer;

        public Primers(ProductContentPrimer productContentPrimer, CrossSellPrimer crossSellPrimer, PricingDetailsPrimer pricingDetailsPrimer, Error error, State state, StepIndicatorPrimer stepIndicatorPrimer, CheckoutButtonPrimer checkoutButtonPrimer, TripSaveItemPrimer tripSaveItemPrimer) {
            this.productContentPrimer = productContentPrimer;
            this.crossSellPrimer = crossSellPrimer;
            this.pricingDetailsPrimer = pricingDetailsPrimer;
            this.error = error;
            this.state = state;
            this.stepIndicatorPrimer = stepIndicatorPrimer;
            this.checkoutButtonPrimer = checkoutButtonPrimer;
            this.tripSaveItemPrimer = tripSaveItemPrimer;
        }

        /* renamed from: a, reason: from getter */
        public final CheckoutButtonPrimer getCheckoutButtonPrimer() {
            return this.checkoutButtonPrimer;
        }

        /* renamed from: b, reason: from getter */
        public final CrossSellPrimer getCrossSellPrimer() {
            return this.crossSellPrimer;
        }

        /* renamed from: c, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        /* renamed from: d, reason: from getter */
        public final PricingDetailsPrimer getPricingDetailsPrimer() {
            return this.pricingDetailsPrimer;
        }

        /* renamed from: e, reason: from getter */
        public final ProductContentPrimer getProductContentPrimer() {
            return this.productContentPrimer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primers)) {
                return false;
            }
            Primers primers = (Primers) other;
            return Intrinsics.m123810e(this.productContentPrimer, primers.productContentPrimer) && Intrinsics.m123810e(this.crossSellPrimer, primers.crossSellPrimer) && Intrinsics.m123810e(this.pricingDetailsPrimer, primers.pricingDetailsPrimer) && Intrinsics.m123810e(this.error, primers.error) && Intrinsics.m123810e(this.state, primers.state) && Intrinsics.m123810e(this.stepIndicatorPrimer, primers.stepIndicatorPrimer) && Intrinsics.m123810e(this.checkoutButtonPrimer, primers.checkoutButtonPrimer) && Intrinsics.m123810e(this.tripSaveItemPrimer, primers.tripSaveItemPrimer);
        }

        /* renamed from: f, reason: from getter */
        public final State getState() {
            return this.state;
        }

        /* renamed from: g, reason: from getter */
        public final StepIndicatorPrimer getStepIndicatorPrimer() {
            return this.stepIndicatorPrimer;
        }

        /* renamed from: h, reason: from getter */
        public final TripSaveItemPrimer getTripSaveItemPrimer() {
            return this.tripSaveItemPrimer;
        }

        public int hashCode() {
            ProductContentPrimer productContentPrimer = this.productContentPrimer;
            int iHashCode = (productContentPrimer == null ? 0 : productContentPrimer.hashCode()) * 31;
            CrossSellPrimer crossSellPrimer = this.crossSellPrimer;
            int iHashCode2 = (iHashCode + (crossSellPrimer == null ? 0 : crossSellPrimer.hashCode())) * 31;
            PricingDetailsPrimer pricingDetailsPrimer = this.pricingDetailsPrimer;
            int iHashCode3 = (iHashCode2 + (pricingDetailsPrimer == null ? 0 : pricingDetailsPrimer.hashCode())) * 31;
            Error error = this.error;
            int iHashCode4 = (iHashCode3 + (error == null ? 0 : error.hashCode())) * 31;
            State state = this.state;
            int iHashCode5 = (iHashCode4 + (state == null ? 0 : state.hashCode())) * 31;
            StepIndicatorPrimer stepIndicatorPrimer = this.stepIndicatorPrimer;
            int iHashCode6 = (iHashCode5 + (stepIndicatorPrimer == null ? 0 : stepIndicatorPrimer.hashCode())) * 31;
            CheckoutButtonPrimer checkoutButtonPrimer = this.checkoutButtonPrimer;
            int iHashCode7 = (iHashCode6 + (checkoutButtonPrimer == null ? 0 : checkoutButtonPrimer.hashCode())) * 31;
            TripSaveItemPrimer tripSaveItemPrimer = this.tripSaveItemPrimer;
            return iHashCode7 + (tripSaveItemPrimer != null ? tripSaveItemPrimer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Primers(productContentPrimer=" + this.productContentPrimer + ", crossSellPrimer=" + this.crossSellPrimer + ", pricingDetailsPrimer=" + this.pricingDetailsPrimer + ", error=" + this.error + ", state=" + this.state + ", stepIndicatorPrimer=" + this.stepIndicatorPrimer + ", checkoutButtonPrimer=" + this.checkoutButtonPrimer + ", tripSaveItemPrimer=" + this.tripSaveItemPrimer + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$y;", "", "", "__typename", "Lxw/c;", "fallbackErrorFragment", "<init>", "(Ljava/lang/String;Lxw/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/c;", "()Lxw/c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$y, reason: from toString */
    public static final /* data */ class FallbackErrorCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FallbackErrorFragment fallbackErrorFragment;

        public FallbackErrorCard(@NotNull String __typename, @NotNull FallbackErrorFragment fallbackErrorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fallbackErrorFragment, "fallbackErrorFragment");
            this.__typename = __typename;
            this.fallbackErrorFragment = fallbackErrorFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FallbackErrorFragment getFallbackErrorFragment() {
            return this.fallbackErrorFragment;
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
            if (!(other instanceof FallbackErrorCard)) {
                return false;
            }
            FallbackErrorCard fallbackErrorCard = (FallbackErrorCard) other;
            return Intrinsics.m123810e(this.__typename, fallbackErrorCard.__typename) && Intrinsics.m123810e(this.fallbackErrorFragment, fallbackErrorCard.fallbackErrorFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fallbackErrorFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FallbackErrorCard(__typename=" + this.__typename + ", fallbackErrorFragment=" + this.fallbackErrorFragment + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Leg/b$y0;", "", "", "Leg/b$o;", "contentPrimers", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$y0, reason: from toString */
    public static final /* data */ class ProductContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ContentPrimer> contentPrimers;

        public ProductContentPrimer(@NotNull List<ContentPrimer> contentPrimers) {
            Intrinsics.checkNotNullParameter(contentPrimers, "contentPrimers");
            this.contentPrimers = contentPrimers;
        }

        @NotNull
        /* renamed from: a */
        public final List<ContentPrimer> m73274a() {
            return this.contentPrimers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductContentPrimer) && Intrinsics.m123810e(this.contentPrimers, ((ProductContentPrimer) other).contentPrimers);
        }

        public int hashCode() {
            return this.contentPrimers.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductContentPrimer(contentPrimers=" + this.contentPrimers + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/b$z;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$z, reason: from toString */
    public static final /* data */ class Flight1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public Flight1(@NotNull String __typename, @NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof Flight1)) {
                return false;
            }
            Flight1 flight1 = (Flight1) other;
            return Intrinsics.m123810e(this.__typename, flight1.__typename) && Intrinsics.m123810e(this.flightNaturalKey, flight1.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight1(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: AndroidPackagesShoppingPathPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Leg/b$z0;", "", "", "Leg/b$z;", "flights", "Leg/b$b1;", "properties", "Leg/b$b0;", "groundTransfers", "Leg/b$d;", "activities", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.b$z0, reason: from toString */
    public static final /* data */ class Products1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Flight1> flights;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Property1> properties;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<GroundTransfer1> groundTransfers;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<Activity1> activities;

        public Products1(List<Flight1> list, List<Property1> list2, List<GroundTransfer1> list3, List<Activity1> list4) {
            this.flights = list;
            this.properties = list2;
            this.groundTransfers = list3;
            this.activities = list4;
        }

        /* renamed from: a */
        public final List<Activity1> m73277a() {
            return this.activities;
        }

        /* renamed from: b */
        public final List<Flight1> m73278b() {
            return this.flights;
        }

        /* renamed from: c */
        public final List<GroundTransfer1> m73279c() {
            return this.groundTransfers;
        }

        /* renamed from: d */
        public final List<Property1> m73280d() {
            return this.properties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Products1)) {
                return false;
            }
            Products1 products1 = (Products1) other;
            return Intrinsics.m123810e(this.flights, products1.flights) && Intrinsics.m123810e(this.properties, products1.properties) && Intrinsics.m123810e(this.groundTransfers, products1.groundTransfers) && Intrinsics.m123810e(this.activities, products1.activities);
        }

        public int hashCode() {
            List<Flight1> list = this.flights;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Property1> list2 = this.properties;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<GroundTransfer1> list3 = this.groundTransfers;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<Activity1> list4 = this.activities;
            return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Products1(flights=" + this.flights + ", properties=" + this.properties + ", groundTransfers=" + this.groundTransfers + ", activities=" + this.activities + ")";
        }
    }

    public AndroidPackagesShoppingPathPrimersQuery(@NotNull ContextInput context, @NotNull String multiItemSessionId, @NotNull String multiItemPriceToken) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        this.context = context;
        this.multiItemSessionId = multiItemSessionId;
        this.multiItemPriceToken = multiItemPriceToken;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C27153l0.f99490a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMultiItemSessionId() {
        return this.multiItemSessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m73196a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPackagesShoppingPathPrimersQuery)) {
            return false;
        }
        AndroidPackagesShoppingPathPrimersQuery androidPackagesShoppingPathPrimersQuery = (AndroidPackagesShoppingPathPrimersQuery) other;
        return Intrinsics.m123810e(this.context, androidPackagesShoppingPathPrimersQuery.context) && Intrinsics.m123810e(this.multiItemSessionId, androidPackagesShoppingPathPrimersQuery.multiItemSessionId) && Intrinsics.m123810e(this.multiItemPriceToken, androidPackagesShoppingPathPrimersQuery.multiItemPriceToken);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.multiItemSessionId.hashCode()) * 31) + this.multiItemPriceToken.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "8fdeef0d86de9de32504cd2a52584706be27508c299f530e12e1ba9652c54509";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidPackagesShoppingPathPrimers";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C34207b.f129950a.m101925a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C27170o2.f99523a.m80592a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPackagesShoppingPathPrimersQuery(context=" + this.context + ", multiItemSessionId=" + this.multiItemSessionId + ", multiItemPriceToken=" + this.multiItemPriceToken + ")";
    }
}
