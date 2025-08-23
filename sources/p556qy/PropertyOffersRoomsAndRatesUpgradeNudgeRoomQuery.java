package p556qy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.ProductIdentifierInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p497oy.UpgradeNudgeRoomFragment;
import p588ry.C66810p1;
import p588ry.C66824s1;
import qa.InterfaceC62145g;
import uy.C76799k;

/* compiled from: PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00045982B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u001f2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b8\u00107R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010\u0018R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b;\u00107R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00058\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b<\u00107R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00058\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b=\u00107R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00058\u0006¢\u0006\f\n\u0004\b>\u00106\u001a\u0004\b>\u00107R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00058\u0006¢\u0006\f\n\u0004\b?\u00106\u001a\u0004\b?\u00107¨\u0006A"}, m122960d2 = {"Lqy/k;", "Lma/y0;", "Lqy/k$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/q13;", "marketing", "Lmd0/jx2;", "productIdentifier", "", "propertyId", "referrer", "Lmd0/w23;", "searchCriteria", "Lmd0/t83;", "searchOffer", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.k, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery implements InterfaceC46510y0<Data> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: k */
    public static final int f252842k = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyMarketingInfoInput> marketing;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ProductIdentifierInput> productIdentifier;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SearchOfferInput> searchOffer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> travelAdTrackingInfo;

    /* compiled from: PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/k$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197314a() {
            return "query PropertyOffersRoomsAndRatesUpgradeNudgeRoom($context: ContextInput!, $marketing: PropertyMarketingInfoInput, $productIdentifier: ProductIdentifierInput, $propertyId: String!, $referrer: String, $searchCriteria: PropertySearchCriteriaInput, $searchOffer: SearchOfferInput, $shoppingContext: ShoppingContextInput, $travelAdTrackingInfo: PropertyTravelAdTrackingInfoInput) { propertyOffers(context: $context, marketing: $marketing, productIdentifier: $productIdentifier, propertyId: $propertyId, referrer: $referrer, searchCriteria: $searchCriteria, searchOffer: $searchOffer, shoppingContext: $shoppingContext, travelAdTrackingInfo: $travelAdTrackingInfo) { experimentalUpgradeNudgeRoom { __typename ...UpgradeNudgeRoomFragment } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogToolbar on LodgingDialogToolbar { icon { __typename ...icon } title clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogTriggerMessage on LodgingDialogTriggerMessage { clientSideAnalytics { __typename ...clientSideAnalytics } icon { __typename ...icon } theme value secondaryValue accessibilityLabel }  fragment lodgingPlainDialog on LodgingPlainDialog { content primaryUIButton { __typename ...uiPrimaryButton } secondaryUIButton { __typename ...uiSecondaryButton } tertiaryUIButton { __typename ...uITertiaryButton } title toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment propertyInfoItem on PropertyInfoItem { text moreInfo icon { __typename ...icon } graphic { __typename ...icon ...mark } moreInfoDialog { __typename ...lodgingPlainDialog } theme }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment lodgingHeader on LodgingHeader { icon { __typename ...icon } badge { __typename ...badge } egdsStandardBadge { __typename ...egdsStandardBadge } text subText }  fragment UpgradeNudgeRoomDeltaFragment on PropertyPriceOption { formattedDisplayPrice }  fragment UpgradePriceFragment on PropertyPrice { displayMessages { lineItems { __typename ... on LodgingEnrichedMessage { actions { __typename ... on ShoppingActionTrigger { accessibility actionId triggerType } } value state } } } }  fragment lodgingButton on LodgingButton { analytics { __typename ...clientSideAnalytics } text }  fragment propertyGalleryImage on Image { aspectRatio description url id thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment propertyImageGallery on PropertyImageGallery { gallery: images { trackingId imageId image { __typename ...propertyGalleryImage } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } onClickAction { __typename ... on PropertyImageDetailDialogAction { trigger { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } } } } } }  fragment UpgradeNudgeRoomFragment on UpgradeNudgeRoom { features { __typename ...propertyInfoItem } footerText { text impressionAnalytics { __typename ...clientSideIncludeUISPrimeAnalytics } } header { __typename ...lodgingHeader } impressionAnalytics nudgeRoomDelta { __typename ...UpgradeNudgeRoomDeltaFragment } nudgeRoomId parentRoomId price { __typename ...UpgradePriceFragment } lodgingButton { __typename ...lodgingButton } title unitGallery { __typename ...propertyImageGallery } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqy/k$b;", "Lma/y0$a;", "Lqy/k$d;", "propertyOffers", "<init>", "(Lqy/k$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/k$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/k$d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.k$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PropertyOffers propertyOffers;

        public Data(PropertyOffers propertyOffers) {
            this.propertyOffers = propertyOffers;
        }

        /* renamed from: a, reason: from getter */
        public final PropertyOffers getPropertyOffers() {
            return this.propertyOffers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertyOffers, ((Data) other).propertyOffers);
        }

        public int hashCode() {
            PropertyOffers propertyOffers = this.propertyOffers;
            if (propertyOffers == null) {
                return 0;
            }
            return propertyOffers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertyOffers=" + this.propertyOffers + ")";
        }
    }

    /* compiled from: PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/k$c;", "", "", "__typename", "Loy/bg;", "upgradeNudgeRoomFragment", "<init>", "(Ljava/lang/String;Loy/bg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/bg;", "()Loy/bg;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.k$c, reason: from toString */
    public static final /* data */ class ExperimentalUpgradeNudgeRoom {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpgradeNudgeRoomFragment upgradeNudgeRoomFragment;

        public ExperimentalUpgradeNudgeRoom(@NotNull String __typename, @NotNull UpgradeNudgeRoomFragment upgradeNudgeRoomFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(upgradeNudgeRoomFragment, "upgradeNudgeRoomFragment");
            this.__typename = __typename;
            this.upgradeNudgeRoomFragment = upgradeNudgeRoomFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpgradeNudgeRoomFragment getUpgradeNudgeRoomFragment() {
            return this.upgradeNudgeRoomFragment;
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
            if (!(other instanceof ExperimentalUpgradeNudgeRoom)) {
                return false;
            }
            ExperimentalUpgradeNudgeRoom experimentalUpgradeNudgeRoom = (ExperimentalUpgradeNudgeRoom) other;
            return Intrinsics.m123810e(this.__typename, experimentalUpgradeNudgeRoom.__typename) && Intrinsics.m123810e(this.upgradeNudgeRoomFragment, experimentalUpgradeNudgeRoom.upgradeNudgeRoomFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.upgradeNudgeRoomFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExperimentalUpgradeNudgeRoom(__typename=" + this.__typename + ", upgradeNudgeRoomFragment=" + this.upgradeNudgeRoomFragment + ")";
        }
    }

    /* compiled from: PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lqy/k$d;", "", "Lqy/k$c;", "experimentalUpgradeNudgeRoom", "<init>", "(Lqy/k$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqy/k$c;", "()Lqy/k$c;", "getExperimentalUpgradeNudgeRoom$annotations", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.k$d, reason: from toString */
    public static final /* data */ class PropertyOffers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ExperimentalUpgradeNudgeRoom experimentalUpgradeNudgeRoom;

        public PropertyOffers(ExperimentalUpgradeNudgeRoom experimentalUpgradeNudgeRoom) {
            this.experimentalUpgradeNudgeRoom = experimentalUpgradeNudgeRoom;
        }

        /* renamed from: a, reason: from getter */
        public final ExperimentalUpgradeNudgeRoom getExperimentalUpgradeNudgeRoom() {
            return this.experimentalUpgradeNudgeRoom;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyOffers) && Intrinsics.m123810e(this.experimentalUpgradeNudgeRoom, ((PropertyOffers) other).experimentalUpgradeNudgeRoom);
        }

        public int hashCode() {
            ExperimentalUpgradeNudgeRoom experimentalUpgradeNudgeRoom = this.experimentalUpgradeNudgeRoom;
            if (experimentalUpgradeNudgeRoom == null) {
                return 0;
            }
            return experimentalUpgradeNudgeRoom.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyOffers(experimentalUpgradeNudgeRoom=" + this.experimentalUpgradeNudgeRoom + ")";
        }
    }

    public PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertyMarketingInfoInput> marketing, @NotNull AbstractC46506w0<ProductIdentifierInput> productIdentifier, @NotNull String propertyId, @NotNull AbstractC46506w0<String> referrer, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull AbstractC46506w0<SearchOfferInput> searchOffer, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<PropertyTravelAdTrackingInfoInput> travelAdTrackingInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(marketing, "marketing");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(referrer, "referrer");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(searchOffer, "searchOffer");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(travelAdTrackingInfo, "travelAdTrackingInfo");
        this.context = context;
        this.marketing = marketing;
        this.productIdentifier = productIdentifier;
        this.propertyId = propertyId;
        this.referrer = referrer;
        this.searchCriteria = searchCriteria;
        this.searchOffer = searchOffer;
        this.shoppingContext = shoppingContext;
        this.travelAdTrackingInfo = travelAdTrackingInfo;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C66810p1.f267596a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PropertyMarketingInfoInput> m197306b() {
        return this.marketing;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ProductIdentifierInput> m197307c() {
        return this.productIdentifier;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197314a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m197309e() {
        return this.referrer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery)) {
            return false;
        }
        PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery = (PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery) other;
        return Intrinsics.m123810e(this.context, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.context) && Intrinsics.m123810e(this.marketing, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.marketing) && Intrinsics.m123810e(this.productIdentifier, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.productIdentifier) && Intrinsics.m123810e(this.propertyId, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.propertyId) && Intrinsics.m123810e(this.referrer, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.referrer) && Intrinsics.m123810e(this.searchCriteria, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.searchCriteria) && Intrinsics.m123810e(this.searchOffer, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.searchOffer) && Intrinsics.m123810e(this.shoppingContext, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.shoppingContext) && Intrinsics.m123810e(this.travelAdTrackingInfo, propertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.travelAdTrackingInfo);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m197310f() {
        return this.searchCriteria;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<SearchOfferInput> m197311g() {
        return this.searchOffer;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<ShoppingContextInput> m197312h() {
        return this.shoppingContext;
    }

    public int hashCode() {
        return (((((((((((((((this.context.hashCode() * 31) + this.marketing.hashCode()) * 31) + this.productIdentifier.hashCode()) * 31) + this.propertyId.hashCode()) * 31) + this.referrer.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.searchOffer.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.travelAdTrackingInfo.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> m197313i() {
        return this.travelAdTrackingInfo;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b95e2bef1ad8d0143d7bac47a4c5c363d4c05e3b02429f9f2fb2da5be6a1030f";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertyOffersRoomsAndRatesUpgradeNudgeRoom";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76799k.f311599a.m240597a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66824s1.f267636a.m209540a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery(context=" + this.context + ", marketing=" + this.marketing + ", productIdentifier=" + this.productIdentifier + ", propertyId=" + this.propertyId + ", referrer=" + this.referrer + ", searchCriteria=" + this.searchCriteria + ", searchOffer=" + this.searchOffer + ", shoppingContext=" + this.shoppingContext + ", travelAdTrackingInfo=" + this.travelAdTrackingInfo + ")";
    }
}
