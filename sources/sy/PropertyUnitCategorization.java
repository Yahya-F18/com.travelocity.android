package sy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ge.EgdsStandardSwitch;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiToggle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.p92;
import md0.wn3;
import org.jetbrains.annotations.NotNull;
import p497oy.AdditionalFeesFragment;
import p497oy.LodgingHeader;
import p497oy.MessageResult;
import p497oy.PropertyImage;
import p497oy.PropertyPriceOption;
import p825zx.ShoppingProductJoinListContainer;

/* compiled from: PropertyUnitCategorization.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bc\b\u0086\b\u0018\u00002\u00020\u0001:S\u0082\u0001e\u0083\u0001lRDB\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001HxNF\u008b\u0001y\u008c\u0001\u0080\u0001SZVa\u008d\u0001iK\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001PzY\u0094\u0001?\u0095\u0001\u0096\u0001\u0097\u0001QA]\u0098\u0001[\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001gB£\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u0006\u0012\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u0006\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00109\u001a\u000208HÖ\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020\u00042\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bA\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bK\u0010M\u001a\u0004\bN\u0010OR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bP\u0010G\u001a\u0004\bQ\u0010IR\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bQ\u0010G\u001a\u0004\bR\u0010IR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bP\u0010UR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bB\u0010XR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00068\u0006¢\u0006\f\n\u0004\bY\u0010G\u001a\u0004\bZ\u0010IR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bZ\u0010_\u001a\u0004\b[\u0010`R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\ba\u0010cR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b]\u0010d\u001a\u0004\be\u0010fR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\be\u0010k\u001a\u0004\bl\u0010mR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bi\u0010n\u001a\u0004\bY\u0010oR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\bD\u0010p\u001a\u0004\bV\u0010qR\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\bl\u0010r\u001a\u0004\bS\u0010sR\"\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010t\u0012\u0004\bv\u0010w\u001a\u0004\bF\u0010uR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\bx\u0010G\u001a\u0004\by\u0010IR\u001f\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bH\u0010G\u001a\u0004\bx\u0010IR\u001f\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bz\u0010G\u001a\u0004\b?\u0010IR\u0019\u00101\u001a\u0004\u0018\u0001008\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\bg\u0010}R\u001b\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u009e\u0001"}, m122960d2 = {"Lsy/np;", "Lma/m0;", "", "id", "", "soldOut", "", "Lsy/np$b1;", "units", "Lsy/np$s;", "includedPerks", "Lsy/np$p0;", "stickyBar", "Lsy/np$v;", "listings", "Lsy/np$b;", "categorizedListings", "Lsy/np$u;", "legalBanner", "Lsy/np$e;", "errorMessage", "Lsy/np$b0;", "offerLevelMessages", "Lsy/np$j0;", FlightsConstants.SHOPPING_CONTEXT, "Lsy/np$a0;", "offerFilters", "Lsy/np$g0;", "propertyHighlightSection", "Lsy/np$l0;", "singleUnitOffer", "Lsy/np$m0;", "singleUnitOfferDialog", "Lsy/np$o0;", "spaceDetails", "Lsy/np$y;", "loyaltyDiscount", "Lsy/np$x;", "lodgingOneKeyBurnSwitch", "Lsy/np$w;", "listingsToggle", "Lsy/np$f;", "experimentalOfferCategoriesSection", "clickstreamEvents", "Lsy/np$x0;", "tnlFields", "Lsy/np$c;", "contents", "Lsy/np$k0;", "shoppingJoinListContainer", "Lsy/np$a;", "allOffersInclude", "<init>", "(Ljava/lang/String;ZLjava/util/List;Lsy/np$s;Lsy/np$p0;Ljava/util/List;Ljava/util/List;Lsy/np$u;Lsy/np$e;Ljava/util/List;Lsy/np$j0;Lsy/np$a0;Lsy/np$g0;Lsy/np$l0;Lsy/np$m0;Lsy/np$o0;Lsy/np$y;Lsy/np$x;Lsy/np$w;Lsy/np$f;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lsy/np$k0;Lsy/np$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Z", "u", "()Z", PhoneLaunchActivity.TAG, "Ljava/util/List;", "y", "()Ljava/util/List;", "Lsy/np$s;", "h", "()Lsy/np$s;", "Lsy/np$p0;", "w", "()Lsy/np$p0;", "i", "j", "b", "k", "Lsy/np$u;", "()Lsy/np$u;", "l", "Lsy/np$e;", "()Lsy/np$e;", "m", "o", "n", "Lsy/np$j0;", "q", "()Lsy/np$j0;", "Lsy/np$a0;", "()Lsy/np$a0;", "p", "Lsy/np$g0;", "()Lsy/np$g0;", "Lsy/np$l0;", "s", "()Lsy/np$l0;", "r", "Lsy/np$m0;", "t", "()Lsy/np$m0;", "Lsy/np$o0;", Defaults.ABLY_VERSION_PARAM, "()Lsy/np$o0;", "Lsy/np$y;", "()Lsy/np$y;", "Lsy/np$x;", "()Lsy/np$x;", "Lsy/np$w;", "()Lsy/np$w;", "Lsy/np$f;", "()Lsy/np$f;", "getExperimentalOfferCategoriesSection$annotations", "()V", "x", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "z", "A", "Lsy/np$k0;", "()Lsy/np$k0;", "B", "Lsy/np$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/np$a;", "b1", "p0", "b0", "j0", "a0", "g0", "l0", "m0", "o0", "x0", "k0", "a1", "h0", "q0", "f0", "w0", "s0", "v0", "r0", "y0", "i0", "z0", "n0", "e0", "u0", "c0", "d0", "t0", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.np, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyUnitCategorization implements InterfaceC46486m0 {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final ShoppingJoinListContainer shoppingJoinListContainer;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final AllOffersInclude allOffersInclude;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean soldOut;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Unit> units;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final IncludedPerks includedPerks;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final StickyBar stickyBar;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Listing> listings;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<CategorizedListing> categorizedListings;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final LegalBanner legalBanner;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final ErrorMessage errorMessage;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<OfferLevelMessage> offerLevelMessages;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final ShoppingContext shoppingContext;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final OfferFilters offerFilters;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final PropertyHighlightSection propertyHighlightSection;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final SingleUnitOffer singleUnitOffer;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final SingleUnitOfferDialog singleUnitOfferDialog;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final SpaceDetails spaceDetails;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final LoyaltyDiscount loyaltyDiscount;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final ListingsToggle listingsToggle;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final ExperimentalOfferCategoriesSection experimentalOfferCategoriesSection;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> clickstreamEvents;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final List<TnlField> tnlFields;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final List<Content> contents;

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$a;", "", "", "__typename", "Lsy/a1;", "allOffersInclude", "<init>", "(Ljava/lang/String;Lsy/a1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/a1;", "()Lsy/a1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$a, reason: from toString */
    public static final /* data */ class AllOffersInclude {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.AllOffersInclude allOffersInclude;

        public AllOffersInclude(@NotNull String __typename, @NotNull sy.AllOffersInclude allOffersInclude) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(allOffersInclude, "allOffersInclude");
            this.__typename = __typename;
            this.allOffersInclude = allOffersInclude;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.AllOffersInclude getAllOffersInclude() {
            return this.allOffersInclude;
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
            if (!(other instanceof AllOffersInclude)) {
                return false;
            }
            AllOffersInclude allOffersInclude = (AllOffersInclude) other;
            return Intrinsics.m123810e(this.__typename, allOffersInclude.__typename) && Intrinsics.m123810e(this.allOffersInclude, allOffersInclude.allOffersInclude);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.allOffersInclude.hashCode();
        }

        @NotNull
        public String toString() {
            return "AllOffersInclude(__typename=" + this.__typename + ", allOffersInclude=" + this.allOffersInclude + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$a0;", "", "", "__typename", "Lsy/w6;", "lodgingOfferFilters", "<init>", "(Ljava/lang/String;Lsy/w6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/w6;", "()Lsy/w6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$a0, reason: from toString */
    public static final /* data */ class OfferFilters {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferFilters lodgingOfferFilters;

        public OfferFilters(@NotNull String __typename, @NotNull LodgingOfferFilters lodgingOfferFilters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferFilters, "lodgingOfferFilters");
            this.__typename = __typename;
            this.lodgingOfferFilters = lodgingOfferFilters;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferFilters getLodgingOfferFilters() {
            return this.lodgingOfferFilters;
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
            if (!(other instanceof OfferFilters)) {
                return false;
            }
            OfferFilters offerFilters = (OfferFilters) other;
            return Intrinsics.m123810e(this.__typename, offerFilters.__typename) && Intrinsics.m123810e(this.lodgingOfferFilters, offerFilters.lodgingOfferFilters);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferFilters.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferFilters(__typename=" + this.__typename + ", lodgingOfferFilters=" + this.lodgingOfferFilters + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/np$a1;", "", "", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$a1, reason: from toString */
    public static final /* data */ class UisPrimeMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String schemaName;

        public UisPrimeMessage(@NotNull String messageContent, @NotNull String schemaName) {
            Intrinsics.checkNotNullParameter(messageContent, "messageContent");
            Intrinsics.checkNotNullParameter(schemaName, "schemaName");
            this.messageContent = messageContent;
            this.schemaName = schemaName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMessageContent() {
            return this.messageContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSchemaName() {
            return this.schemaName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UisPrimeMessage)) {
                return false;
            }
            UisPrimeMessage uisPrimeMessage = (UisPrimeMessage) other;
            return Intrinsics.m123810e(this.messageContent, uisPrimeMessage.messageContent) && Intrinsics.m123810e(this.schemaName, uisPrimeMessage.schemaName);
        }

        public int hashCode() {
            return (this.messageContent.hashCode() * 31) + this.schemaName.hashCode();
        }

        @NotNull
        public String toString() {
            return "UisPrimeMessage(messageContent=" + this.messageContent + ", schemaName=" + this.schemaName + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lsy/np$b;", "", "", "__typename", "Lsy/i4;", "lodgingCategorizedUnit", "Loy/d8;", "lodgingHeader", "<init>", "(Ljava/lang/String;Lsy/i4;Loy/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lsy/i4;", "()Lsy/i4;", "Loy/d8;", "()Loy/d8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$b, reason: from toString */
    public static final /* data */ class CategorizedListing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingCategorizedUnit lodgingCategorizedUnit;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LodgingHeader lodgingHeader;

        public CategorizedListing(@NotNull String __typename, LodgingCategorizedUnit c70539i4, LodgingHeader lodgingHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingCategorizedUnit = c70539i4;
            this.lodgingHeader = lodgingHeader;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingCategorizedUnit getLodgingCategorizedUnit() {
            return this.lodgingCategorizedUnit;
        }

        /* renamed from: b, reason: from getter */
        public final LodgingHeader getLodgingHeader() {
            return this.lodgingHeader;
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
            if (!(other instanceof CategorizedListing)) {
                return false;
            }
            CategorizedListing categorizedListing = (CategorizedListing) other;
            return Intrinsics.m123810e(this.__typename, categorizedListing.__typename) && Intrinsics.m123810e(this.lodgingCategorizedUnit, categorizedListing.lodgingCategorizedUnit) && Intrinsics.m123810e(this.lodgingHeader, categorizedListing.lodgingHeader);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingCategorizedUnit c70539i4 = this.lodgingCategorizedUnit;
            int iHashCode2 = (iHashCode + (c70539i4 == null ? 0 : c70539i4.hashCode())) * 31;
            LodgingHeader lodgingHeader = this.lodgingHeader;
            return iHashCode2 + (lodgingHeader != null ? lodgingHeader.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CategorizedListing(__typename=" + this.__typename + ", lodgingCategorizedUnit=" + this.lodgingCategorizedUnit + ", lodgingHeader=" + this.lodgingHeader + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$b0;", "", "", "__typename", "Loy/z9;", "messageResult", "<init>", "(Ljava/lang/String;Loy/z9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/z9;", "()Loy/z9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$b0, reason: from toString */
    public static final /* data */ class OfferLevelMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageResult messageResult;

        public OfferLevelMessage(@NotNull String __typename, @NotNull MessageResult messageResult) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messageResult, "messageResult");
            this.__typename = __typename;
            this.messageResult = messageResult;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MessageResult getMessageResult() {
            return this.messageResult;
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
            if (!(other instanceof OfferLevelMessage)) {
                return false;
            }
            OfferLevelMessage offerLevelMessage = (OfferLevelMessage) other;
            return Intrinsics.m123810e(this.__typename, offerLevelMessage.__typename) && Intrinsics.m123810e(this.messageResult, offerLevelMessage.messageResult);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.messageResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferLevelMessage(__typename=" + this.__typename + ", messageResult=" + this.messageResult + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$b1;", "", "", "__typename", "Lsy/mp;", "propertyUnit", "<init>", "(Ljava/lang/String;Lsy/mp;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/mp;", "()Lsy/mp;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$b1, reason: from toString */
    public static final /* data */ class Unit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyUnit propertyUnit;

        public Unit(@NotNull String __typename, @NotNull PropertyUnit propertyUnit) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyUnit, "propertyUnit");
            this.__typename = __typename;
            this.propertyUnit = propertyUnit;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyUnit getPropertyUnit() {
            return this.propertyUnit;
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
            if (!(other instanceof Unit)) {
                return false;
            }
            Unit unit = (Unit) other;
            return Intrinsics.m123810e(this.__typename, unit.__typename) && Intrinsics.m123810e(this.propertyUnit, unit.propertyUnit);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyUnit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Unit(__typename=" + this.__typename + ", propertyUnit=" + this.propertyUnit + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$c;", "", "", "__typename", "Loy/a;", "additionalFeesFragment", "<init>", "(Ljava/lang/String;Loy/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/a;", "()Loy/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AdditionalFeesFragment additionalFeesFragment;

        public Content(@NotNull String __typename, @NotNull AdditionalFeesFragment additionalFeesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(additionalFeesFragment, "additionalFeesFragment");
            this.__typename = __typename;
            this.additionalFeesFragment = additionalFeesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AdditionalFeesFragment getAdditionalFeesFragment() {
            return this.additionalFeesFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.additionalFeesFragment, content.additionalFeesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.additionalFeesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", additionalFeesFragment=" + this.additionalFeesFragment + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$c0;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$c0, reason: from toString */
    public static final /* data */ class OnIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public OnIcon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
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
            if (!(other instanceof OnIcon)) {
                return false;
            }
            OnIcon onIcon = (OnIcon) other;
            return Intrinsics.m123810e(this.__typename, onIcon.__typename) && Intrinsics.m123810e(this.icon, onIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$d;", "", "", "__typename", "Lsy/n2;", "displayPriceSummaryItem", "<init>", "(Ljava/lang/String;Lsy/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/n2;", "()Lsy/n2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$d, reason: from toString */
    public static final /* data */ class DisplayPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisplayPriceSummaryItem displayPriceSummaryItem;

        public DisplayPrice(@NotNull String __typename, @NotNull DisplayPriceSummaryItem displayPriceSummaryItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(displayPriceSummaryItem, "displayPriceSummaryItem");
            this.__typename = __typename;
            this.displayPriceSummaryItem = displayPriceSummaryItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DisplayPriceSummaryItem getDisplayPriceSummaryItem() {
            return this.displayPriceSummaryItem;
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
            if (!(other instanceof DisplayPrice)) {
                return false;
            }
            DisplayPrice displayPrice = (DisplayPrice) other;
            return Intrinsics.m123810e(this.__typename, displayPrice.__typename) && Intrinsics.m123810e(this.displayPriceSummaryItem, displayPrice.displayPriceSummaryItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.displayPriceSummaryItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayPrice(__typename=" + this.__typename + ", displayPriceSummaryItem=" + this.displayPriceSummaryItem + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/np$d0;", "", "", "description", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$d0, reason: from toString */
    public static final /* data */ class OnMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public OnMark(@NotNull String description, @NotNull String token) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(token, "token");
            this.description = description;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMark)) {
                return false;
            }
            OnMark onMark = (OnMark) other;
            return Intrinsics.m123810e(this.description, onMark.description) && Intrinsics.m123810e(this.token, onMark.token);
        }

        public int hashCode() {
            return (this.description.hashCode() * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMark(description=" + this.description + ", token=" + this.token + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lsy/np$e;", "", "Lsy/np$v0;", "title", "<init>", "(Lsy/np$v0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$v0;", "()Lsy/np$v0;", "getTitle$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$e, reason: from toString */
    public static final /* data */ class ErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Title1 title;

        public ErrorMessage(Title1 title1) {
            this.title = title1;
        }

        /* renamed from: a, reason: from getter */
        public final Title1 getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorMessage) && Intrinsics.m123810e(this.title, ((ErrorMessage) other).title);
        }

        public int hashCode() {
            Title1 title1 = this.title;
            if (title1 == null) {
                return 0;
            }
            return title1.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorMessage(title=" + this.title + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$e0;", "", "", "__typename", "Lke/i4;", "uiToggle", "<init>", "(Ljava/lang/String;Lke/i4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/i4;", "()Lke/i4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$e0, reason: from toString */
    public static final /* data */ class PointsToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiToggle uiToggle;

        public PointsToggle(@NotNull String __typename, @NotNull UiToggle uiToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiToggle, "uiToggle");
            this.__typename = __typename;
            this.uiToggle = uiToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiToggle getUiToggle() {
            return this.uiToggle;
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
            if (!(other instanceof PointsToggle)) {
                return false;
            }
            PointsToggle pointsToggle = (PointsToggle) other;
            return Intrinsics.m123810e(this.__typename, pointsToggle.__typename) && Intrinsics.m123810e(this.uiToggle, pointsToggle.uiToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "PointsToggle(__typename=" + this.__typename + ", uiToggle=" + this.uiToggle + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$f;", "", "", "__typename", "Lsy/da;", "offerCategoriesSection", "<init>", "(Ljava/lang/String;Lsy/da;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/da;", "()Lsy/da;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$f, reason: from toString */
    public static final /* data */ class ExperimentalOfferCategoriesSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OfferCategoriesSection offerCategoriesSection;

        public ExperimentalOfferCategoriesSection(@NotNull String __typename, @NotNull OfferCategoriesSection offerCategoriesSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerCategoriesSection, "offerCategoriesSection");
            this.__typename = __typename;
            this.offerCategoriesSection = offerCategoriesSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OfferCategoriesSection getOfferCategoriesSection() {
            return this.offerCategoriesSection;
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
            if (!(other instanceof ExperimentalOfferCategoriesSection)) {
                return false;
            }
            ExperimentalOfferCategoriesSection experimentalOfferCategoriesSection = (ExperimentalOfferCategoriesSection) other;
            return Intrinsics.m123810e(this.__typename, experimentalOfferCategoriesSection.__typename) && Intrinsics.m123810e(this.offerCategoriesSection, experimentalOfferCategoriesSection.offerCategoriesSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerCategoriesSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExperimentalOfferCategoriesSection(__typename=" + this.__typename + ", offerCategoriesSection=" + this.offerCategoriesSection + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$f0;", "", "", "__typename", "Loy/ad;", "propertyPriceOption", "<init>", "(Ljava/lang/String;Loy/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ad;", "()Loy/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$f0, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyPriceOption propertyPriceOption;

        public Price(@NotNull String __typename, @NotNull PropertyPriceOption propertyPriceOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPriceOption, "propertyPriceOption");
            this.__typename = __typename;
            this.propertyPriceOption = propertyPriceOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyPriceOption getPropertyPriceOption() {
            return this.propertyPriceOption;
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
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.propertyPriceOption, price.propertyPriceOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPriceOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", propertyPriceOption=" + this.propertyPriceOption + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lsy/np$g;", "", "", "Lsy/np$q;", "images", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$g, reason: from toString */
    public static final /* data */ class FloorPlan {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Image> images;

        public FloorPlan(@NotNull List<Image> images) {
            Intrinsics.checkNotNullParameter(images, "images");
            this.images = images;
        }

        @NotNull
        /* renamed from: a */
        public final List<Image> m221141a() {
            return this.images;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FloorPlan) && Intrinsics.m123810e(this.images, ((FloorPlan) other).images);
        }

        public int hashCode() {
            return this.images.hashCode();
        }

        @NotNull
        public String toString() {
            return "FloorPlan(images=" + this.images + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lsy/np$g0;", "", "", PillElement.JSON_PROPERTY_LABEL, "Lsy/np$i;", "header", "", "Lsy/np$r0;", "subSections", "<init>", "(Ljava/lang/String;Lsy/np$i;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getLabel$annotations", "()V", "Lsy/np$i;", "()Lsy/np$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$g0, reason: from toString */
    public static final /* data */ class PropertyHighlightSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Header1 header;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SubSection> subSections;

        public PropertyHighlightSection(String str, Header1 header1, @NotNull List<SubSection> subSections) {
            Intrinsics.checkNotNullParameter(subSections, "subSections");
            this.label = str;
            this.header = header1;
            this.subSections = subSections;
        }

        /* renamed from: a, reason: from getter */
        public final Header1 getHeader() {
            return this.header;
        }

        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: c */
        public final List<SubSection> m221144c() {
            return this.subSections;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyHighlightSection)) {
                return false;
            }
            PropertyHighlightSection propertyHighlightSection = (PropertyHighlightSection) other;
            return Intrinsics.m123810e(this.label, propertyHighlightSection.label) && Intrinsics.m123810e(this.header, propertyHighlightSection.header) && Intrinsics.m123810e(this.subSections, propertyHighlightSection.subSections);
        }

        public int hashCode() {
            String str = this.label;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Header1 header1 = this.header;
            return ((iHashCode + (header1 != null ? header1.hashCode() : 0)) * 31) + this.subSections.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyHighlightSection(label=" + this.label + ", header=" + this.header + ", subSections=" + this.subSections + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lsy/np$h;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lke/n2;", "()Lke/n2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$h, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ke.Mark mark;

        public Graphic(@NotNull String __typename, com.bex.graphqlmodels.egds.fragment.Icon icon, ke.Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
            this.mark = mark;
        }

        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final ke.Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon) && Intrinsics.m123810e(this.mark, graphic.mark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            com.bex.graphqlmodels.egds.fragment.Icon icon = this.icon;
            int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
            ke.Mark mark = this.mark;
            return iHashCode2 + (mark != null ? mark.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$h0;", "", "", "__typename", "Lsy/nm;", "propertyPrice", "<init>", "(Ljava/lang/String;Lsy/nm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/nm;", "()Lsy/nm;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$h0, reason: from toString */
    public static final /* data */ class PropertyPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.PropertyPrice propertyPrice;

        public PropertyPrice(@NotNull String __typename, @NotNull sy.PropertyPrice propertyPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPrice, "propertyPrice");
            this.__typename = __typename;
            this.propertyPrice = propertyPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.PropertyPrice getPropertyPrice() {
            return this.propertyPrice;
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
            if (!(other instanceof PropertyPrice)) {
                return false;
            }
            PropertyPrice propertyPrice = (PropertyPrice) other;
            return Intrinsics.m123810e(this.__typename, propertyPrice.__typename) && Intrinsics.m123810e(this.propertyPrice, propertyPrice.propertyPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyPrice(__typename=" + this.__typename + ", propertyPrice=" + this.propertyPrice + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsy/np$i;", "", "Lsy/np$z;", "mark", "Lsy/np$m;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Lsy/np$z;Lsy/np$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$z;", "b", "()Lsy/np$z;", "Lsy/np$m;", "()Lsy/np$m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$i, reason: from toString */
    public static final /* data */ class Header1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Mark mark;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Icon2 icon;

        public Header1(Mark mark, Icon2 icon2) {
            this.mark = mark;
            this.icon = icon2;
        }

        /* renamed from: a, reason: from getter */
        public final Icon2 getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final Mark getMark() {
            return this.mark;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header1)) {
                return false;
            }
            Header1 header1 = (Header1) other;
            return Intrinsics.m123810e(this.mark, header1.mark) && Intrinsics.m123810e(this.icon, header1.icon);
        }

        public int hashCode() {
            Mark mark = this.mark;
            int iHashCode = (mark == null ? 0 : mark.hashCode()) * 31;
            Icon2 icon2 = this.icon;
            return iHashCode + (icon2 != null ? icon2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Header1(mark=" + this.mark + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$i0;", "", "", "__typename", "Lsy/qt;", "ratePlan", "<init>", "(Ljava/lang/String;Lsy/qt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/qt;", "()Lsy/qt;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$i0, reason: from toString */
    public static final /* data */ class RatePlan {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.RatePlan ratePlan;

        public RatePlan(@NotNull String __typename, @NotNull sy.RatePlan ratePlan) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            this.__typename = __typename;
            this.ratePlan = ratePlan;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.RatePlan getRatePlan() {
            return this.ratePlan;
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
            if (!(other instanceof RatePlan)) {
                return false;
            }
            RatePlan ratePlan = (RatePlan) other;
            return Intrinsics.m123810e(this.__typename, ratePlan.__typename) && Intrinsics.m123810e(this.ratePlan, ratePlan.ratePlan);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.ratePlan.hashCode();
        }

        @NotNull
        public String toString() {
            return "RatePlan(__typename=" + this.__typename + ", ratePlan=" + this.ratePlan + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lsy/np$j;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$j, reason: from toString */
    public static final /* data */ class Header2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        public Header2(String str) {
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header2) && Intrinsics.m123810e(this.text, ((Header2) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header2(text=" + this.text + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$j0;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$j0, reason: from toString */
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

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsy/np$k;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lsy/np$o;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lsy/np$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lsy/np$o;", "()Lsy/np$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$k, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon icon;

        public Header(String str, String str2, Icon icon) {
            this.text = str;
            this.accessibilityLabel = str2;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.text, header.text) && Intrinsics.m123810e(this.accessibilityLabel, header.accessibilityLabel) && Intrinsics.m123810e(this.icon, header.icon);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibilityLabel;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Icon icon = this.icon;
            return iHashCode2 + (icon != null ? icon.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Header(text=" + this.text + ", accessibilityLabel=" + this.accessibilityLabel + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$k0;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$k0, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductJoinListContainer shoppingProductJoinListContainer;

        public ShoppingJoinListContainer(@NotNull String __typename, @NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "shoppingProductJoinListContainer");
            this.__typename = __typename;
            this.shoppingProductJoinListContainer = shoppingProductJoinListContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductJoinListContainer getShoppingProductJoinListContainer() {
            return this.shoppingProductJoinListContainer;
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
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.__typename, shoppingJoinListContainer.__typename) && Intrinsics.m123810e(this.shoppingProductJoinListContainer, shoppingJoinListContainer.shoppingProductJoinListContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(__typename=" + this.__typename + ", shoppingProductJoinListContainer=" + this.shoppingProductJoinListContainer + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$l;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$l, reason: from toString */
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

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006!"}, m122960d2 = {"Lsy/np$l0;", "", "", "id", "Lsy/np$d;", "displayPrice", "Lsy/np$y0;", "totalPrice", "", "Lsy/np$i0;", "ratePlans", "<init>", "(Ljava/lang/String;Lsy/np$d;Lsy/np$y0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/np$d;", "()Lsy/np$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/np$y0;", "d", "()Lsy/np$y0;", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$l0, reason: from toString */
    public static final /* data */ class SingleUnitOffer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DisplayPrice displayPrice;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TotalPrice totalPrice;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<RatePlan> ratePlans;

        public SingleUnitOffer(@NotNull String id4, DisplayPrice displayPrice, TotalPrice totalPrice, List<RatePlan> list) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            this.displayPrice = displayPrice;
            this.totalPrice = totalPrice;
            this.ratePlans = list;
        }

        /* renamed from: a, reason: from getter */
        public final DisplayPrice getDisplayPrice() {
            return this.displayPrice;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c */
        public final List<RatePlan> m221166c() {
            return this.ratePlans;
        }

        /* renamed from: d, reason: from getter */
        public final TotalPrice getTotalPrice() {
            return this.totalPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleUnitOffer)) {
                return false;
            }
            SingleUnitOffer singleUnitOffer = (SingleUnitOffer) other;
            return Intrinsics.m123810e(this.id, singleUnitOffer.id) && Intrinsics.m123810e(this.displayPrice, singleUnitOffer.displayPrice) && Intrinsics.m123810e(this.totalPrice, singleUnitOffer.totalPrice) && Intrinsics.m123810e(this.ratePlans, singleUnitOffer.ratePlans);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            DisplayPrice displayPrice = this.displayPrice;
            int iHashCode2 = (iHashCode + (displayPrice == null ? 0 : displayPrice.hashCode())) * 31;
            TotalPrice totalPrice = this.totalPrice;
            int iHashCode3 = (iHashCode2 + (totalPrice == null ? 0 : totalPrice.hashCode())) * 31;
            List<RatePlan> list = this.ratePlans;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SingleUnitOffer(id=" + this.id + ", displayPrice=" + this.displayPrice + ", totalPrice=" + this.totalPrice + ", ratePlans=" + this.ratePlans + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$m;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$m, reason: from toString */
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

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/np$m0;", "", "Lsy/np$z0;", "trigger", "<init>", "(Lsy/np$z0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$z0;", "()Lsy/np$z0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$m0, reason: from toString */
    public static final /* data */ class SingleUnitOfferDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Trigger trigger;

        public SingleUnitOfferDialog(@NotNull Trigger trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            this.trigger = trigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Trigger getTrigger() {
            return this.trigger;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SingleUnitOfferDialog) && Intrinsics.m123810e(this.trigger, ((SingleUnitOfferDialog) other).trigger);
        }

        public int hashCode() {
            return this.trigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleUnitOfferDialog(trigger=" + this.trigger + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$n;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$n, reason: from toString */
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

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsy/np$n0;", "", "", "name", "", "description", "Lsy/np$n;", "icons", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$n0, reason: from toString */
    public static final /* data */ class Space {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Icon3> icons;

        public Space(@NotNull String name, List<String> list, List<Icon3> list2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.description = list;
            this.icons = list2;
        }

        /* renamed from: a */
        public final List<String> m221173a() {
            return this.description;
        }

        /* renamed from: b */
        public final List<Icon3> m221174b() {
            return this.icons;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Space)) {
                return false;
            }
            Space space = (Space) other;
            return Intrinsics.m123810e(this.name, space.name) && Intrinsics.m123810e(this.description, space.description) && Intrinsics.m123810e(this.icons, space.icons);
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            List<String> list = this.description;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Icon3> list2 = this.icons;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Space(name=" + this.name + ", description=" + this.description + ", icons=" + this.icons + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$o;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$o, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001e¨\u0006 "}, m122960d2 = {"Lsy/np$o0;", "", "Lsy/np$j;", "header", "Lsy/np$g;", "floorPlan", "", "Lsy/np$n0;", "spaces", "", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Lsy/np$j;Lsy/np$g;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$j;", "b", "()Lsy/np$j;", "Lsy/np$g;", "()Lsy/np$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$o0, reason: from toString */
    public static final /* data */ class SpaceDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header2 header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FloorPlan floorPlan;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Space> spaces;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<String> summary;

        public SpaceDetails(@NotNull Header2 header, FloorPlan floorPlan, List<Space> list, List<String> list2) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.header = header;
            this.floorPlan = floorPlan;
            this.spaces = list;
            this.summary = list2;
        }

        /* renamed from: a, reason: from getter */
        public final FloorPlan getFloorPlan() {
            return this.floorPlan;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Header2 getHeader() {
            return this.header;
        }

        /* renamed from: c */
        public final List<Space> m221180c() {
            return this.spaces;
        }

        /* renamed from: d */
        public final List<String> m221181d() {
            return this.summary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpaceDetails)) {
                return false;
            }
            SpaceDetails spaceDetails = (SpaceDetails) other;
            return Intrinsics.m123810e(this.header, spaceDetails.header) && Intrinsics.m123810e(this.floorPlan, spaceDetails.floorPlan) && Intrinsics.m123810e(this.spaces, spaceDetails.spaces) && Intrinsics.m123810e(this.summary, spaceDetails.summary);
        }

        public int hashCode() {
            int iHashCode = this.header.hashCode() * 31;
            FloorPlan floorPlan = this.floorPlan;
            int iHashCode2 = (iHashCode + (floorPlan == null ? 0 : floorPlan.hashCode())) * 31;
            List<Space> list = this.spaces;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.summary;
            return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SpaceDetails(header=" + this.header + ", floorPlan=" + this.floorPlan + ", spaces=" + this.spaces + ", summary=" + this.summary + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsy/np$p;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "Lsy/np$a1;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$p, reason: from toString */
    public static final /* data */ class IconAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UisPrimeMessage> uisPrimeMessages;

        public IconAnalytics(@NotNull String linkName, @NotNull String referrerId, @NotNull List<UisPrimeMessage> uisPrimeMessages) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
            this.linkName = linkName;
            this.referrerId = referrerId;
            this.uisPrimeMessages = uisPrimeMessages;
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

        @NotNull
        /* renamed from: c */
        public final List<UisPrimeMessage> m221184c() {
            return this.uisPrimeMessages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IconAnalytics)) {
                return false;
            }
            IconAnalytics iconAnalytics = (IconAnalytics) other;
            return Intrinsics.m123810e(this.linkName, iconAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, iconAnalytics.referrerId) && Intrinsics.m123810e(this.uisPrimeMessages, iconAnalytics.uisPrimeMessages);
        }

        public int hashCode() {
            return (((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "IconAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010!\u0012\u0004\b\"\u0010 \u001a\u0004\b\u0017\u0010\u000fR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b&\u0010 \u001a\u0004\b\u001b\u0010%R\"\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010!\u0012\u0004\b'\u0010 \u001a\u0004\b#\u0010\u000fR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010!\u0012\u0004\b)\u0010 \u001a\u0004\b(\u0010\u000f¨\u0006*"}, m122960d2 = {"Lsy/np$p0;", "", "Lsy/np$h0;", "propertyPrice", "Lsy/np$q0;", "stickyButton", "", "displayPrice", "Lsy/np$f0;", AppsFlyerConstants.PRICE, "qualifier", "subText", "<init>", "(Lsy/np$h0;Lsy/np$q0;Ljava/lang/String;Lsy/np$f0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$h0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/np$h0;", "b", "Lsy/np$q0;", "e", "()Lsy/np$q0;", "getStickyButton$annotations", "()V", "Ljava/lang/String;", "getDisplayPrice$annotations", "d", "Lsy/np$f0;", "()Lsy/np$f0;", "getPrice$annotations", "getQualifier$annotations", PhoneLaunchActivity.TAG, "getSubText$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$p0, reason: from toString */
    public static final /* data */ class StickyBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PropertyPrice propertyPrice;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final StickyButton stickyButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String displayPrice;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Price price;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String qualifier;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String subText;

        public StickyBar(PropertyPrice propertyPrice, StickyButton stickyButton, String str, Price price, String str2, String str3) {
            this.propertyPrice = propertyPrice;
            this.stickyButton = stickyButton;
            this.displayPrice = str;
            this.price = price;
            this.qualifier = str2;
            this.subText = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getDisplayPrice() {
            return this.displayPrice;
        }

        /* renamed from: b, reason: from getter */
        public final Price getPrice() {
            return this.price;
        }

        /* renamed from: c, reason: from getter */
        public final PropertyPrice getPropertyPrice() {
            return this.propertyPrice;
        }

        /* renamed from: d, reason: from getter */
        public final String getQualifier() {
            return this.qualifier;
        }

        /* renamed from: e, reason: from getter */
        public final StickyButton getStickyButton() {
            return this.stickyButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StickyBar)) {
                return false;
            }
            StickyBar stickyBar = (StickyBar) other;
            return Intrinsics.m123810e(this.propertyPrice, stickyBar.propertyPrice) && Intrinsics.m123810e(this.stickyButton, stickyBar.stickyButton) && Intrinsics.m123810e(this.displayPrice, stickyBar.displayPrice) && Intrinsics.m123810e(this.price, stickyBar.price) && Intrinsics.m123810e(this.qualifier, stickyBar.qualifier) && Intrinsics.m123810e(this.subText, stickyBar.subText);
        }

        /* renamed from: f, reason: from getter */
        public final String getSubText() {
            return this.subText;
        }

        public int hashCode() {
            PropertyPrice propertyPrice = this.propertyPrice;
            int iHashCode = (propertyPrice == null ? 0 : propertyPrice.hashCode()) * 31;
            StickyButton stickyButton = this.stickyButton;
            int iHashCode2 = (iHashCode + (stickyButton == null ? 0 : stickyButton.hashCode())) * 31;
            String str = this.displayPrice;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Price price = this.price;
            int iHashCode4 = (iHashCode3 + (price == null ? 0 : price.hashCode())) * 31;
            String str2 = this.qualifier;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subText;
            return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StickyBar(propertyPrice=" + this.propertyPrice + ", stickyButton=" + this.stickyButton + ", displayPrice=" + this.displayPrice + ", price=" + this.price + ", qualifier=" + this.qualifier + ", subText=" + this.subText + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$q;", "", "", "__typename", "Loy/ub;", "propertyImage", "<init>", "(Ljava/lang/String;Loy/ub;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ub;", "()Loy/ub;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$q, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyImage propertyImage;

        public Image(@NotNull String __typename, @NotNull PropertyImage propertyImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyImage, "propertyImage");
            this.__typename = __typename;
            this.propertyImage = propertyImage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyImage getPropertyImage() {
            return this.propertyImage;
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
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.propertyImage, image.propertyImage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", propertyImage=" + this.propertyImage + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$q0;", "", "", "__typename", "Lsy/h9;", "lodgingStickyButton", "<init>", "(Ljava/lang/String;Lsy/h9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/h9;", "()Lsy/h9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$q0, reason: from toString */
    public static final /* data */ class StickyButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingStickyButton lodgingStickyButton;

        public StickyButton(@NotNull String __typename, @NotNull LodgingStickyButton lodgingStickyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingStickyButton, "lodgingStickyButton");
            this.__typename = __typename;
            this.lodgingStickyButton = lodgingStickyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingStickyButton getLodgingStickyButton() {
            return this.lodgingStickyButton;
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
            if (!(other instanceof StickyButton)) {
                return false;
            }
            StickyButton stickyButton = (StickyButton) other;
            return Intrinsics.m123810e(this.__typename, stickyButton.__typename) && Intrinsics.m123810e(this.lodgingStickyButton, stickyButton.lodgingStickyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingStickyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "StickyButton(__typename=" + this.__typename + ", lodgingStickyButton=" + this.lodgingStickyButton + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$r;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$r, reason: from toString */
    public static final /* data */ class ImpressionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ImpressionTracking(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ImpressionTracking)) {
                return false;
            }
            ImpressionTracking impressionTracking = (ImpressionTracking) other;
            return Intrinsics.m123810e(this.__typename, impressionTracking.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impressionTracking.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionTracking(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lsy/np$r0;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$r0, reason: from toString */
    public static final /* data */ class SubSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        public SubSection(String str) {
            this.description = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubSection) && Intrinsics.m123810e(this.description, ((SubSection) other).description);
        }

        public int hashCode() {
            String str = this.description;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubSection(description=" + this.description + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b \u0010\"¨\u0006%"}, m122960d2 = {"Lsy/np$s;", "", "Lsy/np$k;", "header", "Lsy/np$l;", IconElement.JSON_PROPERTY_ICON, "Lsy/np$p;", "iconAnalytics", "", "Lsy/np$t;", "items", "<init>", "(Lsy/np$k;Lsy/np$l;Lsy/np$p;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$k;", "()Lsy/np$k;", "b", "Lsy/np$l;", "()Lsy/np$l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/np$p;", "()Lsy/np$p;", "d", "Ljava/util/List;", "()Ljava/util/List;", "getItems$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$s, reason: from toString */
    public static final /* data */ class IncludedPerks {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Header header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Icon1 icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IconAnalytics iconAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        public IncludedPerks(Header header, Icon1 icon1, IconAnalytics iconAnalytics, @NotNull List<Item> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.header = header;
            this.icon = icon1;
            this.iconAnalytics = iconAnalytics;
            this.items = items;
        }

        /* renamed from: a, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        /* renamed from: b, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final IconAnalytics getIconAnalytics() {
            return this.iconAnalytics;
        }

        @NotNull
        /* renamed from: d */
        public final List<Item> m221201d() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IncludedPerks)) {
                return false;
            }
            IncludedPerks includedPerks = (IncludedPerks) other;
            return Intrinsics.m123810e(this.header, includedPerks.header) && Intrinsics.m123810e(this.icon, includedPerks.icon) && Intrinsics.m123810e(this.iconAnalytics, includedPerks.iconAnalytics) && Intrinsics.m123810e(this.items, includedPerks.items);
        }

        public int hashCode() {
            Header header = this.header;
            int iHashCode = (header == null ? 0 : header.hashCode()) * 31;
            Icon1 icon1 = this.icon;
            int iHashCode2 = (iHashCode + (icon1 == null ? 0 : icon1.hashCode())) * 31;
            IconAnalytics iconAnalytics = this.iconAnalytics;
            return ((iHashCode2 + (iconAnalytics != null ? iconAnalytics.hashCode() : 0)) * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "IncludedPerks(header=" + this.header + ", icon=" + this.icon + ", iconAnalytics=" + this.iconAnalytics + ", items=" + this.items + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lsy/np$s0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$s0, reason: from toString */
    public static final /* data */ class Subtitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        public Subtitle(String str) {
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Subtitle) && Intrinsics.m123810e(this.text, ((Subtitle) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Subtitle(text=" + this.text + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lsy/np$t;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lsy/np$h;", "graphic", "<init>", "(Ljava/lang/String;Lsy/np$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/np$h;", "()Lsy/np$h;", "getGraphic$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$t, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        public Item(@NotNull String text, Graphic graphic) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.graphic = graphic;
        }

        /* renamed from: a, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.text, item.text) && Intrinsics.m123810e(this.graphic, item.graphic);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            Graphic graphic = this.graphic;
            return iHashCode + (graphic == null ? 0 : graphic.hashCode());
        }

        @NotNull
        public String toString() {
            return "Item(text=" + this.text + ", graphic=" + this.graphic + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$t0;", "", "", "__typename", "Lge/u8;", "egdsStandardSwitch", "<init>", "(Ljava/lang/String;Lge/u8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/u8;", "()Lge/u8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$t0, reason: from toString */
    public static final /* data */ class Switch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardSwitch egdsStandardSwitch;

        public Switch(@NotNull String __typename, @NotNull EgdsStandardSwitch egdsStandardSwitch) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardSwitch, "egdsStandardSwitch");
            this.__typename = __typename;
            this.egdsStandardSwitch = egdsStandardSwitch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardSwitch getEgdsStandardSwitch() {
            return this.egdsStandardSwitch;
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
            if (!(other instanceof Switch)) {
                return false;
            }
            Switch r54 = (Switch) other;
            return Intrinsics.m123810e(this.__typename, r54.__typename) && Intrinsics.m123810e(this.egdsStandardSwitch, r54.egdsStandardSwitch);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardSwitch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Switch(__typename=" + this.__typename + ", egdsStandardSwitch=" + this.egdsStandardSwitch + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u001a\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0014\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010\u0019\u001a\u0004\b\u001d\u0010\u001f¨\u0006!"}, m122960d2 = {"Lsy/np$u;", "", "Lsy/np$w0;", "title", "Lsy/np$s0;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lmd0/p92;", "type", "<init>", "(Lsy/np$w0;Lsy/np$s0;Lmd0/p92;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$w0;", "b", "()Lsy/np$w0;", "getTitle$annotations", "()V", "Lsy/np$s0;", "()Lsy/np$s0;", "getSubtitle$annotations", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/p92;", "()Lmd0/p92;", "getType$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$u, reason: from toString */
    public static final /* data */ class LegalBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Title title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Subtitle subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final p92 type;

        public LegalBanner(Title title, Subtitle subtitle, p92 p92Var) {
            this.title = title;
            this.subtitle = subtitle;
            this.type = p92Var;
        }

        /* renamed from: a, reason: from getter */
        public final Subtitle getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: b, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        /* renamed from: c, reason: from getter */
        public final p92 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalBanner)) {
                return false;
            }
            LegalBanner legalBanner = (LegalBanner) other;
            return Intrinsics.m123810e(this.title, legalBanner.title) && Intrinsics.m123810e(this.subtitle, legalBanner.subtitle) && this.type == legalBanner.type;
        }

        public int hashCode() {
            Title title = this.title;
            int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
            Subtitle subtitle = this.subtitle;
            int iHashCode2 = (iHashCode + (subtitle == null ? 0 : subtitle.hashCode())) * 31;
            p92 p92Var = this.type;
            return iHashCode2 + (p92Var != null ? p92Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LegalBanner(title=" + this.title + ", subtitle=" + this.subtitle + ", type=" + this.type + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lsy/np$u0;", "", "", "__typename", "Lsy/np$c0;", "onIcon", "Lsy/np$d0;", "onMark", "<init>", "(Ljava/lang/String;Lsy/np$c0;Lsy/np$d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lsy/np$c0;", "()Lsy/np$c0;", "Lsy/np$d0;", "()Lsy/np$d0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$u0, reason: from toString */
    public static final /* data */ class SwitchGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnIcon onIcon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMark onMark;

        public SwitchGraphic(@NotNull String __typename, OnIcon onIcon, OnMark onMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onIcon = onIcon;
            this.onMark = onMark;
        }

        /* renamed from: a, reason: from getter */
        public final OnIcon getOnIcon() {
            return this.onIcon;
        }

        /* renamed from: b, reason: from getter */
        public final OnMark getOnMark() {
            return this.onMark;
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
            if (!(other instanceof SwitchGraphic)) {
                return false;
            }
            SwitchGraphic switchGraphic = (SwitchGraphic) other;
            return Intrinsics.m123810e(this.__typename, switchGraphic.__typename) && Intrinsics.m123810e(this.onIcon, switchGraphic.onIcon) && Intrinsics.m123810e(this.onMark, switchGraphic.onMark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnIcon onIcon = this.onIcon;
            int iHashCode2 = (iHashCode + (onIcon == null ? 0 : onIcon.hashCode())) * 31;
            OnMark onMark = this.onMark;
            return iHashCode2 + (onMark != null ? onMark.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SwitchGraphic(__typename=" + this.__typename + ", onIcon=" + this.onIcon + ", onMark=" + this.onMark + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$v;", "", "", "__typename", "Loy/z9;", "messageResult", "<init>", "(Ljava/lang/String;Loy/z9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/z9;", "()Loy/z9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$v, reason: from toString */
    public static final /* data */ class Listing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final MessageResult messageResult;

        public Listing(@NotNull String __typename, MessageResult messageResult) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.messageResult = messageResult;
        }

        /* renamed from: a, reason: from getter */
        public final MessageResult getMessageResult() {
            return this.messageResult;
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
            if (!(other instanceof Listing)) {
                return false;
            }
            Listing listing = (Listing) other;
            return Intrinsics.m123810e(this.__typename, listing.__typename) && Intrinsics.m123810e(this.messageResult, listing.messageResult);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            MessageResult messageResult = this.messageResult;
            return iHashCode + (messageResult == null ? 0 : messageResult.hashCode());
        }

        @NotNull
        public String toString() {
            return "Listing(__typename=" + this.__typename + ", messageResult=" + this.messageResult + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\tR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lsy/np$v0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/wn3;", "theme", "<init>", "(Ljava/lang/String;Lmd0/wn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText$annotations", "()V", "b", "Lmd0/wn3;", "()Lmd0/wn3;", "getTheme$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$v0, reason: from toString */
    public static final /* data */ class Title1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final wn3 theme;

        public Title1(String str, wn3 wn3Var) {
            this.text = str;
            this.theme = wn3Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final wn3 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title1)) {
                return false;
            }
            Title1 title1 = (Title1) other;
            return Intrinsics.m123810e(this.text, title1.text) && this.theme == title1.theme;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            wn3 wn3Var = this.theme;
            return iHashCode + (wn3Var != null ? wn3Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Title1(text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$w;", "", "", "__typename", "Lsy/v3;", "listingsToggle", "<init>", "(Ljava/lang/String;Lsy/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/v3;", "()Lsy/v3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$w, reason: from toString */
    public static final /* data */ class ListingsToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.ListingsToggle listingsToggle;

        public ListingsToggle(@NotNull String __typename, @NotNull sy.ListingsToggle listingsToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(listingsToggle, "listingsToggle");
            this.__typename = __typename;
            this.listingsToggle = listingsToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.ListingsToggle getListingsToggle() {
            return this.listingsToggle;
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
            if (!(other instanceof ListingsToggle)) {
                return false;
            }
            ListingsToggle listingsToggle = (ListingsToggle) other;
            return Intrinsics.m123810e(this.__typename, listingsToggle.__typename) && Intrinsics.m123810e(this.listingsToggle, listingsToggle.listingsToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.listingsToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "ListingsToggle(__typename=" + this.__typename + ", listingsToggle=" + this.listingsToggle + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lsy/np$w0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$w0, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        public Title(String str) {
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Title) && Intrinsics.m123810e(this.text, ((Title) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(text=" + this.text + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsy/np$x;", "", "Lsy/np$u0;", "switchGraphic", "Lsy/np$t0;", "switch", "Lsy/np$r;", "impressionTracking", "<init>", "(Lsy/np$u0;Lsy/np$t0;Lsy/np$r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$u0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/np$u0;", "b", "Lsy/np$t0;", "()Lsy/np$t0;", "Lsy/np$r;", "()Lsy/np$r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$x, reason: from toString */
    public static final /* data */ class LodgingOneKeyBurnSwitch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SwitchGraphic switchGraphic;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Switch switch;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ImpressionTracking impressionTracking;

        public LodgingOneKeyBurnSwitch(SwitchGraphic switchGraphic, @NotNull Switch r34, ImpressionTracking impressionTracking) {
            Intrinsics.checkNotNullParameter(r34, "switch");
            this.switchGraphic = switchGraphic;
            this.switch = r34;
            this.impressionTracking = impressionTracking;
        }

        /* renamed from: a, reason: from getter */
        public final ImpressionTracking getImpressionTracking() {
            return this.impressionTracking;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Switch getSwitch() {
            return this.switch;
        }

        /* renamed from: c, reason: from getter */
        public final SwitchGraphic getSwitchGraphic() {
            return this.switchGraphic;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LodgingOneKeyBurnSwitch)) {
                return false;
            }
            LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch = (LodgingOneKeyBurnSwitch) other;
            return Intrinsics.m123810e(this.switchGraphic, lodgingOneKeyBurnSwitch.switchGraphic) && Intrinsics.m123810e(this.switch, lodgingOneKeyBurnSwitch.switch) && Intrinsics.m123810e(this.impressionTracking, lodgingOneKeyBurnSwitch.impressionTracking);
        }

        public int hashCode() {
            SwitchGraphic switchGraphic = this.switchGraphic;
            int iHashCode = (((switchGraphic == null ? 0 : switchGraphic.hashCode()) * 31) + this.switch.hashCode()) * 31;
            ImpressionTracking impressionTracking = this.impressionTracking;
            return iHashCode + (impressionTracking != null ? impressionTracking.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LodgingOneKeyBurnSwitch(switchGraphic=" + this.switchGraphic + ", switch=" + this.switch + ", impressionTracking=" + this.impressionTracking + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/np$x0;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$x0, reason: from toString */
    public static final /* data */ class TnlField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public TnlField(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TnlField)) {
                return false;
            }
            TnlField tnlField = (TnlField) other;
            return Intrinsics.m123810e(this.key, tnlField.key) && Intrinsics.m123810e(this.value, tnlField.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "TnlField(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/np$y;", "", "Lsy/np$e0;", "pointsToggle", "<init>", "(Lsy/np$e0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/np$e0;", "()Lsy/np$e0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$y, reason: from toString */
    public static final /* data */ class LoyaltyDiscount {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PointsToggle pointsToggle;

        public LoyaltyDiscount(PointsToggle pointsToggle) {
            this.pointsToggle = pointsToggle;
        }

        /* renamed from: a, reason: from getter */
        public final PointsToggle getPointsToggle() {
            return this.pointsToggle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoyaltyDiscount) && Intrinsics.m123810e(this.pointsToggle, ((LoyaltyDiscount) other).pointsToggle);
        }

        public int hashCode() {
            PointsToggle pointsToggle = this.pointsToggle;
            if (pointsToggle == null) {
                return 0;
            }
            return pointsToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyDiscount(pointsToggle=" + this.pointsToggle + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$y0;", "", "", "__typename", "Lsy/fz;", "totalPriceSummary", "<init>", "(Ljava/lang/String;Lsy/fz;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/fz;", "()Lsy/fz;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$y0, reason: from toString */
    public static final /* data */ class TotalPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TotalPriceSummary totalPriceSummary;

        public TotalPrice(@NotNull String __typename, @NotNull TotalPriceSummary totalPriceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(totalPriceSummary, "totalPriceSummary");
            this.__typename = __typename;
            this.totalPriceSummary = totalPriceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TotalPriceSummary getTotalPriceSummary() {
            return this.totalPriceSummary;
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
            return Intrinsics.m123810e(this.__typename, totalPrice.__typename) && Intrinsics.m123810e(this.totalPriceSummary, totalPrice.totalPriceSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.totalPriceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "TotalPrice(__typename=" + this.__typename + ", totalPriceSummary=" + this.totalPriceSummary + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/np$z;", "", "", "__typename", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n2;", "()Lke/n2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$z, reason: from toString */
    public static final /* data */ class Mark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Mark mark;

        public Mark(@NotNull String __typename, @NotNull ke.Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.__typename = __typename;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.m123810e(this.__typename, mark.__typename) && Intrinsics.m123810e(this.mark, mark.mark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "Mark(__typename=" + this.__typename + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/np$z0;", "", "", "value", "secondaryValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.np$z0, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String secondaryValue;

        public Trigger(@NotNull String value, String str) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.secondaryValue = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getSecondaryValue() {
            return this.secondaryValue;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.value, trigger.value) && Intrinsics.m123810e(this.secondaryValue, trigger.secondaryValue);
        }

        public int hashCode() {
            int iHashCode = this.value.hashCode() * 31;
            String str = this.secondaryValue;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Trigger(value=" + this.value + ", secondaryValue=" + this.secondaryValue + ")";
        }
    }

    public PropertyUnitCategorization(@NotNull String id4, boolean z14, List<Unit> list, IncludedPerks includedPerks, StickyBar stickyBar, List<Listing> list2, List<CategorizedListing> list3, LegalBanner legalBanner, ErrorMessage errorMessage, @NotNull List<OfferLevelMessage> offerLevelMessages, ShoppingContext shoppingContext, OfferFilters offerFilters, PropertyHighlightSection propertyHighlightSection, SingleUnitOffer singleUnitOffer, SingleUnitOfferDialog singleUnitOfferDialog, SpaceDetails spaceDetails, LoyaltyDiscount loyaltyDiscount, LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch, ListingsToggle listingsToggle, ExperimentalOfferCategoriesSection experimentalOfferCategoriesSection, @NotNull List<String> clickstreamEvents, List<TnlField> list4, List<Content> list5, ShoppingJoinListContainer shoppingJoinListContainer, AllOffersInclude allOffersInclude) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(offerLevelMessages, "offerLevelMessages");
        Intrinsics.checkNotNullParameter(clickstreamEvents, "clickstreamEvents");
        this.id = id4;
        this.soldOut = z14;
        this.units = list;
        this.includedPerks = includedPerks;
        this.stickyBar = stickyBar;
        this.listings = list2;
        this.categorizedListings = list3;
        this.legalBanner = legalBanner;
        this.errorMessage = errorMessage;
        this.offerLevelMessages = offerLevelMessages;
        this.shoppingContext = shoppingContext;
        this.offerFilters = offerFilters;
        this.propertyHighlightSection = propertyHighlightSection;
        this.singleUnitOffer = singleUnitOffer;
        this.singleUnitOfferDialog = singleUnitOfferDialog;
        this.spaceDetails = spaceDetails;
        this.loyaltyDiscount = loyaltyDiscount;
        this.lodgingOneKeyBurnSwitch = lodgingOneKeyBurnSwitch;
        this.listingsToggle = listingsToggle;
        this.experimentalOfferCategoriesSection = experimentalOfferCategoriesSection;
        this.clickstreamEvents = clickstreamEvents;
        this.tnlFields = list4;
        this.contents = list5;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
        this.allOffersInclude = allOffersInclude;
    }

    /* renamed from: a, reason: from getter */
    public final AllOffersInclude getAllOffersInclude() {
        return this.allOffersInclude;
    }

    /* renamed from: b */
    public final List<CategorizedListing> m221089b() {
        return this.categorizedListings;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m221090c() {
        return this.clickstreamEvents;
    }

    /* renamed from: d */
    public final List<Content> m221091d() {
        return this.contents;
    }

    /* renamed from: e, reason: from getter */
    public final ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyUnitCategorization)) {
            return false;
        }
        PropertyUnitCategorization propertyUnitCategorization = (PropertyUnitCategorization) other;
        return Intrinsics.m123810e(this.id, propertyUnitCategorization.id) && this.soldOut == propertyUnitCategorization.soldOut && Intrinsics.m123810e(this.units, propertyUnitCategorization.units) && Intrinsics.m123810e(this.includedPerks, propertyUnitCategorization.includedPerks) && Intrinsics.m123810e(this.stickyBar, propertyUnitCategorization.stickyBar) && Intrinsics.m123810e(this.listings, propertyUnitCategorization.listings) && Intrinsics.m123810e(this.categorizedListings, propertyUnitCategorization.categorizedListings) && Intrinsics.m123810e(this.legalBanner, propertyUnitCategorization.legalBanner) && Intrinsics.m123810e(this.errorMessage, propertyUnitCategorization.errorMessage) && Intrinsics.m123810e(this.offerLevelMessages, propertyUnitCategorization.offerLevelMessages) && Intrinsics.m123810e(this.shoppingContext, propertyUnitCategorization.shoppingContext) && Intrinsics.m123810e(this.offerFilters, propertyUnitCategorization.offerFilters) && Intrinsics.m123810e(this.propertyHighlightSection, propertyUnitCategorization.propertyHighlightSection) && Intrinsics.m123810e(this.singleUnitOffer, propertyUnitCategorization.singleUnitOffer) && Intrinsics.m123810e(this.singleUnitOfferDialog, propertyUnitCategorization.singleUnitOfferDialog) && Intrinsics.m123810e(this.spaceDetails, propertyUnitCategorization.spaceDetails) && Intrinsics.m123810e(this.loyaltyDiscount, propertyUnitCategorization.loyaltyDiscount) && Intrinsics.m123810e(this.lodgingOneKeyBurnSwitch, propertyUnitCategorization.lodgingOneKeyBurnSwitch) && Intrinsics.m123810e(this.listingsToggle, propertyUnitCategorization.listingsToggle) && Intrinsics.m123810e(this.experimentalOfferCategoriesSection, propertyUnitCategorization.experimentalOfferCategoriesSection) && Intrinsics.m123810e(this.clickstreamEvents, propertyUnitCategorization.clickstreamEvents) && Intrinsics.m123810e(this.tnlFields, propertyUnitCategorization.tnlFields) && Intrinsics.m123810e(this.contents, propertyUnitCategorization.contents) && Intrinsics.m123810e(this.shoppingJoinListContainer, propertyUnitCategorization.shoppingJoinListContainer) && Intrinsics.m123810e(this.allOffersInclude, propertyUnitCategorization.allOffersInclude);
    }

    /* renamed from: f, reason: from getter */
    public final ExperimentalOfferCategoriesSection getExperimentalOfferCategoriesSection() {
        return this.experimentalOfferCategoriesSection;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: h, reason: from getter */
    public final IncludedPerks getIncludedPerks() {
        return this.includedPerks;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.soldOut)) * 31;
        List<Unit> list = this.units;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        IncludedPerks includedPerks = this.includedPerks;
        int iHashCode3 = (iHashCode2 + (includedPerks == null ? 0 : includedPerks.hashCode())) * 31;
        StickyBar stickyBar = this.stickyBar;
        int iHashCode4 = (iHashCode3 + (stickyBar == null ? 0 : stickyBar.hashCode())) * 31;
        List<Listing> list2 = this.listings;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<CategorizedListing> list3 = this.categorizedListings;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        LegalBanner legalBanner = this.legalBanner;
        int iHashCode7 = (iHashCode6 + (legalBanner == null ? 0 : legalBanner.hashCode())) * 31;
        ErrorMessage errorMessage = this.errorMessage;
        int iHashCode8 = (((iHashCode7 + (errorMessage == null ? 0 : errorMessage.hashCode())) * 31) + this.offerLevelMessages.hashCode()) * 31;
        ShoppingContext shoppingContext = this.shoppingContext;
        int iHashCode9 = (iHashCode8 + (shoppingContext == null ? 0 : shoppingContext.hashCode())) * 31;
        OfferFilters offerFilters = this.offerFilters;
        int iHashCode10 = (iHashCode9 + (offerFilters == null ? 0 : offerFilters.hashCode())) * 31;
        PropertyHighlightSection propertyHighlightSection = this.propertyHighlightSection;
        int iHashCode11 = (iHashCode10 + (propertyHighlightSection == null ? 0 : propertyHighlightSection.hashCode())) * 31;
        SingleUnitOffer singleUnitOffer = this.singleUnitOffer;
        int iHashCode12 = (iHashCode11 + (singleUnitOffer == null ? 0 : singleUnitOffer.hashCode())) * 31;
        SingleUnitOfferDialog singleUnitOfferDialog = this.singleUnitOfferDialog;
        int iHashCode13 = (iHashCode12 + (singleUnitOfferDialog == null ? 0 : singleUnitOfferDialog.hashCode())) * 31;
        SpaceDetails spaceDetails = this.spaceDetails;
        int iHashCode14 = (iHashCode13 + (spaceDetails == null ? 0 : spaceDetails.hashCode())) * 31;
        LoyaltyDiscount loyaltyDiscount = this.loyaltyDiscount;
        int iHashCode15 = (iHashCode14 + (loyaltyDiscount == null ? 0 : loyaltyDiscount.hashCode())) * 31;
        LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch = this.lodgingOneKeyBurnSwitch;
        int iHashCode16 = (iHashCode15 + (lodgingOneKeyBurnSwitch == null ? 0 : lodgingOneKeyBurnSwitch.hashCode())) * 31;
        ListingsToggle listingsToggle = this.listingsToggle;
        int iHashCode17 = (iHashCode16 + (listingsToggle == null ? 0 : listingsToggle.hashCode())) * 31;
        ExperimentalOfferCategoriesSection experimentalOfferCategoriesSection = this.experimentalOfferCategoriesSection;
        int iHashCode18 = (((iHashCode17 + (experimentalOfferCategoriesSection == null ? 0 : experimentalOfferCategoriesSection.hashCode())) * 31) + this.clickstreamEvents.hashCode()) * 31;
        List<TnlField> list4 = this.tnlFields;
        int iHashCode19 = (iHashCode18 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Content> list5 = this.contents;
        int iHashCode20 = (iHashCode19 + (list5 == null ? 0 : list5.hashCode())) * 31;
        ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        int iHashCode21 = (iHashCode20 + (shoppingJoinListContainer == null ? 0 : shoppingJoinListContainer.hashCode())) * 31;
        AllOffersInclude allOffersInclude = this.allOffersInclude;
        return iHashCode21 + (allOffersInclude != null ? allOffersInclude.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final LegalBanner getLegalBanner() {
        return this.legalBanner;
    }

    /* renamed from: j */
    public final List<Listing> m221097j() {
        return this.listings;
    }

    /* renamed from: k, reason: from getter */
    public final ListingsToggle getListingsToggle() {
        return this.listingsToggle;
    }

    /* renamed from: l, reason: from getter */
    public final LodgingOneKeyBurnSwitch getLodgingOneKeyBurnSwitch() {
        return this.lodgingOneKeyBurnSwitch;
    }

    /* renamed from: m, reason: from getter */
    public final LoyaltyDiscount getLoyaltyDiscount() {
        return this.loyaltyDiscount;
    }

    /* renamed from: n, reason: from getter */
    public final OfferFilters getOfferFilters() {
        return this.offerFilters;
    }

    @NotNull
    /* renamed from: o */
    public final List<OfferLevelMessage> m221102o() {
        return this.offerLevelMessages;
    }

    /* renamed from: p, reason: from getter */
    public final PropertyHighlightSection getPropertyHighlightSection() {
        return this.propertyHighlightSection;
    }

    /* renamed from: q, reason: from getter */
    public final ShoppingContext getShoppingContext() {
        return this.shoppingContext;
    }

    /* renamed from: r, reason: from getter */
    public final ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    /* renamed from: s, reason: from getter */
    public final SingleUnitOffer getSingleUnitOffer() {
        return this.singleUnitOffer;
    }

    /* renamed from: t, reason: from getter */
    public final SingleUnitOfferDialog getSingleUnitOfferDialog() {
        return this.singleUnitOfferDialog;
    }

    @NotNull
    public String toString() {
        return "PropertyUnitCategorization(id=" + this.id + ", soldOut=" + this.soldOut + ", units=" + this.units + ", includedPerks=" + this.includedPerks + ", stickyBar=" + this.stickyBar + ", listings=" + this.listings + ", categorizedListings=" + this.categorizedListings + ", legalBanner=" + this.legalBanner + ", errorMessage=" + this.errorMessage + ", offerLevelMessages=" + this.offerLevelMessages + ", shoppingContext=" + this.shoppingContext + ", offerFilters=" + this.offerFilters + ", propertyHighlightSection=" + this.propertyHighlightSection + ", singleUnitOffer=" + this.singleUnitOffer + ", singleUnitOfferDialog=" + this.singleUnitOfferDialog + ", spaceDetails=" + this.spaceDetails + ", loyaltyDiscount=" + this.loyaltyDiscount + ", lodgingOneKeyBurnSwitch=" + this.lodgingOneKeyBurnSwitch + ", listingsToggle=" + this.listingsToggle + ", experimentalOfferCategoriesSection=" + this.experimentalOfferCategoriesSection + ", clickstreamEvents=" + this.clickstreamEvents + ", tnlFields=" + this.tnlFields + ", contents=" + this.contents + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ", allOffersInclude=" + this.allOffersInclude + ")";
    }

    /* renamed from: u, reason: from getter */
    public final boolean getSoldOut() {
        return this.soldOut;
    }

    /* renamed from: v, reason: from getter */
    public final SpaceDetails getSpaceDetails() {
        return this.spaceDetails;
    }

    /* renamed from: w, reason: from getter */
    public final StickyBar getStickyBar() {
        return this.stickyBar;
    }

    /* renamed from: x */
    public final List<TnlField> m221111x() {
        return this.tnlFields;
    }

    /* renamed from: y */
    public final List<Unit> m221112y() {
        return this.units;
    }
}
