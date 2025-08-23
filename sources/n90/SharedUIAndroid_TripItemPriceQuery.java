package n90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import o90.C57191a;
import o90.C57193c;
import org.jetbrains.annotations.NotNull;
import p90.TripItemPriceResponse;
import qa.InterfaceC62145g;
import r90.C63882a;

/* compiled from: SharedUIAndroid_TripItemPriceQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003')$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006*"}, m122960d2 = {"Ln90/a;", "Lma/y0;", "Ln90/a$b;", "Lmd0/u40;", "context", "", "itemId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n90.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripItemPriceQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f215914d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* compiled from: SharedUIAndroid_TripItemPriceQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ln90/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n90.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m168800a() {
            return "query SharedUIAndroid_TripItemPriceQuery($context: ContextInput!, $itemId: String!) { tripItemPrice(context: $context, itemId: $itemId) { __typename ...tripItemPriceResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripItemSimplePrice on TripsUIItemSimplePrice { primary secondary leadingIcon { __typename ...icon } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment tripItemPricePrimer on TripsUIItemPricePrimer { itemId }  fragment tripsUIDatePickerAnalytics on TripsUIDatePickerAnalytics { closeAnalytics { __typename ...clientSideAnalytics } nextPageAnalytics { __typename ...clientSideAnalytics } previousPageAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } }  fragment date on Date { day month year }  fragment tripsUIUpdateTripItemDatesPrimer on TripsUIUpdateTripItemDatesPrimer { itemIds tripId }  fragment tripsUIDatePickerAttributes on TripsUIDatePickerAttributes { analytics { __typename ...tripsUIDatePickerAnalytics } buttonText daysBookableInAdvance endDate { __typename ...date } footerText itemType maxDateRange midnightBookingOffset minDateRange productId singleDateSelect startDate { __typename ...date } updateItemDatesPrimer { __typename ...tripsUIUpdateTripItemDatesPrimer } }  fragment tripsItemPriceLinkButton on TripsUIItemPriceLinkButton { accessibility analytics { __typename ...clientSideAnalytics } primary action { __typename ... on TripsUIRefreshItemPriceAction { primer { __typename ...tripItemPricePrimer } } ...tripsUIDatePickerAttributes } }  fragment tripItemUnavailablePrice on TripsUIItemUnavailablePrice { text leadingIcon { __typename ...icon } linkButton { __typename ...tripsItemPriceLinkButton } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment tripsUIGoToLodgingCheckoutAction on TripsUIGoToLodgingCheckoutAction { button { __typename ...tripsUIPrimaryButton ...tripsUITertiaryButton } naturalKey { __typename ...PropertyNaturalKey } }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIImportantInfoSheet on TripsUIImportantInfoSheet { action { __typename ...tripsUIGoToLodgingCheckoutAction } sections { content { __typename ...egdsPlainTextFragment ...egdsBulletedList } heading } toolbar { __typename ...tripsUISheetToolbar } analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIGoToLodgingCheckoutWithInfoButton on TripsUIGoToLodgingCheckoutWithInfoButton { button { __typename ...tripsUIButton } sheet { __typename ...tripsUIImportantInfoSheet } }  fragment tripsUIItemPriceAction on TripsUIItemPriceAction { __typename ...tripsUIGoToLodgingCheckoutAction ...tripsUIGoToLodgingCheckoutWithInfoButton }  fragment tripsItemLeadPrice on TripsUIItemLeadPrice { accessibility primary }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsItemStrikethroughPriceDialog on TripsUIItemStrikethroughPriceDialog { dialog { __typename ...tripsUIDialog } content closeButton { __typename ...tripsUITertiaryButton } }  fragment tripsItemStrikethroughPrice on TripsUIItemStrikethroughPrice { accessibility primary strikethroughDialog { __typename ...tripsItemStrikethroughPriceDialog } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment tripsItemEnrichedPrice on TripsUIItemEnrichedPrice { action { __typename ...tripsUIItemPriceAction } lead leadPrice { __typename ...tripsItemLeadPrice } strikethrough { __typename ...tripsItemStrikethroughPrice } secondaries availability { __typename ... on EGDSPlainText { __typename ...egdsPlainText accessibility } } }  fragment tripItemPrice on TripsUIItemPrice { __typename ... on TripsUIItemSimplePrice { __typename ...tripItemSimplePrice } ... on TripsUIItemUnavailablePrice { __typename ...tripItemUnavailablePrice } ... on TripsUIItemEnrichedPrice { __typename ...tripsItemEnrichedPrice } }  fragment tripItemPriceResponse on TripsUIItemPriceResponse { price { __typename ...tripItemPrice } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripItemPriceQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ln90/a$b;", "Lma/y0$a;", "Ln90/a$c;", "tripItemPrice", "<init>", "(Ln90/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ln90/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln90/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n90.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemPrice tripItemPrice;

        public Data(@NotNull TripItemPrice tripItemPrice) {
            Intrinsics.checkNotNullParameter(tripItemPrice, "tripItemPrice");
            this.tripItemPrice = tripItemPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemPrice getTripItemPrice() {
            return this.tripItemPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItemPrice, ((Data) other).tripItemPrice);
        }

        public int hashCode() {
            return this.tripItemPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItemPrice=" + this.tripItemPrice + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemPriceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln90/a$c;", "", "", "__typename", "Lp90/f;", "tripItemPriceResponse", "<init>", "(Ljava/lang/String;Lp90/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/f;", "()Lp90/f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n90.a$c, reason: from toString */
    public static final /* data */ class TripItemPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemPriceResponse tripItemPriceResponse;

        public TripItemPrice(@NotNull String __typename, @NotNull TripItemPriceResponse tripItemPriceResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripItemPriceResponse, "tripItemPriceResponse");
            this.__typename = __typename;
            this.tripItemPriceResponse = tripItemPriceResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemPriceResponse getTripItemPriceResponse() {
            return this.tripItemPriceResponse;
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
            if (!(other instanceof TripItemPrice)) {
                return false;
            }
            TripItemPrice tripItemPrice = (TripItemPrice) other;
            return Intrinsics.m123810e(this.__typename, tripItemPrice.__typename) && Intrinsics.m123810e(this.tripItemPriceResponse, tripItemPrice.tripItemPriceResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripItemPriceResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripItemPrice(__typename=" + this.__typename + ", tripItemPriceResponse=" + this.tripItemPriceResponse + ")";
        }
    }

    public SharedUIAndroid_TripItemPriceQuery(@NotNull ContextInput context, @NotNull String itemId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.context = context;
        this.itemId = itemId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C57191a.f226786a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m168800a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripItemPriceQuery)) {
            return false;
        }
        SharedUIAndroid_TripItemPriceQuery sharedUIAndroid_TripItemPriceQuery = (SharedUIAndroid_TripItemPriceQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripItemPriceQuery.context) && Intrinsics.m123810e(this.itemId, sharedUIAndroid_TripItemPriceQuery.itemId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.itemId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "9927fcff819f641dbbe5837e0718796f0ed426e3581a8b41bb87a36b95cc24e9";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripItemPriceQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C63882a.f254717a.m198698a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C57193c.f226792a.m178322a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripItemPriceQuery(context=" + this.context + ", itemId=" + this.itemId + ")";
    }
}
