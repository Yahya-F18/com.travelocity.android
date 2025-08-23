package p579rl;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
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
import md0.CarDetailContextInput;
import md0.CarsDomainRequestContextInput;
import md0.ContextInput;
import md0.EnumC52003zu;
import md0.r04;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p674vl.C78014a;
import p813zj.DirectFeedbackCallToAction;
import qa.InterfaceC62145g;
import sl.C69145s;
import sl.C69190z2;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarAnalytics;
import tl.CarBreakupComponent;
import tl.CarBreakupLineItem;
import tl.CarDetailMessagingCard;
import tl.CarOfferBadge;
import tl.CarPhrase;
import tl.CarPickupRequirementDetailsForSupplier;
import tl.CarPriceInfo;
import tl.CarRentalLocationDetail;
import tl.CarShareFeedbackAction;
import tl.DetailFeature;
import tl.DetailMoney;
import tl.PickUpInstructions;

/* compiled from: CarDetailQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\br\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:~23456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[1\\(]^_`a,bc*defghijklmnopqrstuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b,\u00100¨\u0006\u0096\u0001"}, m122960d2 = {"Lrl/a;", "Lma/y0;", "Lrl/a$t;", "Lmd0/u40;", "context", "Lmd0/ov;", "carDetailContext", "Lma/w0;", "Lmd0/az;", "carsDomainRequestContext", "<init>", "(Lmd0/u40;Lmd0/ov;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Lmd0/ov;", "()Lmd0/ov;", "Lma/w0;", "()Lma/w0;", "d", "t", "m", "i2", "y", "x", "a0", "u2", "g2", "h2", "g", "f2", "i0", "p2", "s0", "b0", "u", "g0", "j1", "f0", "v1", "k2", "d0", "x2", "v0", "h", "j0", "m0", "y2", "t0", "b2", "o1", "e0", "p1", "r1", "q1", "t2", "s2", "z1", "n0", "z0", "y0", "o0", "i", "e", "w0", "x0", PhoneLaunchActivity.TAG, "j2", "l1", "n1", "j", "w1", "p", "q", "k", "o2", "e1", "h1", "x1", "y1", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "u1", "r2", "s1", "g1", "a2", "t1", "m1", "p0", "k0", "l0", "c0", "n", "e2", "m2", "f1", "w2", "v2", "o", "i1", Defaults.ABLY_VERSION_PARAM, "k1", "c1", "n2", "a1", "h0", "b1", "q0", "l2", "z2", "w", "u0", "s", "q2", "r0", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "c2", "z", "l", "r", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rl.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarDetailQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f262985e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CarDetailContextInput carDetailContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CarsDomainRequestContextInput> carsDomainRequestContext;

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001b\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b$\u0010\u0010¨\u0006%"}, m122960d2 = {"Lrl/a$a;", "", "", "id", "name", AppsFlyerConstants.PRICE, "pricePeriod", "Lmd0/zu;", "selectionState", "Lrl/a$e;", "analytics", Constants.HOTEL_FILTER_ACCESSIBILITY, "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/zu;Lrl/a$e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "e", PhoneLaunchActivity.TAG, "Lmd0/zu;", "g", "()Lmd0/zu;", "Lrl/a$e;", "()Lrl/a$e;", "h", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$a, reason: from toString */
    public static final /* data */ class Accessory {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String price;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String pricePeriod;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC52003zu selectionState;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics2 analytics;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String token;

        public Accessory(@NotNull String id4, @NotNull String name, String str, String str2, @NotNull EnumC52003zu selectionState, @NotNull Analytics2 analytics, @NotNull String accessibility, String str3) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(selectionState, "selectionState");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            this.id = id4;
            this.name = name;
            this.price = str;
            this.pricePeriod = str2;
            this.selectionState = selectionState;
            this.analytics = analytics;
            this.accessibility = accessibility;
            this.token = str3;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics2 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: e, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accessory)) {
                return false;
            }
            Accessory accessory = (Accessory) other;
            return Intrinsics.m123810e(this.id, accessory.id) && Intrinsics.m123810e(this.name, accessory.name) && Intrinsics.m123810e(this.price, accessory.price) && Intrinsics.m123810e(this.pricePeriod, accessory.pricePeriod) && this.selectionState == accessory.selectionState && Intrinsics.m123810e(this.analytics, accessory.analytics) && Intrinsics.m123810e(this.accessibility, accessory.accessibility) && Intrinsics.m123810e(this.token, accessory.token);
        }

        /* renamed from: f, reason: from getter */
        public final String getPricePeriod() {
            return this.pricePeriod;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final EnumC52003zu getSelectionState() {
            return this.selectionState;
        }

        /* renamed from: h, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
            String str = this.price;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.pricePeriod;
            int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectionState.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.accessibility.hashCode()) * 31;
            String str3 = this.token;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Accessory(id=" + this.id + ", name=" + this.name + ", price=" + this.price + ", pricePeriod=" + this.pricePeriod + ", selectionState=" + this.selectionState + ", analytics=" + this.analytics + ", accessibility=" + this.accessibility + ", token=" + this.token + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$a0;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$a0, reason: from toString */
    public static final /* data */ class DisclaimerLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public DisclaimerLink(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof DisclaimerLink)) {
                return false;
            }
            DisclaimerLink disclaimerLink = (DisclaimerLink) other;
            return Intrinsics.m123810e(this.__typename, disclaimerLink.__typename) && Intrinsics.m123810e(this.carActionableItem, disclaimerLink.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisclaimerLink(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$a1;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$a1, reason: from toString */
    public static final /* data */ class Info1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public Info1(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof Info1)) {
                return false;
            }
            Info1 info1 = (Info1) other;
            return Intrinsics.m123810e(this.__typename, info1.__typename) && Intrinsics.m123810e(this.carPhrase, info1.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Info1(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$a2;", "", "", "additionalInfo", "Lrl/a$t1;", AppsFlyerConstants.PRICE, "<init>", "(Ljava/lang/String;Lrl/a$t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrl/a$t1;", "()Lrl/a$t1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$a2, reason: from toString */
    public static final /* data */ class Reference {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String additionalInfo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Price2 price;

        public Reference(String str, @NotNull Price2 price) {
            Intrinsics.checkNotNullParameter(price, "price");
            this.additionalInfo = str;
            this.price = price;
        }

        /* renamed from: a, reason: from getter */
        public final String getAdditionalInfo() {
            return this.additionalInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Price2 getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reference)) {
                return false;
            }
            Reference reference = (Reference) other;
            return Intrinsics.m123810e(this.additionalInfo, reference.additionalInfo) && Intrinsics.m123810e(this.price, reference.price);
        }

        public int hashCode() {
            String str = this.additionalInfo;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.price.hashCode();
        }

        @NotNull
        public String toString() {
            return "Reference(additionalInfo=" + this.additionalInfo + ", price=" + this.price + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$b;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$b, reason: from toString */
    public static final /* data */ class ActionableConfidenceMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public ActionableConfidenceMessage(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof ActionableConfidenceMessage)) {
                return false;
            }
            ActionableConfidenceMessage actionableConfidenceMessage = (ActionableConfidenceMessage) other;
            return Intrinsics.m123810e(this.__typename, actionableConfidenceMessage.__typename) && Intrinsics.m123810e(this.carPhrase, actionableConfidenceMessage.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionableConfidenceMessage(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$b0;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$b0, reason: from toString */
    public static final /* data */ class DisclaimerTitleAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public DisclaimerTitleAction(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof DisclaimerTitleAction)) {
                return false;
            }
            DisclaimerTitleAction disclaimerTitleAction = (DisclaimerTitleAction) other;
            return Intrinsics.m123810e(this.__typename, disclaimerTitleAction.__typename) && Intrinsics.m123810e(this.carActionableItem, disclaimerTitleAction.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisclaimerTitleAction(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lrl/a$b1;", "", "Lrl/a$q0;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lrl/a$q0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$q0;", "()Lrl/a$q0;", "b", "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$b1, reason: from toString */
    public static final /* data */ class Info2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon4 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Info2(@NotNull Icon4 icon, @NotNull String text) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon4 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info2)) {
                return false;
            }
            Info2 info2 = (Info2) other;
            return Intrinsics.m123810e(this.icon, info2.icon) && Intrinsics.m123810e(this.text, info2.text);
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Info2(icon=" + this.icon + ", text=" + this.text + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b!\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b'\u0010+R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b$\u0010-¨\u0006."}, m122960d2 = {"Lrl/a$b2;", "", "", "title", "", "isLocationDataMerged", "Lrl/a$o1;", "pickUpLocation", "Lrl/a$e0;", "dropOffLocation", "Lrl/a$p1;", "pickUpLocationInstructions", "Lrl/a$r1;", "pickupRequirementDetailsForSupplier", "Lrl/a$q1;", "pickupRequirement", "<init>", "(Ljava/lang/String;ZLrl/a$o1;Lrl/a$e0;Lrl/a$p1;Lrl/a$r1;Lrl/a$q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Z", "g", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/a$o1;", "()Lrl/a$o1;", "d", "Lrl/a$e0;", "()Lrl/a$e0;", "e", "Lrl/a$p1;", "()Lrl/a$p1;", "Lrl/a$r1;", "()Lrl/a$r1;", "Lrl/a$q1;", "()Lrl/a$q1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$b2, reason: from toString */
    public static final /* data */ class RentalLocations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isLocationDataMerged;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PickUpLocation pickUpLocation;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DropOffLocation dropOffLocation;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PickUpLocationInstructions pickUpLocationInstructions;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final PickupRequirement pickupRequirement;

        public RentalLocations(@NotNull String title, boolean z14, @NotNull PickUpLocation pickUpLocation, @NotNull DropOffLocation dropOffLocation, PickUpLocationInstructions pickUpLocationInstructions, PickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier, PickupRequirement pickupRequirement) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
            Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
            this.title = title;
            this.isLocationDataMerged = z14;
            this.pickUpLocation = pickUpLocation;
            this.dropOffLocation = dropOffLocation;
            this.pickUpLocationInstructions = pickUpLocationInstructions;
            this.pickupRequirementDetailsForSupplier = pickupRequirementDetailsForSupplier;
            this.pickupRequirement = pickupRequirement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DropOffLocation getDropOffLocation() {
            return this.dropOffLocation;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PickUpLocation getPickUpLocation() {
            return this.pickUpLocation;
        }

        /* renamed from: c, reason: from getter */
        public final PickUpLocationInstructions getPickUpLocationInstructions() {
            return this.pickUpLocationInstructions;
        }

        /* renamed from: d, reason: from getter */
        public final PickupRequirement getPickupRequirement() {
            return this.pickupRequirement;
        }

        /* renamed from: e, reason: from getter */
        public final PickupRequirementDetailsForSupplier getPickupRequirementDetailsForSupplier() {
            return this.pickupRequirementDetailsForSupplier;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RentalLocations)) {
                return false;
            }
            RentalLocations rentalLocations = (RentalLocations) other;
            return Intrinsics.m123810e(this.title, rentalLocations.title) && this.isLocationDataMerged == rentalLocations.isLocationDataMerged && Intrinsics.m123810e(this.pickUpLocation, rentalLocations.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocation, rentalLocations.dropOffLocation) && Intrinsics.m123810e(this.pickUpLocationInstructions, rentalLocations.pickUpLocationInstructions) && Intrinsics.m123810e(this.pickupRequirementDetailsForSupplier, rentalLocations.pickupRequirementDetailsForSupplier) && Intrinsics.m123810e(this.pickupRequirement, rentalLocations.pickupRequirement);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsLocationDataMerged() {
            return this.isLocationDataMerged;
        }

        public int hashCode() {
            int iHashCode = ((((((this.title.hashCode() * 31) + Boolean.hashCode(this.isLocationDataMerged)) * 31) + this.pickUpLocation.hashCode()) * 31) + this.dropOffLocation.hashCode()) * 31;
            PickUpLocationInstructions pickUpLocationInstructions = this.pickUpLocationInstructions;
            int iHashCode2 = (iHashCode + (pickUpLocationInstructions == null ? 0 : pickUpLocationInstructions.hashCode())) * 31;
            PickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier = this.pickupRequirementDetailsForSupplier;
            int iHashCode3 = (iHashCode2 + (pickupRequirementDetailsForSupplier == null ? 0 : pickupRequirementDetailsForSupplier.hashCode())) * 31;
            PickupRequirement pickupRequirement = this.pickupRequirement;
            return iHashCode3 + (pickupRequirement != null ? pickupRequirement.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RentalLocations(title=" + this.title + ", isLocationDataMerged=" + this.isLocationDataMerged + ", pickUpLocation=" + this.pickUpLocation + ", dropOffLocation=" + this.dropOffLocation + ", pickUpLocationInstructions=" + this.pickUpLocationInstructions + ", pickupRequirementDetailsForSupplier=" + this.pickupRequirementDetailsForSupplier + ", pickupRequirement=" + this.pickupRequirement + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/a$c;", "", "", "headingText", "", "Lrl/a$j;", "benefits", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$c, reason: from toString */
    public static final /* data */ class AdditionalBenefits {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String headingText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Benefit> benefits;

        public AdditionalBenefits(@NotNull String headingText, @NotNull List<Benefit> benefits) {
            Intrinsics.checkNotNullParameter(headingText, "headingText");
            Intrinsics.checkNotNullParameter(benefits, "benefits");
            this.headingText = headingText;
            this.benefits = benefits;
        }

        @NotNull
        /* renamed from: a */
        public final List<Benefit> m205361a() {
            return this.benefits;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getHeadingText() {
            return this.headingText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdditionalBenefits)) {
                return false;
            }
            AdditionalBenefits additionalBenefits = (AdditionalBenefits) other;
            return Intrinsics.m123810e(this.headingText, additionalBenefits.headingText) && Intrinsics.m123810e(this.benefits, additionalBenefits.benefits);
        }

        public int hashCode() {
            return (this.headingText.hashCode() * 31) + this.benefits.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalBenefits(headingText=" + this.headingText + ", benefits=" + this.benefits + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$c0;", "", "", "__typename", "Ltl/x2;", "carOfferBadge", "<init>", "(Ljava/lang/String;Ltl/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/x2;", "()Ltl/x2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$c0, reason: from toString */
    public static final /* data */ class DiscountBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferBadge carOfferBadge;

        public DiscountBadge(@NotNull String __typename, @NotNull CarOfferBadge carOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferBadge, "carOfferBadge");
            this.__typename = __typename;
            this.carOfferBadge = carOfferBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferBadge getCarOfferBadge() {
            return this.carOfferBadge;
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
            if (!(other instanceof DiscountBadge)) {
                return false;
            }
            DiscountBadge discountBadge = (DiscountBadge) other;
            return Intrinsics.m123810e(this.__typename, discountBadge.__typename) && Intrinsics.m123810e(this.carOfferBadge, discountBadge.carOfferBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "DiscountBadge(__typename=" + this.__typename + ", carOfferBadge=" + this.carOfferBadge + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$c1;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$c1, reason: from toString */
    public static final /* data */ class Info {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public Info(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return Intrinsics.m123810e(this.__typename, info.__typename) && Intrinsics.m123810e(this.carPhrase, info.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Info(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$c2;", "", "", "__typename", "Ltl/u9;", "rentalProtectionCard", "<init>", "(Ljava/lang/String;Ltl/u9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/u9;", "()Ltl/u9;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$c2, reason: from toString */
    public static final /* data */ class RentalProtectionCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.RentalProtectionCard rentalProtectionCard;

        public RentalProtectionCard(@NotNull String __typename, @NotNull tl.RentalProtectionCard rentalProtectionCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rentalProtectionCard, "rentalProtectionCard");
            this.__typename = __typename;
            this.rentalProtectionCard = rentalProtectionCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.RentalProtectionCard getRentalProtectionCard() {
            return this.rentalProtectionCard;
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
            if (!(other instanceof RentalProtectionCard)) {
                return false;
            }
            RentalProtectionCard rentalProtectionCard = (RentalProtectionCard) other;
            return Intrinsics.m123810e(this.__typename, rentalProtectionCard.__typename) && Intrinsics.m123810e(this.rentalProtectionCard, rentalProtectionCard.rentalProtectionCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.rentalProtectionCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "RentalProtectionCard(__typename=" + this.__typename + ", rentalProtectionCard=" + this.rentalProtectionCard + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$d;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$d, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics1.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$d0;", "", "", "__typename", "Ltl/z;", "carDetailMessagingCard", "<init>", "(Ljava/lang/String;Ltl/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/z;", "()Ltl/z;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$d0, reason: from toString */
    public static final /* data */ class DropOffCharge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetailMessagingCard carDetailMessagingCard;

        public DropOffCharge(@NotNull String __typename, @NotNull CarDetailMessagingCard carDetailMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDetailMessagingCard, "carDetailMessagingCard");
            this.__typename = __typename;
            this.carDetailMessagingCard = carDetailMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetailMessagingCard getCarDetailMessagingCard() {
            return this.carDetailMessagingCard;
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
            if (!(other instanceof DropOffCharge)) {
                return false;
            }
            DropOffCharge dropOffCharge = (DropOffCharge) other;
            return Intrinsics.m123810e(this.__typename, dropOffCharge.__typename) && Intrinsics.m123810e(this.carDetailMessagingCard, dropOffCharge.carDetailMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDetailMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffCharge(__typename=" + this.__typename + ", carDetailMessagingCard=" + this.carDetailMessagingCard + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrl/a$d1;", "", "", "__typename", "Lrl/a$u1;", AppsFlyerConstants.PRICE, "Ltl/t4;", "carPriceInfo", "<init>", "(Ljava/lang/String;Lrl/a$u1;Ltl/t4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrl/a$u1;", "()Lrl/a$u1;", "Ltl/t4;", "()Ltl/t4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$d1, reason: from toString */
    public static final /* data */ class Lead {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Price price;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPriceInfo carPriceInfo;

        public Lead(@NotNull String __typename, @NotNull Price price, @NotNull CarPriceInfo carPriceInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(carPriceInfo, "carPriceInfo");
            this.__typename = __typename;
            this.price = price;
            this.carPriceInfo = carPriceInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPriceInfo getCarPriceInfo() {
            return this.carPriceInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Price getPrice() {
            return this.price;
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
            if (!(other instanceof Lead)) {
                return false;
            }
            Lead lead = (Lead) other;
            return Intrinsics.m123810e(this.__typename, lead.__typename) && Intrinsics.m123810e(this.price, lead.price) && Intrinsics.m123810e(this.carPriceInfo, lead.carPriceInfo);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.price.hashCode()) * 31) + this.carPriceInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Lead(__typename=" + this.__typename + ", price=" + this.price + ", carPriceInfo=" + this.carPriceInfo + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/a$d2;", "", "", "title", "", "Lrl/a$c2;", "rentalProtectionCard", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$d2, reason: from toString */
    public static final /* data */ class RentalProtectionInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<RentalProtectionCard> rentalProtectionCard;

        public RentalProtectionInfo(@NotNull String title, @NotNull List<RentalProtectionCard> rentalProtectionCard) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(rentalProtectionCard, "rentalProtectionCard");
            this.title = title;
            this.rentalProtectionCard = rentalProtectionCard;
        }

        @NotNull
        /* renamed from: a */
        public final List<RentalProtectionCard> m205376a() {
            return this.rentalProtectionCard;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RentalProtectionInfo)) {
                return false;
            }
            RentalProtectionInfo rentalProtectionInfo = (RentalProtectionInfo) other;
            return Intrinsics.m123810e(this.title, rentalProtectionInfo.title) && Intrinsics.m123810e(this.rentalProtectionCard, rentalProtectionInfo.rentalProtectionCard);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.rentalProtectionCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "RentalProtectionInfo(title=" + this.title + ", rentalProtectionCard=" + this.rentalProtectionCard + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$e;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$e, reason: from toString */
    public static final /* data */ class Analytics2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics2(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof Analytics2)) {
                return false;
            }
            Analytics2 analytics2 = (Analytics2) other;
            return Intrinsics.m123810e(this.__typename, analytics2.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics2.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics2(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$e0;", "", "", "__typename", "Ltl/w6;", "carRentalLocationDetail", "<init>", "(Ljava/lang/String;Ltl/w6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/w6;", "()Ltl/w6;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$e0, reason: from toString */
    public static final /* data */ class DropOffLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarRentalLocationDetail carRentalLocationDetail;

        public DropOffLocation(@NotNull String __typename, @NotNull CarRentalLocationDetail carRentalLocationDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRentalLocationDetail, "carRentalLocationDetail");
            this.__typename = __typename;
            this.carRentalLocationDetail = carRentalLocationDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarRentalLocationDetail getCarRentalLocationDetail() {
            return this.carRentalLocationDetail;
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
            if (!(other instanceof DropOffLocation)) {
                return false;
            }
            DropOffLocation dropOffLocation = (DropOffLocation) other;
            return Intrinsics.m123810e(this.__typename, dropOffLocation.__typename) && Intrinsics.m123810e(this.carRentalLocationDetail, dropOffLocation.carRentalLocationDetail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRentalLocationDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffLocation(__typename=" + this.__typename + ", carRentalLocationDetail=" + this.carRentalLocationDetail + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$e1;", "", "", "__typename", "Ltl/o;", "carBreakupLineItem", "<init>", "(Ljava/lang/String;Ltl/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/o;", "()Ltl/o;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$e1, reason: from toString */
    public static final /* data */ class LineItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarBreakupLineItem carBreakupLineItem;

        public LineItem(@NotNull String __typename, @NotNull CarBreakupLineItem carBreakupLineItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carBreakupLineItem, "carBreakupLineItem");
            this.__typename = __typename;
            this.carBreakupLineItem = carBreakupLineItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarBreakupLineItem getCarBreakupLineItem() {
            return this.carBreakupLineItem;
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
            if (!(other instanceof LineItem)) {
                return false;
            }
            LineItem lineItem = (LineItem) other;
            return Intrinsics.m123810e(this.__typename, lineItem.__typename) && Intrinsics.m123810e(this.carBreakupLineItem, lineItem.carBreakupLineItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carBreakupLineItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "LineItem(__typename=" + this.__typename + ", carBreakupLineItem=" + this.carBreakupLineItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$e2;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$e2, reason: from toString */
    public static final /* data */ class ReserveAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public ReserveAction(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof ReserveAction)) {
                return false;
            }
            ReserveAction reserveAction = (ReserveAction) other;
            return Intrinsics.m123810e(this.__typename, reserveAction.__typename) && Intrinsics.m123810e(this.carActionableItem, reserveAction.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReserveAction(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$f;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$f, reason: from toString */
    public static final /* data */ class Analytics3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics3(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof Analytics3)) {
                return false;
            }
            Analytics3 analytics3 = (Analytics3) other;
            return Intrinsics.m123810e(this.__typename, analytics3.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics3.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics3(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$f0;", "", "", "__typename", "Ltl/x2;", "carOfferBadge", "<init>", "(Ljava/lang/String;Ltl/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/x2;", "()Ltl/x2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$f0, reason: from toString */
    public static final /* data */ class EarnBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferBadge carOfferBadge;

        public EarnBanner(@NotNull String __typename, @NotNull CarOfferBadge carOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferBadge, "carOfferBadge");
            this.__typename = __typename;
            this.carOfferBadge = carOfferBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferBadge getCarOfferBadge() {
            return this.carOfferBadge;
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
            if (!(other instanceof EarnBanner)) {
                return false;
            }
            EarnBanner earnBanner = (EarnBanner) other;
            return Intrinsics.m123810e(this.__typename, earnBanner.__typename) && Intrinsics.m123810e(this.carOfferBadge, earnBanner.carOfferBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "EarnBanner(__typename=" + this.__typename + ", carOfferBadge=" + this.carOfferBadge + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$f1;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$f1, reason: from toString */
    public static final /* data */ class LoyaltyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public LoyaltyInfo(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof LoyaltyInfo)) {
                return false;
            }
            LoyaltyInfo loyaltyInfo = (LoyaltyInfo) other;
            return Intrinsics.m123810e(this.__typename, loyaltyInfo.__typename) && Intrinsics.m123810e(this.carPhrase, loyaltyInfo.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyInfo(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m122960d2 = {"Lrl/a$f2;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "rentalDuration", "author", "classificationName", "Lrl/a$i0;", "expandButton", "submissionTime", "", "Lrl/a$p2;", "themes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrl/a$i0;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lrl/a$i0;", "()Lrl/a$i0;", "g", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$f2, reason: from toString */
    public static final /* data */ class Review {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String rentalDuration;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String author;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String classificationName;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExpandButton expandButton;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String submissionTime;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List<Theme> themes;

        public Review(@NotNull String text, String str, String str2, @NotNull String classificationName, @NotNull ExpandButton expandButton, @NotNull String submissionTime, List<Theme> list) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(classificationName, "classificationName");
            Intrinsics.checkNotNullParameter(expandButton, "expandButton");
            Intrinsics.checkNotNullParameter(submissionTime, "submissionTime");
            this.text = text;
            this.rentalDuration = str;
            this.author = str2;
            this.classificationName = classificationName;
            this.expandButton = expandButton;
            this.submissionTime = submissionTime;
            this.themes = list;
        }

        /* renamed from: a, reason: from getter */
        public final String getAuthor() {
            return this.author;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getClassificationName() {
            return this.classificationName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ExpandButton getExpandButton() {
            return this.expandButton;
        }

        /* renamed from: d, reason: from getter */
        public final String getRentalDuration() {
            return this.rentalDuration;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getSubmissionTime() {
            return this.submissionTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return Intrinsics.m123810e(this.text, review.text) && Intrinsics.m123810e(this.rentalDuration, review.rentalDuration) && Intrinsics.m123810e(this.author, review.author) && Intrinsics.m123810e(this.classificationName, review.classificationName) && Intrinsics.m123810e(this.expandButton, review.expandButton) && Intrinsics.m123810e(this.submissionTime, review.submissionTime) && Intrinsics.m123810e(this.themes, review.themes);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: g */
        public final List<Theme> m205398g() {
            return this.themes;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.rentalDuration;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.author;
            int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.classificationName.hashCode()) * 31) + this.expandButton.hashCode()) * 31) + this.submissionTime.hashCode()) * 31;
            List<Theme> list = this.themes;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Review(text=" + this.text + ", rentalDuration=" + this.rentalDuration + ", author=" + this.author + ", classificationName=" + this.classificationName + ", expandButton=" + this.expandButton + ", submissionTime=" + this.submissionTime + ", themes=" + this.themes + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$g;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$g, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$g0;", "", "", "__typename", "Ltl/z;", "carDetailMessagingCard", "<init>", "(Ljava/lang/String;Ltl/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/z;", "()Ltl/z;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$g0, reason: from toString */
    public static final /* data */ class EaseCancel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetailMessagingCard carDetailMessagingCard;

        public EaseCancel(@NotNull String __typename, @NotNull CarDetailMessagingCard carDetailMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDetailMessagingCard, "carDetailMessagingCard");
            this.__typename = __typename;
            this.carDetailMessagingCard = carDetailMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetailMessagingCard getCarDetailMessagingCard() {
            return this.carDetailMessagingCard;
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
            if (!(other instanceof EaseCancel)) {
                return false;
            }
            EaseCancel easeCancel = (EaseCancel) other;
            return Intrinsics.m123810e(this.__typename, easeCancel.__typename) && Intrinsics.m123810e(this.carDetailMessagingCard, easeCancel.carDetailMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDetailMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "EaseCancel(__typename=" + this.__typename + ", carDetailMessagingCard=" + this.carDetailMessagingCard + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/a$g1;", "", "", "formattedPoints", "leadingCaption", "", "pointsFirst", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$g1, reason: from toString */
    public static final /* data */ class LoyaltyPointsOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String formattedPoints;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String leadingCaption;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean pointsFirst;

        public LoyaltyPointsOption(String str, @NotNull String leadingCaption, boolean z14) {
            Intrinsics.checkNotNullParameter(leadingCaption, "leadingCaption");
            this.formattedPoints = str;
            this.leadingCaption = leadingCaption;
            this.pointsFirst = z14;
        }

        /* renamed from: a, reason: from getter */
        public final String getFormattedPoints() {
            return this.formattedPoints;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLeadingCaption() {
            return this.leadingCaption;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getPointsFirst() {
            return this.pointsFirst;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyPointsOption)) {
                return false;
            }
            LoyaltyPointsOption loyaltyPointsOption = (LoyaltyPointsOption) other;
            return Intrinsics.m123810e(this.formattedPoints, loyaltyPointsOption.formattedPoints) && Intrinsics.m123810e(this.leadingCaption, loyaltyPointsOption.leadingCaption) && this.pointsFirst == loyaltyPointsOption.pointsFirst;
        }

        public int hashCode() {
            String str = this.formattedPoints;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.leadingCaption.hashCode()) * 31) + Boolean.hashCode(this.pointsFirst);
        }

        @NotNull
        public String toString() {
            return "LoyaltyPointsOption(formattedPoints=" + this.formattedPoints + ", leadingCaption=" + this.leadingCaption + ", pointsFirst=" + this.pointsFirst + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lrl/a$g2;", "", "", "heading", "description", "", "percentage", "score", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$g2, reason: from toString */
    public static final /* data */ class ReviewBreakdown {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int percentage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String score;

        public ReviewBreakdown(@NotNull String heading, @NotNull String description, int i14, String str) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(description, "description");
            this.heading = heading;
            this.description = description;
            this.percentage = i14;
            this.score = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: c, reason: from getter */
        public final int getPercentage() {
            return this.percentage;
        }

        /* renamed from: d, reason: from getter */
        public final String getScore() {
            return this.score;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewBreakdown)) {
                return false;
            }
            ReviewBreakdown reviewBreakdown = (ReviewBreakdown) other;
            return Intrinsics.m123810e(this.heading, reviewBreakdown.heading) && Intrinsics.m123810e(this.description, reviewBreakdown.description) && this.percentage == reviewBreakdown.percentage && Intrinsics.m123810e(this.score, reviewBreakdown.score);
        }

        public int hashCode() {
            int iHashCode = ((((this.heading.hashCode() * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.percentage)) * 31;
            String str = this.score;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ReviewBreakdown(heading=" + this.heading + ", description=" + this.description + ", percentage=" + this.percentage + ", score=" + this.score + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$h;", "", "", "__typename", "Ltl/f8;", "detailFeature", "<init>", "(Ljava/lang/String;Ltl/f8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/f8;", "()Ltl/f8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$h, reason: from toString */
    public static final /* data */ class Attribute {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailFeature detailFeature;

        public Attribute(@NotNull String __typename, @NotNull DetailFeature detailFeature) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(detailFeature, "detailFeature");
            this.__typename = __typename;
            this.detailFeature = detailFeature;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DetailFeature getDetailFeature() {
            return this.detailFeature;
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
            if (!(other instanceof Attribute)) {
                return false;
            }
            Attribute attribute = (Attribute) other;
            return Intrinsics.m123810e(this.__typename, attribute.__typename) && Intrinsics.m123810e(this.detailFeature, attribute.detailFeature);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.detailFeature.hashCode();
        }

        @NotNull
        public String toString() {
            return "Attribute(__typename=" + this.__typename + ", detailFeature=" + this.detailFeature + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u0019\u0010'¨\u0006("}, m122960d2 = {"Lrl/a$h0;", "", "", "title", "", "Lrl/a$b1;", "infos", "Lrl/a$l2;", "seeAllAction", "Lrl/a$z2;", "vendorCleanlinessBadge", "infoProviderText", "Lrl/a$w;", "dialog", "<init>", "(Ljava/lang/String;Ljava/util/List;Lrl/a$l2;Lrl/a$z2;Ljava/lang/String;Lrl/a$w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lrl/a$l2;", "d", "()Lrl/a$l2;", "Lrl/a$z2;", PhoneLaunchActivity.TAG, "()Lrl/a$z2;", "Lrl/a$w;", "()Lrl/a$w;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$h0, reason: from toString */
    public static final /* data */ class EnhancedCleanlinessInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Info2> infos;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeeAllAction seeAllAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final VendorCleanlinessBadge vendorCleanlinessBadge;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String infoProviderText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Dialog dialog;

        public EnhancedCleanlinessInfo(@NotNull String title, @NotNull List<Info2> infos, @NotNull SeeAllAction seeAllAction, @NotNull VendorCleanlinessBadge vendorCleanlinessBadge, @NotNull String infoProviderText, @NotNull Dialog dialog) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(infos, "infos");
            Intrinsics.checkNotNullParameter(seeAllAction, "seeAllAction");
            Intrinsics.checkNotNullParameter(vendorCleanlinessBadge, "vendorCleanlinessBadge");
            Intrinsics.checkNotNullParameter(infoProviderText, "infoProviderText");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.title = title;
            this.infos = infos;
            this.seeAllAction = seeAllAction;
            this.vendorCleanlinessBadge = vendorCleanlinessBadge;
            this.infoProviderText = infoProviderText;
            this.dialog = dialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Dialog getDialog() {
            return this.dialog;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getInfoProviderText() {
            return this.infoProviderText;
        }

        @NotNull
        /* renamed from: c */
        public final List<Info2> m205414c() {
            return this.infos;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final SeeAllAction getSeeAllAction() {
            return this.seeAllAction;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnhancedCleanlinessInfo)) {
                return false;
            }
            EnhancedCleanlinessInfo enhancedCleanlinessInfo = (EnhancedCleanlinessInfo) other;
            return Intrinsics.m123810e(this.title, enhancedCleanlinessInfo.title) && Intrinsics.m123810e(this.infos, enhancedCleanlinessInfo.infos) && Intrinsics.m123810e(this.seeAllAction, enhancedCleanlinessInfo.seeAllAction) && Intrinsics.m123810e(this.vendorCleanlinessBadge, enhancedCleanlinessInfo.vendorCleanlinessBadge) && Intrinsics.m123810e(this.infoProviderText, enhancedCleanlinessInfo.infoProviderText) && Intrinsics.m123810e(this.dialog, enhancedCleanlinessInfo.dialog);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final VendorCleanlinessBadge getVendorCleanlinessBadge() {
            return this.vendorCleanlinessBadge;
        }

        public int hashCode() {
            return (((((((((this.title.hashCode() * 31) + this.infos.hashCode()) * 31) + this.seeAllAction.hashCode()) * 31) + this.vendorCleanlinessBadge.hashCode()) * 31) + this.infoProviderText.hashCode()) * 31) + this.dialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "EnhancedCleanlinessInfo(title=" + this.title + ", infos=" + this.infos + ", seeAllAction=" + this.seeAllAction + ", vendorCleanlinessBadge=" + this.vendorCleanlinessBadge + ", infoProviderText=" + this.infoProviderText + ", dialog=" + this.dialog + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$h1;", "", "", "__typename", "Ltl/l;", "carBreakupComponent", "<init>", "(Ljava/lang/String;Ltl/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/l;", "()Ltl/l;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$h1, reason: from toString */
    public static final /* data */ class NotIncludedInTotal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarBreakupComponent carBreakupComponent;

        public NotIncludedInTotal(@NotNull String __typename, @NotNull CarBreakupComponent carBreakupComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carBreakupComponent, "carBreakupComponent");
            this.__typename = __typename;
            this.carBreakupComponent = carBreakupComponent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarBreakupComponent getCarBreakupComponent() {
            return this.carBreakupComponent;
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
            if (!(other instanceof NotIncludedInTotal)) {
                return false;
            }
            NotIncludedInTotal notIncludedInTotal = (NotIncludedInTotal) other;
            return Intrinsics.m123810e(this.__typename, notIncludedInTotal.__typename) && Intrinsics.m123810e(this.carBreakupComponent, notIncludedInTotal.carBreakupComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carBreakupComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotIncludedInTotal(__typename=" + this.__typename + ", carBreakupComponent=" + this.carBreakupComponent + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$h2;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lrl/a$g;", "analytics", "<init>", "(Ljava/lang/String;Lrl/a$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrl/a$g;", "()Lrl/a$g;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$h2, reason: from toString */
    public static final /* data */ class ReviewsSeeMoreAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        public ReviewsSeeMoreAction(@NotNull String text, Analytics analytics) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewsSeeMoreAction)) {
                return false;
            }
            ReviewsSeeMoreAction reviewsSeeMoreAction = (ReviewsSeeMoreAction) other;
            return Intrinsics.m123810e(this.text, reviewsSeeMoreAction.text) && Intrinsics.m123810e(this.analytics, reviewsSeeMoreAction.analytics);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            Analytics analytics = this.analytics;
            return iHashCode + (analytics == null ? 0 : analytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "ReviewsSeeMoreAction(text=" + this.text + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lrl/a$i;", "", "", "title", "description", "", "Lrl/a$a;", "accessories", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$i, reason: from toString */
    public static final /* data */ class AvailableAccessories {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Accessory> accessories;

        public AvailableAccessories(@NotNull String title, @NotNull String description, @NotNull List<Accessory> accessories) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(accessories, "accessories");
            this.title = title;
            this.description = description;
            this.accessories = accessories;
        }

        @NotNull
        /* renamed from: a */
        public final List<Accessory> m205422a() {
            return this.accessories;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvailableAccessories)) {
                return false;
            }
            AvailableAccessories availableAccessories = (AvailableAccessories) other;
            return Intrinsics.m123810e(this.title, availableAccessories.title) && Intrinsics.m123810e(this.description, availableAccessories.description) && Intrinsics.m123810e(this.accessories, availableAccessories.accessories);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.accessories.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvailableAccessories(title=" + this.title + ", description=" + this.description + ", accessories=" + this.accessories + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrl/a$i0;", "", "", "expandButton", "collapseButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$i0, reason: from toString */
    public static final /* data */ class ExpandButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String expandButton;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collapseButton;

        public ExpandButton(@NotNull String expandButton, @NotNull String collapseButton) {
            Intrinsics.checkNotNullParameter(expandButton, "expandButton");
            Intrinsics.checkNotNullParameter(collapseButton, "collapseButton");
            this.expandButton = expandButton;
            this.collapseButton = collapseButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCollapseButton() {
            return this.collapseButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getExpandButton() {
            return this.expandButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpandButton)) {
                return false;
            }
            ExpandButton expandButton = (ExpandButton) other;
            return Intrinsics.m123810e(this.expandButton, expandButton.expandButton) && Intrinsics.m123810e(this.collapseButton, expandButton.collapseButton);
        }

        public int hashCode() {
            return (this.expandButton.hashCode() * 31) + this.collapseButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandButton(expandButton=" + this.expandButton + ", collapseButton=" + this.collapseButton + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$i1;", "", "", "__typename", "Ltl/x2;", "carOfferBadge", "<init>", "(Ljava/lang/String;Ltl/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/x2;", "()Ltl/x2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$i1, reason: from toString */
    public static final /* data */ class OfferBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferBadge carOfferBadge;

        public OfferBadge(@NotNull String __typename, @NotNull CarOfferBadge carOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferBadge, "carOfferBadge");
            this.__typename = __typename;
            this.carOfferBadge = carOfferBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferBadge getCarOfferBadge() {
            return this.carOfferBadge;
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
            if (!(other instanceof OfferBadge)) {
                return false;
            }
            OfferBadge offerBadge = (OfferBadge) other;
            return Intrinsics.m123810e(this.__typename, offerBadge.__typename) && Intrinsics.m123810e(this.carOfferBadge, offerBadge.carOfferBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferBadge(__typename=" + this.__typename + ", carOfferBadge=" + this.carOfferBadge + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u001a\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u0017\u0010#¨\u0006$"}, m122960d2 = {"Lrl/a$i2;", "", "", "title", "recommendedRate", "recommendedText", "", "topReviews", "Lrl/a$y;", "dialogTrigger", "Lrl/a$x;", "dialogContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrl/a$y;Lrl/a$x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Lrl/a$y;", "()Lrl/a$y;", "Lrl/a$x;", "()Lrl/a$x;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$i2, reason: from toString */
    public static final /* data */ class ReviewsSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String recommendedRate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String recommendedText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> topReviews;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final DialogTrigger dialogTrigger;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final DialogContent dialogContent;

        public ReviewsSummary(@NotNull String title, @NotNull String recommendedRate, @NotNull String recommendedText, @NotNull List<String> topReviews, DialogTrigger dialogTrigger, DialogContent dialogContent) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(recommendedRate, "recommendedRate");
            Intrinsics.checkNotNullParameter(recommendedText, "recommendedText");
            Intrinsics.checkNotNullParameter(topReviews, "topReviews");
            this.title = title;
            this.recommendedRate = recommendedRate;
            this.recommendedText = recommendedText;
            this.topReviews = topReviews;
            this.dialogTrigger = dialogTrigger;
            this.dialogContent = dialogContent;
        }

        /* renamed from: a, reason: from getter */
        public final DialogContent getDialogContent() {
            return this.dialogContent;
        }

        /* renamed from: b, reason: from getter */
        public final DialogTrigger getDialogTrigger() {
            return this.dialogTrigger;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getRecommendedRate() {
            return this.recommendedRate;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getRecommendedText() {
            return this.recommendedText;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewsSummary)) {
                return false;
            }
            ReviewsSummary reviewsSummary = (ReviewsSummary) other;
            return Intrinsics.m123810e(this.title, reviewsSummary.title) && Intrinsics.m123810e(this.recommendedRate, reviewsSummary.recommendedRate) && Intrinsics.m123810e(this.recommendedText, reviewsSummary.recommendedText) && Intrinsics.m123810e(this.topReviews, reviewsSummary.topReviews) && Intrinsics.m123810e(this.dialogTrigger, reviewsSummary.dialogTrigger) && Intrinsics.m123810e(this.dialogContent, reviewsSummary.dialogContent);
        }

        @NotNull
        /* renamed from: f */
        public final List<String> m205434f() {
            return this.topReviews;
        }

        public int hashCode() {
            int iHashCode = ((((((this.title.hashCode() * 31) + this.recommendedRate.hashCode()) * 31) + this.recommendedText.hashCode()) * 31) + this.topReviews.hashCode()) * 31;
            DialogTrigger dialogTrigger = this.dialogTrigger;
            int iHashCode2 = (iHashCode + (dialogTrigger == null ? 0 : dialogTrigger.hashCode())) * 31;
            DialogContent dialogContent = this.dialogContent;
            return iHashCode2 + (dialogContent != null ? dialogContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReviewsSummary(title=" + this.title + ", recommendedRate=" + this.recommendedRate + ", recommendedText=" + this.recommendedText + ", topReviews=" + this.topReviews + ", dialogTrigger=" + this.dialogTrigger + ", dialogContent=" + this.dialogContent + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$j;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$j, reason: from toString */
    public static final /* data */ class Benefit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public Benefit(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof Benefit)) {
                return false;
            }
            Benefit benefit = (Benefit) other;
            return Intrinsics.m123810e(this.__typename, benefit.__typename) && Intrinsics.m123810e(this.carPhrase, benefit.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Benefit(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$j0;", "", "", "__typename", "Ltl/f8;", "detailFeature", "<init>", "(Ljava/lang/String;Ltl/f8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/f8;", "()Ltl/f8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$j0, reason: from toString */
    public static final /* data */ class Feature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailFeature detailFeature;

        public Feature(@NotNull String __typename, @NotNull DetailFeature detailFeature) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(detailFeature, "detailFeature");
            this.__typename = __typename;
            this.detailFeature = detailFeature;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DetailFeature getDetailFeature() {
            return this.detailFeature;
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
            if (!(other instanceof Feature)) {
                return false;
            }
            Feature feature = (Feature) other;
            return Intrinsics.m123810e(this.__typename, feature.__typename) && Intrinsics.m123810e(this.detailFeature, feature.detailFeature);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.detailFeature.hashCode();
        }

        @NotNull
        public String toString() {
            return "Feature(__typename=" + this.__typename + ", detailFeature=" + this.detailFeature + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lrl/a$j1;", "", "Lrl/a$f0;", "earnBanner", "", "isOfferEligibleForBurn", "isOneKeyEnrolled", "<init>", "(Lrl/a$f0;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$f0;", "()Lrl/a$f0;", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$j1, reason: from toString */
    public static final /* data */ class OneKeyDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EarnBanner earnBanner;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isOfferEligibleForBurn;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isOneKeyEnrolled;

        public OneKeyDetails(EarnBanner earnBanner, boolean z14, boolean z15) {
            this.earnBanner = earnBanner;
            this.isOfferEligibleForBurn = z14;
            this.isOneKeyEnrolled = z15;
        }

        /* renamed from: a, reason: from getter */
        public final EarnBanner getEarnBanner() {
            return this.earnBanner;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsOfferEligibleForBurn() {
            return this.isOfferEligibleForBurn;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsOneKeyEnrolled() {
            return this.isOneKeyEnrolled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneKeyDetails)) {
                return false;
            }
            OneKeyDetails oneKeyDetails = (OneKeyDetails) other;
            return Intrinsics.m123810e(this.earnBanner, oneKeyDetails.earnBanner) && this.isOfferEligibleForBurn == oneKeyDetails.isOfferEligibleForBurn && this.isOneKeyEnrolled == oneKeyDetails.isOneKeyEnrolled;
        }

        public int hashCode() {
            EarnBanner earnBanner = this.earnBanner;
            return ((((earnBanner == null ? 0 : earnBanner.hashCode()) * 31) + Boolean.hashCode(this.isOfferEligibleForBurn)) * 31) + Boolean.hashCode(this.isOneKeyEnrolled);
        }

        @NotNull
        public String toString() {
            return "OneKeyDetails(earnBanner=" + this.earnBanner + ", isOfferEligibleForBurn=" + this.isOfferEligibleForBurn + ", isOneKeyEnrolled=" + this.isOneKeyEnrolled + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$j2;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$j2, reason: from toString */
    public static final /* data */ class RulesAndRestrictions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public RulesAndRestrictions(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof RulesAndRestrictions)) {
                return false;
            }
            RulesAndRestrictions rulesAndRestrictions = (RulesAndRestrictions) other;
            return Intrinsics.m123810e(this.__typename, rulesAndRestrictions.__typename) && Intrinsics.m123810e(this.carActionableItem, rulesAndRestrictions.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "RulesAndRestrictions(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$k;", "", "", "__typename", "Ltl/l;", "carBreakupComponent", "<init>", "(Ljava/lang/String;Ltl/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/l;", "()Ltl/l;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$k, reason: from toString */
    public static final /* data */ class BreakupSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarBreakupComponent carBreakupComponent;

        public BreakupSection(@NotNull String __typename, @NotNull CarBreakupComponent carBreakupComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carBreakupComponent, "carBreakupComponent");
            this.__typename = __typename;
            this.carBreakupComponent = carBreakupComponent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarBreakupComponent getCarBreakupComponent() {
            return this.carBreakupComponent;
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
            if (!(other instanceof BreakupSection)) {
                return false;
            }
            BreakupSection breakupSection = (BreakupSection) other;
            return Intrinsics.m123810e(this.__typename, breakupSection.__typename) && Intrinsics.m123810e(this.carBreakupComponent, breakupSection.carBreakupComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carBreakupComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "BreakupSection(__typename=" + this.__typename + ", carBreakupComponent=" + this.carBreakupComponent + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$k0;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$k0, reason: from toString */
    public static final /* data */ class FloatingCTAPriceDetailsAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public FloatingCTAPriceDetailsAnalytics(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof FloatingCTAPriceDetailsAnalytics)) {
                return false;
            }
            FloatingCTAPriceDetailsAnalytics floatingCTAPriceDetailsAnalytics = (FloatingCTAPriceDetailsAnalytics) other;
            return Intrinsics.m123810e(this.__typename, floatingCTAPriceDetailsAnalytics.__typename) && Intrinsics.m123810e(this.carAnalytics, floatingCTAPriceDetailsAnalytics.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FloatingCTAPriceDetailsAnalytics(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/a$k1;", "", "", "title", "", "Lrl/a$c1;", "infos", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$k1, reason: from toString */
    public static final /* data */ class OnlineCheckInInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Info> infos;

        public OnlineCheckInInfo(@NotNull String title, @NotNull List<Info> infos) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(infos, "infos");
            this.title = title;
            this.infos = infos;
        }

        @NotNull
        /* renamed from: a */
        public final List<Info> m205448a() {
            return this.infos;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnlineCheckInInfo)) {
                return false;
            }
            OnlineCheckInInfo onlineCheckInInfo = (OnlineCheckInInfo) other;
            return Intrinsics.m123810e(this.title, onlineCheckInInfo.title) && Intrinsics.m123810e(this.infos, onlineCheckInInfo.infos);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.infos.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnlineCheckInInfo(title=" + this.title + ", infos=" + this.infos + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$k2;", "", "", "__typename", "Ltl/z;", "carDetailMessagingCard", "<init>", "(Ljava/lang/String;Ltl/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/z;", "()Ltl/z;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$k2, reason: from toString */
    public static final /* data */ class SaleUnlocked {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetailMessagingCard carDetailMessagingCard;

        public SaleUnlocked(@NotNull String __typename, @NotNull CarDetailMessagingCard carDetailMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDetailMessagingCard, "carDetailMessagingCard");
            this.__typename = __typename;
            this.carDetailMessagingCard = carDetailMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetailMessagingCard getCarDetailMessagingCard() {
            return this.carDetailMessagingCard;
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
            if (!(other instanceof SaleUnlocked)) {
                return false;
            }
            SaleUnlocked saleUnlocked = (SaleUnlocked) other;
            return Intrinsics.m123810e(this.__typename, saleUnlocked.__typename) && Intrinsics.m123810e(this.carDetailMessagingCard, saleUnlocked.carDetailMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDetailMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaleUnlocked(__typename=" + this.__typename + ", carDetailMessagingCard=" + this.carDetailMessagingCard + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$l;", "", "", "__typename", "Lzj/w;", "directFeedbackCallToAction", "<init>", "(Ljava/lang/String;Lzj/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w;", "()Lzj/w;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$l, reason: from toString */
    public static final /* data */ class CallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DirectFeedbackCallToAction directFeedbackCallToAction;

        public CallToAction(@NotNull String __typename, @NotNull DirectFeedbackCallToAction directFeedbackCallToAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(directFeedbackCallToAction, "directFeedbackCallToAction");
            this.__typename = __typename;
            this.directFeedbackCallToAction = directFeedbackCallToAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DirectFeedbackCallToAction getDirectFeedbackCallToAction() {
            return this.directFeedbackCallToAction;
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
            if (!(other instanceof CallToAction)) {
                return false;
            }
            CallToAction callToAction = (CallToAction) other;
            return Intrinsics.m123810e(this.__typename, callToAction.__typename) && Intrinsics.m123810e(this.directFeedbackCallToAction, callToAction.directFeedbackCallToAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.directFeedbackCallToAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallToAction(__typename=" + this.__typename + ", directFeedbackCallToAction=" + this.directFeedbackCallToAction + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$l0;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$l0, reason: from toString */
    public static final /* data */ class FloatingCTAReserveButtonAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public FloatingCTAReserveButtonAnalytics(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof FloatingCTAReserveButtonAnalytics)) {
                return false;
            }
            FloatingCTAReserveButtonAnalytics floatingCTAReserveButtonAnalytics = (FloatingCTAReserveButtonAnalytics) other;
            return Intrinsics.m123810e(this.__typename, floatingCTAReserveButtonAnalytics.__typename) && Intrinsics.m123810e(this.carAnalytics, floatingCTAReserveButtonAnalytics.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FloatingCTAReserveButtonAnalytics(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$l1;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$l1, reason: from toString */
    public static final /* data */ class PairConfidenceMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public PairConfidenceMessage(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof PairConfidenceMessage)) {
                return false;
            }
            PairConfidenceMessage pairConfidenceMessage = (PairConfidenceMessage) other;
            return Intrinsics.m123810e(this.__typename, pairConfidenceMessage.__typename) && Intrinsics.m123810e(this.carPhrase, pairConfidenceMessage.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "PairConfidenceMessage(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$l2;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$l2, reason: from toString */
    public static final /* data */ class SeeAllAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public SeeAllAction(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof SeeAllAction)) {
                return false;
            }
            SeeAllAction seeAllAction = (SeeAllAction) other;
            return Intrinsics.m123810e(this.__typename, seeAllAction.__typename) && Intrinsics.m123810e(this.carActionableItem, seeAllAction.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeeAllAction(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bb\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0018\u0012\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0018\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u0018\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\b\u00106\u001a\u0004\u0018\u000105\u0012\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u0018\u0012\u0006\u0010:\u001a\u000209\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u0012\b\u0010>\u001a\u0004\u0018\u00010=\u0012\b\u0010@\u001a\u0004\u0018\u00010?\u0012\b\u0010B\u001a\u0004\u0018\u00010A\u0012\b\u0010D\u001a\u0004\u0018\u00010C\u0012\b\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020CHÖ\u0001¢\u0006\u0004\bI\u0010JJ\u0010\u0010L\u001a\u00020KHÖ\u0001¢\u0006\u0004\bL\u0010MJ\u001a\u0010P\u001a\u00020O2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bP\u0010QR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bX\u0010f\u001a\u0004\bg\u0010hR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bk\u0010q\u001a\u0004\br\u0010sR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\\\u0010t\u001a\u0004\bu\u0010vR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\u000e\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0005\b\u007f\u0010\u0081\u0001R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\u000f\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\bZ\u0010\u0084\u0001R\u001a\u0010 \u001a\u00020\u001f8\u0006¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\b{\u0010\u0087\u0001R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00188\u0006¢\u0006\f\n\u0004\b`\u0010|\u001a\u0004\bR\u0010~R!\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00188\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010|\u001a\u0005\b\u0089\u0001\u0010~R\u001d\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008d\u0001\u001a\u0005\bV\u0010\u008e\u0001R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\u000f\n\u0005\bd\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010,\u001a\u00020+8\u0006¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R&\u0010.\u001a\u00020-8\u0006X\u0087\u0004¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0095\u0001\u0012\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u00100\u001a\u0004\u0018\u00010/8\u0006¢\u0006\u000f\n\u0005\b}\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R \u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u00188\u0006¢\u0006\r\n\u0004\bu\u0010|\u001a\u0005\b\u0082\u0001\u0010~R\u001d\u00104\u001a\u0004\u0018\u0001038\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010¡\u0001\u001a\u0005\bb\u0010¢\u0001R \u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u00188\u0006¢\u0006\r\n\u0004\bT\u0010|\u001a\u0005\b\u0085\u0001\u0010~R\u0019\u0010:\u001a\u0002098\u0006¢\u0006\u000e\n\u0005\bg\u0010£\u0001\u001a\u0005\bi\u0010¤\u0001R\u001d\u0010<\u001a\u0004\u0018\u00010;8\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010¥\u0001\u001a\u0006\b\u0088\u0001\u0010¦\u0001R\u001d\u0010>\u001a\u0004\u0018\u00010=8\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b§\u0001\u0010©\u0001R\u001b\u0010@\u001a\u0004\u0018\u00010?8\u0006¢\u0006\u000e\n\u0005\by\u0010ª\u0001\u001a\u0005\bw\u0010«\u0001R\u001d\u0010B\u001a\u0004\u0018\u00010A8\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010¬\u0001\u001a\u0006\b\u009d\u0001\u0010\u00ad\u0001R\u001a\u0010D\u001a\u0004\u0018\u00010C8\u0006¢\u0006\r\n\u0005\bo\u0010®\u0001\u001a\u0004\b^\u0010JR\u001b\u0010F\u001a\u0004\u0018\u00010E8\u0006¢\u0006\u000e\n\u0005\br\u0010¯\u0001\u001a\u0005\bm\u0010°\u0001¨\u0006±\u0001"}, m122960d2 = {"Lrl/a$m;", "", "Lrl/a$i2;", "reviewsSummary", "Lrl/a$u;", "deal", "Lrl/a$g0;", "easeCancel", "Lrl/a$j1;", "oneKeyDetails", "Lrl/a$v1;", "priceAlert", "Lrl/a$k2;", "saleUnlocked", "Lrl/a$d0;", "dropOffCharge", "Lrl/a$x2;", "vehicle", "Lrl/a$y2;", OTUXParamsKeys.OT_UX_VENDOR, "Lrl/a$b2;", "rentalLocations", "Lrl/a$t2;", "tripsSaveItemWrapper", "", "Lrl/a$z1;", "promotions", "Lrl/a$z0;", "inclusionsDetail", "Lrl/a$i;", "availableAccessories", "Lrl/a$w0;", "importantInfo", "Lrl/a$b;", "actionableConfidenceMessages", "Lrl/a$l1;", "pairConfidenceMessages", "Lrl/a$n1;", "paymentReassuranceMessage", "Lrl/a$c;", "additionalBenefits", "Lrl/a$w1;", "priceDetails", "Lrl/a$y1;", "priceSummary", "Lrl/a$e2;", "reserveAction", "Lrl/a$m2;", "shareFeedbackAction", "Lrl/a$f1;", "loyaltyInfo", "Lrl/a$w2;", "variantsSummary", "Lrl/a$o;", "carSearchLink", "Lrl/a$i1;", "offerBadges", "Lrl/a$v;", "detailSummary", "Lrl/a$k1;", "onlineCheckInInfo", "Lrl/a$n2;", "skipTheCounterInfo", "Lrl/a$h0;", "enhancedCleanlinessInfo", "Lrl/a$d2;", "rentalProtectionInfo", "", CarConstants.CAR_OFFER_TOKEN, "Lrl/a$z;", "directFeedbackListing", "<init>", "(Lrl/a$i2;Lrl/a$u;Lrl/a$g0;Lrl/a$j1;Lrl/a$v1;Lrl/a$k2;Lrl/a$d0;Lrl/a$x2;Lrl/a$y2;Lrl/a$b2;Lrl/a$t2;Ljava/util/List;Lrl/a$z0;Lrl/a$i;Lrl/a$w0;Ljava/util/List;Ljava/util/List;Lrl/a$n1;Lrl/a$c;Lrl/a$w1;Lrl/a$y1;Lrl/a$e2;Lrl/a$m2;Ljava/util/List;Lrl/a$w2;Lrl/a$o;Ljava/util/List;Lrl/a$v;Lrl/a$k1;Lrl/a$n2;Lrl/a$h0;Lrl/a$d2;Ljava/lang/String;Lrl/a$z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$i2;", "A", "()Lrl/a$i2;", "b", "Lrl/a$u;", PhoneLaunchActivity.TAG, "()Lrl/a$u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/a$g0;", "j", "()Lrl/a$g0;", "d", "Lrl/a$j1;", "p", "()Lrl/a$j1;", "e", "Lrl/a$v1;", "t", "()Lrl/a$v1;", "Lrl/a$k2;", "B", "()Lrl/a$k2;", "g", "Lrl/a$d0;", "i", "()Lrl/a$d0;", "h", "Lrl/a$x2;", "G", "()Lrl/a$x2;", "Lrl/a$y2;", "H", "()Lrl/a$y2;", "Lrl/a$b2;", "x", "()Lrl/a$b2;", "k", "Lrl/a$t2;", "E", "()Lrl/a$t2;", "l", "Ljava/util/List;", "w", "()Ljava/util/List;", "m", "Lrl/a$z0;", "()Lrl/a$z0;", "n", "Lrl/a$i;", "()Lrl/a$i;", "o", "Lrl/a$w0;", "()Lrl/a$w0;", "q", "r", "Lrl/a$n1;", "s", "()Lrl/a$n1;", "Lrl/a$c;", "()Lrl/a$c;", "Lrl/a$w1;", "u", "()Lrl/a$w1;", "Lrl/a$y1;", Defaults.ABLY_VERSION_PARAM, "()Lrl/a$y1;", "Lrl/a$e2;", "z", "()Lrl/a$e2;", "getReserveAction$annotations", "()V", "Lrl/a$m2;", "C", "()Lrl/a$m2;", "y", "Lrl/a$w2;", "F", "()Lrl/a$w2;", "Lrl/a$o;", "()Lrl/a$o;", "Lrl/a$v;", "()Lrl/a$v;", "Lrl/a$k1;", "()Lrl/a$k1;", "D", "Lrl/a$n2;", "()Lrl/a$n2;", "Lrl/a$h0;", "()Lrl/a$h0;", "Lrl/a$d2;", "()Lrl/a$d2;", "Ljava/lang/String;", "Lrl/a$z;", "()Lrl/a$z;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$m, reason: from toString */
    public static final /* data */ class CarDetail {

        /* renamed from: A, reason: from kotlin metadata and from toString */
        public final List<OfferBadge> offerBadges;

        /* renamed from: B, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailSummary detailSummary;

        /* renamed from: C, reason: from kotlin metadata and from toString */
        public final OnlineCheckInInfo onlineCheckInInfo;

        /* renamed from: D, reason: from kotlin metadata and from toString */
        public final SkipTheCounterInfo skipTheCounterInfo;

        /* renamed from: E, reason: from kotlin metadata and from toString */
        public final EnhancedCleanlinessInfo enhancedCleanlinessInfo;

        /* renamed from: F, reason: from kotlin metadata and from toString */
        public final RentalProtectionInfo rentalProtectionInfo;

        /* renamed from: G, reason: from kotlin metadata and from toString */
        public final String carOfferToken;

        /* renamed from: H, reason: from kotlin metadata and from toString */
        public final DirectFeedbackListing directFeedbackListing;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ReviewsSummary reviewsSummary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Deal deal;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EaseCancel easeCancel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OneKeyDetails oneKeyDetails;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PriceAlert priceAlert;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final SaleUnlocked saleUnlocked;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final DropOffCharge dropOffCharge;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final Vehicle vehicle;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final Vendor vendor;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final RentalLocations rentalLocations;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final TripsSaveItemWrapper tripsSaveItemWrapper;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Promotion> promotions;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final InclusionsDetail inclusionsDetail;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final AvailableAccessories availableAccessories;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImportantInfo importantInfo;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ActionableConfidenceMessage> actionableConfidenceMessages;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final List<PairConfidenceMessage> pairConfidenceMessages;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final PaymentReassuranceMessage paymentReassuranceMessage;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final AdditionalBenefits additionalBenefits;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final PriceDetails priceDetails;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceSummary priceSummary;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReserveAction reserveAction;

        /* renamed from: w, reason: from kotlin metadata and from toString */
        public final ShareFeedbackAction shareFeedbackAction;

        /* renamed from: x, reason: from kotlin metadata and from toString */
        public final List<LoyaltyInfo> loyaltyInfo;

        /* renamed from: y, reason: from kotlin metadata and from toString */
        public final VariantsSummary variantsSummary;

        /* renamed from: z, reason: from kotlin metadata and from toString */
        public final CarSearchLink carSearchLink;

        public CarDetail(ReviewsSummary reviewsSummary, Deal deal, EaseCancel easeCancel, OneKeyDetails oneKeyDetails, PriceAlert priceAlert, SaleUnlocked saleUnlocked, DropOffCharge dropOffCharge, Vehicle vehicle, @NotNull Vendor vendor, @NotNull RentalLocations rentalLocations, TripsSaveItemWrapper tripsSaveItemWrapper, @NotNull List<Promotion> promotions, InclusionsDetail inclusionsDetail, AvailableAccessories availableAccessories, @NotNull ImportantInfo importantInfo, @NotNull List<ActionableConfidenceMessage> actionableConfidenceMessages, List<PairConfidenceMessage> list, PaymentReassuranceMessage paymentReassuranceMessage, AdditionalBenefits additionalBenefits, PriceDetails priceDetails, @NotNull PriceSummary priceSummary, @NotNull ReserveAction reserveAction, ShareFeedbackAction shareFeedbackAction, List<LoyaltyInfo> list2, VariantsSummary variantsSummary, CarSearchLink carSearchLink, List<OfferBadge> list3, @NotNull DetailSummary detailSummary, OnlineCheckInInfo onlineCheckInInfo, SkipTheCounterInfo skipTheCounterInfo, EnhancedCleanlinessInfo enhancedCleanlinessInfo, RentalProtectionInfo rentalProtectionInfo, String str, DirectFeedbackListing directFeedbackListing) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(rentalLocations, "rentalLocations");
            Intrinsics.checkNotNullParameter(promotions, "promotions");
            Intrinsics.checkNotNullParameter(importantInfo, "importantInfo");
            Intrinsics.checkNotNullParameter(actionableConfidenceMessages, "actionableConfidenceMessages");
            Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
            Intrinsics.checkNotNullParameter(reserveAction, "reserveAction");
            Intrinsics.checkNotNullParameter(detailSummary, "detailSummary");
            this.reviewsSummary = reviewsSummary;
            this.deal = deal;
            this.easeCancel = easeCancel;
            this.oneKeyDetails = oneKeyDetails;
            this.priceAlert = priceAlert;
            this.saleUnlocked = saleUnlocked;
            this.dropOffCharge = dropOffCharge;
            this.vehicle = vehicle;
            this.vendor = vendor;
            this.rentalLocations = rentalLocations;
            this.tripsSaveItemWrapper = tripsSaveItemWrapper;
            this.promotions = promotions;
            this.inclusionsDetail = inclusionsDetail;
            this.availableAccessories = availableAccessories;
            this.importantInfo = importantInfo;
            this.actionableConfidenceMessages = actionableConfidenceMessages;
            this.pairConfidenceMessages = list;
            this.paymentReassuranceMessage = paymentReassuranceMessage;
            this.additionalBenefits = additionalBenefits;
            this.priceDetails = priceDetails;
            this.priceSummary = priceSummary;
            this.reserveAction = reserveAction;
            this.shareFeedbackAction = shareFeedbackAction;
            this.loyaltyInfo = list2;
            this.variantsSummary = variantsSummary;
            this.carSearchLink = carSearchLink;
            this.offerBadges = list3;
            this.detailSummary = detailSummary;
            this.onlineCheckInInfo = onlineCheckInInfo;
            this.skipTheCounterInfo = skipTheCounterInfo;
            this.enhancedCleanlinessInfo = enhancedCleanlinessInfo;
            this.rentalProtectionInfo = rentalProtectionInfo;
            this.carOfferToken = str;
            this.directFeedbackListing = directFeedbackListing;
        }

        /* renamed from: A, reason: from getter */
        public final ReviewsSummary getReviewsSummary() {
            return this.reviewsSummary;
        }

        /* renamed from: B, reason: from getter */
        public final SaleUnlocked getSaleUnlocked() {
            return this.saleUnlocked;
        }

        /* renamed from: C, reason: from getter */
        public final ShareFeedbackAction getShareFeedbackAction() {
            return this.shareFeedbackAction;
        }

        /* renamed from: D, reason: from getter */
        public final SkipTheCounterInfo getSkipTheCounterInfo() {
            return this.skipTheCounterInfo;
        }

        /* renamed from: E, reason: from getter */
        public final TripsSaveItemWrapper getTripsSaveItemWrapper() {
            return this.tripsSaveItemWrapper;
        }

        /* renamed from: F, reason: from getter */
        public final VariantsSummary getVariantsSummary() {
            return this.variantsSummary;
        }

        /* renamed from: G, reason: from getter */
        public final Vehicle getVehicle() {
            return this.vehicle;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final Vendor getVendor() {
            return this.vendor;
        }

        @NotNull
        /* renamed from: a */
        public final List<ActionableConfidenceMessage> m205468a() {
            return this.actionableConfidenceMessages;
        }

        /* renamed from: b, reason: from getter */
        public final AdditionalBenefits getAdditionalBenefits() {
            return this.additionalBenefits;
        }

        /* renamed from: c, reason: from getter */
        public final AvailableAccessories getAvailableAccessories() {
            return this.availableAccessories;
        }

        /* renamed from: d, reason: from getter */
        public final String getCarOfferToken() {
            return this.carOfferToken;
        }

        /* renamed from: e, reason: from getter */
        public final CarSearchLink getCarSearchLink() {
            return this.carSearchLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarDetail)) {
                return false;
            }
            CarDetail carDetail = (CarDetail) other;
            return Intrinsics.m123810e(this.reviewsSummary, carDetail.reviewsSummary) && Intrinsics.m123810e(this.deal, carDetail.deal) && Intrinsics.m123810e(this.easeCancel, carDetail.easeCancel) && Intrinsics.m123810e(this.oneKeyDetails, carDetail.oneKeyDetails) && Intrinsics.m123810e(this.priceAlert, carDetail.priceAlert) && Intrinsics.m123810e(this.saleUnlocked, carDetail.saleUnlocked) && Intrinsics.m123810e(this.dropOffCharge, carDetail.dropOffCharge) && Intrinsics.m123810e(this.vehicle, carDetail.vehicle) && Intrinsics.m123810e(this.vendor, carDetail.vendor) && Intrinsics.m123810e(this.rentalLocations, carDetail.rentalLocations) && Intrinsics.m123810e(this.tripsSaveItemWrapper, carDetail.tripsSaveItemWrapper) && Intrinsics.m123810e(this.promotions, carDetail.promotions) && Intrinsics.m123810e(this.inclusionsDetail, carDetail.inclusionsDetail) && Intrinsics.m123810e(this.availableAccessories, carDetail.availableAccessories) && Intrinsics.m123810e(this.importantInfo, carDetail.importantInfo) && Intrinsics.m123810e(this.actionableConfidenceMessages, carDetail.actionableConfidenceMessages) && Intrinsics.m123810e(this.pairConfidenceMessages, carDetail.pairConfidenceMessages) && Intrinsics.m123810e(this.paymentReassuranceMessage, carDetail.paymentReassuranceMessage) && Intrinsics.m123810e(this.additionalBenefits, carDetail.additionalBenefits) && Intrinsics.m123810e(this.priceDetails, carDetail.priceDetails) && Intrinsics.m123810e(this.priceSummary, carDetail.priceSummary) && Intrinsics.m123810e(this.reserveAction, carDetail.reserveAction) && Intrinsics.m123810e(this.shareFeedbackAction, carDetail.shareFeedbackAction) && Intrinsics.m123810e(this.loyaltyInfo, carDetail.loyaltyInfo) && Intrinsics.m123810e(this.variantsSummary, carDetail.variantsSummary) && Intrinsics.m123810e(this.carSearchLink, carDetail.carSearchLink) && Intrinsics.m123810e(this.offerBadges, carDetail.offerBadges) && Intrinsics.m123810e(this.detailSummary, carDetail.detailSummary) && Intrinsics.m123810e(this.onlineCheckInInfo, carDetail.onlineCheckInInfo) && Intrinsics.m123810e(this.skipTheCounterInfo, carDetail.skipTheCounterInfo) && Intrinsics.m123810e(this.enhancedCleanlinessInfo, carDetail.enhancedCleanlinessInfo) && Intrinsics.m123810e(this.rentalProtectionInfo, carDetail.rentalProtectionInfo) && Intrinsics.m123810e(this.carOfferToken, carDetail.carOfferToken) && Intrinsics.m123810e(this.directFeedbackListing, carDetail.directFeedbackListing);
        }

        /* renamed from: f, reason: from getter */
        public final Deal getDeal() {
            return this.deal;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final DetailSummary getDetailSummary() {
            return this.detailSummary;
        }

        /* renamed from: h, reason: from getter */
        public final DirectFeedbackListing getDirectFeedbackListing() {
            return this.directFeedbackListing;
        }

        public int hashCode() {
            ReviewsSummary reviewsSummary = this.reviewsSummary;
            int iHashCode = (reviewsSummary == null ? 0 : reviewsSummary.hashCode()) * 31;
            Deal deal = this.deal;
            int iHashCode2 = (iHashCode + (deal == null ? 0 : deal.hashCode())) * 31;
            EaseCancel easeCancel = this.easeCancel;
            int iHashCode3 = (iHashCode2 + (easeCancel == null ? 0 : easeCancel.hashCode())) * 31;
            OneKeyDetails oneKeyDetails = this.oneKeyDetails;
            int iHashCode4 = (iHashCode3 + (oneKeyDetails == null ? 0 : oneKeyDetails.hashCode())) * 31;
            PriceAlert priceAlert = this.priceAlert;
            int iHashCode5 = (iHashCode4 + (priceAlert == null ? 0 : priceAlert.hashCode())) * 31;
            SaleUnlocked saleUnlocked = this.saleUnlocked;
            int iHashCode6 = (iHashCode5 + (saleUnlocked == null ? 0 : saleUnlocked.hashCode())) * 31;
            DropOffCharge dropOffCharge = this.dropOffCharge;
            int iHashCode7 = (iHashCode6 + (dropOffCharge == null ? 0 : dropOffCharge.hashCode())) * 31;
            Vehicle vehicle = this.vehicle;
            int iHashCode8 = (((((iHashCode7 + (vehicle == null ? 0 : vehicle.hashCode())) * 31) + this.vendor.hashCode()) * 31) + this.rentalLocations.hashCode()) * 31;
            TripsSaveItemWrapper tripsSaveItemWrapper = this.tripsSaveItemWrapper;
            int iHashCode9 = (((iHashCode8 + (tripsSaveItemWrapper == null ? 0 : tripsSaveItemWrapper.hashCode())) * 31) + this.promotions.hashCode()) * 31;
            InclusionsDetail inclusionsDetail = this.inclusionsDetail;
            int iHashCode10 = (iHashCode9 + (inclusionsDetail == null ? 0 : inclusionsDetail.hashCode())) * 31;
            AvailableAccessories availableAccessories = this.availableAccessories;
            int iHashCode11 = (((((iHashCode10 + (availableAccessories == null ? 0 : availableAccessories.hashCode())) * 31) + this.importantInfo.hashCode()) * 31) + this.actionableConfidenceMessages.hashCode()) * 31;
            List<PairConfidenceMessage> list = this.pairConfidenceMessages;
            int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
            PaymentReassuranceMessage paymentReassuranceMessage = this.paymentReassuranceMessage;
            int iHashCode13 = (iHashCode12 + (paymentReassuranceMessage == null ? 0 : paymentReassuranceMessage.hashCode())) * 31;
            AdditionalBenefits additionalBenefits = this.additionalBenefits;
            int iHashCode14 = (iHashCode13 + (additionalBenefits == null ? 0 : additionalBenefits.hashCode())) * 31;
            PriceDetails priceDetails = this.priceDetails;
            int iHashCode15 = (((((iHashCode14 + (priceDetails == null ? 0 : priceDetails.hashCode())) * 31) + this.priceSummary.hashCode()) * 31) + this.reserveAction.hashCode()) * 31;
            ShareFeedbackAction shareFeedbackAction = this.shareFeedbackAction;
            int iHashCode16 = (iHashCode15 + (shareFeedbackAction == null ? 0 : shareFeedbackAction.hashCode())) * 31;
            List<LoyaltyInfo> list2 = this.loyaltyInfo;
            int iHashCode17 = (iHashCode16 + (list2 == null ? 0 : list2.hashCode())) * 31;
            VariantsSummary variantsSummary = this.variantsSummary;
            int iHashCode18 = (iHashCode17 + (variantsSummary == null ? 0 : variantsSummary.hashCode())) * 31;
            CarSearchLink carSearchLink = this.carSearchLink;
            int iHashCode19 = (iHashCode18 + (carSearchLink == null ? 0 : carSearchLink.hashCode())) * 31;
            List<OfferBadge> list3 = this.offerBadges;
            int iHashCode20 = (((iHashCode19 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.detailSummary.hashCode()) * 31;
            OnlineCheckInInfo onlineCheckInInfo = this.onlineCheckInInfo;
            int iHashCode21 = (iHashCode20 + (onlineCheckInInfo == null ? 0 : onlineCheckInInfo.hashCode())) * 31;
            SkipTheCounterInfo skipTheCounterInfo = this.skipTheCounterInfo;
            int iHashCode22 = (iHashCode21 + (skipTheCounterInfo == null ? 0 : skipTheCounterInfo.hashCode())) * 31;
            EnhancedCleanlinessInfo enhancedCleanlinessInfo = this.enhancedCleanlinessInfo;
            int iHashCode23 = (iHashCode22 + (enhancedCleanlinessInfo == null ? 0 : enhancedCleanlinessInfo.hashCode())) * 31;
            RentalProtectionInfo rentalProtectionInfo = this.rentalProtectionInfo;
            int iHashCode24 = (iHashCode23 + (rentalProtectionInfo == null ? 0 : rentalProtectionInfo.hashCode())) * 31;
            String str = this.carOfferToken;
            int iHashCode25 = (iHashCode24 + (str == null ? 0 : str.hashCode())) * 31;
            DirectFeedbackListing directFeedbackListing = this.directFeedbackListing;
            return iHashCode25 + (directFeedbackListing != null ? directFeedbackListing.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final DropOffCharge getDropOffCharge() {
            return this.dropOffCharge;
        }

        /* renamed from: j, reason: from getter */
        public final EaseCancel getEaseCancel() {
            return this.easeCancel;
        }

        /* renamed from: k, reason: from getter */
        public final EnhancedCleanlinessInfo getEnhancedCleanlinessInfo() {
            return this.enhancedCleanlinessInfo;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final ImportantInfo getImportantInfo() {
            return this.importantInfo;
        }

        /* renamed from: m, reason: from getter */
        public final InclusionsDetail getInclusionsDetail() {
            return this.inclusionsDetail;
        }

        /* renamed from: n */
        public final List<LoyaltyInfo> m205481n() {
            return this.loyaltyInfo;
        }

        /* renamed from: o */
        public final List<OfferBadge> m205482o() {
            return this.offerBadges;
        }

        /* renamed from: p, reason: from getter */
        public final OneKeyDetails getOneKeyDetails() {
            return this.oneKeyDetails;
        }

        /* renamed from: q, reason: from getter */
        public final OnlineCheckInInfo getOnlineCheckInInfo() {
            return this.onlineCheckInInfo;
        }

        /* renamed from: r */
        public final List<PairConfidenceMessage> m205485r() {
            return this.pairConfidenceMessages;
        }

        /* renamed from: s, reason: from getter */
        public final PaymentReassuranceMessage getPaymentReassuranceMessage() {
            return this.paymentReassuranceMessage;
        }

        /* renamed from: t, reason: from getter */
        public final PriceAlert getPriceAlert() {
            return this.priceAlert;
        }

        @NotNull
        public String toString() {
            return "CarDetail(reviewsSummary=" + this.reviewsSummary + ", deal=" + this.deal + ", easeCancel=" + this.easeCancel + ", oneKeyDetails=" + this.oneKeyDetails + ", priceAlert=" + this.priceAlert + ", saleUnlocked=" + this.saleUnlocked + ", dropOffCharge=" + this.dropOffCharge + ", vehicle=" + this.vehicle + ", vendor=" + this.vendor + ", rentalLocations=" + this.rentalLocations + ", tripsSaveItemWrapper=" + this.tripsSaveItemWrapper + ", promotions=" + this.promotions + ", inclusionsDetail=" + this.inclusionsDetail + ", availableAccessories=" + this.availableAccessories + ", importantInfo=" + this.importantInfo + ", actionableConfidenceMessages=" + this.actionableConfidenceMessages + ", pairConfidenceMessages=" + this.pairConfidenceMessages + ", paymentReassuranceMessage=" + this.paymentReassuranceMessage + ", additionalBenefits=" + this.additionalBenefits + ", priceDetails=" + this.priceDetails + ", priceSummary=" + this.priceSummary + ", reserveAction=" + this.reserveAction + ", shareFeedbackAction=" + this.shareFeedbackAction + ", loyaltyInfo=" + this.loyaltyInfo + ", variantsSummary=" + this.variantsSummary + ", carSearchLink=" + this.carSearchLink + ", offerBadges=" + this.offerBadges + ", detailSummary=" + this.detailSummary + ", onlineCheckInInfo=" + this.onlineCheckInInfo + ", skipTheCounterInfo=" + this.skipTheCounterInfo + ", enhancedCleanlinessInfo=" + this.enhancedCleanlinessInfo + ", rentalProtectionInfo=" + this.rentalProtectionInfo + ", carOfferToken=" + this.carOfferToken + ", directFeedbackListing=" + this.directFeedbackListing + ")";
        }

        /* renamed from: u, reason: from getter */
        public final PriceDetails getPriceDetails() {
            return this.priceDetails;
        }

        @NotNull
        /* renamed from: v, reason: from getter */
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
        }

        @NotNull
        /* renamed from: w */
        public final List<Promotion> m205490w() {
            return this.promotions;
        }

        @NotNull
        /* renamed from: x, reason: from getter */
        public final RentalLocations getRentalLocations() {
            return this.rentalLocations;
        }

        /* renamed from: y, reason: from getter */
        public final RentalProtectionInfo getRentalProtectionInfo() {
            return this.rentalProtectionInfo;
        }

        @NotNull
        /* renamed from: z, reason: from getter */
        public final ReserveAction getReserveAction() {
            return this.reserveAction;
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$m0;", "", "", "__typename", "Ltl/f8;", "detailFeature", "<init>", "(Ljava/lang/String;Ltl/f8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/f8;", "()Ltl/f8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$m0, reason: from toString */
    public static final /* data */ class FuelInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailFeature detailFeature;

        public FuelInfo(@NotNull String __typename, @NotNull DetailFeature detailFeature) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(detailFeature, "detailFeature");
            this.__typename = __typename;
            this.detailFeature = detailFeature;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DetailFeature getDetailFeature() {
            return this.detailFeature;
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
            if (!(other instanceof FuelInfo)) {
                return false;
            }
            FuelInfo fuelInfo = (FuelInfo) other;
            return Intrinsics.m123810e(this.__typename, fuelInfo.__typename) && Intrinsics.m123810e(this.detailFeature, fuelInfo.detailFeature);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.detailFeature.hashCode();
        }

        @NotNull
        public String toString() {
            return "FuelInfo(__typename=" + this.__typename + ", detailFeature=" + this.detailFeature + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrl/a$m1;", "", "Lrl/a$p0;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "", "additionalPaymentInfo", "<init>", "(Lrl/a$p0;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$p0;", "b", "()Lrl/a$p0;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$m1, reason: from toString */
    public static final /* data */ class PaymentInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon3 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> additionalPaymentInfo;

        public PaymentInfo(@NotNull Icon3 icon, @NotNull String text, List<String> list) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.text = text;
            this.additionalPaymentInfo = list;
        }

        /* renamed from: a */
        public final List<String> m205496a() {
            return this.additionalPaymentInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon3 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentInfo)) {
                return false;
            }
            PaymentInfo paymentInfo = (PaymentInfo) other;
            return Intrinsics.m123810e(this.icon, paymentInfo.icon) && Intrinsics.m123810e(this.text, paymentInfo.text) && Intrinsics.m123810e(this.additionalPaymentInfo, paymentInfo.additionalPaymentInfo);
        }

        public int hashCode() {
            int iHashCode = ((this.icon.hashCode() * 31) + this.text.hashCode()) * 31;
            List<String> list = this.additionalPaymentInfo;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "PaymentInfo(icon=" + this.icon + ", text=" + this.text + ", additionalPaymentInfo=" + this.additionalPaymentInfo + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$m2;", "", "", "__typename", "Ltl/j7;", "carShareFeedbackAction", "<init>", "(Ljava/lang/String;Ltl/j7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j7;", "()Ltl/j7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$m2, reason: from toString */
    public static final /* data */ class ShareFeedbackAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarShareFeedbackAction carShareFeedbackAction;

        public ShareFeedbackAction(@NotNull String __typename, @NotNull CarShareFeedbackAction carShareFeedbackAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carShareFeedbackAction, "carShareFeedbackAction");
            this.__typename = __typename;
            this.carShareFeedbackAction = carShareFeedbackAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarShareFeedbackAction getCarShareFeedbackAction() {
            return this.carShareFeedbackAction;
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
            if (!(other instanceof ShareFeedbackAction)) {
                return false;
            }
            ShareFeedbackAction shareFeedbackAction = (ShareFeedbackAction) other;
            return Intrinsics.m123810e(this.__typename, shareFeedbackAction.__typename) && Intrinsics.m123810e(this.carShareFeedbackAction, shareFeedbackAction.carShareFeedbackAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carShareFeedbackAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareFeedbackAction(__typename=" + this.__typename + ", carShareFeedbackAction=" + this.carShareFeedbackAction + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$n;", "", "", "__typename", "Ltl/m4;", "carPriceAdditionalInfo", "<init>", "(Ljava/lang/String;Ltl/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/m4;", "()Ltl/m4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$n, reason: from toString */
    public static final /* data */ class CarPriceAdditionalInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CarPriceAdditionalInfo carPriceAdditionalInfo;

        public CarPriceAdditionalInfo(@NotNull String __typename, @NotNull tl.CarPriceAdditionalInfo carPriceAdditionalInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPriceAdditionalInfo, "carPriceAdditionalInfo");
            this.__typename = __typename;
            this.carPriceAdditionalInfo = carPriceAdditionalInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CarPriceAdditionalInfo getCarPriceAdditionalInfo() {
            return this.carPriceAdditionalInfo;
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
            if (!(other instanceof CarPriceAdditionalInfo)) {
                return false;
            }
            CarPriceAdditionalInfo carPriceAdditionalInfo = (CarPriceAdditionalInfo) other;
            return Intrinsics.m123810e(this.__typename, carPriceAdditionalInfo.__typename) && Intrinsics.m123810e(this.carPriceAdditionalInfo, carPriceAdditionalInfo.carPriceAdditionalInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPriceAdditionalInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarPriceAdditionalInfo(__typename=" + this.__typename + ", carPriceAdditionalInfo=" + this.carPriceAdditionalInfo + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$n0;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$n0, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon1(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.icon, icon1.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/a$n1;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$n1, reason: from toString */
    public static final /* data */ class PaymentReassuranceMessage {

        /* renamed from: b */
        public static final int f263160b = 0;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public PaymentReassuranceMessage(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaymentReassuranceMessage) && Intrinsics.m123810e(this.value, ((PaymentReassuranceMessage) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentReassuranceMessage(value=" + this.value + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/a$n2;", "", "", "title", "", "Lrl/a$a1;", "infos", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$n2, reason: from toString */
    public static final /* data */ class SkipTheCounterInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Info1> infos;

        public SkipTheCounterInfo(@NotNull String title, @NotNull List<Info1> infos) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(infos, "infos");
            this.title = title;
            this.infos = infos;
        }

        @NotNull
        /* renamed from: a */
        public final List<Info1> m205506a() {
            return this.infos;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkipTheCounterInfo)) {
                return false;
            }
            SkipTheCounterInfo skipTheCounterInfo = (SkipTheCounterInfo) other;
            return Intrinsics.m123810e(this.title, skipTheCounterInfo.title) && Intrinsics.m123810e(this.infos, skipTheCounterInfo.infos);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.infos.hashCode();
        }

        @NotNull
        public String toString() {
            return "SkipTheCounterInfo(title=" + this.title + ", infos=" + this.infos + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$o;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$o, reason: from toString */
    public static final /* data */ class CarSearchLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public CarSearchLink(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof CarSearchLink)) {
                return false;
            }
            CarSearchLink carSearchLink = (CarSearchLink) other;
            return Intrinsics.m123810e(this.__typename, carSearchLink.__typename) && Intrinsics.m123810e(this.carActionableItem, carSearchLink.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarSearchLink(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$o0;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$o0, reason: from toString */
    public static final /* data */ class Icon2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon2(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon2)) {
                return false;
            }
            Icon2 icon2 = (Icon2) other;
            return Intrinsics.m123810e(this.__typename, icon2.__typename) && Intrinsics.m123810e(this.icon, icon2.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon2(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$o1;", "", "", "__typename", "Ltl/w6;", "carRentalLocationDetail", "<init>", "(Ljava/lang/String;Ltl/w6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/w6;", "()Ltl/w6;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$o1, reason: from toString */
    public static final /* data */ class PickUpLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarRentalLocationDetail carRentalLocationDetail;

        public PickUpLocation(@NotNull String __typename, @NotNull CarRentalLocationDetail carRentalLocationDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRentalLocationDetail, "carRentalLocationDetail");
            this.__typename = __typename;
            this.carRentalLocationDetail = carRentalLocationDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarRentalLocationDetail getCarRentalLocationDetail() {
            return this.carRentalLocationDetail;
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
            if (!(other instanceof PickUpLocation)) {
                return false;
            }
            PickUpLocation pickUpLocation = (PickUpLocation) other;
            return Intrinsics.m123810e(this.__typename, pickUpLocation.__typename) && Intrinsics.m123810e(this.carRentalLocationDetail, pickUpLocation.carRentalLocationDetail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRentalLocationDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpLocation(__typename=" + this.__typename + ", carRentalLocationDetail=" + this.carRentalLocationDetail + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrl/a$o2;", "", "", "title", "total", "", "Lrl/a$e1;", "lineItems", "Lrl/a$h1;", "notIncludedInTotal", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrl/a$h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Ljava/util/List;", "()Ljava/util/List;", "Lrl/a$h1;", "()Lrl/a$h1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$o2, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String total;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<LineItem> lineItems;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final NotIncludedInTotal notIncludedInTotal;

        public Summary(@NotNull String title, @NotNull String total, @NotNull List<LineItem> lineItems, NotIncludedInTotal notIncludedInTotal) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(lineItems, "lineItems");
            this.title = title;
            this.total = total;
            this.lineItems = lineItems;
            this.notIncludedInTotal = notIncludedInTotal;
        }

        @NotNull
        /* renamed from: a */
        public final List<LineItem> m205514a() {
            return this.lineItems;
        }

        /* renamed from: b, reason: from getter */
        public final NotIncludedInTotal getNotIncludedInTotal() {
            return this.notIncludedInTotal;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.title, summary.title) && Intrinsics.m123810e(this.total, summary.total) && Intrinsics.m123810e(this.lineItems, summary.lineItems) && Intrinsics.m123810e(this.notIncludedInTotal, summary.notIncludedInTotal);
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.total.hashCode()) * 31) + this.lineItems.hashCode()) * 31;
            NotIncludedInTotal notIncludedInTotal = this.notIncludedInTotal;
            return iHashCode + (notIncludedInTotal == null ? 0 : notIncludedInTotal.hashCode());
        }

        @NotNull
        public String toString() {
            return "Summary(title=" + this.title + ", total=" + this.total + ", lineItems=" + this.lineItems + ", notIncludedInTotal=" + this.notIncludedInTotal + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$p;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$p, reason: from toString */
    public static final /* data */ class CloseAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public CloseAction(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof CloseAction)) {
                return false;
            }
            CloseAction closeAction = (CloseAction) other;
            return Intrinsics.m123810e(this.__typename, closeAction.__typename) && Intrinsics.m123810e(this.carAction, closeAction.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAction(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$p0;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$p0, reason: from toString */
    public static final /* data */ class Icon3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon3(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon3)) {
                return false;
            }
            Icon3 icon3 = (Icon3) other;
            return Intrinsics.m123810e(this.__typename, icon3.__typename) && Intrinsics.m123810e(this.icon, icon3.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon3(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$p1;", "", "", "__typename", "Ltl/n9;", "pickUpInstructions", "<init>", "(Ljava/lang/String;Ltl/n9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/n9;", "()Ltl/n9;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$p1, reason: from toString */
    public static final /* data */ class PickUpLocationInstructions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PickUpInstructions pickUpInstructions;

        public PickUpLocationInstructions(@NotNull String __typename, @NotNull PickUpInstructions pickUpInstructions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pickUpInstructions, "pickUpInstructions");
            this.__typename = __typename;
            this.pickUpInstructions = pickUpInstructions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PickUpInstructions getPickUpInstructions() {
            return this.pickUpInstructions;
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
            if (!(other instanceof PickUpLocationInstructions)) {
                return false;
            }
            PickUpLocationInstructions pickUpLocationInstructions = (PickUpLocationInstructions) other;
            return Intrinsics.m123810e(this.__typename, pickUpLocationInstructions.__typename) && Intrinsics.m123810e(this.pickUpInstructions, pickUpLocationInstructions.pickUpInstructions);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pickUpInstructions.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpLocationInstructions(__typename=" + this.__typename + ", pickUpInstructions=" + this.pickUpInstructions + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lrl/a$p2;", "", "Lrl/a$s0;", IconElement.JSON_PROPERTY_ICON, "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lrl/a$s0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$s0;", "()Lrl/a$s0;", "b", "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$p2, reason: from toString */
    public static final /* data */ class Theme {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String label;

        public Theme(Icon icon, String str) {
            this.icon = icon;
            this.label = str;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Theme)) {
                return false;
            }
            Theme theme = (Theme) other;
            return Intrinsics.m123810e(this.icon, theme.icon) && Intrinsics.m123810e(this.label, theme.label);
        }

        public int hashCode() {
            Icon icon = this.icon;
            int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
            String str = this.label;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Theme(icon=" + this.icon + ", label=" + this.label + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$q;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$q, reason: from toString */
    public static final /* data */ class CloseIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public CloseIcon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof CloseIcon)) {
                return false;
            }
            CloseIcon closeIcon = (CloseIcon) other;
            return Intrinsics.m123810e(this.__typename, closeIcon.__typename) && Intrinsics.m123810e(this.icon, closeIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$q0;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$q0, reason: from toString */
    public static final /* data */ class Icon4 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon4(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon4)) {
                return false;
            }
            Icon4 icon4 = (Icon4) other;
            return Intrinsics.m123810e(this.__typename, icon4.__typename) && Intrinsics.m123810e(this.icon, icon4.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon4(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$q1;", "", "", "__typename", "Ltl/p9;", "pickupRequirement", "<init>", "(Ljava/lang/String;Ltl/p9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/p9;", "()Ltl/p9;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$q1, reason: from toString */
    public static final /* data */ class PickupRequirement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.PickupRequirement pickupRequirement;

        public PickupRequirement(@NotNull String __typename, @NotNull tl.PickupRequirement pickupRequirement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pickupRequirement, "pickupRequirement");
            this.__typename = __typename;
            this.pickupRequirement = pickupRequirement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.PickupRequirement getPickupRequirement() {
            return this.pickupRequirement;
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
            if (!(other instanceof PickupRequirement)) {
                return false;
            }
            PickupRequirement pickupRequirement = (PickupRequirement) other;
            return Intrinsics.m123810e(this.__typename, pickupRequirement.__typename) && Intrinsics.m123810e(this.pickupRequirement, pickupRequirement.pickupRequirement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pickupRequirement.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickupRequirement(__typename=" + this.__typename + ", pickupRequirement=" + this.pickupRequirement + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lrl/a$q2;", "", "Lrl/a$r0;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lrl/a$r0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$r0;", "()Lrl/a$r0;", "b", "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$q2, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon5 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Title(@NotNull Icon5 icon, @NotNull String text) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon5 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.icon, title.icon) && Intrinsics.m123810e(this.text, title.text);
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(icon=" + this.icon + ", text=" + this.text + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrl/a$r;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$r, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m205534a() {
            return "query carDetail($context: ContextInput!, $carDetailContext: CarDetailContextInput!, $carsDomainRequestContext: CarsDomainRequestContextInput) { carDetail(context: $context, carDetailContext: $carDetailContext, carsDomainRequestContext: $carsDomainRequestContext) { reviewsSummary { title recommendedRate recommendedText topReviews dialogTrigger { __typename ...carActionableItem } dialogContent { description totalRatings disclaimerTitle disclaimerFullDescription disclaimerTextList disclaimerLink { __typename ...carActionableItem } userFeedback { __typename ...userFeedback } reviewBreakdown { heading description percentage score } reviewsSeeMoreAction { text analytics { __typename ...carAnalytics } } reviews { text rentalDuration author classificationName expandButton { expandButton collapseButton } submissionTime themes { icon { id } label } } disclaimerTitleAction { __typename ...carActionableItem } } } deal { __typename ...carDetailMessagingCard } easeCancel { __typename ...carDetailMessagingCard } oneKeyDetails { earnBanner { __typename ...carOfferBadge } isOfferEligibleForBurn isOneKeyEnrolled } priceAlert { __typename ...carDetailMessagingCard } saleUnlocked { __typename ...carDetailMessagingCard } dropOffCharge { __typename ...carDetailMessagingCard } vehicle { image { __typename ...image } category description attributes { __typename ...detailFeature } features { __typename ...detailFeature } fuelInfo { __typename ...detailFeature } } vendor { image { __typename ...image } } rentalLocations { title isLocationDataMerged pickUpLocation { __typename ...carRentalLocationDetail } dropOffLocation { __typename ...carRentalLocationDetail } pickUpLocationInstructions { __typename ...pickUpInstructions } pickupRequirementDetailsForSupplier { __typename ...carPickupRequirementDetailsForSupplier } pickupRequirement { __typename ...pickupRequirement } } tripsSaveItemWrapper { tripsSaveItem { __typename ...tripsSaveItem } variant } promotions { icon { __typename ...icon } text additionalInfo } inclusionsDetail { title text inclusions { icon { __typename ...icon } title summary description analytics { __typename ...carAnalytics } } } availableAccessories { title description accessories { id name price pricePeriod selectionState analytics { __typename ...carAnalytics } accessibility token } } importantInfo { title infos importantInfoItems { name subtext description analytics { __typename ...carAnalytics } } rulesAndRestrictions { __typename ...carActionableItem } } actionableConfidenceMessages { __typename ...carPhrase } pairConfidenceMessages { __typename ...carPhrase } paymentReassuranceMessage { value } additionalBenefits { headingText benefits { __typename ...carPhrase } } priceDetails { title closeAction { __typename ...carAction } closeIcon { __typename ...icon } breakupSection { __typename ...carBreakupComponent } summary { title total lineItems { __typename ...carBreakupLineItem } notIncludedInTotal { __typename ...carBreakupComponent } } priceDetailsButton { __typename ...carActionableItem } } priceSummary { lead { __typename ...carPriceInfo price { __typename ...detailMoney } } total { __typename ...carPriceInfo price { __typename ...detailMoney } } strikeThroughFirst loyaltyPointsOption { formattedPoints leadingCaption pointsFirst } reference { additionalInfo price { __typename ...detailMoney } } paymentInfo { icon { __typename ...icon } text additionalPaymentInfo } floatingCTAPriceDetailsAnalytics { __typename ...carAnalytics } floatingCTAReserveButtonAnalytics { __typename ...carAnalytics } discountBadge { __typename ...carOfferBadge } carPriceAdditionalInfo { __typename ...carPriceAdditionalInfo } priceAdditionalInfo accessibility } reserveAction { __typename ...carActionableItem } shareFeedbackAction { __typename ...carShareFeedbackAction } loyaltyInfo { __typename ...carPhrase } variantsSummary { title variants { title } } carSearchLink { __typename ...carActionableItem } offerBadges { __typename ...carOfferBadge } detailSummary { pageTitle } onlineCheckInInfo { title infos { __typename ...carPhrase } } skipTheCounterInfo { title infos { __typename ...carPhrase } } enhancedCleanlinessInfo { title infos { icon { __typename ...icon } text } seeAllAction { __typename ...carActionableItem } vendorCleanlinessBadge { value } infoProviderText dialog { images { value } title description content { title { icon { __typename ...icon } text } infos } carouselButtonAllyStrings } } rentalProtectionInfo { title rentalProtectionCard { __typename ...rentalProtectionCard } } carOfferToken directFeedbackListing { __typename callToAction { __typename ...directFeedbackCallToAction } } } }  fragment carAnalytics on CarAnalytics { __typename linkName referrerId }  fragment carAction on CarAction { actionType accessibility analytics { __typename ...carAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment carActionableItem on CarActionableItem { url { value relativePath } action { __typename ...carAction } text icon { __typename ...icon } tel { phoneNumber value } }  fragment userFeedbackOption on UserFeedbackOption { __typename inputHeading inputTextPlaceholder option { __typename ...carActionableItem } }  fragment userFeedback on UserFeedback { __typename options { __typename ...userFeedbackOption } submit { __typename ...carActionableItem } submitConfirmation userSurveyTitle }  fragment carsRichText on CarsRichText { value theme style }  fragment carOfferBadge on CarOfferBadge { __typename icon { __typename ...icon } mark { id url { value } } text theme }  fragment dialogContentCarPhrase on CarPhrase { __typename ... on CarPhraseText { text } ... on CarsRichText { value style } ... on CarActionableItem { __typename ...carActionableItem } ... on CarOfferBadge { __typename ...carOfferBadge } }  fragment carsDialog on CarsDialog { title text buttonText content { header { __typename ...dialogContentCarPhrase } body { __typename title { __typename ...dialogContentCarPhrase } body { __typename ...dialogContentCarPhrase } } footer { __typename ...dialogContentCarPhrase } } type }  fragment carDialogConfidenceMessage on CarDialogConfidenceMessage { text icon { __typename ...icon } openDialogAction { __typename ...carAction } dialogContent { __typename ...carsDialog } iconMobileRender theme }  fragment carPhrase on CarPhrase { __typename ... on CarPhraseText { text } ... on CarPhrasePairText { richText { __typename ...carsRichText } richSubText { __typename ...carsRichText } } ... on CarPhraseIconText { text theme icon { __typename ...icon } } ... on CarActionableItem { __typename ...carActionableItem } ... on CarDialogConfidenceMessage { __typename ...carDialogConfidenceMessage } ... on CarsRichText { __typename ...carsRichText } ... on CarPhraseMark { description name text } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment carDetailMessagingCard on CarMessagingCard { __typename cardTitle { __typename ...carsRichText } cardDescriptions { __typename ...carPhrase } links { __typename ...carActionableItem } mark illustrationURL { __typename value } icon { __typename ...iconFragment } dialog { __typename ...carsDialog } analytics { __typename ...carAnalytics } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment detailFeature on VehicleFeature { icon { __typename ...icon } text info { vehicleFeatureDialog { title text buttonText } carActionableItem { __typename ...carActionableItem } } }  fragment carVendorLocationInfo on CarVendorLocationInfo { icon { __typename ...icon } text locationSubInfo }  fragment coordinates on Coordinates { latitude longitude }  fragment carDetailsMapBounds on CarDetailsMapBounds { northeast { __typename ...coordinates } southwest { __typename ...coordinates } }  fragment carDetailsMapLocationCard on CarDetailsMapLocationCard { __typename addressText locationSubInfo vendorName vendorImage { __typename ...image } closeButton { __typename ...carActionableItem } getDirectionButton { __typename ...carActionableItem } }  fragment carDetailsCardMapMarker on CarDetailsCardMapMarker { labelText type action { __typename ...carAction } coordinates { __typename ...coordinates } icon { __typename ...icon } itemCard { __typename ...carDetailsMapLocationCard } }  fragment carDetailsMap on CarDetailsMap { title dialogAccessibility zoomLevel bounds { __typename ...carDetailsMapBounds } center { __typename ...coordinates } closeButton { __typename ...carActionableItem } marker { __typename ...carDetailsCardMapMarker } viewInMapButton { __typename ...carActionableItem } }  fragment carRentalLocationDetail on CarRentalLocationDetail { title dateTime { __typename ...carVendorLocationInfo } address { __typename ...carVendorLocationInfo } hoursOfOperation { __typename ...carVendorLocationInfo } instruction { __typename ...carVendorLocationInfo } mapData { __typename ...carDetailsMap } }  fragment pickUpInstructions on PickUpInstructions { description title }  fragment carPickupRequirementDetailsForSupplier on CarPickupRequirementDetailsForSupplier { text title }  fragment cardRequirement on CarPickupRequirementInfo { text icon { __typename ...icon } action { __typename ...carActionableItem } }  fragment pickupRequirement on CarPickupRequirementDetail { title cardRequirement { __typename ...cardRequirement } licenseRequirement { __typename ...cardRequirement } pickUpRequirementAnalytics { __typename ...carAnalytics } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment carPriceBreakupDialogLineItem on CarBreakupLineItem { text value subText }  fragment carBreakupLineItem on CarBreakupLineItem { icon { __typename ...icon } mark { id } dialogContent { commonDialog { title text buttonText } breakupContent { __typename ...carPriceBreakupDialogLineItem } } openDialogAction { __typename ...carAction } text accessibility subText value theme richValue { __typename ...carsRichText } }  fragment carBreakupComponent on CarBreakupComponent { id title lineItems { __typename ...carBreakupLineItem } }  fragment carPriceInfo on CarPriceInfo { accessibility qualifier formattedValue }  fragment detailMoney on Money { amount formatted currencyInfo { code name symbol } }  fragment carPriceAdditionalInfo on CarPriceAdditionalInfo { accessibilityIdentifier { accessibilityLabel objectIdentifier } priceAdditionalInfo }  fragment carShareFeedbackAction on CarShareFeedbackAction { __typename button { __typename ...carActionableItem } text }  fragment rentalProtectionCard on RentalProtectionCard { title infos { icon { __typename ...icon } text } seeDetailsAction { __typename ...carActionableItem } priceSummary pricePeriod offerBadge { __typename ...carOfferBadge } dialog { title description content { title description { icon { __typename ...icon } text } } } selected clickAction { __typename ...carActionableItem } }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment directFeedbackCallToAction on DirectFeedbackCallToAction { promptId eager callToAction { __typename ...uiPrimaryButton ...uiSecondaryButton ...uITertiaryButton ...egdsStandardLink ...egdsInlineLink } postSubmitDisplay { __typename ...uiPrimaryButton ...uiSecondaryButton ...uITertiaryButton ...egdsStandardLink ...egdsInlineLink ...egdsSpannableText } contextValues { key value } sheetType }";
        }

        public Companion() {
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$r0;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$r0, reason: from toString */
    public static final /* data */ class Icon5 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon5(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon5)) {
                return false;
            }
            Icon5 icon5 = (Icon5) other;
            return Intrinsics.m123810e(this.__typename, icon5.__typename) && Intrinsics.m123810e(this.icon, icon5.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon5(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$r1;", "", "", "__typename", "Ltl/k4;", "carPickupRequirementDetailsForSupplier", "<init>", "(Ljava/lang/String;Ltl/k4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/k4;", "()Ltl/k4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$r1, reason: from toString */
    public static final /* data */ class PickupRequirementDetailsForSupplier {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier;

        public PickupRequirementDetailsForSupplier(@NotNull String __typename, @NotNull CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPickupRequirementDetailsForSupplier, "carPickupRequirementDetailsForSupplier");
            this.__typename = __typename;
            this.carPickupRequirementDetailsForSupplier = carPickupRequirementDetailsForSupplier;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPickupRequirementDetailsForSupplier getCarPickupRequirementDetailsForSupplier() {
            return this.carPickupRequirementDetailsForSupplier;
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
            if (!(other instanceof PickupRequirementDetailsForSupplier)) {
                return false;
            }
            PickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier = (PickupRequirementDetailsForSupplier) other;
            return Intrinsics.m123810e(this.__typename, pickupRequirementDetailsForSupplier.__typename) && Intrinsics.m123810e(this.carPickupRequirementDetailsForSupplier, pickupRequirementDetailsForSupplier.carPickupRequirementDetailsForSupplier);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPickupRequirementDetailsForSupplier.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickupRequirementDetailsForSupplier(__typename=" + this.__typename + ", carPickupRequirementDetailsForSupplier=" + this.carPickupRequirementDetailsForSupplier + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrl/a$r2;", "", "", "__typename", "Lrl/a$s1;", AppsFlyerConstants.PRICE, "Ltl/t4;", "carPriceInfo", "<init>", "(Ljava/lang/String;Lrl/a$s1;Ltl/t4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrl/a$s1;", "()Lrl/a$s1;", "Ltl/t4;", "()Ltl/t4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$r2, reason: from toString */
    public static final /* data */ class Total {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Price1 price;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPriceInfo carPriceInfo;

        public Total(@NotNull String __typename, @NotNull Price1 price, @NotNull CarPriceInfo carPriceInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(carPriceInfo, "carPriceInfo");
            this.__typename = __typename;
            this.price = price;
            this.carPriceInfo = carPriceInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPriceInfo getCarPriceInfo() {
            return this.carPriceInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Price1 getPrice() {
            return this.price;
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
            if (!(other instanceof Total)) {
                return false;
            }
            Total total = (Total) other;
            return Intrinsics.m123810e(this.__typename, total.__typename) && Intrinsics.m123810e(this.price, total.price) && Intrinsics.m123810e(this.carPriceInfo, total.carPriceInfo);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.price.hashCode()) * 31) + this.carPriceInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Total(__typename=" + this.__typename + ", price=" + this.price + ", carPriceInfo=" + this.carPriceInfo + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrl/a$s;", "", "Lrl/a$q2;", "title", "", "", "infos", "<init>", "(Lrl/a$q2;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$q2;", "b", "()Lrl/a$q2;", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$s, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> infos;

        public Content(@NotNull Title title, @NotNull List<String> infos) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(infos, "infos");
            this.title = title;
            this.infos = infos;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m205542a() {
            return this.infos;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.title, content.title) && Intrinsics.m123810e(this.infos, content.infos);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.infos.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(title=" + this.title + ", infos=" + this.infos + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/a$s0;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$s0, reason: from toString */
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

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$s1;", "", "", "__typename", "Ltl/l8;", "detailMoney", "<init>", "(Ljava/lang/String;Ltl/l8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/l8;", "()Ltl/l8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$s1, reason: from toString */
    public static final /* data */ class Price1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailMoney detailMoney;

        public Price1(@NotNull String __typename, @NotNull DetailMoney detailMoney) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(detailMoney, "detailMoney");
            this.__typename = __typename;
            this.detailMoney = detailMoney;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DetailMoney getDetailMoney() {
            return this.detailMoney;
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
            if (!(other instanceof Price1)) {
                return false;
            }
            Price1 price1 = (Price1) other;
            return Intrinsics.m123810e(this.__typename, price1.__typename) && Intrinsics.m123810e(this.detailMoney, price1.detailMoney);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.detailMoney.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price1(__typename=" + this.__typename + ", detailMoney=" + this.detailMoney + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$s2;", "", "", "__typename", "Ls30/zj;", "tripsSaveItem", "<init>", "(Ljava/lang/String;Ls30/zj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/zj;", "()Ls30/zj;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$s2, reason: from toString */
    public static final /* data */ class TripsSaveItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s30.TripsSaveItem tripsSaveItem;

        public TripsSaveItem(@NotNull String __typename, @NotNull s30.TripsSaveItem tripsSaveItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
            this.__typename = __typename;
            this.tripsSaveItem = tripsSaveItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s30.TripsSaveItem getTripsSaveItem() {
            return this.tripsSaveItem;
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
            if (!(other instanceof TripsSaveItem)) {
                return false;
            }
            TripsSaveItem tripsSaveItem = (TripsSaveItem) other;
            return Intrinsics.m123810e(this.__typename, tripsSaveItem.__typename) && Intrinsics.m123810e(this.tripsSaveItem, tripsSaveItem.tripsSaveItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSaveItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsSaveItem(__typename=" + this.__typename + ", tripsSaveItem=" + this.tripsSaveItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrl/a$t;", "Lma/y0$a;", "Lrl/a$m;", "carDetail", "<init>", "(Lrl/a$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrl/a$m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrl/a$m;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$t, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetail carDetail;

        public Data(@NotNull CarDetail carDetail) {
            Intrinsics.checkNotNullParameter(carDetail, "carDetail");
            this.carDetail = carDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetail getCarDetail() {
            return this.carDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.carDetail, ((Data) other).carDetail);
        }

        public int hashCode() {
            return this.carDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(carDetail=" + this.carDetail + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$t0;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$t0, reason: from toString */
    public static final /* data */ class Image1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image1(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image1)) {
                return false;
            }
            Image1 image1 = (Image1) other;
            return Intrinsics.m123810e(this.__typename, image1.__typename) && Intrinsics.m123810e(this.image, image1.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image1(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$t1;", "", "", "__typename", "Ltl/l8;", "detailMoney", "<init>", "(Ljava/lang/String;Ltl/l8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/l8;", "()Ltl/l8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$t1, reason: from toString */
    public static final /* data */ class Price2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailMoney detailMoney;

        public Price2(@NotNull String __typename, @NotNull DetailMoney detailMoney) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(detailMoney, "detailMoney");
            this.__typename = __typename;
            this.detailMoney = detailMoney;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DetailMoney getDetailMoney() {
            return this.detailMoney;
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
            if (!(other instanceof Price2)) {
                return false;
            }
            Price2 price2 = (Price2) other;
            return Intrinsics.m123810e(this.__typename, price2.__typename) && Intrinsics.m123810e(this.detailMoney, price2.detailMoney);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.detailMoney.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price2(__typename=" + this.__typename + ", detailMoney=" + this.detailMoney + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrl/a$t2;", "", "Lrl/a$s2;", "tripsSaveItem", "Lmd0/r04;", "variant", "<init>", "(Lrl/a$s2;Lmd0/r04;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$s2;", "()Lrl/a$s2;", "b", "Lmd0/r04;", "()Lmd0/r04;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$t2, reason: from toString */
    public static final /* data */ class TripsSaveItemWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSaveItem tripsSaveItem;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final r04 variant;

        public TripsSaveItemWrapper(@NotNull TripsSaveItem tripsSaveItem, r04 r04Var) {
            Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
            this.tripsSaveItem = tripsSaveItem;
            this.variant = r04Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSaveItem getTripsSaveItem() {
            return this.tripsSaveItem;
        }

        /* renamed from: b, reason: from getter */
        public final r04 getVariant() {
            return this.variant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsSaveItemWrapper)) {
                return false;
            }
            TripsSaveItemWrapper tripsSaveItemWrapper = (TripsSaveItemWrapper) other;
            return Intrinsics.m123810e(this.tripsSaveItem, tripsSaveItemWrapper.tripsSaveItem) && this.variant == tripsSaveItemWrapper.variant;
        }

        public int hashCode() {
            int iHashCode = this.tripsSaveItem.hashCode() * 31;
            r04 r04Var = this.variant;
            return iHashCode + (r04Var == null ? 0 : r04Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripsSaveItemWrapper(tripsSaveItem=" + this.tripsSaveItem + ", variant=" + this.variant + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$u;", "", "", "__typename", "Ltl/z;", "carDetailMessagingCard", "<init>", "(Ljava/lang/String;Ltl/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/z;", "()Ltl/z;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$u, reason: from toString */
    public static final /* data */ class Deal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetailMessagingCard carDetailMessagingCard;

        public Deal(@NotNull String __typename, @NotNull CarDetailMessagingCard carDetailMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDetailMessagingCard, "carDetailMessagingCard");
            this.__typename = __typename;
            this.carDetailMessagingCard = carDetailMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetailMessagingCard getCarDetailMessagingCard() {
            return this.carDetailMessagingCard;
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
            if (!(other instanceof Deal)) {
                return false;
            }
            Deal deal = (Deal) other;
            return Intrinsics.m123810e(this.__typename, deal.__typename) && Intrinsics.m123810e(this.carDetailMessagingCard, deal.carDetailMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDetailMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Deal(__typename=" + this.__typename + ", carDetailMessagingCard=" + this.carDetailMessagingCard + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/a$u0;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$u0, reason: from toString */
    public static final /* data */ class Image2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Image2(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image2) && Intrinsics.m123810e(this.value, ((Image2) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image2(value=" + this.value + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$u1;", "", "", "__typename", "Ltl/l8;", "detailMoney", "<init>", "(Ljava/lang/String;Ltl/l8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/l8;", "()Ltl/l8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$u1, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailMoney detailMoney;

        public Price(@NotNull String __typename, @NotNull DetailMoney detailMoney) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(detailMoney, "detailMoney");
            this.__typename = __typename;
            this.detailMoney = detailMoney;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DetailMoney getDetailMoney() {
            return this.detailMoney;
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
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.detailMoney, price.detailMoney);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.detailMoney.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", detailMoney=" + this.detailMoney + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$u2;", "", "", "__typename", "Ltl/fa;", "userFeedback", "<init>", "(Ljava/lang/String;Ltl/fa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/fa;", "()Ltl/fa;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$u2, reason: from toString */
    public static final /* data */ class UserFeedback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.UserFeedback userFeedback;

        public UserFeedback(@NotNull String __typename, @NotNull tl.UserFeedback userFeedback) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(userFeedback, "userFeedback");
            this.__typename = __typename;
            this.userFeedback = userFeedback;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.UserFeedback getUserFeedback() {
            return this.userFeedback;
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
            if (!(other instanceof UserFeedback)) {
                return false;
            }
            UserFeedback userFeedback = (UserFeedback) other;
            return Intrinsics.m123810e(this.__typename, userFeedback.__typename) && Intrinsics.m123810e(this.userFeedback, userFeedback.userFeedback);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.userFeedback.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserFeedback(__typename=" + this.__typename + ", userFeedback=" + this.userFeedback + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/a$v;", "", "", "pageTitle", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$v, reason: from toString */
    public static final /* data */ class DetailSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageTitle;

        public DetailSummary(@NotNull String pageTitle) {
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            this.pageTitle = pageTitle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPageTitle() {
            return this.pageTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DetailSummary) && Intrinsics.m123810e(this.pageTitle, ((DetailSummary) other).pageTitle);
        }

        public int hashCode() {
            return this.pageTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailSummary(pageTitle=" + this.pageTitle + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$v0;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$v0, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$v1;", "", "", "__typename", "Ltl/z;", "carDetailMessagingCard", "<init>", "(Ljava/lang/String;Ltl/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/z;", "()Ltl/z;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$v1, reason: from toString */
    public static final /* data */ class PriceAlert {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetailMessagingCard carDetailMessagingCard;

        public PriceAlert(@NotNull String __typename, @NotNull CarDetailMessagingCard carDetailMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDetailMessagingCard, "carDetailMessagingCard");
            this.__typename = __typename;
            this.carDetailMessagingCard = carDetailMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetailMessagingCard getCarDetailMessagingCard() {
            return this.carDetailMessagingCard;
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
            if (!(other instanceof PriceAlert)) {
                return false;
            }
            PriceAlert priceAlert = (PriceAlert) other;
            return Intrinsics.m123810e(this.__typename, priceAlert.__typename) && Intrinsics.m123810e(this.carDetailMessagingCard, priceAlert.carDetailMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDetailMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceAlert(__typename=" + this.__typename + ", carDetailMessagingCard=" + this.carDetailMessagingCard + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/a$v2;", "", "", "title", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$v2, reason: from toString */
    public static final /* data */ class Variant {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        public Variant(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Variant) && Intrinsics.m123810e(this.title, ((Variant) other).title);
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "Variant(title=" + this.title + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u000eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001e"}, m122960d2 = {"Lrl/a$w;", "", "", "Lrl/a$u0;", "images", "", "title", "description", "Lrl/a$s;", "content", "carouselButtonAllyStrings", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$w, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Image2> images;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> content;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<String> carouselButtonAllyStrings;

        public Dialog(List<Image2> list, @NotNull String title, @NotNull String description, @NotNull List<Content> content, List<String> list2) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(content, "content");
            this.images = list;
            this.title = title;
            this.description = description;
            this.content = content;
            this.carouselButtonAllyStrings = list2;
        }

        /* renamed from: a */
        public final List<String> m205569a() {
            return this.carouselButtonAllyStrings;
        }

        @NotNull
        /* renamed from: b */
        public final List<Content> m205570b() {
            return this.content;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: d */
        public final List<Image2> m205572d() {
            return this.images;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.images, dialog.images) && Intrinsics.m123810e(this.title, dialog.title) && Intrinsics.m123810e(this.description, dialog.description) && Intrinsics.m123810e(this.content, dialog.content) && Intrinsics.m123810e(this.carouselButtonAllyStrings, dialog.carouselButtonAllyStrings);
        }

        public int hashCode() {
            List<Image2> list = this.images;
            int iHashCode = (((((((list == null ? 0 : list.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.content.hashCode()) * 31;
            List<String> list2 = this.carouselButtonAllyStrings;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Dialog(images=" + this.images + ", title=" + this.title + ", description=" + this.description + ", content=" + this.content + ", carouselButtonAllyStrings=" + this.carouselButtonAllyStrings + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrl/a$w0;", "", "", "title", "", "infos", "Lrl/a$x0;", "importantInfoItems", "Lrl/a$j2;", "rulesAndRestrictions", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lrl/a$j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/a$j2;", "()Lrl/a$j2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$w0, reason: from toString */
    public static final /* data */ class ImportantInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> infos;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ImportantInfoItem> importantInfoItems;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final RulesAndRestrictions rulesAndRestrictions;

        public ImportantInfo(@NotNull String title, @NotNull List<String> infos, @NotNull List<ImportantInfoItem> importantInfoItems, @NotNull RulesAndRestrictions rulesAndRestrictions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(infos, "infos");
            Intrinsics.checkNotNullParameter(importantInfoItems, "importantInfoItems");
            Intrinsics.checkNotNullParameter(rulesAndRestrictions, "rulesAndRestrictions");
            this.title = title;
            this.infos = infos;
            this.importantInfoItems = importantInfoItems;
            this.rulesAndRestrictions = rulesAndRestrictions;
        }

        @NotNull
        /* renamed from: a */
        public final List<ImportantInfoItem> m205574a() {
            return this.importantInfoItems;
        }

        @NotNull
        /* renamed from: b */
        public final List<String> m205575b() {
            return this.infos;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RulesAndRestrictions getRulesAndRestrictions() {
            return this.rulesAndRestrictions;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImportantInfo)) {
                return false;
            }
            ImportantInfo importantInfo = (ImportantInfo) other;
            return Intrinsics.m123810e(this.title, importantInfo.title) && Intrinsics.m123810e(this.infos, importantInfo.infos) && Intrinsics.m123810e(this.importantInfoItems, importantInfo.importantInfoItems) && Intrinsics.m123810e(this.rulesAndRestrictions, importantInfo.rulesAndRestrictions);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.infos.hashCode()) * 31) + this.importantInfoItems.hashCode()) * 31) + this.rulesAndRestrictions.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImportantInfo(title=" + this.title + ", infos=" + this.infos + ", importantInfoItems=" + this.importantInfoItems + ", rulesAndRestrictions=" + this.rulesAndRestrictions + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\b#\u0010*¨\u0006+"}, m122960d2 = {"Lrl/a$w1;", "", "", "title", "Lrl/a$p;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "Lrl/a$q;", "closeIcon", "", "Lrl/a$k;", "breakupSection", "Lrl/a$o2;", OTUXParamsKeys.OT_UX_SUMMARY, "Lrl/a$x1;", "priceDetailsButton", "<init>", "(Ljava/lang/String;Lrl/a$p;Lrl/a$q;Ljava/util/List;Lrl/a$o2;Lrl/a$x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lrl/a$p;", "()Lrl/a$p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/a$q;", "()Lrl/a$q;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Lrl/a$o2;", "()Lrl/a$o2;", "Lrl/a$x1;", "()Lrl/a$x1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$w1, reason: from toString */
    public static final /* data */ class PriceDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseAction closeAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseIcon closeIcon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<BreakupSection> breakupSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Summary summary;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceDetailsButton priceDetailsButton;

        public PriceDetails(@NotNull String title, @NotNull CloseAction closeAction, @NotNull CloseIcon closeIcon, @NotNull List<BreakupSection> breakupSection, @NotNull Summary summary, @NotNull PriceDetailsButton priceDetailsButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
            Intrinsics.checkNotNullParameter(closeIcon, "closeIcon");
            Intrinsics.checkNotNullParameter(breakupSection, "breakupSection");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(priceDetailsButton, "priceDetailsButton");
            this.title = title;
            this.closeAction = closeAction;
            this.closeIcon = closeIcon;
            this.breakupSection = breakupSection;
            this.summary = summary;
            this.priceDetailsButton = priceDetailsButton;
        }

        @NotNull
        /* renamed from: a */
        public final List<BreakupSection> m205578a() {
            return this.breakupSection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CloseAction getCloseAction() {
            return this.closeAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final CloseIcon getCloseIcon() {
            return this.closeIcon;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PriceDetailsButton getPriceDetailsButton() {
            return this.priceDetailsButton;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceDetails)) {
                return false;
            }
            PriceDetails priceDetails = (PriceDetails) other;
            return Intrinsics.m123810e(this.title, priceDetails.title) && Intrinsics.m123810e(this.closeAction, priceDetails.closeAction) && Intrinsics.m123810e(this.closeIcon, priceDetails.closeIcon) && Intrinsics.m123810e(this.breakupSection, priceDetails.breakupSection) && Intrinsics.m123810e(this.summary, priceDetails.summary) && Intrinsics.m123810e(this.priceDetailsButton, priceDetails.priceDetailsButton);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((((this.title.hashCode() * 31) + this.closeAction.hashCode()) * 31) + this.closeIcon.hashCode()) * 31) + this.breakupSection.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.priceDetailsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceDetails(title=" + this.title + ", closeAction=" + this.closeAction + ", closeIcon=" + this.closeIcon + ", breakupSection=" + this.breakupSection + ", summary=" + this.summary + ", priceDetailsButton=" + this.priceDetailsButton + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/a$w2;", "", "", "title", "", "Lrl/a$v2;", "variants", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$w2, reason: from toString */
    public static final /* data */ class VariantsSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Variant> variants;

        public VariantsSummary(@NotNull String title, @NotNull List<Variant> variants) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(variants, "variants");
            this.title = title;
            this.variants = variants;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: b */
        public final List<Variant> m205585b() {
            return this.variants;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VariantsSummary)) {
                return false;
            }
            VariantsSummary variantsSummary = (VariantsSummary) other;
            return Intrinsics.m123810e(this.title, variantsSummary.title) && Intrinsics.m123810e(this.variants, variantsSummary.variants);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.variants.hashCode();
        }

        @NotNull
        public String toString() {
            return "VariantsSummary(title=" + this.title + ", variants=" + this.variants + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b#\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010\u0018R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010!\u0012\u0004\b'\u0010(\u001a\u0004\b\"\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b&\u0010*R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b$\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00078\u0006¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b.\u0010*R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b2\u0010*R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b+\u00107¨\u00068"}, m122960d2 = {"Lrl/a$x;", "", "", "description", "totalRatings", "disclaimerTitle", "disclaimerFullDescription", "", "disclaimerTextList", "Lrl/a$a0;", "disclaimerLink", "Lrl/a$u2;", "userFeedback", "Lrl/a$g2;", "reviewBreakdown", "Lrl/a$h2;", "reviewsSeeMoreAction", "Lrl/a$f2;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "Lrl/a$b0;", "disclaimerTitleAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrl/a$a0;Lrl/a$u2;Ljava/util/List;Lrl/a$h2;Ljava/util/List;Lrl/a$b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "getDisclaimerFullDescription$annotations", "()V", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lrl/a$a0;", "()Lrl/a$a0;", "g", "Lrl/a$u2;", "k", "()Lrl/a$u2;", "h", "i", "Lrl/a$h2;", "()Lrl/a$h2;", "Lrl/a$b0;", "()Lrl/a$b0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$x, reason: from toString */
    public static final /* data */ class DialogContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String totalRatings;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disclaimerTitle;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disclaimerFullDescription;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<String> disclaimerTextList;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final DisclaimerLink disclaimerLink;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final UserFeedback userFeedback;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ReviewBreakdown> reviewBreakdown;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final ReviewsSeeMoreAction reviewsSeeMoreAction;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final List<Review> reviews;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisclaimerTitleAction disclaimerTitleAction;

        public DialogContent(@NotNull String description, @NotNull String totalRatings, @NotNull String disclaimerTitle, @NotNull String disclaimerFullDescription, List<String> list, DisclaimerLink disclaimerLink, @NotNull UserFeedback userFeedback, @NotNull List<ReviewBreakdown> reviewBreakdown, ReviewsSeeMoreAction reviewsSeeMoreAction, List<Review> list2, @NotNull DisclaimerTitleAction disclaimerTitleAction) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(totalRatings, "totalRatings");
            Intrinsics.checkNotNullParameter(disclaimerTitle, "disclaimerTitle");
            Intrinsics.checkNotNullParameter(disclaimerFullDescription, "disclaimerFullDescription");
            Intrinsics.checkNotNullParameter(userFeedback, "userFeedback");
            Intrinsics.checkNotNullParameter(reviewBreakdown, "reviewBreakdown");
            Intrinsics.checkNotNullParameter(disclaimerTitleAction, "disclaimerTitleAction");
            this.description = description;
            this.totalRatings = totalRatings;
            this.disclaimerTitle = disclaimerTitle;
            this.disclaimerFullDescription = disclaimerFullDescription;
            this.disclaimerTextList = list;
            this.disclaimerLink = disclaimerLink;
            this.userFeedback = userFeedback;
            this.reviewBreakdown = reviewBreakdown;
            this.reviewsSeeMoreAction = reviewsSeeMoreAction;
            this.reviews = list2;
            this.disclaimerTitleAction = disclaimerTitleAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisclaimerFullDescription() {
            return this.disclaimerFullDescription;
        }

        /* renamed from: c, reason: from getter */
        public final DisclaimerLink getDisclaimerLink() {
            return this.disclaimerLink;
        }

        /* renamed from: d */
        public final List<String> m205589d() {
            return this.disclaimerTextList;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getDisclaimerTitle() {
            return this.disclaimerTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogContent)) {
                return false;
            }
            DialogContent dialogContent = (DialogContent) other;
            return Intrinsics.m123810e(this.description, dialogContent.description) && Intrinsics.m123810e(this.totalRatings, dialogContent.totalRatings) && Intrinsics.m123810e(this.disclaimerTitle, dialogContent.disclaimerTitle) && Intrinsics.m123810e(this.disclaimerFullDescription, dialogContent.disclaimerFullDescription) && Intrinsics.m123810e(this.disclaimerTextList, dialogContent.disclaimerTextList) && Intrinsics.m123810e(this.disclaimerLink, dialogContent.disclaimerLink) && Intrinsics.m123810e(this.userFeedback, dialogContent.userFeedback) && Intrinsics.m123810e(this.reviewBreakdown, dialogContent.reviewBreakdown) && Intrinsics.m123810e(this.reviewsSeeMoreAction, dialogContent.reviewsSeeMoreAction) && Intrinsics.m123810e(this.reviews, dialogContent.reviews) && Intrinsics.m123810e(this.disclaimerTitleAction, dialogContent.disclaimerTitleAction);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final DisclaimerTitleAction getDisclaimerTitleAction() {
            return this.disclaimerTitleAction;
        }

        @NotNull
        /* renamed from: g */
        public final List<ReviewBreakdown> m205592g() {
            return this.reviewBreakdown;
        }

        /* renamed from: h */
        public final List<Review> m205593h() {
            return this.reviews;
        }

        public int hashCode() {
            int iHashCode = ((((((this.description.hashCode() * 31) + this.totalRatings.hashCode()) * 31) + this.disclaimerTitle.hashCode()) * 31) + this.disclaimerFullDescription.hashCode()) * 31;
            List<String> list = this.disclaimerTextList;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            DisclaimerLink disclaimerLink = this.disclaimerLink;
            int iHashCode3 = (((((iHashCode2 + (disclaimerLink == null ? 0 : disclaimerLink.hashCode())) * 31) + this.userFeedback.hashCode()) * 31) + this.reviewBreakdown.hashCode()) * 31;
            ReviewsSeeMoreAction reviewsSeeMoreAction = this.reviewsSeeMoreAction;
            int iHashCode4 = (iHashCode3 + (reviewsSeeMoreAction == null ? 0 : reviewsSeeMoreAction.hashCode())) * 31;
            List<Review> list2 = this.reviews;
            return ((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.disclaimerTitleAction.hashCode();
        }

        /* renamed from: i, reason: from getter */
        public final ReviewsSeeMoreAction getReviewsSeeMoreAction() {
            return this.reviewsSeeMoreAction;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final String getTotalRatings() {
            return this.totalRatings;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final UserFeedback getUserFeedback() {
            return this.userFeedback;
        }

        @NotNull
        public String toString() {
            return "DialogContent(description=" + this.description + ", totalRatings=" + this.totalRatings + ", disclaimerTitle=" + this.disclaimerTitle + ", disclaimerFullDescription=" + this.disclaimerFullDescription + ", disclaimerTextList=" + this.disclaimerTextList + ", disclaimerLink=" + this.disclaimerLink + ", userFeedback=" + this.userFeedback + ", reviewBreakdown=" + this.reviewBreakdown + ", reviewsSeeMoreAction=" + this.reviewsSeeMoreAction + ", reviews=" + this.reviews + ", disclaimerTitleAction=" + this.disclaimerTitleAction + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lrl/a$x0;", "", "", "name", "subtext", "", "description", "Lrl/a$f;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrl/a$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Ljava/util/List;", "()Ljava/util/List;", "Lrl/a$f;", "()Lrl/a$f;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$x0, reason: from toString */
    public static final /* data */ class ImportantInfoItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subtext;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics3 analytics;

        public ImportantInfoItem(@NotNull String name, @NotNull String subtext, @NotNull List<String> description, @NotNull Analytics3 analytics) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(subtext, "subtext");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.name = name;
            this.subtext = subtext;
            this.description = description;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics3 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b */
        public final List<String> m205598b() {
            return this.description;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSubtext() {
            return this.subtext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImportantInfoItem)) {
                return false;
            }
            ImportantInfoItem importantInfoItem = (ImportantInfoItem) other;
            return Intrinsics.m123810e(this.name, importantInfoItem.name) && Intrinsics.m123810e(this.subtext, importantInfoItem.subtext) && Intrinsics.m123810e(this.description, importantInfoItem.description) && Intrinsics.m123810e(this.analytics, importantInfoItem.analytics);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.subtext.hashCode()) * 31) + this.description.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImportantInfoItem(name=" + this.name + ", subtext=" + this.subtext + ", description=" + this.description + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$x1;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$x1, reason: from toString */
    public static final /* data */ class PriceDetailsButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public PriceDetailsButton(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof PriceDetailsButton)) {
                return false;
            }
            PriceDetailsButton priceDetailsButton = (PriceDetailsButton) other;
            return Intrinsics.m123810e(this.__typename, priceDetailsButton.__typename) && Intrinsics.m123810e(this.carActionableItem, priceDetailsButton.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceDetailsButton(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b \u0010\"R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b#\u0010\"¨\u0006$"}, m122960d2 = {"Lrl/a$x2;", "", "Lrl/a$v0;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "category", "description", "", "Lrl/a$h;", C20314k.a.f69536h, "Lrl/a$j0;", "features", "Lrl/a$m0;", "fuelInfo", "<init>", "(Lrl/a$v0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$v0;", PhoneLaunchActivity.TAG, "()Lrl/a$v0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$x2, reason: from toString */
    public static final /* data */ class Vehicle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String category;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Attribute> attributes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Feature> features;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FuelInfo> fuelInfo;

        public Vehicle(Image image, @NotNull String category, String str, @NotNull List<Attribute> attributes, @NotNull List<Feature> features, @NotNull List<FuelInfo> fuelInfo) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(features, "features");
            Intrinsics.checkNotNullParameter(fuelInfo, "fuelInfo");
            this.image = image;
            this.category = category;
            this.description = str;
            this.attributes = attributes;
            this.features = features;
            this.fuelInfo = fuelInfo;
        }

        @NotNull
        /* renamed from: a */
        public final List<Attribute> m205603a() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: d */
        public final List<Feature> m205606d() {
            return this.features;
        }

        @NotNull
        /* renamed from: e */
        public final List<FuelInfo> m205607e() {
            return this.fuelInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Vehicle)) {
                return false;
            }
            Vehicle vehicle = (Vehicle) other;
            return Intrinsics.m123810e(this.image, vehicle.image) && Intrinsics.m123810e(this.category, vehicle.category) && Intrinsics.m123810e(this.description, vehicle.description) && Intrinsics.m123810e(this.attributes, vehicle.attributes) && Intrinsics.m123810e(this.features, vehicle.features) && Intrinsics.m123810e(this.fuelInfo, vehicle.fuelInfo);
        }

        /* renamed from: f, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        public int hashCode() {
            Image image = this.image;
            int iHashCode = (((image == null ? 0 : image.hashCode()) * 31) + this.category.hashCode()) * 31;
            String str = this.description;
            return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.attributes.hashCode()) * 31) + this.features.hashCode()) * 31) + this.fuelInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vehicle(image=" + this.image + ", category=" + this.category + ", description=" + this.description + ", attributes=" + this.attributes + ", features=" + this.features + ", fuelInfo=" + this.fuelInfo + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$y;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$y, reason: from toString */
    public static final /* data */ class DialogTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public DialogTrigger(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof DialogTrigger)) {
                return false;
            }
            DialogTrigger dialogTrigger = (DialogTrigger) other;
            return Intrinsics.m123810e(this.__typename, dialogTrigger.__typename) && Intrinsics.m123810e(this.carActionableItem, dialogTrigger.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogTrigger(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lrl/a$y0;", "", "Lrl/a$o0;", IconElement.JSON_PROPERTY_ICON, "", "title", OTUXParamsKeys.OT_UX_SUMMARY, "description", "Lrl/a$d;", "analytics", "<init>", "(Lrl/a$o0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrl/a$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrl/a$o0;", "b", "Ljava/lang/String;", "e", "d", "Lrl/a$d;", "()Lrl/a$d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$y0, reason: from toString */
    public static final /* data */ class Inclusion {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon2 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String summary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics1 analytics;

        public Inclusion(Icon2 icon2, @NotNull String title, String str, String str2, @NotNull Analytics1 analytics) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.icon = icon2;
            this.title = title;
            this.summary = str;
            this.description = str2;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics1 getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: c, reason: from getter */
        public final Icon2 getIcon() {
            return this.icon;
        }

        /* renamed from: d, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Inclusion)) {
                return false;
            }
            Inclusion inclusion = (Inclusion) other;
            return Intrinsics.m123810e(this.icon, inclusion.icon) && Intrinsics.m123810e(this.title, inclusion.title) && Intrinsics.m123810e(this.summary, inclusion.summary) && Intrinsics.m123810e(this.description, inclusion.description) && Intrinsics.m123810e(this.analytics, inclusion.analytics);
        }

        public int hashCode() {
            Icon2 icon2 = this.icon;
            int iHashCode = (((icon2 == null ? 0 : icon2.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str = this.summary;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Inclusion(icon=" + this.icon + ", title=" + this.title + ", summary=" + this.summary + ", description=" + this.description + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u0010;\u001a\u0004\b0\u0010<R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b9\u0010=\u001a\u0004\b4\u0010>R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b,\u0010AR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b6\u0010B\u001a\u0004\b(\u0010CR(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010B\u0012\u0004\bD\u0010E\u001a\u0004\b?\u0010CR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b*\u0010F\u001a\u0004\b$\u0010\u001d¨\u0006G"}, m122960d2 = {"Lrl/a$y1;", "", "Lrl/a$d1;", "lead", "Lrl/a$r2;", "total", "", "strikeThroughFirst", "Lrl/a$g1;", "loyaltyPointsOption", "Lrl/a$a2;", "reference", "Lrl/a$m1;", "paymentInfo", "Lrl/a$k0;", "floatingCTAPriceDetailsAnalytics", "Lrl/a$l0;", "floatingCTAReserveButtonAnalytics", "Lrl/a$c0;", "discountBadge", "", "Lrl/a$n;", "carPriceAdditionalInfo", "", "priceAdditionalInfo", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Lrl/a$d1;Lrl/a$r2;Ljava/lang/Boolean;Lrl/a$g1;Lrl/a$a2;Lrl/a$m1;Lrl/a$k0;Lrl/a$l0;Lrl/a$c0;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$d1;", PhoneLaunchActivity.TAG, "()Lrl/a$d1;", "b", "Lrl/a$r2;", "l", "()Lrl/a$r2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "d", "Lrl/a$g1;", "g", "()Lrl/a$g1;", "e", "Lrl/a$a2;", "j", "()Lrl/a$a2;", "Lrl/a$m1;", "h", "()Lrl/a$m1;", "Lrl/a$k0;", "()Lrl/a$k0;", "Lrl/a$l0;", "()Lrl/a$l0;", "i", "Lrl/a$c0;", "()Lrl/a$c0;", "Ljava/util/List;", "()Ljava/util/List;", "getPriceAdditionalInfo$annotations", "()V", "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$y1, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Lead lead;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Total total;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean strikeThroughFirst;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LoyaltyPointsOption loyaltyPointsOption;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Reference reference;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PaymentInfo paymentInfo;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final FloatingCTAPriceDetailsAnalytics floatingCTAPriceDetailsAnalytics;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final FloatingCTAReserveButtonAnalytics floatingCTAReserveButtonAnalytics;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final DiscountBadge discountBadge;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final List<CarPriceAdditionalInfo> carPriceAdditionalInfo;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final List<String> priceAdditionalInfo;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public PriceSummary(Lead lead, @NotNull Total total, Boolean bool, LoyaltyPointsOption loyaltyPointsOption, Reference reference, PaymentInfo paymentInfo, FloatingCTAPriceDetailsAnalytics floatingCTAPriceDetailsAnalytics, FloatingCTAReserveButtonAnalytics floatingCTAReserveButtonAnalytics, DiscountBadge discountBadge, List<CarPriceAdditionalInfo> list, List<String> list2, String str) {
            Intrinsics.checkNotNullParameter(total, "total");
            this.lead = lead;
            this.total = total;
            this.strikeThroughFirst = bool;
            this.loyaltyPointsOption = loyaltyPointsOption;
            this.reference = reference;
            this.paymentInfo = paymentInfo;
            this.floatingCTAPriceDetailsAnalytics = floatingCTAPriceDetailsAnalytics;
            this.floatingCTAReserveButtonAnalytics = floatingCTAReserveButtonAnalytics;
            this.discountBadge = discountBadge;
            this.carPriceAdditionalInfo = list;
            this.priceAdditionalInfo = list2;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b */
        public final List<CarPriceAdditionalInfo> m205617b() {
            return this.carPriceAdditionalInfo;
        }

        /* renamed from: c, reason: from getter */
        public final DiscountBadge getDiscountBadge() {
            return this.discountBadge;
        }

        /* renamed from: d, reason: from getter */
        public final FloatingCTAPriceDetailsAnalytics getFloatingCTAPriceDetailsAnalytics() {
            return this.floatingCTAPriceDetailsAnalytics;
        }

        /* renamed from: e, reason: from getter */
        public final FloatingCTAReserveButtonAnalytics getFloatingCTAReserveButtonAnalytics() {
            return this.floatingCTAReserveButtonAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.lead, priceSummary.lead) && Intrinsics.m123810e(this.total, priceSummary.total) && Intrinsics.m123810e(this.strikeThroughFirst, priceSummary.strikeThroughFirst) && Intrinsics.m123810e(this.loyaltyPointsOption, priceSummary.loyaltyPointsOption) && Intrinsics.m123810e(this.reference, priceSummary.reference) && Intrinsics.m123810e(this.paymentInfo, priceSummary.paymentInfo) && Intrinsics.m123810e(this.floatingCTAPriceDetailsAnalytics, priceSummary.floatingCTAPriceDetailsAnalytics) && Intrinsics.m123810e(this.floatingCTAReserveButtonAnalytics, priceSummary.floatingCTAReserveButtonAnalytics) && Intrinsics.m123810e(this.discountBadge, priceSummary.discountBadge) && Intrinsics.m123810e(this.carPriceAdditionalInfo, priceSummary.carPriceAdditionalInfo) && Intrinsics.m123810e(this.priceAdditionalInfo, priceSummary.priceAdditionalInfo) && Intrinsics.m123810e(this.accessibility, priceSummary.accessibility);
        }

        /* renamed from: f, reason: from getter */
        public final Lead getLead() {
            return this.lead;
        }

        /* renamed from: g, reason: from getter */
        public final LoyaltyPointsOption getLoyaltyPointsOption() {
            return this.loyaltyPointsOption;
        }

        /* renamed from: h, reason: from getter */
        public final PaymentInfo getPaymentInfo() {
            return this.paymentInfo;
        }

        public int hashCode() {
            Lead lead = this.lead;
            int iHashCode = (((lead == null ? 0 : lead.hashCode()) * 31) + this.total.hashCode()) * 31;
            Boolean bool = this.strikeThroughFirst;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            LoyaltyPointsOption loyaltyPointsOption = this.loyaltyPointsOption;
            int iHashCode3 = (iHashCode2 + (loyaltyPointsOption == null ? 0 : loyaltyPointsOption.hashCode())) * 31;
            Reference reference = this.reference;
            int iHashCode4 = (iHashCode3 + (reference == null ? 0 : reference.hashCode())) * 31;
            PaymentInfo paymentInfo = this.paymentInfo;
            int iHashCode5 = (iHashCode4 + (paymentInfo == null ? 0 : paymentInfo.hashCode())) * 31;
            FloatingCTAPriceDetailsAnalytics floatingCTAPriceDetailsAnalytics = this.floatingCTAPriceDetailsAnalytics;
            int iHashCode6 = (iHashCode5 + (floatingCTAPriceDetailsAnalytics == null ? 0 : floatingCTAPriceDetailsAnalytics.hashCode())) * 31;
            FloatingCTAReserveButtonAnalytics floatingCTAReserveButtonAnalytics = this.floatingCTAReserveButtonAnalytics;
            int iHashCode7 = (iHashCode6 + (floatingCTAReserveButtonAnalytics == null ? 0 : floatingCTAReserveButtonAnalytics.hashCode())) * 31;
            DiscountBadge discountBadge = this.discountBadge;
            int iHashCode8 = (iHashCode7 + (discountBadge == null ? 0 : discountBadge.hashCode())) * 31;
            List<CarPriceAdditionalInfo> list = this.carPriceAdditionalInfo;
            int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.priceAdditionalInfo;
            int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str = this.accessibility;
            return iHashCode10 + (str != null ? str.hashCode() : 0);
        }

        /* renamed from: i */
        public final List<String> m205624i() {
            return this.priceAdditionalInfo;
        }

        /* renamed from: j, reason: from getter */
        public final Reference getReference() {
            return this.reference;
        }

        /* renamed from: k, reason: from getter */
        public final Boolean getStrikeThroughFirst() {
            return this.strikeThroughFirst;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final Total getTotal() {
            return this.total;
        }

        @NotNull
        public String toString() {
            return "PriceSummary(lead=" + this.lead + ", total=" + this.total + ", strikeThroughFirst=" + this.strikeThroughFirst + ", loyaltyPointsOption=" + this.loyaltyPointsOption + ", reference=" + this.reference + ", paymentInfo=" + this.paymentInfo + ", floatingCTAPriceDetailsAnalytics=" + this.floatingCTAPriceDetailsAnalytics + ", floatingCTAReserveButtonAnalytics=" + this.floatingCTAReserveButtonAnalytics + ", discountBadge=" + this.discountBadge + ", carPriceAdditionalInfo=" + this.carPriceAdditionalInfo + ", priceAdditionalInfo=" + this.priceAdditionalInfo + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrl/a$y2;", "", "Lrl/a$t0;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Lrl/a$t0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$t0;", "()Lrl/a$t0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$y2, reason: from toString */
    public static final /* data */ class Vendor {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Image1 image;

        public Vendor(Image1 image1) {
            this.image = image1;
        }

        /* renamed from: a, reason: from getter */
        public final Image1 getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Vendor) && Intrinsics.m123810e(this.image, ((Vendor) other).image);
        }

        public int hashCode() {
            Image1 image1 = this.image;
            if (image1 == null) {
                return 0;
            }
            return image1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vendor(image=" + this.image + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/a$z;", "", "", "__typename", "Lrl/a$l;", "callToAction", "<init>", "(Ljava/lang/String;Lrl/a$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrl/a$l;", "()Lrl/a$l;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$z, reason: from toString */
    public static final /* data */ class DirectFeedbackListing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CallToAction callToAction;

        public DirectFeedbackListing(@NotNull String __typename, @NotNull CallToAction callToAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(callToAction, "callToAction");
            this.__typename = __typename;
            this.callToAction = callToAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CallToAction getCallToAction() {
            return this.callToAction;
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
            if (!(other instanceof DirectFeedbackListing)) {
                return false;
            }
            DirectFeedbackListing directFeedbackListing = (DirectFeedbackListing) other;
            return Intrinsics.m123810e(this.__typename, directFeedbackListing.__typename) && Intrinsics.m123810e(this.callToAction, directFeedbackListing.callToAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.callToAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "DirectFeedbackListing(__typename=" + this.__typename + ", callToAction=" + this.callToAction + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lrl/a$z0;", "", "", "title", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lrl/a$y0;", "inclusions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$z0, reason: from toString */
    public static final /* data */ class InclusionsDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Inclusion> inclusions;

        public InclusionsDetail(@NotNull String title, @NotNull String text, @NotNull List<Inclusion> inclusions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(inclusions, "inclusions");
            this.title = title;
            this.text = text;
            this.inclusions = inclusions;
        }

        @NotNull
        /* renamed from: a */
        public final List<Inclusion> m205631a() {
            return this.inclusions;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InclusionsDetail)) {
                return false;
            }
            InclusionsDetail inclusionsDetail = (InclusionsDetail) other;
            return Intrinsics.m123810e(this.title, inclusionsDetail.title) && Intrinsics.m123810e(this.text, inclusionsDetail.text) && Intrinsics.m123810e(this.inclusions, inclusionsDetail.inclusions);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.text.hashCode()) * 31) + this.inclusions.hashCode();
        }

        @NotNull
        public String toString() {
            return "InclusionsDetail(title=" + this.title + ", text=" + this.text + ", inclusions=" + this.inclusions + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lrl/a$z1;", "", "Lrl/a$n0;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "additionalInfo", "<init>", "(Lrl/a$n0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/a$n0;", "b", "()Lrl/a$n0;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$z1, reason: from toString */
    public static final /* data */ class Promotion {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon1 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String additionalInfo;

        public Promotion(@NotNull Icon1 icon, @NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.text = text;
            this.additionalInfo = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAdditionalInfo() {
            return this.additionalInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Promotion)) {
                return false;
            }
            Promotion promotion = (Promotion) other;
            return Intrinsics.m123810e(this.icon, promotion.icon) && Intrinsics.m123810e(this.text, promotion.text) && Intrinsics.m123810e(this.additionalInfo, promotion.additionalInfo);
        }

        public int hashCode() {
            int iHashCode = ((this.icon.hashCode() * 31) + this.text.hashCode()) * 31;
            String str = this.additionalInfo;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Promotion(icon=" + this.icon + ", text=" + this.text + ", additionalInfo=" + this.additionalInfo + ")";
        }
    }

    /* compiled from: CarDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/a$z2;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.a$z2, reason: from toString */
    public static final /* data */ class VendorCleanlinessBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public VendorCleanlinessBadge(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VendorCleanlinessBadge) && Intrinsics.m123810e(this.value, ((VendorCleanlinessBadge) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "VendorCleanlinessBadge(value=" + this.value + ")";
        }
    }

    public CarDetailQuery(@NotNull ContextInput context, @NotNull CarDetailContextInput carDetailContext, @NotNull AbstractC46506w0<CarsDomainRequestContextInput> carsDomainRequestContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(carDetailContext, "carDetailContext");
        Intrinsics.checkNotNullParameter(carsDomainRequestContext, "carsDomainRequestContext");
        this.context = context;
        this.carDetailContext = carDetailContext;
        this.carsDomainRequestContext = carsDomainRequestContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CarDetailContextInput getCarDetailContext() {
        return this.carDetailContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C69145s.f277235a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CarsDomainRequestContextInput> m205332b() {
        return this.carsDomainRequestContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m205534a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDetailQuery)) {
            return false;
        }
        CarDetailQuery carDetailQuery = (CarDetailQuery) other;
        return Intrinsics.m123810e(this.context, carDetailQuery.context) && Intrinsics.m123810e(this.carDetailContext, carDetailQuery.carDetailContext) && Intrinsics.m123810e(this.carsDomainRequestContext, carDetailQuery.carsDomainRequestContext);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.carDetailContext.hashCode()) * 31) + this.carsDomainRequestContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1820315769d97096649c135582cfcb829520f6318835b52d028189582a081d09";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "carDetail";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C78014a.f319487a.m245169a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69190z2.f277368a.m216271a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CarDetailQuery(context=" + this.context + ", carDetailContext=" + this.carDetailContext + ", carsDomainRequestContext=" + this.carsDomainRequestContext + ")";
    }

    public /* synthetic */ CarDetailQuery(ContextInput contextInput, CarDetailContextInput carDetailContextInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, carDetailContextInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
