package rc0;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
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
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import sc0.C68199a;
import sc0.C68201c;
import sy.PropertySaveTripItem;
import tc0.C72087a;

/* compiled from: SharedUIAndroid_ShoppingSaveTripItemQuery.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003,.)B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010\u000fR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b1\u00100¨\u00063"}, m122960d2 = {"Lrc0/a;", "Lma/y0;", "Lrc0/a$b;", "Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rc0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_ShoppingSaveTripItemQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f255370f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: SharedUIAndroid_ShoppingSaveTripItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrc0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rc0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m199169a() {
            return "query SharedUIAndroid_ShoppingSaveTripItem($context: ContextInput!, $propertyId: String!, $searchCriteria: PropertySearchCriteriaInput, $shoppingContext: ShoppingContextInput) { propertyInfo(context: $context, searchCriteria: $searchCriteria, propertyId: $propertyId, shoppingContext: $shoppingContext) { __typename ...propertySaveTripItem } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment propertySaveTripItem on PropertyInfo { saveTripItem(searchCriteria: $searchCriteria) { __typename ...tripsSaveItem } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_ShoppingSaveTripItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrc0/a$b;", "Lma/y0$a;", "Lrc0/a$c;", "propertyInfo", "<init>", "(Lrc0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrc0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrc0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rc0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfo propertyInfo;

        public Data(@NotNull PropertyInfo propertyInfo) {
            Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
            this.propertyInfo = propertyInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyInfo getPropertyInfo() {
            return this.propertyInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertyInfo, ((Data) other).propertyInfo);
        }

        public int hashCode() {
            return this.propertyInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertyInfo=" + this.propertyInfo + ")";
        }
    }

    /* compiled from: SharedUIAndroid_ShoppingSaveTripItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrc0/a$c;", "", "", "__typename", "Lsy/wn;", "propertySaveTripItem", "<init>", "(Ljava/lang/String;Lsy/wn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/wn;", "()Lsy/wn;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rc0.a$c, reason: from toString */
    public static final /* data */ class PropertyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySaveTripItem propertySaveTripItem;

        public PropertyInfo(@NotNull String __typename, @NotNull PropertySaveTripItem propertySaveTripItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertySaveTripItem, "propertySaveTripItem");
            this.__typename = __typename;
            this.propertySaveTripItem = propertySaveTripItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySaveTripItem getPropertySaveTripItem() {
            return this.propertySaveTripItem;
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
            if (!(other instanceof PropertyInfo)) {
                return false;
            }
            PropertyInfo propertyInfo = (PropertyInfo) other;
            return Intrinsics.m123810e(this.__typename, propertyInfo.__typename) && Intrinsics.m123810e(this.propertySaveTripItem, propertyInfo.propertySaveTripItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertySaveTripItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyInfo(__typename=" + this.__typename + ", propertySaveTripItem=" + this.propertySaveTripItem + ")";
        }
    }

    public SharedUIAndroid_ShoppingSaveTripItemQuery(@NotNull ContextInput context, @NotNull String propertyId, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.context = context;
        this.propertyId = propertyId;
        this.searchCriteria = searchCriteria;
        this.shoppingContext = shoppingContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C68199a.f272880a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m199167c() {
        return this.searchCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m199168d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m199169a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_ShoppingSaveTripItemQuery)) {
            return false;
        }
        SharedUIAndroid_ShoppingSaveTripItemQuery sharedUIAndroid_ShoppingSaveTripItemQuery = (SharedUIAndroid_ShoppingSaveTripItemQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_ShoppingSaveTripItemQuery.context) && Intrinsics.m123810e(this.propertyId, sharedUIAndroid_ShoppingSaveTripItemQuery.propertyId) && Intrinsics.m123810e(this.searchCriteria, sharedUIAndroid_ShoppingSaveTripItemQuery.searchCriteria) && Intrinsics.m123810e(this.shoppingContext, sharedUIAndroid_ShoppingSaveTripItemQuery.shoppingContext);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.propertyId.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f841b73794f61d0f5db58219658ecf0365c98691efeae342a7ddd007e72ac579";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_ShoppingSaveTripItem";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C72087a.f288987a.m224947a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68201c.f272886a.m214012a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_ShoppingSaveTripItemQuery(context=" + this.context + ", propertyId=" + this.propertyId + ", searchCriteria=" + this.searchCriteria + ", shoppingContext=" + this.shoppingContext + ")";
    }
}
