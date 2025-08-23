package p325iv;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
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
import md0.DestinationInput;
import md0.PaginationInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertySearchFiltersInput;
import md0.PropertyShopOptionsInput;
import md0.RoomInput;
import md0.SearchIntentInput;
import md0.ShoppingContextInput;
import md0.i33;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p360jv.C38231t1;
import p360jv.C38240w1;
import p519pv.ShoppingSearchCategoriesFragment;
import qa.InterfaceC62145g;
import tv.C74196e;

/* compiled from: ThematicSearchQuery.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004AEC>Bõ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0007\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0007\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0007\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0007\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0007\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0007\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0007\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0007\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010%J'\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u001fH\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020#HÖ\u0001¢\u0006\u0004\b6\u0010%J\u0010\u00108\u001a\u000207HÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\u001f2\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b>\u0010@R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\bC\u0010F\u001a\u0004\bE\u0010HR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00078\u0006¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010HR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00078\u0006¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bI\u0010HR\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00078\u0006¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bK\u0010HR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00078\u0006¢\u0006\f\n\u0004\bM\u0010F\u001a\u0004\bM\u0010HR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00078\u0006¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\bO\u0010HR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00078\u0006¢\u0006\f\n\u0004\bG\u0010F\u001a\u0004\bP\u0010HR\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006¢\u0006\f\n\u0004\bP\u0010F\u001a\u0004\bQ\u0010HR\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00078\u0006¢\u0006\f\n\u0004\bO\u0010F\u001a\u0004\bA\u0010HR\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00078\u0006¢\u0006\f\n\u0004\bQ\u0010F\u001a\u0004\bL\u0010HR\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00078\u0006¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bN\u0010H¨\u0006S"}, m122960d2 = {"Liv/e;", "Lma/y0;", "Liv/e$b;", "Lmd0/u40;", "context", "Lmd0/af0;", "destination", "Lma/w0;", "", "Lmd0/y63;", ShareLogConstants.ROOMS, "Lmd0/k03;", "dateRange", "Lmd0/i33;", Constants.HOTEL_FILTER_SORT_KEY, "Lmd0/x23;", "filters", "Lmd0/q13;", "marketing", "Lmd0/h33;", "propertyShopOptions", "Lmd0/fm2;", "searchPagination", "Lmd0/v73;", "searchIntent", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/w23;", "criteria", "Lmd0/ty2;", "productShoppingCriteriaInput", "", "returnPropertyType", "<init>", "(Lmd0/u40;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/af0;", "d", "()Lmd0/af0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "j", "()Lma/w0;", "e", "n", PhoneLaunchActivity.TAG, "g", "h", "i", "l", "k", "m", "o", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iv.e, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ThematicSearchQuery implements InterfaceC46510y0<Data> {

    /* renamed from: o, reason: from kotlin metadata */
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
    public final AbstractC46506w0<PropertyShopOptionsInput> propertyShopOptions;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaginationInput> searchPagination;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SearchIntentInput> searchIntent;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> criteria;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ProductShoppingCriteriaInput> productShoppingCriteriaInput;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> returnPropertyType;

    /* compiled from: ThematicSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Liv/e$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m106679a() {
            return "query ThematicSearchQuery($context: ContextInput!, $destination: DestinationInput!, $rooms: [RoomInput!], $dateRange: PropertyDateRangeInput, $sort: PropertySort, $filters: PropertySearchFiltersInput, $marketing: PropertyMarketingInfoInput, $propertyShopOptions: PropertyShopOptionsInput, $searchPagination: PaginationInput, $searchIntent: SearchIntentInput, $shoppingContext: ShoppingContextInput, $criteria: PropertySearchCriteriaInput, $productShoppingCriteriaInput: ProductShoppingCriteriaInput, $returnPropertyType: Boolean) { propertySearch(context: $context, destination: $destination, rooms: $rooms, dateRange: $dateRange, sort: $sort, filters: $filters, marketing: $marketing, propertyShopOptions: $propertyShopOptions, searchPagination: $searchPagination, searchIntent: $searchIntent, shoppingContext: $shoppingContext, criteria: $criteria, productShoppingCriteriaInput: $productShoppingCriteriaInput, returnPropertyType: $returnPropertyType) { shoppingSearchCategories { __typename ...ShoppingSearchCategoriesFragment } } }  fragment ShoppingSearchCategoriesFragment on ShoppingSearchCategories { __typename categories { __typename ... on EGDSBasicTabs { __typename egdsElementId selectedTabId tabs { __typename ... on EGDSBasicTab { tabId label accessibility } } } } clickstreamAnalytics { categoryListPresented categoryPresented categorySelected } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ThematicSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Liv/e$b;", "Lma/y0$a;", "Liv/e$c;", PropertySearchQuery.OPERATION_NAME, "<init>", "(Liv/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Liv/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liv/e$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.e$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearch propertySearch;

        public Data(@NotNull PropertySearch propertySearch) {
            Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
            this.propertySearch = propertySearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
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

    /* compiled from: ThematicSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Liv/e$c;", "", "Liv/e$d;", "shoppingSearchCategories", "<init>", "(Liv/e$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/e$d;", "()Liv/e$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.e$c, reason: from toString */
    public static final /* data */ class PropertySearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ShoppingSearchCategories shoppingSearchCategories;

        public PropertySearch(ShoppingSearchCategories shoppingSearchCategories) {
            this.shoppingSearchCategories = shoppingSearchCategories;
        }

        /* renamed from: a, reason: from getter */
        public final ShoppingSearchCategories getShoppingSearchCategories() {
            return this.shoppingSearchCategories;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertySearch) && Intrinsics.m123810e(this.shoppingSearchCategories, ((PropertySearch) other).shoppingSearchCategories);
        }

        public int hashCode() {
            ShoppingSearchCategories shoppingSearchCategories = this.shoppingSearchCategories;
            if (shoppingSearchCategories == null) {
                return 0;
            }
            return shoppingSearchCategories.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertySearch(shoppingSearchCategories=" + this.shoppingSearchCategories + ")";
        }
    }

    /* compiled from: ThematicSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/e$d;", "", "", "__typename", "Lpv/r2;", "shoppingSearchCategoriesFragment", "<init>", "(Ljava/lang/String;Lpv/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/r2;", "()Lpv/r2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.e$d, reason: from toString */
    public static final /* data */ class ShoppingSearchCategories {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSearchCategoriesFragment shoppingSearchCategoriesFragment;

        public ShoppingSearchCategories(@NotNull String __typename, @NotNull ShoppingSearchCategoriesFragment shoppingSearchCategoriesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSearchCategoriesFragment, "shoppingSearchCategoriesFragment");
            this.__typename = __typename;
            this.shoppingSearchCategoriesFragment = shoppingSearchCategoriesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSearchCategoriesFragment getShoppingSearchCategoriesFragment() {
            return this.shoppingSearchCategoriesFragment;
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
            if (!(other instanceof ShoppingSearchCategories)) {
                return false;
            }
            ShoppingSearchCategories shoppingSearchCategories = (ShoppingSearchCategories) other;
            return Intrinsics.m123810e(this.__typename, shoppingSearchCategories.__typename) && Intrinsics.m123810e(this.shoppingSearchCategoriesFragment, shoppingSearchCategories.shoppingSearchCategoriesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSearchCategoriesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingSearchCategories(__typename=" + this.__typename + ", shoppingSearchCategoriesFragment=" + this.shoppingSearchCategoriesFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThematicSearchQuery(@NotNull ContextInput context, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<? extends List<RoomInput>> rooms, @NotNull AbstractC46506w0<PropertyDateRangeInput> dateRange, @NotNull AbstractC46506w0<? extends i33> sort, @NotNull AbstractC46506w0<PropertySearchFiltersInput> filters, @NotNull AbstractC46506w0<PropertyMarketingInfoInput> marketing, @NotNull AbstractC46506w0<PropertyShopOptionsInput> propertyShopOptions, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<SearchIntentInput> searchIntent, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> criteria, @NotNull AbstractC46506w0<ProductShoppingCriteriaInput> productShoppingCriteriaInput, @NotNull AbstractC46506w0<Boolean> returnPropertyType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(marketing, "marketing");
        Intrinsics.checkNotNullParameter(propertyShopOptions, "propertyShopOptions");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(searchIntent, "searchIntent");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(productShoppingCriteriaInput, "productShoppingCriteriaInput");
        Intrinsics.checkNotNullParameter(returnPropertyType, "returnPropertyType");
        this.context = context;
        this.destination = destination;
        this.rooms = rooms;
        this.dateRange = dateRange;
        this.sort = sort;
        this.filters = filters;
        this.marketing = marketing;
        this.propertyShopOptions = propertyShopOptions;
        this.searchPagination = searchPagination;
        this.searchIntent = searchIntent;
        this.shoppingContext = shoppingContext;
        this.criteria = criteria;
        this.productShoppingCriteriaInput = productShoppingCriteriaInput;
        this.returnPropertyType = returnPropertyType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C38231t1.f147779a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m106666b() {
        return this.criteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PropertyDateRangeInput> m106667c() {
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
        return INSTANCE.m106679a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<PropertySearchFiltersInput> m106669e() {
        return this.filters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThematicSearchQuery)) {
            return false;
        }
        ThematicSearchQuery thematicSearchQuery = (ThematicSearchQuery) other;
        return Intrinsics.m123810e(this.context, thematicSearchQuery.context) && Intrinsics.m123810e(this.destination, thematicSearchQuery.destination) && Intrinsics.m123810e(this.rooms, thematicSearchQuery.rooms) && Intrinsics.m123810e(this.dateRange, thematicSearchQuery.dateRange) && Intrinsics.m123810e(this.sort, thematicSearchQuery.sort) && Intrinsics.m123810e(this.filters, thematicSearchQuery.filters) && Intrinsics.m123810e(this.marketing, thematicSearchQuery.marketing) && Intrinsics.m123810e(this.propertyShopOptions, thematicSearchQuery.propertyShopOptions) && Intrinsics.m123810e(this.searchPagination, thematicSearchQuery.searchPagination) && Intrinsics.m123810e(this.searchIntent, thematicSearchQuery.searchIntent) && Intrinsics.m123810e(this.shoppingContext, thematicSearchQuery.shoppingContext) && Intrinsics.m123810e(this.criteria, thematicSearchQuery.criteria) && Intrinsics.m123810e(this.productShoppingCriteriaInput, thematicSearchQuery.productShoppingCriteriaInput) && Intrinsics.m123810e(this.returnPropertyType, thematicSearchQuery.returnPropertyType);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<PropertyMarketingInfoInput> m106670f() {
        return this.marketing;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<ProductShoppingCriteriaInput> m106671g() {
        return this.productShoppingCriteriaInput;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<PropertyShopOptionsInput> m106672h() {
        return this.propertyShopOptions;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.context.hashCode() * 31) + this.destination.hashCode()) * 31) + this.rooms.hashCode()) * 31) + this.dateRange.hashCode()) * 31) + this.sort.hashCode()) * 31) + this.filters.hashCode()) * 31) + this.marketing.hashCode()) * 31) + this.propertyShopOptions.hashCode()) * 31) + this.searchPagination.hashCode()) * 31) + this.searchIntent.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.criteria.hashCode()) * 31) + this.productShoppingCriteriaInput.hashCode()) * 31) + this.returnPropertyType.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<Boolean> m106673i() {
        return this.returnPropertyType;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "51476bd7bf467a850ac0a1fd71d5019f87518e41a776ac6ed651e20c95c7cd16";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<List<RoomInput>> m106674j() {
        return this.rooms;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<SearchIntentInput> m106675k() {
        return this.searchIntent;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<PaginationInput> m106676l() {
        return this.searchPagination;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<ShoppingContextInput> m106677m() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<i33> m106678n() {
        return this.sort;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ThematicSearchQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74196e.f299860a.m233875a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C38240w1.f147797a.m114490a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ThematicSearchQuery(context=" + this.context + ", destination=" + this.destination + ", rooms=" + this.rooms + ", dateRange=" + this.dateRange + ", sort=" + this.sort + ", filters=" + this.filters + ", marketing=" + this.marketing + ", propertyShopOptions=" + this.propertyShopOptions + ", searchPagination=" + this.searchPagination + ", searchIntent=" + this.searchIntent + ", shoppingContext=" + this.shoppingContext + ", criteria=" + this.criteria + ", productShoppingCriteriaInput=" + this.productShoppingCriteriaInput + ", returnPropertyType=" + this.returnPropertyType + ")";
    }
}
