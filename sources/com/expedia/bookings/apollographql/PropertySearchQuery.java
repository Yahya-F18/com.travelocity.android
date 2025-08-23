package com.expedia.bookings.apollographql;

import com.expedia.bookings.apollographql.adapter.PropertySearchQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.adapter.PropertySearchQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.selections.PropertySearchQuerySelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.DestinationInput;
import com.expedia.bookings.apollographql.type.PaginationInput;
import com.expedia.bookings.apollographql.type.PropertyDateRangeInput;
import com.expedia.bookings.apollographql.type.PropertySort;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\r?@ABCDEFGHIJ>BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005HÆ\u0003¢\u0006\u0004\b*\u0010'J\u0018\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005HÆ\u0003¢\u0006\u0004\b+\u0010'JZ\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b.\u0010\u0012J\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00104\u001a\u00020\u00192\b\u00103\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b4\u00105R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00106\u001a\u0004\b7\u0010%R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010)R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b<\u0010'R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b=\u0010'¨\u0006K"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lma/w0;", "Lcom/expedia/bookings/apollographql/type/PropertyDateRangeInput;", "dateRange", "Lcom/expedia/bookings/apollographql/type/DestinationInput;", "destination", "Lcom/expedia/bookings/apollographql/type/PropertySort;", Constants.HOTEL_FILTER_SORT_KEY, "Lcom/expedia/bookings/apollographql/type/PaginationInput;", "pagination", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lcom/expedia/bookings/apollographql/type/DestinationInput;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lma/w0;", "component3", "()Lcom/expedia/bookings/apollographql/type/DestinationInput;", "component4", "component5", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lcom/expedia/bookings/apollographql/type/DestinationInput;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lma/w0;", "getDateRange", "Lcom/expedia/bookings/apollographql/type/DestinationInput;", "getDestination", "getSort", "getPagination", "Companion", "Data", "PropertySearch", "PropertySearchListing", "OnProperty", "DestinationInfo", "LatLong", "Reviews", "PropertyImage", "Image", "SponsoredListing", "Summary", "Region", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertySearchQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "378b3805ef2b83b663e7f2d8e9e7dc415d40b6b29163dd4eb586c87d7df7b30e";

    @NotNull
    public static final String OPERATION_NAME = "propertySearch";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<PropertyDateRangeInput> dateRange;

    @NotNull
    private final DestinationInput destination;

    @NotNull
    private final AbstractC46506w0<PaginationInput> pagination;

    @NotNull
    private final AbstractC46506w0<PropertySort> sort;

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query propertySearch($context: ContextInput!, $dateRange: PropertyDateRangeInput, $destination: DestinationInput!, $sort: PropertySort, $pagination: PaginationInput) { propertySearch(context: $context, dateRange: $dateRange, destination: $destination, sort: $sort, searchPagination: $pagination) { propertySearchListings { __typename ... on Property { destinationInfo { latLong { latitude longitude } } id name regionId reviews { score localizedScore total scoreDenominator } propertyImage { image { url } } sponsoredListing { id } } } summary { region { name shortName } } } }";
        }

        private Companion() {
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$Data;", "Lma/y0$a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", PropertySearchQuery.OPERATION_NAME, "<init>", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;)V", "component1", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", "copy", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", "getPropertySearch", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        @NotNull
        private final PropertySearch propertySearch;

        public Data(@NotNull PropertySearch propertySearch) {
            Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
            this.propertySearch = propertySearch;
        }

        public static /* synthetic */ Data copy$default(Data data, PropertySearch propertySearch, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                propertySearch = data.propertySearch;
            }
            return data.copy(propertySearch);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PropertySearch getPropertySearch() {
            return this.propertySearch;
        }

        @NotNull
        public final Data copy(@NotNull PropertySearch propertySearch) {
            Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
            return new Data(propertySearch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertySearch, ((Data) other).propertySearch);
        }

        @NotNull
        public final PropertySearch getPropertySearch() {
            return this.propertySearch;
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
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$DestinationInfo;", "", ShoppingDeeplinkValues.PARAMS_COORDINATES, "Lcom/expedia/bookings/apollographql/PropertySearchQuery$LatLong;", "<init>", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$LatLong;)V", "getLatLong", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$LatLong;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DestinationInfo {
        private final LatLong latLong;

        public DestinationInfo(LatLong latLong) {
            this.latLong = latLong;
        }

        public static /* synthetic */ DestinationInfo copy$default(DestinationInfo destinationInfo, LatLong latLong, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                latLong = destinationInfo.latLong;
            }
            return destinationInfo.copy(latLong);
        }

        /* renamed from: component1, reason: from getter */
        public final LatLong getLatLong() {
            return this.latLong;
        }

        @NotNull
        public final DestinationInfo copy(LatLong latLong) {
            return new DestinationInfo(latLong);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DestinationInfo) && Intrinsics.m123810e(this.latLong, ((DestinationInfo) other).latLong);
        }

        public final LatLong getLatLong() {
            return this.latLong;
        }

        public int hashCode() {
            LatLong latLong = this.latLong;
            if (latLong == null) {
                return 0;
            }
            return latLong.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationInfo(latLong=" + this.latLong + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$Image;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Image {

        @NotNull
        private final String url;

        public Image(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ Image copy$default(Image image, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = image.url;
            }
            return image.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final Image copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Image(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.m123810e(this.url, ((Image) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(url=" + this.url + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$LatLong;", "", C20311h.a.f69492b, "", C20311h.a.f69493c, "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LatLong {
        private final double latitude;
        private final double longitude;

        public LatLong(double d14, double d15) {
            this.latitude = d14;
            this.longitude = d15;
        }

        public static /* synthetic */ LatLong copy$default(LatLong latLong, double d14, double d15, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                d14 = latLong.latitude;
            }
            if ((i14 & 2) != 0) {
                d15 = latLong.longitude;
            }
            return latLong.copy(d14, d15);
        }

        /* renamed from: component1, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* renamed from: component2, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        @NotNull
        public final LatLong copy(double latitude, double longitude) {
            return new LatLong(latitude, longitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LatLong)) {
                return false;
            }
            LatLong latLong = (LatLong) other;
            return Double.compare(this.latitude, latLong.latitude) == 0 && Double.compare(this.longitude, latLong.longitude) == 0;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            return (Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude);
        }

        @NotNull
        public String toString() {
            return "LatLong(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003JS\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$OnProperty;", "", "destinationInfo", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$DestinationInfo;", "id", "", "name", "regionId", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;", "propertyImage", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertyImage;", "sponsoredListing", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$SponsoredListing;", "<init>", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$DestinationInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertyImage;Lcom/expedia/bookings/apollographql/PropertySearchQuery$SponsoredListing;)V", "getDestinationInfo", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$DestinationInfo;", "getId", "()Ljava/lang/String;", "getName", "getRegionId", "getReviews", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;", "getPropertyImage", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertyImage;", "getSponsoredListing", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$SponsoredListing;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnProperty {

        @NotNull
        private final DestinationInfo destinationInfo;

        @NotNull
        private final String id;

        @NotNull
        private final String name;
        private final PropertyImage propertyImage;

        @NotNull
        private final String regionId;

        @NotNull
        private final Reviews reviews;
        private final SponsoredListing sponsoredListing;

        public OnProperty(@NotNull DestinationInfo destinationInfo, @NotNull String id4, @NotNull String name, @NotNull String regionId, @NotNull Reviews reviews, PropertyImage propertyImage, SponsoredListing sponsoredListing) {
            Intrinsics.checkNotNullParameter(destinationInfo, "destinationInfo");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(regionId, "regionId");
            Intrinsics.checkNotNullParameter(reviews, "reviews");
            this.destinationInfo = destinationInfo;
            this.id = id4;
            this.name = name;
            this.regionId = regionId;
            this.reviews = reviews;
            this.propertyImage = propertyImage;
            this.sponsoredListing = sponsoredListing;
        }

        public static /* synthetic */ OnProperty copy$default(OnProperty onProperty, DestinationInfo destinationInfo, String str, String str2, String str3, Reviews reviews, PropertyImage propertyImage, SponsoredListing sponsoredListing, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                destinationInfo = onProperty.destinationInfo;
            }
            if ((i14 & 2) != 0) {
                str = onProperty.id;
            }
            if ((i14 & 4) != 0) {
                str2 = onProperty.name;
            }
            if ((i14 & 8) != 0) {
                str3 = onProperty.regionId;
            }
            if ((i14 & 16) != 0) {
                reviews = onProperty.reviews;
            }
            if ((i14 & 32) != 0) {
                propertyImage = onProperty.propertyImage;
            }
            if ((i14 & 64) != 0) {
                sponsoredListing = onProperty.sponsoredListing;
            }
            PropertyImage propertyImage2 = propertyImage;
            SponsoredListing sponsoredListing2 = sponsoredListing;
            Reviews reviews2 = reviews;
            String str4 = str2;
            return onProperty.copy(destinationInfo, str, str4, str3, reviews2, propertyImage2, sponsoredListing2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final DestinationInfo getDestinationInfo() {
            return this.destinationInfo;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final Reviews getReviews() {
            return this.reviews;
        }

        /* renamed from: component6, reason: from getter */
        public final PropertyImage getPropertyImage() {
            return this.propertyImage;
        }

        /* renamed from: component7, reason: from getter */
        public final SponsoredListing getSponsoredListing() {
            return this.sponsoredListing;
        }

        @NotNull
        public final OnProperty copy(@NotNull DestinationInfo destinationInfo, @NotNull String id4, @NotNull String name, @NotNull String regionId, @NotNull Reviews reviews, PropertyImage propertyImage, SponsoredListing sponsoredListing) {
            Intrinsics.checkNotNullParameter(destinationInfo, "destinationInfo");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(regionId, "regionId");
            Intrinsics.checkNotNullParameter(reviews, "reviews");
            return new OnProperty(destinationInfo, id4, name, regionId, reviews, propertyImage, sponsoredListing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnProperty)) {
                return false;
            }
            OnProperty onProperty = (OnProperty) other;
            return Intrinsics.m123810e(this.destinationInfo, onProperty.destinationInfo) && Intrinsics.m123810e(this.id, onProperty.id) && Intrinsics.m123810e(this.name, onProperty.name) && Intrinsics.m123810e(this.regionId, onProperty.regionId) && Intrinsics.m123810e(this.reviews, onProperty.reviews) && Intrinsics.m123810e(this.propertyImage, onProperty.propertyImage) && Intrinsics.m123810e(this.sponsoredListing, onProperty.sponsoredListing);
        }

        @NotNull
        public final DestinationInfo getDestinationInfo() {
            return this.destinationInfo;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final PropertyImage getPropertyImage() {
            return this.propertyImage;
        }

        @NotNull
        public final String getRegionId() {
            return this.regionId;
        }

        @NotNull
        public final Reviews getReviews() {
            return this.reviews;
        }

        public final SponsoredListing getSponsoredListing() {
            return this.sponsoredListing;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.destinationInfo.hashCode() * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.reviews.hashCode()) * 31;
            PropertyImage propertyImage = this.propertyImage;
            int iHashCode2 = (iHashCode + (propertyImage == null ? 0 : propertyImage.hashCode())) * 31;
            SponsoredListing sponsoredListing = this.sponsoredListing;
            return iHashCode2 + (sponsoredListing != null ? sponsoredListing.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnProperty(destinationInfo=" + this.destinationInfo + ", id=" + this.id + ", name=" + this.name + ", regionId=" + this.regionId + ", reviews=" + this.reviews + ", propertyImage=" + this.propertyImage + ", sponsoredListing=" + this.sponsoredListing + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertyImage;", "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Image;", "<init>", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$Image;)V", "getImage", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$Image;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PropertyImage {

        @NotNull
        private final Image image;

        public PropertyImage(@NotNull Image image) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.image = image;
        }

        public static /* synthetic */ PropertyImage copy$default(PropertyImage propertyImage, Image image, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                image = propertyImage.image;
            }
            return propertyImage.copy(image);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        @NotNull
        public final PropertyImage copy(@NotNull Image image) {
            Intrinsics.checkNotNullParameter(image, "image");
            return new PropertyImage(image);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyImage) && Intrinsics.m123810e(this.image, ((PropertyImage) other).image);
        }

        @NotNull
        public final Image getImage() {
            return this.image;
        }

        public int hashCode() {
            return this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyImage(image=" + this.image + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", "", "propertySearchListings", "", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearchListing;", OTUXParamsKeys.OT_UX_SUMMARY, "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Summary;", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/apollographql/PropertySearchQuery$Summary;)V", "getPropertySearchListings", "()Ljava/util/List;", "getSummary", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$Summary;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PropertySearch {

        @NotNull
        private final List<PropertySearchListing> propertySearchListings;

        @NotNull
        private final Summary summary;

        public PropertySearch(@NotNull List<PropertySearchListing> propertySearchListings, @NotNull Summary summary) {
            Intrinsics.checkNotNullParameter(propertySearchListings, "propertySearchListings");
            Intrinsics.checkNotNullParameter(summary, "summary");
            this.propertySearchListings = propertySearchListings;
            this.summary = summary;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PropertySearch copy$default(PropertySearch propertySearch, List list, Summary summary, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = propertySearch.propertySearchListings;
            }
            if ((i14 & 2) != 0) {
                summary = propertySearch.summary;
            }
            return propertySearch.copy(list, summary);
        }

        @NotNull
        public final List<PropertySearchListing> component1() {
            return this.propertySearchListings;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        @NotNull
        public final PropertySearch copy(@NotNull List<PropertySearchListing> propertySearchListings, @NotNull Summary summary) {
            Intrinsics.checkNotNullParameter(propertySearchListings, "propertySearchListings");
            Intrinsics.checkNotNullParameter(summary, "summary");
            return new PropertySearch(propertySearchListings, summary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertySearch)) {
                return false;
            }
            PropertySearch propertySearch = (PropertySearch) other;
            return Intrinsics.m123810e(this.propertySearchListings, propertySearch.propertySearchListings) && Intrinsics.m123810e(this.summary, propertySearch.summary);
        }

        @NotNull
        public final List<PropertySearchListing> getPropertySearchListings() {
            return this.propertySearchListings;
        }

        @NotNull
        public final Summary getSummary() {
            return this.summary;
        }

        public int hashCode() {
            return (this.propertySearchListings.hashCode() * 31) + this.summary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertySearch(propertySearchListings=" + this.propertySearchListings + ", summary=" + this.summary + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearchListing;", "", "__typename", "", "onProperty", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$OnProperty;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/PropertySearchQuery$OnProperty;)V", "get__typename", "()Ljava/lang/String;", "getOnProperty", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$OnProperty;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PropertySearchListing {

        @NotNull
        private final String __typename;
        private final OnProperty onProperty;

        public PropertySearchListing(@NotNull String __typename, OnProperty onProperty) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onProperty = onProperty;
        }

        public static /* synthetic */ PropertySearchListing copy$default(PropertySearchListing propertySearchListing, String str, OnProperty onProperty, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = propertySearchListing.__typename;
            }
            if ((i14 & 2) != 0) {
                onProperty = propertySearchListing.onProperty;
            }
            return propertySearchListing.copy(str, onProperty);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final OnProperty getOnProperty() {
            return this.onProperty;
        }

        @NotNull
        public final PropertySearchListing copy(@NotNull String __typename, OnProperty onProperty) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new PropertySearchListing(__typename, onProperty);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertySearchListing)) {
                return false;
            }
            PropertySearchListing propertySearchListing = (PropertySearchListing) other;
            return Intrinsics.m123810e(this.__typename, propertySearchListing.__typename) && Intrinsics.m123810e(this.onProperty, propertySearchListing.onProperty);
        }

        public final OnProperty getOnProperty() {
            return this.onProperty;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnProperty onProperty = this.onProperty;
            return iHashCode + (onProperty == null ? 0 : onProperty.hashCode());
        }

        @NotNull
        public String toString() {
            return "PropertySearchListing(__typename=" + this.__typename + ", onProperty=" + this.onProperty + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$Region;", "", "name", "", "shortName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getShortName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Region {

        @NotNull
        private final String name;

        @NotNull
        private final String shortName;

        public Region(@NotNull String name, @NotNull String shortName) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            this.name = name;
            this.shortName = shortName;
        }

        public static /* synthetic */ Region copy$default(Region region, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = region.name;
            }
            if ((i14 & 2) != 0) {
                str2 = region.shortName;
            }
            return region.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getShortName() {
            return this.shortName;
        }

        @NotNull
        public final Region copy(@NotNull String name, @NotNull String shortName) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            return new Region(name, shortName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Region)) {
                return false;
            }
            Region region = (Region) other;
            return Intrinsics.m123810e(this.name, region.name) && Intrinsics.m123810e(this.shortName, region.shortName);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getShortName() {
            return this.shortName;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.shortName.hashCode();
        }

        @NotNull
        public String toString() {
            return "Region(name=" + this.name + ", shortName=" + this.shortName + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J<\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;", "", "score", "", "localizedScore", "", "total", "", "scoreDenominator", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;I)V", "getScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLocalizedScore", "()Ljava/lang/String;", "getTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScoreDenominator", "()I", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;I)Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Reviews {
        private final String localizedScore;
        private final Double score;
        private final int scoreDenominator;
        private final Integer total;

        public Reviews(Double d14, String str, Integer num, int i14) {
            this.score = d14;
            this.localizedScore = str;
            this.total = num;
            this.scoreDenominator = i14;
        }

        public static /* synthetic */ Reviews copy$default(Reviews reviews, Double d14, String str, Integer num, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                d14 = reviews.score;
            }
            if ((i15 & 2) != 0) {
                str = reviews.localizedScore;
            }
            if ((i15 & 4) != 0) {
                num = reviews.total;
            }
            if ((i15 & 8) != 0) {
                i14 = reviews.scoreDenominator;
            }
            return reviews.copy(d14, str, num, i14);
        }

        /* renamed from: component1, reason: from getter */
        public final Double getScore() {
            return this.score;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLocalizedScore() {
            return this.localizedScore;
        }

        /* renamed from: component3, reason: from getter */
        public final Integer getTotal() {
            return this.total;
        }

        /* renamed from: component4, reason: from getter */
        public final int getScoreDenominator() {
            return this.scoreDenominator;
        }

        @NotNull
        public final Reviews copy(Double score, String localizedScore, Integer total, int scoreDenominator) {
            return new Reviews(score, localizedScore, total, scoreDenominator);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reviews)) {
                return false;
            }
            Reviews reviews = (Reviews) other;
            return Intrinsics.m123810e(this.score, reviews.score) && Intrinsics.m123810e(this.localizedScore, reviews.localizedScore) && Intrinsics.m123810e(this.total, reviews.total) && this.scoreDenominator == reviews.scoreDenominator;
        }

        public final String getLocalizedScore() {
            return this.localizedScore;
        }

        public final Double getScore() {
            return this.score;
        }

        public final int getScoreDenominator() {
            return this.scoreDenominator;
        }

        public final Integer getTotal() {
            return this.total;
        }

        public int hashCode() {
            Double d14 = this.score;
            int iHashCode = (d14 == null ? 0 : d14.hashCode()) * 31;
            String str = this.localizedScore;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.total;
            return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.scoreDenominator);
        }

        @NotNull
        public String toString() {
            return "Reviews(score=" + this.score + ", localizedScore=" + this.localizedScore + ", total=" + this.total + ", scoreDenominator=" + this.scoreDenominator + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$SponsoredListing;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SponsoredListing {
        private final String id;

        public SponsoredListing(String str) {
            this.id = str;
        }

        public static /* synthetic */ SponsoredListing copy$default(SponsoredListing sponsoredListing, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = sponsoredListing.id;
            }
            return sponsoredListing.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final SponsoredListing copy(String id4) {
            return new SponsoredListing(id4);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SponsoredListing) && Intrinsics.m123810e(this.id, ((SponsoredListing) other).id);
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            String str = this.id;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "SponsoredListing(id=" + this.id + ")";
        }
    }

    /* compiled from: PropertySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/PropertySearchQuery$Summary;", "", "region", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Region;", "<init>", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$Region;)V", "getRegion", "()Lcom/expedia/bookings/apollographql/PropertySearchQuery$Region;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Summary {
        private final Region region;

        public Summary(Region region) {
            this.region = region;
        }

        public static /* synthetic */ Summary copy$default(Summary summary, Region region, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                region = summary.region;
            }
            return summary.copy(region);
        }

        /* renamed from: component1, reason: from getter */
        public final Region getRegion() {
            return this.region;
        }

        @NotNull
        public final Summary copy(Region region) {
            return new Summary(region);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Summary) && Intrinsics.m123810e(this.region, ((Summary) other).region);
        }

        public final Region getRegion() {
            return this.region;
        }

        public int hashCode() {
            Region region = this.region;
            if (region == null) {
                return 0;
            }
            return region.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(region=" + this.region + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertySearchQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertyDateRangeInput> dateRange, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<? extends PropertySort> sort, @NotNull AbstractC46506w0<PaginationInput> pagination) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        this.context = context;
        this.dateRange = dateRange;
        this.destination = destination;
        this.sort = sort;
        this.pagination = pagination;
    }

    public static /* synthetic */ PropertySearchQuery copy$default(PropertySearchQuery propertySearchQuery, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = propertySearchQuery.context;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = propertySearchQuery.dateRange;
        }
        if ((i14 & 4) != 0) {
            destinationInput = propertySearchQuery.destination;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w02 = propertySearchQuery.sort;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w03 = propertySearchQuery.pagination;
        }
        AbstractC46506w0 abstractC46506w04 = abstractC46506w03;
        DestinationInput destinationInput2 = destinationInput;
        return propertySearchQuery.copy(contextInput, abstractC46506w0, destinationInput2, abstractC46506w02, abstractC46506w04);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(PropertySearchQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<PropertyDateRangeInput> component2() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DestinationInput getDestination() {
        return this.destination;
    }

    @NotNull
    public final AbstractC46506w0<PropertySort> component4() {
        return this.sort;
    }

    @NotNull
    public final AbstractC46506w0<PaginationInput> component5() {
        return this.pagination;
    }

    @NotNull
    public final PropertySearchQuery copy(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertyDateRangeInput> dateRange, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<? extends PropertySort> sort, @NotNull AbstractC46506w0<PaginationInput> pagination) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        return new PropertySearchQuery(context, dateRange, destination, sort, pagination);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySearchQuery)) {
            return false;
        }
        PropertySearchQuery propertySearchQuery = (PropertySearchQuery) other;
        return Intrinsics.m123810e(this.context, propertySearchQuery.context) && Intrinsics.m123810e(this.dateRange, propertySearchQuery.dateRange) && Intrinsics.m123810e(this.destination, propertySearchQuery.destination) && Intrinsics.m123810e(this.sort, propertySearchQuery.sort) && Intrinsics.m123810e(this.pagination, propertySearchQuery.pagination);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<PropertyDateRangeInput> getDateRange() {
        return this.dateRange;
    }

    @NotNull
    public final DestinationInput getDestination() {
        return this.destination;
    }

    @NotNull
    public final AbstractC46506w0<PaginationInput> getPagination() {
        return this.pagination;
    }

    @NotNull
    public final AbstractC46506w0<PropertySort> getSort() {
        return this.sort;
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.dateRange.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.sort.hashCode()) * 31) + this.pagination.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(PropertySearchQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertySearchQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertySearchQuery(context=" + this.context + ", dateRange=" + this.dateRange + ", destination=" + this.destination + ", sort=" + this.sort + ", pagination=" + this.pagination + ")";
    }

    public /* synthetic */ PropertySearchQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, destinationInput, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
