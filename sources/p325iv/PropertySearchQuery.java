package p325iv;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.dealdiscovery.util.TrackingUtils;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TrackingAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiToggle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.PaginationInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertySearchFiltersInput;
import md0.PropertyShopOptionsInput;
import md0.RoomInput;
import md0.ShoppingContextInput;
import md0.i33;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p360jv.C38195h1;
import p360jv.C38229t;
import p364jz.PrimaryPropertyCriteria;
import p497oy.LodgingAdaptExAnalyticsEvent;
import p497oy.LodgingCard;
import p497oy.LodgingHeader;
import p497oy.PropertySearchListingPlaceholder;
import p519pv.LodgingEgdsStandardMessagingCard;
import p519pv.LodgingHeadingFragment;
import p519pv.LodgingSearchResultHeaderMessageFragment;
import p519pv.ProductActionParamFragment;
import p519pv.ProductResultsSummaryContentFragment;
import p519pv.PropertyListingFlexibleDateSearchCardFragment;
import p519pv.PropertySearchListingsOverfilteredCard;
import p519pv.PropertySearchListingsSoldOutCard;
import p519pv.SearchResultMessagingModule;
import p586rv.NestedListingContainerFragment;
import p654uv.ShoppingListingContainer;
import p825zx.ShoppingProductJoinListContainer;
import qa.InterfaceC62145g;
import tv.C74193b;
import v20.ShoppingBannerFragment;
import z20.SponsoredContentPlacement;

/* compiled from: PropertySearchQuery.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b7\b\u0086\b\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:-KTUVRWPXYZS[\\G]I^_`NabcdCLJeMfgOhi>AjklmnoQpEB\u0087\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0007\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0007\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0007\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0007\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0007\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0007\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0007\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0007\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0007\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010%J'\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u001dH\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020#HÖ\u0001¢\u0006\u0004\b6\u0010%J\u0010\u00108\u001a\u000207HÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\u001d2\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b>\u0010@R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\bC\u0010F\u001a\u0004\bE\u0010HR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00078\u0006¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010HR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00078\u0006¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bI\u0010HR\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00078\u0006¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bM\u0010HR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00078\u0006¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\bO\u0010HR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00078\u0006¢\u0006\f\n\u0004\bM\u0010F\u001a\u0004\bP\u0010HR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00078\u0006¢\u0006\f\n\u0004\bO\u0010F\u001a\u0004\bQ\u0010HR\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006¢\u0006\f\n\u0004\bP\u0010F\u001a\u0004\bR\u0010HR\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00078\u0006¢\u0006\f\n\u0004\bG\u0010F\u001a\u0004\bA\u0010HR\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00078\u0006¢\u0006\f\n\u0004\bQ\u0010F\u001a\u0004\bK\u0010HR\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00078\u0006¢\u0006\f\n\u0004\bR\u0010F\u001a\u0004\bN\u0010HR\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00078\u0006¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bL\u0010H¨\u0006q"}, m122960d2 = {"Liv/b;", "Lma/y0;", "Liv/b$f;", "Lmd0/u40;", "context", "Lmd0/af0;", "destination", "Lma/w0;", "", "Lmd0/y63;", ShareLogConstants.ROOMS, "Lmd0/k03;", "dateRange", "Lmd0/i33;", Constants.HOTEL_FILTER_SORT_KEY, "Lmd0/x23;", "filters", "Lmd0/q13;", "marketing", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lmd0/h33;", "propertyShopOptions", "Lmd0/fm2;", "searchPagination", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/w23;", "criteria", "", "includeMessagingModule", "includePackageProductCard", "includePackageLodgingHeader", "<init>", "(Lmd0/u40;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/af0;", "d", "()Lmd0/af0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "l", "()Lma/w0;", "e", "o", PhoneLaunchActivity.TAG, "g", "i", "h", "j", "k", "m", "n", "p", "e0", "y", "f0", "x", "t", "u", "s", "w", "r", Defaults.ABLY_VERSION_PARAM, "b0", "k0", "q0", "a0", "h0", "m0", "n0", "g0", "z", "p0", "s0", "q", "i0", "j0", "l0", "d0", "c0", "r0", "o0", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iv.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertySearchQuery implements InterfaceC46510y0<Data> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DestinationInput destination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<RoomInput>> rooms;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyDateRangeInput> dateRange;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i33> sort;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchFiltersInput> filters;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyMarketingInfoInput> marketing;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ProductShoppingCriteriaInput> productShoppingCriteriaInput;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyShopOptionsInput> propertyShopOptions;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaginationInput> searchPagination;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> criteria;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeMessagingModule;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includePackageProductCard;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includePackageLodgingHeader;

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$a0;", "", "", "__typename", "Lke/i4;", "uiToggle", "<init>", "(Ljava/lang/String;Lke/i4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/i4;", "()Lke/i4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$a0, reason: from toString */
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

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Liv/b$b;", "", "", "", "additionalEvents", "Liv/b$i0;", "searchResultsViewed", "<init>", "(Ljava/util/List;Liv/b$i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Liv/b$i0;", "()Liv/b$i0;", "getSearchResultsViewed$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$b, reason: from toString */
    public static final /* data */ class Clickstream {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> additionalEvents;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SearchResultsViewed searchResultsViewed;

        public Clickstream(@NotNull List<String> additionalEvents, SearchResultsViewed searchResultsViewed) {
            Intrinsics.checkNotNullParameter(additionalEvents, "additionalEvents");
            this.additionalEvents = additionalEvents;
            this.searchResultsViewed = searchResultsViewed;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m106521a() {
            return this.additionalEvents;
        }

        /* renamed from: b, reason: from getter */
        public final SearchResultsViewed getSearchResultsViewed() {
            return this.searchResultsViewed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Clickstream)) {
                return false;
            }
            Clickstream clickstream = (Clickstream) other;
            return Intrinsics.m123810e(this.additionalEvents, clickstream.additionalEvents) && Intrinsics.m123810e(this.searchResultsViewed, clickstream.searchResultsViewed);
        }

        public int hashCode() {
            int iHashCode = this.additionalEvents.hashCode() * 31;
            SearchResultsViewed searchResultsViewed = this.searchResultsViewed;
            return iHashCode + (searchResultsViewed == null ? 0 : searchResultsViewed.hashCode());
        }

        @NotNull
        public String toString() {
            return "Clickstream(additionalEvents=" + this.additionalEvents + ", searchResultsViewed=" + this.searchResultsViewed + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$b0;", "", "", "__typename", "Ljz/a;", "primaryPropertyCriteria", "<init>", "(Ljava/lang/String;Ljz/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljz/a;", "()Ljz/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$b0, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrimaryPropertyCriteria primaryPropertyCriteria;

        public Primary(@NotNull String __typename, @NotNull PrimaryPropertyCriteria primaryPropertyCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(primaryPropertyCriteria, "primaryPropertyCriteria");
            this.__typename = __typename;
            this.primaryPropertyCriteria = primaryPropertyCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrimaryPropertyCriteria getPrimaryPropertyCriteria() {
            return this.primaryPropertyCriteria;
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
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.primaryPropertyCriteria, primary.primaryPropertyCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.primaryPropertyCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", primaryPropertyCriteria=" + this.primaryPropertyCriteria + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Liv/b$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m106525a() {
            return "query PropertySearchQuery($context: ContextInput!, $destination: DestinationInput!, $rooms: [RoomInput!], $dateRange: PropertyDateRangeInput, $sort: PropertySort, $filters: PropertySearchFiltersInput, $marketing: PropertyMarketingInfoInput, $productShoppingCriteriaInput: ProductShoppingCriteriaInput, $propertyShopOptions: PropertyShopOptionsInput, $searchPagination: PaginationInput, $shoppingContext: ShoppingContextInput, $criteria: PropertySearchCriteriaInput, $includeMessagingModule: Boolean = false , $includePackageProductCard: Boolean = false , $includePackageLodgingHeader: Boolean = false ) { propertySearch(context: $context, destination: $destination, rooms: $rooms, dateRange: $dateRange, sort: $sort, filters: $filters, marketing: $marketing, productShoppingCriteriaInput: $productShoppingCriteriaInput, propertyShopOptions: $propertyShopOptions, searchPagination: $searchPagination, shoppingContext: $shoppingContext, criteria: $criteria, returnPropertyType: false) { packageProductCard @include(if: $includePackageProductCard) { __typename ...PackageProductCard } propertySearchListings { __typename ... on LodgingCard { __typename ...lodgingCard } ... on SponsoredContentPlacement { __typename ...sponsoredContentPlacement } ... on EGDSStandardMessagingCard { __typename ...lodgingEgdsStandardMessagingCard } ... on PropertySearchListingsOverfilteredCard { __typename ...propertySearchListingsOverfilteredCard } ... on PropertySearchListingsSoldOutCard { __typename ...propertySearchListingsSoldOutCard } ... on PropertySearchListingPlaceholder { __typename ...propertySearchListingPlaceholder } ... on LodgingHeading { __typename ...lodgingHeadingFragment } ... on ShoppingListingContainer { __typename ...shoppingListingContainer } ... on NestedListingContainer { __typename ...NestedListingContainerFragment } ... on FlexibleDateSearchCard { __typename ...PropertyListingFlexibleDateSearchCardFragment } ... on ShoppingBanner { __typename ...ShoppingBannerFragment } } criteria { primary { __typename ...primaryPropertyCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } } summary { loyaltyInfo { pointsToggle { __typename ...uiToggle } saveWithPointsMessage } resultMessages { __typename ...lodgingSearchResultHeaderMessageFragment } shoppingInvokeFunctionParams { __typename ...ProductActionParamFragment } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } contents { __typename ...ProductResultsSummaryContentFragment } header @include(if: $includePackageLodgingHeader) { __typename ... on LodgingHeader { __typename accessibilityLabel ...lodgingHeader } } region { id } messagingModule @include(if: $includeMessagingModule) { __typename ...searchResultMessagingModule } } pagination { subSets { nextSubSet { size startingIndex } } trigger { __typename ... on LodgingScrollTrigger { analytics { __typename ...clientSideAnalytics } triggerAfterPosition } } } clickstream { additionalEvents searchResultsViewed { search_request { search_id } } } shoppingContext { __typename ...shoppingContext } propertyListingsToast { text egdsElementId } propertyListingAdaptexAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } tnlFields { __typename ... on GraphQLPair { key value } } shoppingSearchListingHeader { __typename ...shoppingListingContainer } } }  fragment ShoppingLinkFragment on ShoppingLink { actionId text trailingIcon { id __typename } __typename }  fragment EGDSHeadingFragment on EGDSHeading { accessibility text headingType __typename }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment IconSearch on Icon { __typename description id size withBackground theme title }  fragment EGDSStandardMessagingCardFragment on EGDSStandardMessagingCard { egdsElementId graphic { __typename ...UIGraphicFragment } heading impressionTracking { __typename ...clientSideAnalytics } links { action { accessibility analytics { linkName referrerId } resource { value } target } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text } message rightIcon { __typename ...IconSearch } }  fragment DisclaimerCardFragment on DisclaimerCard { __typename ...EGDSStandardMessagingCardFragment }  fragment shoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename value ... on HttpURI { value relativePath } } target event { __typename ...clickStreamEventFragment } }  fragment shoppingScrollsToView on ShoppingScrollsToView { __typename actionId analytics { __typename ...clientSideAnalytics } event { __typename ...clickStreamEventFragment } targetRef }  fragment functionParams on ShoppingBasicFunctionParams { key value }  fragment shoppingInvokeFunction on ShoppingInvokeFunction { accessibility analytics { __typename ...clientSideAnalytics } actionId paramsId name functionType functionParams { __typename ...functionParams } }  fragment shoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment shoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...shoppingOverlay } }  fragment shoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...shoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...shoppingNavigateToURI } ... on ShoppingScrollsToView { __typename ...shoppingScrollsToView } ... on ShoppingInvokeFunction { __typename ...shoppingInvokeFunction } } overlays { __typename ...shoppingOverlayContainer } }  fragment ProductActionParamFragment on ShoppingProductCardFunctionParametersContainers { keyValueParams { key value } paramsId }  fragment MarkFragments on Mark { __typename description id markSize: size url { __typename ... on HttpURI { __typename relativePath value } } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment SelectedBundleProductContentSecondarySectionFragment on SelectedBundleProductContentSecondarySection { primary { __typename ...EGDSStylizedTextFragment } secondary { __typename ...EGDSStylizedTextFragment } }  fragment SelectedBundleProductCardFragment on SelectedBundleProductCard { productContents { __typename ... on SelectedBundleProductContent { graphics { __typename ...MarkFragments } primarySection { badge { __typename ...egdsStandardBadge } primary { __typename ...egdsSpannableText } secondary { __typename ...EGDSStylizedTextFragment } } secondarySections { __typename ...SelectedBundleProductContentSecondarySectionFragment } } } }  fragment ShoppingButtonFragment on ShoppingButton { actionId buttonType primary accessibility }  fragment PackageProductCard on SelectedBundleProductWrapper { header { __typename ...ShoppingLinkFragment ...EGDSHeadingFragment } disclaimer { __typename ...DisclaimerCardFragment } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } params { __typename ...ProductActionParamFragment } contents { __typename ... on ShoppingProductCardContentContainer { contentId content { __typename ... on ShoppingProductCardSheetListContent { title subtitle __typename } } } } cards { __typename ...SelectedBundleProductCardFragment actions { __typename ...ShoppingButtonFragment } } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment lodgingCardFeaturedMessage on LodgingCardFeaturedMessage { text icon { __typename ...icon } }  fragment adTransparencyButton on AdTransparencyButton { accessibility disabled primary size icon { __typename ...icon } analyticsPayload actionId }  fragment lodgingCardFeaturedElement on LodgingCardFeaturedElement { __typename ... on LodgingCardFeaturedMessage { __typename ...lodgingCardFeaturedMessage } ... on AdTransparencyButton { __typename ...adTransparencyButton } }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment locationInfo on ProductCardLocationInfo { __typename primaryText { __typename ...egdsGraphicText } subText }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment lodgingCardDateSection on LodgingCardDateSection { messages { __typename ...egdsStylizedTextFragment } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment shoppingLink on ShoppingLink { actionId text trailingIcon { __typename ...icon } accessibility clickStreamAnalytics __typename }  fragment lodgingCardGuestRating on LodgingCardPhrase { phraseParts { __typename ...egdsIconRating ...egdsStylizedTextFragment ...egdsPlainText ...shoppingLink ... on ShoppingActionableIcon { __typename icon { __typename ...icon } actionId } } topRatedSentiment: parts { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } actionIds { __typename ... on ShoppingActionTrigger { __typename accessibility actionId triggerType } } }  fragment lodgingCardRating on LodgingCardRating { badge { __typename ...egdsBadge } phrases { __typename ...lodgingCardGuestRating } }  fragment lodgingCardGuestRatingSection on LodgingCardRatingSectionV2 { __typename ... on LodgingCardRating { __typename ...lodgingCardRating } ... on LodgingCardPhrase { __typename ...lodgingCardGuestRating } }  fragment lodgingCardMoreDetailsTrigger on LodgingCardMoreDetailsTrigger { accessibilityLabel analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } label }  fragment lodgingCardChangeUnitDialogAction on LodgingCardChangeUnitDialogAction { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { closeText title } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardChangeUnitSheetAction on LodgingCardChangeUnitSheetAction { sheet { closeAnalytics { __typename ...clientSideAnalytics } closeText } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment lodgingCardUnitDetailsDialogAction on LodgingCardUnitDetailsDialog { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardPropertyDetailsDialogAction on LodgingCardPropertyDetailsDialog { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardPropertyDialogAction on LodgingCardDetailsAction { __typename ... on LodgingCardUnitDetailsDialog { __typename ...lodgingCardUnitDetailsDialogAction } ... on LodgingCardPropertyDetailsDialog { __typename ...lodgingCardPropertyDetailsDialogAction } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment highlightMessageSpannableText on EGDSSpannableText { text inlineContent { __typename ... on EGDSStylizedText { __typename ...egdsStylizedTextFragment } } }  fragment highlightGraphicMark on Mark { __typename id description token url { __typename ...httpURI } markSize: size }  fragment highlightMessageSpannableListItem on EGDSSpannableListItem { text { __typename ...highlightMessageSpannableText } graphic { __typename ...highlightGraphicMark } }  fragment lodgingCardProductSummarySection on LodgingCardProductSummarySection { heading { __typename ...egdsHeading } guestRatingSectionV2 { __typename ...lodgingCardGuestRatingSection } amenities { icon { __typename ...icon } text } changeActionDialog { __typename ...lodgingCardChangeUnitDialogAction } changeActionSheet { __typename ...lodgingCardChangeUnitSheetAction } detailsAction { __typename ...lodgingCardPropertyDialogAction } detailsLink { __typename ... on ShoppingLink { accessibility actionId text trailingIcon { __typename ...icon } } } footerMessages { listItems { __typename ... on EGDSTextWithMarkListItem { mark { __typename ...mark } style text } } } vendorLogo { __typename ... on Image { __typename ...image } } highlightMessages { __typename ... on EGDSSpannableList { items { __typename ...highlightMessageSpannableListItem } listType } } topRatedSentimentV2: messages { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } }  fragment lodgingCardLinkAction on LodgingCardLinkAction { link { __typename ...egdsStandardLink } }  fragment adaptexCampaignTrackingDetail on AdaptexCampaignTrackingDetail { banditDisplayed campaignId eventTarget eventType }  fragment lodgingCardShoppingButton on ShoppingButton { accessibility actionId actions { accessibility actionId adaptExSuccessActionTracking { __typename ...adaptexCampaignTrackingDetail } analyticsPayload triggerType } buttonType disabled icon { __typename ...icon } primary }  fragment lodgingCardFooterAction on LodgingCardFooterAction { __typename ... on LodgingCardLinkAction { __typename ...lodgingCardLinkAction } ... on ShoppingButton { __typename ...lodgingCardShoppingButton } }  fragment lodgingMediaItem on LodgingMediaItem { media { __typename ... on Image { __typename ...image thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } mediaFit }  fragment lodgingAdaptExEvent on LodgingAdaptExEvent { banditDisplayed eventTarget eventType payloadId }  fragment lodgingAdaptExAnalyticsEvent on LodgingAdaptExAnalyticsEvent { campaignId clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } events { __typename ...lodgingAdaptExEvent } }  fragment lodgingGalleryCarousel on LodgingGalleryCarousel { accessibilityHeadingText media { __typename id trackingId ...lodgingMediaItem } intersectionAnalytics { __typename ...uisPrimeClientSideAnalytics } imageClickAnalytics { __typename ...uisPrimeClientSideAnalytics } nextButtonText previousButtonText navClickAnalytics { __typename ...clientSideAnalytics } adaptExAnalyticsAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } adaptExAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment lodgingSaveItem on LodgingSaveItem { initialChecked items { itemId } labels { removeLabel saveLabel } messages { removeMessage saveMessage } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment adTransparencyTrigger on AdTransparencyTrigger { adTransparencyId adTransparencyButton { __typename ...adTransparencyButton } adTransparencyOverlaySkeleton { title error { description icon { __typename ...icon } button { __typename ...uiPrimaryButton } allowedRetryAttempts exceededAttemptsMessage } } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment travelAdVideoButton on UIPrimaryButton { accessibility analytics { __typename ...clientSideIncludeURLsAnalytics } primary icon { __typename ...icon } disabled }  fragment travelAdVideo on ExperimentalVideoCustom { actionId description thumbnail { value } url { value } }  fragment travelAdVideoContainer on ExperimentalTravelAdVideoContainer { callToAction { __typename ...travelAdVideoButton } video { __typename ...travelAdVideo } }  fragment lodgingCardMediaSection on LodgingCardMediaSection { badges { primaryBadge { __typename ...egdsStandardBadge } secondaryBadge { __typename ...egdsStandardBadge } } gallery { __typename ...lodgingGalleryCarousel } saveItem { __typename ...lodgingSaveItem } saveTripItem { __typename ...tripsSaveItem } buttons { primaryButton { __typename ...adTransparencyTrigger } } experimentalVideo { __typename ...travelAdVideoContainer } }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment lodgingPriceSection on LodgingCardPriceSection { badge { __typename ...egdsStandardBadge } standardBadge { standardBadge { __typename ...egdsStandardBadge } } priceSummary { displayMessagesV2: displayMessages { __typename ...priceDisplayMessage } optionsV2: options { __typename ...propertyPriceOption } priceMessagingV2: priceMessaging { __typename ...lodgingEnrichedMessage } displayMessages { lineItems { __typename ... on DisplayPrice { role price { formatted accessibilityLabel } disclaimer { content primaryUIButton { accessibility primary } } } ... on LodgingEnrichedMessage { value state icon { __typename ...icon } actions { __typename ...lodgingEnrichedMessageActionTrigger } } } } options { displayPrice { formatted } accessibilityLabel priceDisclaimer { content primaryUIButton { accessibility primary } } strikeOut { formatted } } priceMessaging { value } reassuranceMessage { __typename ...lodgingEnrichedMessage } } }  fragment CompareCheckBox on EGDSBasicCheckBox { egdsElementId checkedAnalytics { __typename ...uisPrimeClientSideAnalytics } uncheckedAnalytics { __typename ...uisPrimeClientSideAnalytics } }  fragment lodgingCardCompareSection on LodgingCardCompareSection { compareAction { __typename ...CompareCheckBox } compareAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment ShoppingBasicFunctionParamsPair on ShoppingBasicFunctionParams { key value }  fragment shoppingProductCardSheet on EGDSSheet { closeAnalytics { linkName referrerId eventType } closeText closeAccessibility sheetType sheetTypes { sheetType viewSize } }  fragment productCardOverLay on ShoppingOverlayContainer { overlayId contentId overlay { __typename ...shoppingProductCardSheet } }  fragment shoppingProductCardSheetListBodySection on ShoppingProductCardSheetListBodySection { items { __typename listItems { __typename style text subText } size } }  fragment cardSheetSectionalShoppingButton on ShoppingButton { __typename buttonActionId: actionId icon { __typename ...icon } primary accessibility }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment shoppingProductCardSheetPriceAndButtonFooter on ShoppingProductCardSheetPriceAndButtonFooter { buttonV2 { __typename ...cardSheetSectionalShoppingButton } oldPriceSection { __typename ...propertyPrice } }  fragment productCardSheetListContent on ShoppingProductCardSheetListContent { title subtitle body { __typename ...shoppingProductCardSheetListBodySection } footer { __typename ...shoppingProductCardSheetPriceAndButtonFooter } }  fragment shoppingTab on ShoppingTab { tabId label accessibility contentId clickAnalytics { __typename ...clientSideAnalytics } }  fragment productCardSheetTabularContent on ShoppingProductCardSheetTabularContent { title subtitle cardSheetTabularBody: body { __typename ... on ShoppingTabs { navType selectedTabId tabs { __typename ...shoppingTab } } } footer { __typename ...shoppingProductCardSheetPriceAndButtonFooter } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsTextIconsList on EGDSTextIconList { listItems { __typename ...egdsTextIconListItem } size __typename }  fragment egdsTextList on EGDSTextList { __typename ...egdsUnorderedList ...egdsBulletedList ...egdsTextIconsList }  fragment productCardSheetTabListContent on ShoppingProductCardSheetTabListContent { content { __typename ... on ShoppingProductCardSheetListBodySection { items { __typename ...egdsTextList } } } }  fragment shoppingDisplayPrice on ShoppingDisplayPrice { clickActionId price { formatted accessibilityLabel } role }  fragment shoppingEnrichedMessage on ShoppingEnrichedMessage { state value }  fragment shoppingPriceDisplayMessage on ShoppingPriceDisplayMessage { lineItems { __typename ...shoppingDisplayPrice ...shoppingEnrichedMessage } }  fragment shoppingProductCardSheetSectionLineItem on ShoppingProductCardSheetSectionLineItem { icons { __typename ...icon } price { __typename ... on ShoppingPrice { displayMessages { __typename ...shoppingPriceDisplayMessage } } } texts { __typename ...egdsStylizedText } }  fragment shoppingProductCardSheetSection on ShoppingProductCardSheetSection { lineItems { __typename ... on ShoppingProductCardSheetSectionLineItem { __typename ...shoppingProductCardSheetSectionLineItem } } }  fragment productCardSheetSectionalContent on ShoppingProductCardSheetSectionalContent { button { __typename ...cardSheetSectionalShoppingButton } header { __typename ...egdsSpannableText } sections { __typename ...shoppingProductCardSheetSection } }  fragment productCardContent on ShoppingProductCardContentContainer { contentId content { __typename ...productCardSheetListContent ...productCardSheetTabularContent ...productCardSheetTabListContent ...productCardSheetSectionalContent ... on ShoppingLoadSharedUI { componentName keyValueParams { key value } } } }  fragment shoppingProductCardFooterSection on ShoppingProductCardFooterSection { contents { items { __typename ...shoppingLink ...egdsStylizedText } } actionId }  fragment lodgingCard on LodgingCard { id callOut { text } featuredHeader { header { text } } cardBackgroundTheme: backgroundTheme cardLink { resource { value } target accessibility analytics { __typename urls ...uisPrimeClientSideAnalytics } } impressionAnalytics { event linkName referrerId url } headingSection { heading messages { __typename ...egdsTextWrapper } productRating { __typename ... on EGDSIconRating { __typename ...egdsIconRating } } featuredMessages { __typename ...lodgingCardFeaturedMessage } featuredElements { __typename ...lodgingCardFeaturedElement } amenities { icon { __typename ...icon } text } perkBadges { text theme accessibility graphic { __typename ...uiGraphicFragment } } missingFilters { __typename ...egdsStylizedText } locationInfo { __typename ...locationInfo } standardBadges { __typename ...egdsStandardBadge } tnlFields { __typename ... on GraphQLPair { key value } } } dateSection { __typename ...lodgingCardDateSection } summarySections { __typename ...lodgingCardProductSummarySection } footerActions { __typename ...lodgingCardFooterAction } mediaSection { __typename ...lodgingCardMediaSection } renderAnalytics { __typename ...clientSideIncludeURLsAnalytics } priceSection { __typename ...lodgingPriceSection } compareSection { __typename ...lodgingCardCompareSection } clickActionId shoppingInvokeFunctionParams { __typename ... on ShoppingProductCardFunctionParametersContainers { paramsId keyValueParams { __typename ...ShoppingBasicFunctionParamsPair } } } shoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { accessibility analytics { __typename ...clientSideAnalytics } actionId overlayId } ... on ShoppingNavigateToURI { accessibility analytics { __typename ...clientSideAnalytics } actionId resource { value } target useRelativePath event { __typename ...clickStreamEventFragment } } ... on ShoppingInvokeFunction { accessibility actionId analytics { __typename ...clientSideAnalytics } name paramsId functionType functionParams { __typename ...ShoppingBasicFunctionParamsPair } } ... on ShoppingScrollsToView { actionId analytics { __typename ...clientSideAnalytics } targetRef event { __typename ...clickStreamEventFragment } } } overlays { __typename ...productCardOverLay } } contents { __typename ...productCardContent } adaptexSuccessActionTracking { campaignId eventTarget } footer { __typename ...shoppingProductCardFooterSection } tnlFields { key value } }  fragment sponsoredContentDate on Date { day month year }  fragment sponsoredContentPlacement on SponsoredContentPlacement { productType sponsoredContentContext { sponsoredContentId variant pageName targeting { locationResolver adults kids destination origin dateStart { __typename ...sponsoredContentDate } dateEnd { __typename ...sponsoredContentDate } } } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment lodgingEgdsStandardMessagingCard on EGDSStandardMessagingCard { egdsElementId message heading cardGraphic: graphic { __typename ...UIGraphicFragment } links { text action { target resource { value } analytics { __typename ...clientSideAnalytics } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } impressionTracking { __typename ...clientSideAnalytics } dismiss { accessibility label analytics { __typename ...clientSideAnalytics } } themeProvider { __typename ...egdsThemeProvider } background themes }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment shoppingAppliedFilter on BasicShoppingAppliedFilter { filter { __typename ... on EGDSBasicRemovablePill { name primary value removeAnalytics { __typename ...clientSideAnalytics } } } }  fragment propertySearchListingsOverfilteredCard on PropertySearchListingsOverfilteredCard { action { button { __typename ...egdsButton } } content { __typename ...egdsStandardMessagingCard } filterPills { __typename ...shoppingAppliedFilter } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment propertySearchListingsSoldOutCard on PropertySearchListingsSoldOutCard { actionButton { __typename ...egdsButton } analytics { __typename ...clientSideImpressionEventAnalytics } content { __typename ...egdsStandardMessagingCard } }  fragment propertySearchListingPlaceholder on PropertySearchListingPlaceholder { loadingComponent placeholderMetadata { key value } }  fragment lodgingHeadingFragment on LodgingHeading { value }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogToolbar on LodgingDialogToolbar { icon { __typename ...icon } title clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogTriggerMessage on LodgingDialogTriggerMessage { clientSideAnalytics { __typename ...clientSideAnalytics } icon { __typename ...icon } theme value secondaryValue accessibilityLabel }  fragment lodgingPlainDialog on LodgingPlainDialog { content primaryUIButton { __typename ...uiPrimaryButton } secondaryUIButton { __typename ...uiSecondaryButton } tertiaryUIButton { __typename ...uITertiaryButton } title toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment shoppingListingContainerHeaderFragment on ShoppingListingContainerHeading { __typename ...egdsHeading ... on ShoppingListingHeader { disclaimer { __typename ...lodgingPlainDialog } subTitle title } }  fragment shoppingSelectableImageCard on ShoppingSelectableImageCard { id image { __typename ...image } state title { __typename ...egdsStylizedTextFragment } }  fragment shoppingListingContentListAttributes on ShoppingListingContentListAttributes { __typename ... on ProductListContentEventAttributes { productId productLine } ... on DestinationListContentEventAttributes { destinationGeoId } ... on CategoryListContentEventAttributes { categoryId productLine } }  fragment ShoppingListingContainerContextValue on ShoppingListingContainerContextValue { id type }  fragment lodgingShoppingActionTrigger on ShoppingActionTrigger { accessibility actionId triggerType }  fragment lodgingShoppingButton on ShoppingButton { actionId buttonType primary accessibility disabled icon { __typename ...icon } actions { __typename ...lodgingShoppingActionTrigger } }  fragment shoppingListingContainerTriggerItem on ShoppingListingContainerTriggerItem { location trigger { __typename ... on ShoppingButton { __typename ...lodgingShoppingButton } } }  fragment shoppingListingContainer on ShoppingListingContainer { containerHeader: heading { __typename ...shoppingListingContainerHeaderFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } items { __typename ... on LodgingCard { __typename ...lodgingCard } ...shoppingSelectableImageCard } clickstreamAnalytics { presented { __typename ...clickStreamEventFragment } selected { __typename ...clickStreamEventFragment } searchId additionalContext { componentId componentName componentPosition contentId componentPlacement } contentListAttributes { __typename ...shoppingListingContentListAttributes } eventContext { __typename ...ShoppingListingContainerContextValue } } listingId actionItems { __typename ...shoppingListingContainerTriggerItem } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } }  fragment ShoppingRangeIndicatorCardDisclaimerFragment on LodgingPlainDialog { title content primaryUIButton { primary analytics { referrerId linkName } } trigger { icon { id title } clientSideAnalytics { referrerId linkName } } toolbar { icon { id description } } }  fragment RangeIndicatorCardFragment on ShoppingRangeIndicatorCard { rangeIndicator { accessibility milestones { label { size text weight } } segments { pins { badge { accessibility text } percentage } style theme } } message disclaimer { __typename ...ShoppingRangeIndicatorCardDisclaimerFragment } }  fragment egdsBasicTab on EGDSBasicTab { tabId label accessibility clickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTabs on EGDSBasicTabs { selectedTabId tabs { __typename ...egdsBasicTab } }  fragment egdsExpandoCardFragment on EGDSExpandoCard { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expanded expandedLabel subtitle }  fragment ShoppingActionableIconFragment on ShoppingActionableIcon { __typename icon { __typename ...icon } actionId }  fragment ShoppingBannerStaticContainerFragment on ShoppingBannerStaticContainer { dismissAction { __typename ...ShoppingActionableIconFragment } }  fragment ShoppingBannerExpandoContainerFragment on ShoppingBannerExpandoContainer { expanded }  fragment ShoppingBannerActionFragment on ShoppingBannerAction { placement type { __typename ... on ShoppingButton { __typename ...lodgingCardShoppingButton } ... on ShoppingLink { __typename ...ShoppingLinkFragment } } }  fragment ShoppingBannerMessageFragment on ShoppingBannerMessage { actionIcon { __typename ...ShoppingActionableIconFragment } type { __typename ... on EGDSPlainText { __typename ...egdsPlainText } } }  fragment ShoppingBannerContentFragment on ShoppingBannerContent { actions { __typename ...ShoppingBannerActionFragment } badges { __typename ...egdsStandardBadge } graphic { __typename ...UIGraphicFragment } title { __typename ...ShoppingBannerMessageFragment } subtitle { __typename ...ShoppingBannerMessageFragment } supportingText { __typename ...ShoppingBannerMessageFragment } }  fragment ShoppingBannerOverlayContentPlainFragment on ShoppingBannerOverlayContentPlain { actionTriggers { __typename ... on ShoppingButton { __typename ...lodgingCardShoppingButton } ... on ShoppingLink { __typename ...ShoppingLinkFragment } } message title }  fragment ShoppingBannerOverlayContentGroupFragment on ShoppingBannerOverlayContentGroup { contentId content { __typename ... on ShoppingBannerOverlayContentPlain { __typename ...ShoppingBannerOverlayContentPlainFragment } } }  fragment ShoppingBannerThemeFragment on ShoppingBannerTheme { backgroundTheme themeProvider { __typename ...egdsThemeProvider } }  fragment ShoppingBannerFragment on ShoppingBanner { container { __typename ... on ShoppingBannerStaticContainer { __typename ...ShoppingBannerStaticContainerFragment } ... on ShoppingBannerExpandoContainer { __typename ...ShoppingBannerExpandoContainerFragment } } shoppingBannerContent: content { __typename ...ShoppingBannerContentFragment } shoppingBannerImpressionAnalytics: impressionAnalytics overlayContents { __typename ...ShoppingBannerOverlayContentGroupFragment } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } theme { __typename ...ShoppingBannerThemeFragment } }  fragment NestedListingContainerFragment on NestedListingContainer { nestedContainerHeading: heading { __typename ...shoppingListingContainerHeaderFragment } items { __typename ... on ShoppingListingContainer { __typename ...shoppingListingContainer } ... on ShoppingRangeIndicatorCard { __typename ...RangeIndicatorCardFragment } } layout { __typename ... on EGDSBasicTabs { __typename ...egdsBasicTabs } ... on ShoppingListingExpandoCardContainer { expando { __typename ...egdsExpandoCardFragment } graphic { __typename ...UIGraphicFragment } } ... on ShoppingBanner { __typename ...ShoppingBannerFragment } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment ImpressionTrackingFragment on ClientSideAnalytics { referrerId linkName }  fragment PropertyListingFlexibleDateSearchCardFragment on FlexibleDateSearchCard { cardContent: content { __typename ... on EGDSStandardMessagingCard { background heading message graphic { __typename ...UIGraphicFragment } impressionTracking { __typename ...ImpressionTrackingFragment } } } changeDatesButton { __typename ... on UISecondaryButton { primary analytics { referrerId linkName } } } }  fragment coordinates on Coordinates { latitude longitude }  fragment propertyDateRange on PropertyDateRange { checkInDate { __typename ...date } checkOutDate { __typename ...date } }  fragment primaryPropertyCriteria on PrimaryPropertyCriteria { destination { regionId regionName pinnedPropertyId coordinates { __typename ...coordinates } } dateRange { __typename ...propertyDateRange } flexSearchCriteria { flexibility { bound length unit } flexibleSearchRequirement searchRange { start { __typename ...date } end { __typename ...date } } } rooms { adults children { age } } }  fragment uiToggle on UIToggle { checked enabled label checkedLabel uncheckedLabel checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingSearchResultHeaderMessageFragment on LodgingSearchResultHeaderMessage { __typename ... on EGDSPlainText { text } ...ShoppingLinkFragment ... on EGDSStandardLink { text action { accessibility analytics { __typename ...clientSideAnalytics } resource { value } } icon { __typename ...icon } } }  fragment ProductResultsSummaryTextContentFragment on ProductResultsSummaryTextContent { title textList __typename }  fragment priceDisplayChangeOnboardingContent on PriceDisplayChangeOnboardingContent { button { __typename ...lodgingCardShoppingButton } disclaimer identifier image { __typename ...image } title }  fragment ProductResultsSummaryContent on ProductResultsSummaryContent { __typename ...ProductResultsSummaryTextContentFragment ...priceDisplayChangeOnboardingContent }  fragment ProductResultsSummaryContentFragment on ProductResultsSummaryContentContainer { contentId content { __typename ...ProductResultsSummaryContent } __typename }  fragment lodgingHeader on LodgingHeader { icon { __typename ...icon } badge { __typename ...badge } egdsStandardBadge { __typename ...egdsStandardBadge } text subText }  fragment searchResultMessagingModule on SearchResultMessagingModule { header { __typename ...egdsHeading } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$c0;", "", "", "__typename", "Loy/t0;", "lodgingAdaptExAnalyticsEvent", "<init>", "(Ljava/lang/String;Loy/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/t0;", "()Loy/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$c0, reason: from toString */
    public static final /* data */ class PropertyListingAdaptexAnalyticsSuccessEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent;

        public PropertyListingAdaptexAnalyticsSuccessEvent(@NotNull String __typename, @NotNull LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingAdaptExAnalyticsEvent, "lodgingAdaptExAnalyticsEvent");
            this.__typename = __typename;
            this.lodgingAdaptExAnalyticsEvent = lodgingAdaptExAnalyticsEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingAdaptExAnalyticsEvent getLodgingAdaptExAnalyticsEvent() {
            return this.lodgingAdaptExAnalyticsEvent;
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
            if (!(other instanceof PropertyListingAdaptexAnalyticsSuccessEvent)) {
                return false;
            }
            PropertyListingAdaptexAnalyticsSuccessEvent propertyListingAdaptexAnalyticsSuccessEvent = (PropertyListingAdaptexAnalyticsSuccessEvent) other;
            return Intrinsics.m123810e(this.__typename, propertyListingAdaptexAnalyticsSuccessEvent.__typename) && Intrinsics.m123810e(this.lodgingAdaptExAnalyticsEvent, propertyListingAdaptexAnalyticsSuccessEvent.lodgingAdaptExAnalyticsEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingAdaptExAnalyticsEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyListingAdaptexAnalyticsSuccessEvent(__typename=" + this.__typename + ", lodgingAdaptExAnalyticsEvent=" + this.lodgingAdaptExAnalyticsEvent + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$d;", "", "", "__typename", "Lpv/x0;", "productResultsSummaryContentFragment", "<init>", "(Ljava/lang/String;Lpv/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/x0;", "()Lpv/x0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductResultsSummaryContentFragment productResultsSummaryContentFragment;

        public Content(@NotNull String __typename, @NotNull ProductResultsSummaryContentFragment productResultsSummaryContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productResultsSummaryContentFragment, "productResultsSummaryContentFragment");
            this.__typename = __typename;
            this.productResultsSummaryContentFragment = productResultsSummaryContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductResultsSummaryContentFragment getProductResultsSummaryContentFragment() {
            return this.productResultsSummaryContentFragment;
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.productResultsSummaryContentFragment, content.productResultsSummaryContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productResultsSummaryContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", productResultsSummaryContentFragment=" + this.productResultsSummaryContentFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Liv/b$d0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "egdsElementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$d0, reason: from toString */
    public static final /* data */ class PropertyListingsToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        public PropertyListingsToast(@NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.egdsElementId = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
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
            if (!(other instanceof PropertyListingsToast)) {
                return false;
            }
            PropertyListingsToast propertyListingsToast = (PropertyListingsToast) other;
            return Intrinsics.m123810e(this.text, propertyListingsToast.text) && Intrinsics.m123810e(this.egdsElementId, propertyListingsToast.egdsElementId);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.egdsElementId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PropertyListingsToast(text=" + this.text + ", egdsElementId=" + this.egdsElementId + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Liv/b$e;", "", "Liv/b$b0;", "primary", "Liv/b$k0;", "secondary", "<init>", "(Liv/b$b0;Liv/b$k0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/b$b0;", "()Liv/b$b0;", "b", "Liv/b$k0;", "()Liv/b$k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$e, reason: from toString */
    public static final /* data */ class Criteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Secondary secondary;

        public Criteria(@NotNull Primary primary, Secondary secondary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
            this.secondary = secondary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        /* renamed from: b, reason: from getter */
        public final Secondary getSecondary() {
            return this.secondary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Criteria)) {
                return false;
            }
            Criteria criteria = (Criteria) other;
            return Intrinsics.m123810e(this.primary, criteria.primary) && Intrinsics.m123810e(this.secondary, criteria.secondary);
        }

        public int hashCode() {
            int iHashCode = this.primary.hashCode() * 31;
            Secondary secondary = this.secondary;
            return iHashCode + (secondary == null ? 0 : secondary.hashCode());
        }

        @NotNull
        public String toString() {
            return "Criteria(primary=" + this.primary + ", secondary=" + this.secondary + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u009e\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\b.\u00109R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bA\u0010B\u001a\u0004\b>\u0010@R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b:\u0010-R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b<\u0010+\u001a\u0004\bC\u0010-R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006¢\u0006\f\n\u0004\bD\u0010+\u001a\u0004\bD\u0010-¨\u0006E"}, m122960d2 = {"Liv/b$e0;", "", "Liv/b$y;", "packageProductCard", "", "Liv/b$f0;", "propertySearchListings", "Liv/b$e;", "criteria", "Liv/b$q0;", OTUXParamsKeys.OT_UX_SUMMARY, "Liv/b$z;", "pagination", "Liv/b$b;", TrackingAction.JSON_PROPERTY_CLICKSTREAM, "Liv/b$l0;", FlightsConstants.SHOPPING_CONTEXT, "Liv/b$d0;", "propertyListingsToast", "Liv/b$c0;", "propertyListingAdaptexAnalyticsSuccessEvents", "Liv/b$r0;", "tnlFields", "Liv/b$o0;", "shoppingSearchListingHeader", "<init>", "(Liv/b$y;Ljava/util/List;Liv/b$e;Liv/b$q0;Liv/b$z;Liv/b$b;Liv/b$l0;Liv/b$d0;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Liv/b$y;Ljava/util/List;Liv/b$e;Liv/b$q0;Liv/b$z;Liv/b$b;Liv/b$l0;Liv/b$d0;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Liv/b$e0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Liv/b$y;", "e", "()Liv/b$y;", "b", "Ljava/util/List;", "i", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liv/b$e;", "d", "()Liv/b$e;", "Liv/b$q0;", "l", "()Liv/b$q0;", "Liv/b$z;", PhoneLaunchActivity.TAG, "()Liv/b$z;", "Liv/b$b;", "()Liv/b$b;", "g", "Liv/b$l0;", "j", "()Liv/b$l0;", "h", "Liv/b$d0;", "()Liv/b$d0;", "getPropertyListingsToast$annotations", "()V", "m", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$e0, reason: from toString */
    public static final /* data */ class PropertySearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PackageProductCard packageProductCard;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PropertySearchListing> propertySearchListings;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Criteria criteria;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Summary summary;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Pagination pagination;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Clickstream clickstream;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ShoppingContext shoppingContext;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final PropertyListingsToast propertyListingsToast;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PropertyListingAdaptexAnalyticsSuccessEvent> propertyListingAdaptexAnalyticsSuccessEvents;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TnlField> tnlFields;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ShoppingSearchListingHeader> shoppingSearchListingHeader;

        public PropertySearch(PackageProductCard packageProductCard, @NotNull List<PropertySearchListing> propertySearchListings, @NotNull Criteria criteria, @NotNull Summary summary, Pagination pagination, @NotNull Clickstream clickstream, ShoppingContext shoppingContext, PropertyListingsToast propertyListingsToast, @NotNull List<PropertyListingAdaptexAnalyticsSuccessEvent> propertyListingAdaptexAnalyticsSuccessEvents, @NotNull List<TnlField> tnlFields, @NotNull List<ShoppingSearchListingHeader> shoppingSearchListingHeader) {
            Intrinsics.checkNotNullParameter(propertySearchListings, "propertySearchListings");
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(clickstream, "clickstream");
            Intrinsics.checkNotNullParameter(propertyListingAdaptexAnalyticsSuccessEvents, "propertyListingAdaptexAnalyticsSuccessEvents");
            Intrinsics.checkNotNullParameter(tnlFields, "tnlFields");
            Intrinsics.checkNotNullParameter(shoppingSearchListingHeader, "shoppingSearchListingHeader");
            this.packageProductCard = packageProductCard;
            this.propertySearchListings = propertySearchListings;
            this.criteria = criteria;
            this.summary = summary;
            this.pagination = pagination;
            this.clickstream = clickstream;
            this.shoppingContext = shoppingContext;
            this.propertyListingsToast = propertyListingsToast;
            this.propertyListingAdaptexAnalyticsSuccessEvents = propertyListingAdaptexAnalyticsSuccessEvents;
            this.tnlFields = tnlFields;
            this.shoppingSearchListingHeader = shoppingSearchListingHeader;
        }

        /* renamed from: b */
        public static /* synthetic */ PropertySearch m106534b(PropertySearch propertySearch, PackageProductCard packageProductCard, List list, Criteria criteria, Summary summary, Pagination pagination, Clickstream clickstream, ShoppingContext shoppingContext, PropertyListingsToast propertyListingsToast, List list2, List list3, List list4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                packageProductCard = propertySearch.packageProductCard;
            }
            if ((i14 & 2) != 0) {
                list = propertySearch.propertySearchListings;
            }
            if ((i14 & 4) != 0) {
                criteria = propertySearch.criteria;
            }
            if ((i14 & 8) != 0) {
                summary = propertySearch.summary;
            }
            if ((i14 & 16) != 0) {
                pagination = propertySearch.pagination;
            }
            if ((i14 & 32) != 0) {
                clickstream = propertySearch.clickstream;
            }
            if ((i14 & 64) != 0) {
                shoppingContext = propertySearch.shoppingContext;
            }
            if ((i14 & 128) != 0) {
                propertyListingsToast = propertySearch.propertyListingsToast;
            }
            if ((i14 & 256) != 0) {
                list2 = propertySearch.propertyListingAdaptexAnalyticsSuccessEvents;
            }
            if ((i14 & 512) != 0) {
                list3 = propertySearch.tnlFields;
            }
            if ((i14 & 1024) != 0) {
                list4 = propertySearch.shoppingSearchListingHeader;
            }
            List list5 = list3;
            List list6 = list4;
            PropertyListingsToast propertyListingsToast2 = propertyListingsToast;
            List list7 = list2;
            Clickstream clickstream2 = clickstream;
            ShoppingContext shoppingContext2 = shoppingContext;
            Pagination pagination2 = pagination;
            Criteria criteria2 = criteria;
            return propertySearch.m106535a(packageProductCard, list, criteria2, summary, pagination2, clickstream2, shoppingContext2, propertyListingsToast2, list7, list5, list6);
        }

        @NotNull
        /* renamed from: a */
        public final PropertySearch m106535a(PackageProductCard packageProductCard, @NotNull List<PropertySearchListing> propertySearchListings, @NotNull Criteria criteria, @NotNull Summary summary, Pagination pagination, @NotNull Clickstream clickstream, ShoppingContext shoppingContext, PropertyListingsToast propertyListingsToast, @NotNull List<PropertyListingAdaptexAnalyticsSuccessEvent> propertyListingAdaptexAnalyticsSuccessEvents, @NotNull List<TnlField> tnlFields, @NotNull List<ShoppingSearchListingHeader> shoppingSearchListingHeader) {
            Intrinsics.checkNotNullParameter(propertySearchListings, "propertySearchListings");
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(clickstream, "clickstream");
            Intrinsics.checkNotNullParameter(propertyListingAdaptexAnalyticsSuccessEvents, "propertyListingAdaptexAnalyticsSuccessEvents");
            Intrinsics.checkNotNullParameter(tnlFields, "tnlFields");
            Intrinsics.checkNotNullParameter(shoppingSearchListingHeader, "shoppingSearchListingHeader");
            return new PropertySearch(packageProductCard, propertySearchListings, criteria, summary, pagination, clickstream, shoppingContext, propertyListingsToast, propertyListingAdaptexAnalyticsSuccessEvents, tnlFields, shoppingSearchListingHeader);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Clickstream getClickstream() {
            return this.clickstream;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Criteria getCriteria() {
            return this.criteria;
        }

        /* renamed from: e, reason: from getter */
        public final PackageProductCard getPackageProductCard() {
            return this.packageProductCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertySearch)) {
                return false;
            }
            PropertySearch propertySearch = (PropertySearch) other;
            return Intrinsics.m123810e(this.packageProductCard, propertySearch.packageProductCard) && Intrinsics.m123810e(this.propertySearchListings, propertySearch.propertySearchListings) && Intrinsics.m123810e(this.criteria, propertySearch.criteria) && Intrinsics.m123810e(this.summary, propertySearch.summary) && Intrinsics.m123810e(this.pagination, propertySearch.pagination) && Intrinsics.m123810e(this.clickstream, propertySearch.clickstream) && Intrinsics.m123810e(this.shoppingContext, propertySearch.shoppingContext) && Intrinsics.m123810e(this.propertyListingsToast, propertySearch.propertyListingsToast) && Intrinsics.m123810e(this.propertyListingAdaptexAnalyticsSuccessEvents, propertySearch.propertyListingAdaptexAnalyticsSuccessEvents) && Intrinsics.m123810e(this.tnlFields, propertySearch.tnlFields) && Intrinsics.m123810e(this.shoppingSearchListingHeader, propertySearch.shoppingSearchListingHeader);
        }

        /* renamed from: f, reason: from getter */
        public final Pagination getPagination() {
            return this.pagination;
        }

        @NotNull
        /* renamed from: g */
        public final List<PropertyListingAdaptexAnalyticsSuccessEvent> m106540g() {
            return this.propertyListingAdaptexAnalyticsSuccessEvents;
        }

        /* renamed from: h, reason: from getter */
        public final PropertyListingsToast getPropertyListingsToast() {
            return this.propertyListingsToast;
        }

        public int hashCode() {
            PackageProductCard packageProductCard = this.packageProductCard;
            int iHashCode = (((((((packageProductCard == null ? 0 : packageProductCard.hashCode()) * 31) + this.propertySearchListings.hashCode()) * 31) + this.criteria.hashCode()) * 31) + this.summary.hashCode()) * 31;
            Pagination pagination = this.pagination;
            int iHashCode2 = (((iHashCode + (pagination == null ? 0 : pagination.hashCode())) * 31) + this.clickstream.hashCode()) * 31;
            ShoppingContext shoppingContext = this.shoppingContext;
            int iHashCode3 = (iHashCode2 + (shoppingContext == null ? 0 : shoppingContext.hashCode())) * 31;
            PropertyListingsToast propertyListingsToast = this.propertyListingsToast;
            return ((((((iHashCode3 + (propertyListingsToast != null ? propertyListingsToast.hashCode() : 0)) * 31) + this.propertyListingAdaptexAnalyticsSuccessEvents.hashCode()) * 31) + this.tnlFields.hashCode()) * 31) + this.shoppingSearchListingHeader.hashCode();
        }

        @NotNull
        /* renamed from: i */
        public final List<PropertySearchListing> m106542i() {
            return this.propertySearchListings;
        }

        /* renamed from: j, reason: from getter */
        public final ShoppingContext getShoppingContext() {
            return this.shoppingContext;
        }

        @NotNull
        /* renamed from: k */
        public final List<ShoppingSearchListingHeader> m106544k() {
            return this.shoppingSearchListingHeader;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        @NotNull
        /* renamed from: m */
        public final List<TnlField> m106546m() {
            return this.tnlFields;
        }

        @NotNull
        public String toString() {
            return "PropertySearch(packageProductCard=" + this.packageProductCard + ", propertySearchListings=" + this.propertySearchListings + ", criteria=" + this.criteria + ", summary=" + this.summary + ", pagination=" + this.pagination + ", clickstream=" + this.clickstream + ", shoppingContext=" + this.shoppingContext + ", propertyListingsToast=" + this.propertyListingsToast + ", propertyListingAdaptexAnalyticsSuccessEvents=" + this.propertyListingAdaptexAnalyticsSuccessEvents + ", tnlFields=" + this.tnlFields + ", shoppingSearchListingHeader=" + this.shoppingSearchListingHeader + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Liv/b$f;", "Lma/y0$a;", "Liv/b$e0;", com.expedia.bookings.apollographql.PropertySearchQuery.OPERATION_NAME, "<init>", "(Liv/b$e0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Liv/b$e0;)Liv/b$f;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Liv/b$e0;", "b", "()Liv/b$e0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$f, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearch propertySearch;

        public Data(@NotNull PropertySearch propertySearch) {
            Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
            this.propertySearch = propertySearch;
        }

        @NotNull
        /* renamed from: a */
        public final Data m106547a(@NotNull PropertySearch propertySearch) {
            Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
            return new Data(propertySearch);
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PropertySearch getPropertySearch() {
            return this.propertySearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertySearch, ((Data) other).propertySearch);
        }

        public int hashCode() {
            return this.propertySearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertySearch=" + this.propertySearch + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b%\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b4\u0010:\u001a\u0004\b6\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b8\u0010<\u001a\u0004\b/\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\b2\u0010CR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b-\u0010D\u001a\u0004\b(\u0010ER\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b'\u0010F\u001a\u0004\b>\u0010G¨\u0006H"}, m122960d2 = {"Liv/b$f0;", "", "", "__typename", "Liv/b$n;", "onLodgingCard", "Liv/b$x;", "onSponsoredContentPlacement", "Liv/b$k;", "onEGDSStandardMessagingCard", "Liv/b$t;", "onPropertySearchListingsOverfilteredCard", "Liv/b$u;", "onPropertySearchListingsSoldOutCard", "Liv/b$s;", "onPropertySearchListingPlaceholder", "Liv/b$p;", "onLodgingHeading", "Liv/b$w;", "onShoppingListingContainer", "Liv/b$r;", "onNestedListingContainer", "Liv/b$l;", "onFlexibleDateSearchCard", "Liv/b$v;", "onShoppingBanner", "<init>", "(Ljava/lang/String;Liv/b$n;Liv/b$x;Liv/b$k;Liv/b$t;Liv/b$u;Liv/b$s;Liv/b$p;Liv/b$w;Liv/b$r;Liv/b$l;Liv/b$v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "l", "b", "Liv/b$n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Liv/b$n;", "Liv/b$x;", "k", "()Liv/b$x;", "d", "Liv/b$k;", "()Liv/b$k;", "e", "Liv/b$t;", "g", "()Liv/b$t;", PhoneLaunchActivity.TAG, "Liv/b$u;", "h", "()Liv/b$u;", "Liv/b$s;", "()Liv/b$s;", "Liv/b$p;", "()Liv/b$p;", "i", "Liv/b$w;", "j", "()Liv/b$w;", "Liv/b$r;", "()Liv/b$r;", "Liv/b$l;", "()Liv/b$l;", "Liv/b$v;", "()Liv/b$v;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$f0, reason: from toString */
    public static final /* data */ class PropertySearchListing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnLodgingCard onLodgingCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnSponsoredContentPlacement onSponsoredContentPlacement;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnEGDSStandardMessagingCard onEGDSStandardMessagingCard;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCard;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final OnPropertySearchListingsSoldOutCard onPropertySearchListingsSoldOutCard;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final OnPropertySearchListingPlaceholder onPropertySearchListingPlaceholder;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final OnLodgingHeading onLodgingHeading;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final OnShoppingListingContainer onShoppingListingContainer;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final OnNestedListingContainer onNestedListingContainer;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final OnFlexibleDateSearchCard onFlexibleDateSearchCard;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final OnShoppingBanner onShoppingBanner;

        public PropertySearchListing(@NotNull String __typename, OnLodgingCard onLodgingCard, OnSponsoredContentPlacement onSponsoredContentPlacement, OnEGDSStandardMessagingCard onEGDSStandardMessagingCard, OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCard, OnPropertySearchListingsSoldOutCard onPropertySearchListingsSoldOutCard, OnPropertySearchListingPlaceholder onPropertySearchListingPlaceholder, OnLodgingHeading onLodgingHeading, OnShoppingListingContainer onShoppingListingContainer, OnNestedListingContainer onNestedListingContainer, OnFlexibleDateSearchCard onFlexibleDateSearchCard, OnShoppingBanner onShoppingBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onLodgingCard = onLodgingCard;
            this.onSponsoredContentPlacement = onSponsoredContentPlacement;
            this.onEGDSStandardMessagingCard = onEGDSStandardMessagingCard;
            this.onPropertySearchListingsOverfilteredCard = onPropertySearchListingsOverfilteredCard;
            this.onPropertySearchListingsSoldOutCard = onPropertySearchListingsSoldOutCard;
            this.onPropertySearchListingPlaceholder = onPropertySearchListingPlaceholder;
            this.onLodgingHeading = onLodgingHeading;
            this.onShoppingListingContainer = onShoppingListingContainer;
            this.onNestedListingContainer = onNestedListingContainer;
            this.onFlexibleDateSearchCard = onFlexibleDateSearchCard;
            this.onShoppingBanner = onShoppingBanner;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSStandardMessagingCard getOnEGDSStandardMessagingCard() {
            return this.onEGDSStandardMessagingCard;
        }

        /* renamed from: b, reason: from getter */
        public final OnFlexibleDateSearchCard getOnFlexibleDateSearchCard() {
            return this.onFlexibleDateSearchCard;
        }

        /* renamed from: c, reason: from getter */
        public final OnLodgingCard getOnLodgingCard() {
            return this.onLodgingCard;
        }

        /* renamed from: d, reason: from getter */
        public final OnLodgingHeading getOnLodgingHeading() {
            return this.onLodgingHeading;
        }

        /* renamed from: e, reason: from getter */
        public final OnNestedListingContainer getOnNestedListingContainer() {
            return this.onNestedListingContainer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertySearchListing)) {
                return false;
            }
            PropertySearchListing propertySearchListing = (PropertySearchListing) other;
            return Intrinsics.m123810e(this.__typename, propertySearchListing.__typename) && Intrinsics.m123810e(this.onLodgingCard, propertySearchListing.onLodgingCard) && Intrinsics.m123810e(this.onSponsoredContentPlacement, propertySearchListing.onSponsoredContentPlacement) && Intrinsics.m123810e(this.onEGDSStandardMessagingCard, propertySearchListing.onEGDSStandardMessagingCard) && Intrinsics.m123810e(this.onPropertySearchListingsOverfilteredCard, propertySearchListing.onPropertySearchListingsOverfilteredCard) && Intrinsics.m123810e(this.onPropertySearchListingsSoldOutCard, propertySearchListing.onPropertySearchListingsSoldOutCard) && Intrinsics.m123810e(this.onPropertySearchListingPlaceholder, propertySearchListing.onPropertySearchListingPlaceholder) && Intrinsics.m123810e(this.onLodgingHeading, propertySearchListing.onLodgingHeading) && Intrinsics.m123810e(this.onShoppingListingContainer, propertySearchListing.onShoppingListingContainer) && Intrinsics.m123810e(this.onNestedListingContainer, propertySearchListing.onNestedListingContainer) && Intrinsics.m123810e(this.onFlexibleDateSearchCard, propertySearchListing.onFlexibleDateSearchCard) && Intrinsics.m123810e(this.onShoppingBanner, propertySearchListing.onShoppingBanner);
        }

        /* renamed from: f, reason: from getter */
        public final OnPropertySearchListingPlaceholder getOnPropertySearchListingPlaceholder() {
            return this.onPropertySearchListingPlaceholder;
        }

        /* renamed from: g, reason: from getter */
        public final OnPropertySearchListingsOverfilteredCard getOnPropertySearchListingsOverfilteredCard() {
            return this.onPropertySearchListingsOverfilteredCard;
        }

        /* renamed from: h, reason: from getter */
        public final OnPropertySearchListingsSoldOutCard getOnPropertySearchListingsSoldOutCard() {
            return this.onPropertySearchListingsSoldOutCard;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnLodgingCard onLodgingCard = this.onLodgingCard;
            int iHashCode2 = (iHashCode + (onLodgingCard == null ? 0 : onLodgingCard.hashCode())) * 31;
            OnSponsoredContentPlacement onSponsoredContentPlacement = this.onSponsoredContentPlacement;
            int iHashCode3 = (iHashCode2 + (onSponsoredContentPlacement == null ? 0 : onSponsoredContentPlacement.hashCode())) * 31;
            OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = this.onEGDSStandardMessagingCard;
            int iHashCode4 = (iHashCode3 + (onEGDSStandardMessagingCard == null ? 0 : onEGDSStandardMessagingCard.hashCode())) * 31;
            OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCard = this.onPropertySearchListingsOverfilteredCard;
            int iHashCode5 = (iHashCode4 + (onPropertySearchListingsOverfilteredCard == null ? 0 : onPropertySearchListingsOverfilteredCard.hashCode())) * 31;
            OnPropertySearchListingsSoldOutCard onPropertySearchListingsSoldOutCard = this.onPropertySearchListingsSoldOutCard;
            int iHashCode6 = (iHashCode5 + (onPropertySearchListingsSoldOutCard == null ? 0 : onPropertySearchListingsSoldOutCard.hashCode())) * 31;
            OnPropertySearchListingPlaceholder onPropertySearchListingPlaceholder = this.onPropertySearchListingPlaceholder;
            int iHashCode7 = (iHashCode6 + (onPropertySearchListingPlaceholder == null ? 0 : onPropertySearchListingPlaceholder.hashCode())) * 31;
            OnLodgingHeading onLodgingHeading = this.onLodgingHeading;
            int iHashCode8 = (iHashCode7 + (onLodgingHeading == null ? 0 : onLodgingHeading.hashCode())) * 31;
            OnShoppingListingContainer onShoppingListingContainer = this.onShoppingListingContainer;
            int iHashCode9 = (iHashCode8 + (onShoppingListingContainer == null ? 0 : onShoppingListingContainer.hashCode())) * 31;
            OnNestedListingContainer onNestedListingContainer = this.onNestedListingContainer;
            int iHashCode10 = (iHashCode9 + (onNestedListingContainer == null ? 0 : onNestedListingContainer.hashCode())) * 31;
            OnFlexibleDateSearchCard onFlexibleDateSearchCard = this.onFlexibleDateSearchCard;
            int iHashCode11 = (iHashCode10 + (onFlexibleDateSearchCard == null ? 0 : onFlexibleDateSearchCard.hashCode())) * 31;
            OnShoppingBanner onShoppingBanner = this.onShoppingBanner;
            return iHashCode11 + (onShoppingBanner != null ? onShoppingBanner.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final OnShoppingBanner getOnShoppingBanner() {
            return this.onShoppingBanner;
        }

        /* renamed from: j, reason: from getter */
        public final OnShoppingListingContainer getOnShoppingListingContainer() {
            return this.onShoppingListingContainer;
        }

        /* renamed from: k, reason: from getter */
        public final OnSponsoredContentPlacement getOnSponsoredContentPlacement() {
            return this.onSponsoredContentPlacement;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "PropertySearchListing(__typename=" + this.__typename + ", onLodgingCard=" + this.onLodgingCard + ", onSponsoredContentPlacement=" + this.onSponsoredContentPlacement + ", onEGDSStandardMessagingCard=" + this.onEGDSStandardMessagingCard + ", onPropertySearchListingsOverfilteredCard=" + this.onPropertySearchListingsOverfilteredCard + ", onPropertySearchListingsSoldOutCard=" + this.onPropertySearchListingsSoldOutCard + ", onPropertySearchListingPlaceholder=" + this.onPropertySearchListingPlaceholder + ", onLodgingHeading=" + this.onLodgingHeading + ", onShoppingListingContainer=" + this.onShoppingListingContainer + ", onNestedListingContainer=" + this.onNestedListingContainer + ", onFlexibleDateSearchCard=" + this.onFlexibleDateSearchCard + ", onShoppingBanner=" + this.onShoppingBanner + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$g;", "", "", "__typename", "Liv/b$o;", "onLodgingHeader", "<init>", "(Ljava/lang/String;Liv/b$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Liv/b$o;", "()Liv/b$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$g, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnLodgingHeader onLodgingHeader;

        public Header(@NotNull String __typename, @NotNull OnLodgingHeader onLodgingHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onLodgingHeader, "onLodgingHeader");
            this.__typename = __typename;
            this.onLodgingHeader = onLodgingHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnLodgingHeader getOnLodgingHeader() {
            return this.onLodgingHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.onLodgingHeader, header.onLodgingHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onLodgingHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", onLodgingHeader=" + this.onLodgingHeader + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Liv/b$g0;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$g0, reason: from toString */
    public static final /* data */ class Region {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Region(@NotNull String id4) {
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
            return (other instanceof Region) && Intrinsics.m123810e(this.id, ((Region) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Region(id=" + this.id + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Liv/b$h;", "", "Liv/b$a0;", "pointsToggle", "", "saveWithPointsMessage", "<init>", "(Liv/b$a0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/b$a0;", "()Liv/b$a0;", "b", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$h, reason: from toString */
    public static final /* data */ class LoyaltyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PointsToggle pointsToggle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String saveWithPointsMessage;

        public LoyaltyInfo(PointsToggle pointsToggle, String str) {
            this.pointsToggle = pointsToggle;
            this.saveWithPointsMessage = str;
        }

        /* renamed from: a, reason: from getter */
        public final PointsToggle getPointsToggle() {
            return this.pointsToggle;
        }

        /* renamed from: b, reason: from getter */
        public final String getSaveWithPointsMessage() {
            return this.saveWithPointsMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyInfo)) {
                return false;
            }
            LoyaltyInfo loyaltyInfo = (LoyaltyInfo) other;
            return Intrinsics.m123810e(this.pointsToggle, loyaltyInfo.pointsToggle) && Intrinsics.m123810e(this.saveWithPointsMessage, loyaltyInfo.saveWithPointsMessage);
        }

        public int hashCode() {
            PointsToggle pointsToggle = this.pointsToggle;
            int iHashCode = (pointsToggle == null ? 0 : pointsToggle.hashCode()) * 31;
            String str = this.saveWithPointsMessage;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LoyaltyInfo(pointsToggle=" + this.pointsToggle + ", saveWithPointsMessage=" + this.saveWithPointsMessage + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$h0;", "", "", "__typename", "Lpv/v;", "lodgingSearchResultHeaderMessageFragment", "<init>", "(Ljava/lang/String;Lpv/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/v;", "()Lpv/v;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$h0, reason: from toString */
    public static final /* data */ class ResultMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingSearchResultHeaderMessageFragment lodgingSearchResultHeaderMessageFragment;

        public ResultMessage(@NotNull String __typename, @NotNull LodgingSearchResultHeaderMessageFragment lodgingSearchResultHeaderMessageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingSearchResultHeaderMessageFragment, "lodgingSearchResultHeaderMessageFragment");
            this.__typename = __typename;
            this.lodgingSearchResultHeaderMessageFragment = lodgingSearchResultHeaderMessageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingSearchResultHeaderMessageFragment getLodgingSearchResultHeaderMessageFragment() {
            return this.lodgingSearchResultHeaderMessageFragment;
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
            if (!(other instanceof ResultMessage)) {
                return false;
            }
            ResultMessage resultMessage = (ResultMessage) other;
            return Intrinsics.m123810e(this.__typename, resultMessage.__typename) && Intrinsics.m123810e(this.lodgingSearchResultHeaderMessageFragment, resultMessage.lodgingSearchResultHeaderMessageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingSearchResultHeaderMessageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResultMessage(__typename=" + this.__typename + ", lodgingSearchResultHeaderMessageFragment=" + this.lodgingSearchResultHeaderMessageFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$i;", "", "", "__typename", "Lpv/y1;", "searchResultMessagingModule", "<init>", "(Ljava/lang/String;Lpv/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/y1;", "()Lpv/y1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$i, reason: from toString */
    public static final /* data */ class MessagingModule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchResultMessagingModule searchResultMessagingModule;

        public MessagingModule(@NotNull String __typename, @NotNull SearchResultMessagingModule searchResultMessagingModule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchResultMessagingModule, "searchResultMessagingModule");
            this.__typename = __typename;
            this.searchResultMessagingModule = searchResultMessagingModule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchResultMessagingModule getSearchResultMessagingModule() {
            return this.searchResultMessagingModule;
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
            if (!(other instanceof MessagingModule)) {
                return false;
            }
            MessagingModule messagingModule = (MessagingModule) other;
            return Intrinsics.m123810e(this.__typename, messagingModule.__typename) && Intrinsics.m123810e(this.searchResultMessagingModule, messagingModule.searchResultMessagingModule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchResultMessagingModule.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessagingModule(__typename=" + this.__typename + ", searchResultMessagingModule=" + this.searchResultMessagingModule + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Liv/b$i0;", "", "Liv/b$j0;", "search_request", "<init>", "(Liv/b$j0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/b$j0;", "()Liv/b$j0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$i0, reason: from toString */
    public static final /* data */ class SearchResultsViewed {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Search_request search_request;

        public SearchResultsViewed(@NotNull Search_request search_request) {
            Intrinsics.checkNotNullParameter(search_request, "search_request");
            this.search_request = search_request;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Search_request getSearch_request() {
            return this.search_request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchResultsViewed) && Intrinsics.m123810e(this.search_request, ((SearchResultsViewed) other).search_request);
        }

        public int hashCode() {
            return this.search_request.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchResultsViewed(search_request=" + this.search_request + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Liv/b$j;", "", "", "size", "startingIndex", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$j, reason: from toString */
    public static final /* data */ class NextSubSet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int size;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int startingIndex;

        public NextSubSet(int i14, int i15) {
            this.size = i14;
            this.startingIndex = i15;
        }

        /* renamed from: a, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* renamed from: b, reason: from getter */
        public final int getStartingIndex() {
            return this.startingIndex;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextSubSet)) {
                return false;
            }
            NextSubSet nextSubSet = (NextSubSet) other;
            return this.size == nextSubSet.size && this.startingIndex == nextSubSet.startingIndex;
        }

        public int hashCode() {
            return (Integer.hashCode(this.size) * 31) + Integer.hashCode(this.startingIndex);
        }

        @NotNull
        public String toString() {
            return "NextSubSet(size=" + this.size + ", startingIndex=" + this.startingIndex + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Liv/b$j0;", "", "", TrackingUtils.SEARCH_ID, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$j0, reason: from toString */
    public static final /* data */ class Search_request {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String search_id;

        public Search_request(@NotNull String search_id) {
            Intrinsics.checkNotNullParameter(search_id, "search_id");
            this.search_id = search_id;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getSearch_id() {
            return this.search_id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Search_request) && Intrinsics.m123810e(this.search_id, ((Search_request) other).search_id);
        }

        public int hashCode() {
            return this.search_id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Search_request(search_id=" + this.search_id + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$k;", "", "", "__typename", "Lpv/c;", "lodgingEgdsStandardMessagingCard", "<init>", "(Ljava/lang/String;Lpv/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/c;", "()Lpv/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$k, reason: from toString */
    public static final /* data */ class OnEGDSStandardMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEgdsStandardMessagingCard lodgingEgdsStandardMessagingCard;

        public OnEGDSStandardMessagingCard(@NotNull String __typename, @NotNull LodgingEgdsStandardMessagingCard lodgingEgdsStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEgdsStandardMessagingCard, "lodgingEgdsStandardMessagingCard");
            this.__typename = __typename;
            this.lodgingEgdsStandardMessagingCard = lodgingEgdsStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEgdsStandardMessagingCard getLodgingEgdsStandardMessagingCard() {
            return this.lodgingEgdsStandardMessagingCard;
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
            if (!(other instanceof OnEGDSStandardMessagingCard)) {
                return false;
            }
            OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = (OnEGDSStandardMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, onEGDSStandardMessagingCard.__typename) && Intrinsics.m123810e(this.lodgingEgdsStandardMessagingCard, onEGDSStandardMessagingCard.lodgingEgdsStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEgdsStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSStandardMessagingCard(__typename=" + this.__typename + ", lodgingEgdsStandardMessagingCard=" + this.lodgingEgdsStandardMessagingCard + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$k0;", "", "", "__typename", "Ll10/j2;", "shoppingSearchCriteriaFragment", "<init>", "(Ljava/lang/String;Ll10/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j2;", "()Ll10/j2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$k0, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;

        public Secondary(@NotNull String __typename, @NotNull ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaFragment, "shoppingSearchCriteriaFragment");
            this.__typename = __typename;
            this.shoppingSearchCriteriaFragment = shoppingSearchCriteriaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSearchCriteriaFragment getShoppingSearchCriteriaFragment() {
            return this.shoppingSearchCriteriaFragment;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.shoppingSearchCriteriaFragment, secondary.shoppingSearchCriteriaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSearchCriteriaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", shoppingSearchCriteriaFragment=" + this.shoppingSearchCriteriaFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$l;", "", "", "__typename", "Lpv/d1;", "propertyListingFlexibleDateSearchCardFragment", "<init>", "(Ljava/lang/String;Lpv/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/d1;", "()Lpv/d1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$l, reason: from toString */
    public static final /* data */ class OnFlexibleDateSearchCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyListingFlexibleDateSearchCardFragment propertyListingFlexibleDateSearchCardFragment;

        public OnFlexibleDateSearchCard(@NotNull String __typename, @NotNull PropertyListingFlexibleDateSearchCardFragment propertyListingFlexibleDateSearchCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyListingFlexibleDateSearchCardFragment, "propertyListingFlexibleDateSearchCardFragment");
            this.__typename = __typename;
            this.propertyListingFlexibleDateSearchCardFragment = propertyListingFlexibleDateSearchCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyListingFlexibleDateSearchCardFragment getPropertyListingFlexibleDateSearchCardFragment() {
            return this.propertyListingFlexibleDateSearchCardFragment;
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
            if (!(other instanceof OnFlexibleDateSearchCard)) {
                return false;
            }
            OnFlexibleDateSearchCard onFlexibleDateSearchCard = (OnFlexibleDateSearchCard) other;
            return Intrinsics.m123810e(this.__typename, onFlexibleDateSearchCard.__typename) && Intrinsics.m123810e(this.propertyListingFlexibleDateSearchCardFragment, onFlexibleDateSearchCard.propertyListingFlexibleDateSearchCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyListingFlexibleDateSearchCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlexibleDateSearchCard(__typename=" + this.__typename + ", propertyListingFlexibleDateSearchCardFragment=" + this.propertyListingFlexibleDateSearchCardFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$l0;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$l0, reason: from toString */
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

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Liv/b$m;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$m, reason: from toString */
    public static final /* data */ class OnGraphQLPair {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public OnGraphQLPair(@NotNull String key, @NotNull String value) {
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
            if (!(other instanceof OnGraphQLPair)) {
                return false;
            }
            OnGraphQLPair onGraphQLPair = (OnGraphQLPair) other;
            return Intrinsics.m123810e(this.key, onGraphQLPair.key) && Intrinsics.m123810e(this.value, onGraphQLPair.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnGraphQLPair(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$m0;", "", "", "__typename", "Lpv/t0;", "productActionParamFragment", "<init>", "(Ljava/lang/String;Lpv/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/t0;", "()Lpv/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$m0, reason: from toString */
    public static final /* data */ class ShoppingInvokeFunctionParam {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductActionParamFragment productActionParamFragment;

        public ShoppingInvokeFunctionParam(@NotNull String __typename, @NotNull ProductActionParamFragment productActionParamFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productActionParamFragment, "productActionParamFragment");
            this.__typename = __typename;
            this.productActionParamFragment = productActionParamFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductActionParamFragment getProductActionParamFragment() {
            return this.productActionParamFragment;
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
            if (!(other instanceof ShoppingInvokeFunctionParam)) {
                return false;
            }
            ShoppingInvokeFunctionParam shoppingInvokeFunctionParam = (ShoppingInvokeFunctionParam) other;
            return Intrinsics.m123810e(this.__typename, shoppingInvokeFunctionParam.__typename) && Intrinsics.m123810e(this.productActionParamFragment, shoppingInvokeFunctionParam.productActionParamFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productActionParamFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingInvokeFunctionParam(__typename=" + this.__typename + ", productActionParamFragment=" + this.productActionParamFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$n;", "", "", "__typename", "Loy/c1;", "lodgingCard", "<init>", "(Ljava/lang/String;Loy/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1;", "()Loy/c1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$n, reason: from toString */
    public static final /* data */ class OnLodgingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCard lodgingCard;

        public OnLodgingCard(@NotNull String __typename, @NotNull LodgingCard lodgingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCard, "lodgingCard");
            this.__typename = __typename;
            this.lodgingCard = lodgingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCard getLodgingCard() {
            return this.lodgingCard;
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
            if (!(other instanceof OnLodgingCard)) {
                return false;
            }
            OnLodgingCard onLodgingCard = (OnLodgingCard) other;
            return Intrinsics.m123810e(this.__typename, onLodgingCard.__typename) && Intrinsics.m123810e(this.lodgingCard, onLodgingCard.lodgingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLodgingCard(__typename=" + this.__typename + ", lodgingCard=" + this.lodgingCard + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$n0;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$n0, reason: from toString */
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

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Liv/b$o;", "", "", "__typename", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Loy/d8;", "lodgingHeader", "<init>", "(Ljava/lang/String;Ljava/lang/String;Loy/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loy/d8;", "()Loy/d8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$o, reason: from toString */
    public static final /* data */ class OnLodgingHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingHeader lodgingHeader;

        public OnLodgingHeader(@NotNull String __typename, String str, @NotNull LodgingHeader lodgingHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingHeader, "lodgingHeader");
            this.__typename = __typename;
            this.accessibilityLabel = str;
            this.lodgingHeader = lodgingHeader;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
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
            if (!(other instanceof OnLodgingHeader)) {
                return false;
            }
            OnLodgingHeader onLodgingHeader = (OnLodgingHeader) other;
            return Intrinsics.m123810e(this.__typename, onLodgingHeader.__typename) && Intrinsics.m123810e(this.accessibilityLabel, onLodgingHeader.accessibilityLabel) && Intrinsics.m123810e(this.lodgingHeader, onLodgingHeader.lodgingHeader);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.accessibilityLabel;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.lodgingHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLodgingHeader(__typename=" + this.__typename + ", accessibilityLabel=" + this.accessibilityLabel + ", lodgingHeader=" + this.lodgingHeader + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$o0;", "", "", "__typename", "Luv/g;", "shoppingListingContainer", "<init>", "(Ljava/lang/String;Luv/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luv/g;", "()Luv/g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$o0, reason: from toString */
    public static final /* data */ class ShoppingSearchListingHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ShoppingListingContainer shoppingListingContainer;

        public ShoppingSearchListingHeader(@NotNull String __typename, ShoppingListingContainer c76508g) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.shoppingListingContainer = c76508g;
        }

        /* renamed from: a, reason: from getter */
        public final ShoppingListingContainer getShoppingListingContainer() {
            return this.shoppingListingContainer;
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
            if (!(other instanceof ShoppingSearchListingHeader)) {
                return false;
            }
            ShoppingSearchListingHeader shoppingSearchListingHeader = (ShoppingSearchListingHeader) other;
            return Intrinsics.m123810e(this.__typename, shoppingSearchListingHeader.__typename) && Intrinsics.m123810e(this.shoppingListingContainer, shoppingSearchListingHeader.shoppingListingContainer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ShoppingListingContainer c76508g = this.shoppingListingContainer;
            return iHashCode + (c76508g == null ? 0 : c76508g.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShoppingSearchListingHeader(__typename=" + this.__typename + ", shoppingListingContainer=" + this.shoppingListingContainer + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$p;", "", "", "__typename", "Lpv/t;", "lodgingHeadingFragment", "<init>", "(Ljava/lang/String;Lpv/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/t;", "()Lpv/t;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$p, reason: from toString */
    public static final /* data */ class OnLodgingHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingHeadingFragment lodgingHeadingFragment;

        public OnLodgingHeading(@NotNull String __typename, @NotNull LodgingHeadingFragment lodgingHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingHeadingFragment, "lodgingHeadingFragment");
            this.__typename = __typename;
            this.lodgingHeadingFragment = lodgingHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingHeadingFragment getLodgingHeadingFragment() {
            return this.lodgingHeadingFragment;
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
            if (!(other instanceof OnLodgingHeading)) {
                return false;
            }
            OnLodgingHeading onLodgingHeading = (OnLodgingHeading) other;
            return Intrinsics.m123810e(this.__typename, onLodgingHeading.__typename) && Intrinsics.m123810e(this.lodgingHeadingFragment, onLodgingHeading.lodgingHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLodgingHeading(__typename=" + this.__typename + ", lodgingHeadingFragment=" + this.lodgingHeadingFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Liv/b$p0;", "", "Liv/b$j;", "nextSubSet", "<init>", "(Liv/b$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/b$j;", "()Liv/b$j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$p0, reason: from toString */
    public static final /* data */ class SubSets {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final NextSubSet nextSubSet;

        public SubSets(NextSubSet nextSubSet) {
            this.nextSubSet = nextSubSet;
        }

        /* renamed from: a, reason: from getter */
        public final NextSubSet getNextSubSet() {
            return this.nextSubSet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubSets) && Intrinsics.m123810e(this.nextSubSet, ((SubSets) other).nextSubSet);
        }

        public int hashCode() {
            NextSubSet nextSubSet = this.nextSubSet;
            if (nextSubSet == null) {
                return 0;
            }
            return nextSubSet.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubSets(nextSubSet=" + this.nextSubSet + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Liv/b$q;", "", "Liv/b$a;", "analytics", "", "triggerAfterPosition", "<init>", "(Liv/b$a;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/b$a;", "()Liv/b$a;", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$q, reason: from toString */
    public static final /* data */ class OnLodgingScrollTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer triggerAfterPosition;

        public OnLodgingScrollTrigger(Analytics analytics, Integer num) {
            this.analytics = analytics;
            this.triggerAfterPosition = num;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getTriggerAfterPosition() {
            return this.triggerAfterPosition;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLodgingScrollTrigger)) {
                return false;
            }
            OnLodgingScrollTrigger onLodgingScrollTrigger = (OnLodgingScrollTrigger) other;
            return Intrinsics.m123810e(this.analytics, onLodgingScrollTrigger.analytics) && Intrinsics.m123810e(this.triggerAfterPosition, onLodgingScrollTrigger.triggerAfterPosition);
        }

        public int hashCode() {
            Analytics analytics = this.analytics;
            int iHashCode = (analytics == null ? 0 : analytics.hashCode()) * 31;
            Integer num = this.triggerAfterPosition;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnLodgingScrollTrigger(analytics=" + this.analytics + ", triggerAfterPosition=" + this.triggerAfterPosition + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b'\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b\u001f\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b#\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b,\u00100R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u00101\u0012\u0004\b3\u00104\u001a\u0004\b(\u00102¨\u00065"}, m122960d2 = {"Liv/b$q0;", "", "Liv/b$h;", "loyaltyInfo", "", "Liv/b$h0;", "resultMessages", "Liv/b$m0;", "shoppingInvokeFunctionParams", "Liv/b$n0;", "shoppingJoinListContainer", "Liv/b$d;", "contents", "Liv/b$g;", "header", "Liv/b$g0;", "region", "Liv/b$i;", "messagingModule", "<init>", "(Liv/b$h;Ljava/util/List;Ljava/util/List;Liv/b$n0;Ljava/util/List;Liv/b$g;Liv/b$g0;Liv/b$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/b$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Liv/b$h;", "b", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "g", "d", "Liv/b$n0;", "h", "()Liv/b$n0;", "e", "Liv/b$g;", "()Liv/b$g;", "Liv/b$g0;", "()Liv/b$g0;", "Liv/b$i;", "()Liv/b$i;", "getMessagingModule$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$q0, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyInfo loyaltyInfo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ResultMessage> resultMessages;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<ShoppingInvokeFunctionParam> shoppingInvokeFunctionParams;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ShoppingJoinListContainer shoppingJoinListContainer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<Content> contents;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Header header;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Region region;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final MessagingModule messagingModule;

        public Summary(@NotNull LoyaltyInfo loyaltyInfo, @NotNull List<ResultMessage> resultMessages, List<ShoppingInvokeFunctionParam> list, ShoppingJoinListContainer shoppingJoinListContainer, List<Content> list2, Header header, Region region, MessagingModule messagingModule) {
            Intrinsics.checkNotNullParameter(loyaltyInfo, "loyaltyInfo");
            Intrinsics.checkNotNullParameter(resultMessages, "resultMessages");
            this.loyaltyInfo = loyaltyInfo;
            this.resultMessages = resultMessages;
            this.shoppingInvokeFunctionParams = list;
            this.shoppingJoinListContainer = shoppingJoinListContainer;
            this.contents = list2;
            this.header = header;
            this.region = region;
            this.messagingModule = messagingModule;
        }

        /* renamed from: a */
        public final List<Content> m106600a() {
            return this.contents;
        }

        /* renamed from: b, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LoyaltyInfo getLoyaltyInfo() {
            return this.loyaltyInfo;
        }

        /* renamed from: d, reason: from getter */
        public final MessagingModule getMessagingModule() {
            return this.messagingModule;
        }

        /* renamed from: e, reason: from getter */
        public final Region getRegion() {
            return this.region;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.loyaltyInfo, summary.loyaltyInfo) && Intrinsics.m123810e(this.resultMessages, summary.resultMessages) && Intrinsics.m123810e(this.shoppingInvokeFunctionParams, summary.shoppingInvokeFunctionParams) && Intrinsics.m123810e(this.shoppingJoinListContainer, summary.shoppingJoinListContainer) && Intrinsics.m123810e(this.contents, summary.contents) && Intrinsics.m123810e(this.header, summary.header) && Intrinsics.m123810e(this.region, summary.region) && Intrinsics.m123810e(this.messagingModule, summary.messagingModule);
        }

        @NotNull
        /* renamed from: f */
        public final List<ResultMessage> m106605f() {
            return this.resultMessages;
        }

        /* renamed from: g */
        public final List<ShoppingInvokeFunctionParam> m106606g() {
            return this.shoppingInvokeFunctionParams;
        }

        /* renamed from: h, reason: from getter */
        public final ShoppingJoinListContainer getShoppingJoinListContainer() {
            return this.shoppingJoinListContainer;
        }

        public int hashCode() {
            int iHashCode = ((this.loyaltyInfo.hashCode() * 31) + this.resultMessages.hashCode()) * 31;
            List<ShoppingInvokeFunctionParam> list = this.shoppingInvokeFunctionParams;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
            int iHashCode3 = (iHashCode2 + (shoppingJoinListContainer == null ? 0 : shoppingJoinListContainer.hashCode())) * 31;
            List<Content> list2 = this.contents;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Header header = this.header;
            int iHashCode5 = (iHashCode4 + (header == null ? 0 : header.hashCode())) * 31;
            Region region = this.region;
            int iHashCode6 = (iHashCode5 + (region == null ? 0 : region.hashCode())) * 31;
            MessagingModule messagingModule = this.messagingModule;
            return iHashCode6 + (messagingModule != null ? messagingModule.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Summary(loyaltyInfo=" + this.loyaltyInfo + ", resultMessages=" + this.resultMessages + ", shoppingInvokeFunctionParams=" + this.shoppingInvokeFunctionParams + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ", contents=" + this.contents + ", header=" + this.header + ", region=" + this.region + ", messagingModule=" + this.messagingModule + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$r;", "", "", "__typename", "Lrv/a;", "nestedListingContainerFragment", "<init>", "(Ljava/lang/String;Lrv/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrv/a;", "()Lrv/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$r, reason: from toString */
    public static final /* data */ class OnNestedListingContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final NestedListingContainerFragment nestedListingContainerFragment;

        public OnNestedListingContainer(@NotNull String __typename, @NotNull NestedListingContainerFragment nestedListingContainerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(nestedListingContainerFragment, "nestedListingContainerFragment");
            this.__typename = __typename;
            this.nestedListingContainerFragment = nestedListingContainerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final NestedListingContainerFragment getNestedListingContainerFragment() {
            return this.nestedListingContainerFragment;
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
            if (!(other instanceof OnNestedListingContainer)) {
                return false;
            }
            OnNestedListingContainer onNestedListingContainer = (OnNestedListingContainer) other;
            return Intrinsics.m123810e(this.__typename, onNestedListingContainer.__typename) && Intrinsics.m123810e(this.nestedListingContainerFragment, onNestedListingContainer.nestedListingContainerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.nestedListingContainerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnNestedListingContainer(__typename=" + this.__typename + ", nestedListingContainerFragment=" + this.nestedListingContainerFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$r0;", "", "", "__typename", "Liv/b$m;", "onGraphQLPair", "<init>", "(Ljava/lang/String;Liv/b$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Liv/b$m;", "()Liv/b$m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$r0, reason: from toString */
    public static final /* data */ class TnlField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnGraphQLPair onGraphQLPair;

        public TnlField(@NotNull String __typename, @NotNull OnGraphQLPair onGraphQLPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onGraphQLPair, "onGraphQLPair");
            this.__typename = __typename;
            this.onGraphQLPair = onGraphQLPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnGraphQLPair getOnGraphQLPair() {
            return this.onGraphQLPair;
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
            if (!(other instanceof TnlField)) {
                return false;
            }
            TnlField tnlField = (TnlField) other;
            return Intrinsics.m123810e(this.__typename, tnlField.__typename) && Intrinsics.m123810e(this.onGraphQLPair, tnlField.onGraphQLPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onGraphQLPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "TnlField(__typename=" + this.__typename + ", onGraphQLPair=" + this.onGraphQLPair + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$s;", "", "", "__typename", "Loy/hd;", "propertySearchListingPlaceholder", "<init>", "(Ljava/lang/String;Loy/hd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/hd;", "()Loy/hd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$s, reason: from toString */
    public static final /* data */ class OnPropertySearchListingPlaceholder {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearchListingPlaceholder propertySearchListingPlaceholder;

        public OnPropertySearchListingPlaceholder(@NotNull String __typename, @NotNull PropertySearchListingPlaceholder propertySearchListingPlaceholder) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertySearchListingPlaceholder, "propertySearchListingPlaceholder");
            this.__typename = __typename;
            this.propertySearchListingPlaceholder = propertySearchListingPlaceholder;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearchListingPlaceholder getPropertySearchListingPlaceholder() {
            return this.propertySearchListingPlaceholder;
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
            if (!(other instanceof OnPropertySearchListingPlaceholder)) {
                return false;
            }
            OnPropertySearchListingPlaceholder onPropertySearchListingPlaceholder = (OnPropertySearchListingPlaceholder) other;
            return Intrinsics.m123810e(this.__typename, onPropertySearchListingPlaceholder.__typename) && Intrinsics.m123810e(this.propertySearchListingPlaceholder, onPropertySearchListingPlaceholder.propertySearchListingPlaceholder);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertySearchListingPlaceholder.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPropertySearchListingPlaceholder(__typename=" + this.__typename + ", propertySearchListingPlaceholder=" + this.propertySearchListingPlaceholder + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$s0;", "", "", "__typename", "Liv/b$q;", "onLodgingScrollTrigger", "<init>", "(Ljava/lang/String;Liv/b$q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Liv/b$q;", "()Liv/b$q;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$s0, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnLodgingScrollTrigger onLodgingScrollTrigger;

        public Trigger(@NotNull String __typename, OnLodgingScrollTrigger onLodgingScrollTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onLodgingScrollTrigger = onLodgingScrollTrigger;
        }

        /* renamed from: a, reason: from getter */
        public final OnLodgingScrollTrigger getOnLodgingScrollTrigger() {
            return this.onLodgingScrollTrigger;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.onLodgingScrollTrigger, trigger.onLodgingScrollTrigger);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnLodgingScrollTrigger onLodgingScrollTrigger = this.onLodgingScrollTrigger;
            return iHashCode + (onLodgingScrollTrigger == null ? 0 : onLodgingScrollTrigger.hashCode());
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", onLodgingScrollTrigger=" + this.onLodgingScrollTrigger + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$t;", "", "", "__typename", "Lpv/m1;", "propertySearchListingsOverfilteredCard", "<init>", "(Ljava/lang/String;Lpv/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/m1;", "()Lpv/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$t, reason: from toString */
    public static final /* data */ class OnPropertySearchListingsOverfilteredCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearchListingsOverfilteredCard propertySearchListingsOverfilteredCard;

        public OnPropertySearchListingsOverfilteredCard(@NotNull String __typename, @NotNull PropertySearchListingsOverfilteredCard propertySearchListingsOverfilteredCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertySearchListingsOverfilteredCard, "propertySearchListingsOverfilteredCard");
            this.__typename = __typename;
            this.propertySearchListingsOverfilteredCard = propertySearchListingsOverfilteredCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearchListingsOverfilteredCard getPropertySearchListingsOverfilteredCard() {
            return this.propertySearchListingsOverfilteredCard;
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
            if (!(other instanceof OnPropertySearchListingsOverfilteredCard)) {
                return false;
            }
            OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCard = (OnPropertySearchListingsOverfilteredCard) other;
            return Intrinsics.m123810e(this.__typename, onPropertySearchListingsOverfilteredCard.__typename) && Intrinsics.m123810e(this.propertySearchListingsOverfilteredCard, onPropertySearchListingsOverfilteredCard.propertySearchListingsOverfilteredCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertySearchListingsOverfilteredCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPropertySearchListingsOverfilteredCard(__typename=" + this.__typename + ", propertySearchListingsOverfilteredCard=" + this.propertySearchListingsOverfilteredCard + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$u;", "", "", "__typename", "Lpv/t1;", "propertySearchListingsSoldOutCard", "<init>", "(Ljava/lang/String;Lpv/t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/t1;", "()Lpv/t1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$u, reason: from toString */
    public static final /* data */ class OnPropertySearchListingsSoldOutCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearchListingsSoldOutCard propertySearchListingsSoldOutCard;

        public OnPropertySearchListingsSoldOutCard(@NotNull String __typename, @NotNull PropertySearchListingsSoldOutCard propertySearchListingsSoldOutCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertySearchListingsSoldOutCard, "propertySearchListingsSoldOutCard");
            this.__typename = __typename;
            this.propertySearchListingsSoldOutCard = propertySearchListingsSoldOutCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearchListingsSoldOutCard getPropertySearchListingsSoldOutCard() {
            return this.propertySearchListingsSoldOutCard;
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
            if (!(other instanceof OnPropertySearchListingsSoldOutCard)) {
                return false;
            }
            OnPropertySearchListingsSoldOutCard onPropertySearchListingsSoldOutCard = (OnPropertySearchListingsSoldOutCard) other;
            return Intrinsics.m123810e(this.__typename, onPropertySearchListingsSoldOutCard.__typename) && Intrinsics.m123810e(this.propertySearchListingsSoldOutCard, onPropertySearchListingsSoldOutCard.propertySearchListingsSoldOutCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertySearchListingsSoldOutCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPropertySearchListingsSoldOutCard(__typename=" + this.__typename + ", propertySearchListingsSoldOutCard=" + this.propertySearchListingsSoldOutCard + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$v;", "", "", "__typename", "Lv20/s;", "shoppingBannerFragment", "<init>", "(Ljava/lang/String;Lv20/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv20/s;", "()Lv20/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$v, reason: from toString */
    public static final /* data */ class OnShoppingBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBannerFragment shoppingBannerFragment;

        public OnShoppingBanner(@NotNull String __typename, @NotNull ShoppingBannerFragment shoppingBannerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBannerFragment, "shoppingBannerFragment");
            this.__typename = __typename;
            this.shoppingBannerFragment = shoppingBannerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBannerFragment getShoppingBannerFragment() {
            return this.shoppingBannerFragment;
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
            if (!(other instanceof OnShoppingBanner)) {
                return false;
            }
            OnShoppingBanner onShoppingBanner = (OnShoppingBanner) other;
            return Intrinsics.m123810e(this.__typename, onShoppingBanner.__typename) && Intrinsics.m123810e(this.shoppingBannerFragment, onShoppingBanner.shoppingBannerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBannerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingBanner(__typename=" + this.__typename + ", shoppingBannerFragment=" + this.shoppingBannerFragment + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$w;", "", "", "__typename", "Luv/g;", "shoppingListingContainer", "<init>", "(Ljava/lang/String;Luv/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luv/g;", "()Luv/g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$w, reason: from toString */
    public static final /* data */ class OnShoppingListingContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingListingContainer shoppingListingContainer;

        public OnShoppingListingContainer(@NotNull String __typename, @NotNull ShoppingListingContainer shoppingListingContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingListingContainer, "shoppingListingContainer");
            this.__typename = __typename;
            this.shoppingListingContainer = shoppingListingContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingListingContainer getShoppingListingContainer() {
            return this.shoppingListingContainer;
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
            if (!(other instanceof OnShoppingListingContainer)) {
                return false;
            }
            OnShoppingListingContainer onShoppingListingContainer = (OnShoppingListingContainer) other;
            return Intrinsics.m123810e(this.__typename, onShoppingListingContainer.__typename) && Intrinsics.m123810e(this.shoppingListingContainer, onShoppingListingContainer.shoppingListingContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingListingContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingListingContainer(__typename=" + this.__typename + ", shoppingListingContainer=" + this.shoppingListingContainer + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$x;", "", "", "__typename", "Lz20/w2;", "sponsoredContentPlacement", "<init>", "(Ljava/lang/String;Lz20/w2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/w2;", "()Lz20/w2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$x, reason: from toString */
    public static final /* data */ class OnSponsoredContentPlacement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContentPlacement sponsoredContentPlacement;

        public OnSponsoredContentPlacement(@NotNull String __typename, @NotNull SponsoredContentPlacement sponsoredContentPlacement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sponsoredContentPlacement, "sponsoredContentPlacement");
            this.__typename = __typename;
            this.sponsoredContentPlacement = sponsoredContentPlacement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentPlacement getSponsoredContentPlacement() {
            return this.sponsoredContentPlacement;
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
            if (!(other instanceof OnSponsoredContentPlacement)) {
                return false;
            }
            OnSponsoredContentPlacement onSponsoredContentPlacement = (OnSponsoredContentPlacement) other;
            return Intrinsics.m123810e(this.__typename, onSponsoredContentPlacement.__typename) && Intrinsics.m123810e(this.sponsoredContentPlacement, onSponsoredContentPlacement.sponsoredContentPlacement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sponsoredContentPlacement.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSponsoredContentPlacement(__typename=" + this.__typename + ", sponsoredContentPlacement=" + this.sponsoredContentPlacement + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/b$y;", "", "", "__typename", "Lpv/d0;", "packageProductCard", "<init>", "(Ljava/lang/String;Lpv/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/d0;", "()Lpv/d0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$y, reason: from toString */
    public static final /* data */ class PackageProductCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final p519pv.PackageProductCard packageProductCard;

        public PackageProductCard(@NotNull String __typename, p519pv.PackageProductCard c61078d0) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.packageProductCard = c61078d0;
        }

        /* renamed from: a, reason: from getter */
        public final p519pv.PackageProductCard getPackageProductCard() {
            return this.packageProductCard;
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
            if (!(other instanceof PackageProductCard)) {
                return false;
            }
            PackageProductCard packageProductCard = (PackageProductCard) other;
            return Intrinsics.m123810e(this.__typename, packageProductCard.__typename) && Intrinsics.m123810e(this.packageProductCard, packageProductCard.packageProductCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            p519pv.PackageProductCard c61078d0 = this.packageProductCard;
            return iHashCode + (c61078d0 == null ? 0 : c61078d0.hashCode());
        }

        @NotNull
        public String toString() {
            return "PackageProductCard(__typename=" + this.__typename + ", packageProductCard=" + this.packageProductCard + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Liv/b$z;", "", "Liv/b$p0;", "subSets", "Liv/b$s0;", "trigger", "<init>", "(Liv/b$p0;Liv/b$s0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/b$p0;", "()Liv/b$p0;", "b", "Liv/b$s0;", "()Liv/b$s0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.b$z, reason: from toString */
    public static final /* data */ class Pagination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SubSets subSets;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Trigger trigger;

        public Pagination(SubSets subSets, Trigger trigger) {
            this.subSets = subSets;
            this.trigger = trigger;
        }

        /* renamed from: a, reason: from getter */
        public final SubSets getSubSets() {
            return this.subSets;
        }

        /* renamed from: b, reason: from getter */
        public final Trigger getTrigger() {
            return this.trigger;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pagination)) {
                return false;
            }
            Pagination pagination = (Pagination) other;
            return Intrinsics.m123810e(this.subSets, pagination.subSets) && Intrinsics.m123810e(this.trigger, pagination.trigger);
        }

        public int hashCode() {
            SubSets subSets = this.subSets;
            int iHashCode = (subSets == null ? 0 : subSets.hashCode()) * 31;
            Trigger trigger = this.trigger;
            return iHashCode + (trigger != null ? trigger.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Pagination(subSets=" + this.subSets + ", trigger=" + this.trigger + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertySearchQuery(@NotNull ContextInput context, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<? extends List<RoomInput>> rooms, @NotNull AbstractC46506w0<PropertyDateRangeInput> dateRange, @NotNull AbstractC46506w0<? extends i33> sort, @NotNull AbstractC46506w0<PropertySearchFiltersInput> filters, @NotNull AbstractC46506w0<PropertyMarketingInfoInput> marketing, @NotNull AbstractC46506w0<ProductShoppingCriteriaInput> productShoppingCriteriaInput, @NotNull AbstractC46506w0<PropertyShopOptionsInput> propertyShopOptions, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> criteria, @NotNull AbstractC46506w0<Boolean> includeMessagingModule, @NotNull AbstractC46506w0<Boolean> includePackageProductCard, @NotNull AbstractC46506w0<Boolean> includePackageLodgingHeader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(marketing, "marketing");
        Intrinsics.checkNotNullParameter(productShoppingCriteriaInput, "productShoppingCriteriaInput");
        Intrinsics.checkNotNullParameter(propertyShopOptions, "propertyShopOptions");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(includeMessagingModule, "includeMessagingModule");
        Intrinsics.checkNotNullParameter(includePackageProductCard, "includePackageProductCard");
        Intrinsics.checkNotNullParameter(includePackageLodgingHeader, "includePackageLodgingHeader");
        this.context = context;
        this.destination = destination;
        this.rooms = rooms;
        this.dateRange = dateRange;
        this.sort = sort;
        this.filters = filters;
        this.marketing = marketing;
        this.productShoppingCriteriaInput = productShoppingCriteriaInput;
        this.propertyShopOptions = propertyShopOptions;
        this.searchPagination = searchPagination;
        this.shoppingContext = shoppingContext;
        this.criteria = criteria;
        this.includeMessagingModule = includeMessagingModule;
        this.includePackageProductCard = includePackageProductCard;
        this.includePackageLodgingHeader = includePackageLodgingHeader;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C38229t.f147775a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m106503b() {
        return this.criteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PropertyDateRangeInput> m106504c() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DestinationInput getDestination() {
        return this.destination;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m106525a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<PropertySearchFiltersInput> m106506e() {
        return this.filters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySearchQuery)) {
            return false;
        }
        PropertySearchQuery propertySearchQuery = (PropertySearchQuery) other;
        return Intrinsics.m123810e(this.context, propertySearchQuery.context) && Intrinsics.m123810e(this.destination, propertySearchQuery.destination) && Intrinsics.m123810e(this.rooms, propertySearchQuery.rooms) && Intrinsics.m123810e(this.dateRange, propertySearchQuery.dateRange) && Intrinsics.m123810e(this.sort, propertySearchQuery.sort) && Intrinsics.m123810e(this.filters, propertySearchQuery.filters) && Intrinsics.m123810e(this.marketing, propertySearchQuery.marketing) && Intrinsics.m123810e(this.productShoppingCriteriaInput, propertySearchQuery.productShoppingCriteriaInput) && Intrinsics.m123810e(this.propertyShopOptions, propertySearchQuery.propertyShopOptions) && Intrinsics.m123810e(this.searchPagination, propertySearchQuery.searchPagination) && Intrinsics.m123810e(this.shoppingContext, propertySearchQuery.shoppingContext) && Intrinsics.m123810e(this.criteria, propertySearchQuery.criteria) && Intrinsics.m123810e(this.includeMessagingModule, propertySearchQuery.includeMessagingModule) && Intrinsics.m123810e(this.includePackageProductCard, propertySearchQuery.includePackageProductCard) && Intrinsics.m123810e(this.includePackageLodgingHeader, propertySearchQuery.includePackageLodgingHeader);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m106507f() {
        return this.includeMessagingModule;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<Boolean> m106508g() {
        return this.includePackageLodgingHeader;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<Boolean> m106509h() {
        return this.includePackageProductCard;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.context.hashCode() * 31) + this.destination.hashCode()) * 31) + this.rooms.hashCode()) * 31) + this.dateRange.hashCode()) * 31) + this.sort.hashCode()) * 31) + this.filters.hashCode()) * 31) + this.marketing.hashCode()) * 31) + this.productShoppingCriteriaInput.hashCode()) * 31) + this.propertyShopOptions.hashCode()) * 31) + this.searchPagination.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.criteria.hashCode()) * 31) + this.includeMessagingModule.hashCode()) * 31) + this.includePackageProductCard.hashCode()) * 31) + this.includePackageLodgingHeader.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<PropertyMarketingInfoInput> m106510i() {
        return this.marketing;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "8960cbc6463c7389f43b696ebb11e9f300a3ef382e8bae08d77e6420ab1af300";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<ProductShoppingCriteriaInput> m106511j() {
        return this.productShoppingCriteriaInput;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<PropertyShopOptionsInput> m106512k() {
        return this.propertyShopOptions;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<List<RoomInput>> m106513l() {
        return this.rooms;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<PaginationInput> m106514m() {
        return this.searchPagination;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<ShoppingContextInput> m106515n() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertySearchQuery";
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<i33> m106516o() {
        return this.sort;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74193b.f299823a.m233872a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C38195h1.f147705a.m114404a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertySearchQuery(context=" + this.context + ", destination=" + this.destination + ", rooms=" + this.rooms + ", dateRange=" + this.dateRange + ", sort=" + this.sort + ", filters=" + this.filters + ", marketing=" + this.marketing + ", productShoppingCriteriaInput=" + this.productShoppingCriteriaInput + ", propertyShopOptions=" + this.propertyShopOptions + ", searchPagination=" + this.searchPagination + ", shoppingContext=" + this.shoppingContext + ", criteria=" + this.criteria + ", includeMessagingModule=" + this.includeMessagingModule + ", includePackageProductCard=" + this.includePackageProductCard + ", includePackageLodgingHeader=" + this.includePackageLodgingHeader + ")";
    }
}
