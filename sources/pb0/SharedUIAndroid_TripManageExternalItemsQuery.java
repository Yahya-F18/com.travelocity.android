package pb0;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import qb0.C62180a;
import qb0.C62182c;
import rb0.ManageExternalItemsResponse;
import tb0.C72053a;

/* compiled from: SharedUIAndroid_TripManageExternalItemsQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003')$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006*"}, m122960d2 = {"Lpb0/a;", "Lma/y0;", "Lpb0/a$b;", "Lmd0/u40;", "context", "", "tripId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pb0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripManageExternalItemsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f237801d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* compiled from: SharedUIAndroid_TripManageExternalItemsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lpb0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pb0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m187031a() {
            return "query SharedUIAndroid_TripManageExternalItemsQuery($context: ContextInput!, $tripId: String!) { tripManageExternalItems(context: $context, tripId: $tripId) { __typename ...manageExternalItemsResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment manageExternalItemsEntryPointGraphic on TripsUIManageExternalItemsEntryPointGraphic { __typename ...icon }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment cardButton on TripsUICardButton { primary leadingGraphic { __typename ...UIGraphicFragment } trailingIcon { __typename ...icon } }  fragment connectExternalMailboxPrimer on TripsUIConnectExternalMailboxPrimer { mailboxType redirectUri { __typename ...httpURI } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment linkEmailCardButton on TripsUILinkEmailCardButton { button { __typename ...cardButton } primer { __typename ...connectExternalMailboxPrimer } errorToast { __typename ...tripsUIToast } }  fragment manageExternalItemsEntryPointLinkEmailAction on TripsUIManageExternalItemsEntryPointLinkEmailAction { mailboxSheetPrimary: primary secondaries tertiaries toolbar { __typename ...tripsUISheetToolbar } analytics { __typename ...clientSideAnalytics } emailButtons { __typename ...linkEmailCardButton } }  fragment tripsUIMessagingCard on TripsUIMessagingCard { primary secondaries icon { __typename ...UIGraphicFragment } }  fragment manageExternalItemsCheckboxCard on TripsUIManageExternalItemsCheckboxCard { accessibility actionType analytics { __typename ...clientSideAnalytics } card { __typename ...tripsUIMessagingCard } itemId state }  fragment manageExternalItemsSheetSection on TripsUIManageExternalItemsSheetSection { primary cards { __typename ...manageExternalItemsCheckboxCard } secondaries }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment saveExternalItemsPrimer on TripsUISaveExternalItemsPrimer { tripId itemIdsToAdd itemIdsToRemove }  fragment manageItemsSubmitButton on TripsUIManageItemsSubmitButton { button { __typename ...tripsUIPrimaryButton } errorToast { __typename ...tripsUIToast } primer { __typename ...saveExternalItemsPrimer } }  fragment egdsExpandoListItemFragment on EGDSExpandoListItem { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expandedLabel expanded }  fragment expandoTextList on TripsUIExpandoTextList { content expando { __typename ...egdsExpandoListItemFragment } }  fragment manageExternalItemsLearnMoreAction on TripsUIManageExternalItemsLearnMoreAction { analytics { __typename ...clientSideAnalytics } expandos { __typename ...expandoTextList } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsManageExternalItemsSheetToolbarButton on TripsUIManageExternalItemsSheetToolbarButton { button { __typename ...tripsUIButton } action { __typename ...manageExternalItemsLearnMoreAction } }  fragment manageExternalItemsEntryPointManageItemsAction on TripsUIManageExternalItemsEntryPointManageItemsAction { primary sections { __typename ...manageExternalItemsSheetSection } toolbar { __typename ...tripsUISheetToolbar } submitButton { __typename ...manageItemsSubmitButton } analytics { __typename ...clientSideAnalytics } toolbarButton { __typename ...tripsManageExternalItemsSheetToolbarButton } }  fragment illustration on Illustration { url id description egdsElementId }  fragment illustratedContent on TripsUIIllustratedContent { illustration { __typename ...illustration } primary secondaries }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment manageExternalItemsLearnMoreActionButton on TripsUIManageExternalItemsLearnMoreActionButton { button { __typename ...tripsUITertiaryButton } action { __typename ...manageExternalItemsLearnMoreAction } }  fragment manageExternalItemsLinkEmailActionButton on TripsUIManageExternalItemsLinkEmailActionButton { action { __typename ...manageExternalItemsEntryPointLinkEmailAction } button { __typename ...tripsUIPrimaryButton } }  fragment manageExternalItemsEntryPointOnboardingAction on TripsUIManageExternalItemsEntryPointOnboardingAction { analytics { __typename ...clientSideAnalytics } illustrations { __typename ...illustratedContent } learnMoreButton { __typename ...manageExternalItemsLearnMoreActionButton } linkEmailButton { __typename ...manageExternalItemsLinkEmailActionButton } primary secondaries toolbar { __typename ...tripsUISheetToolbar } }  fragment manageExternalItemsEntryPointEmptyStateAction on TripsUIManageExternalItemsEntryPointEmptyStateAction { primary secondaries toolbar { __typename ...tripsUISheetToolbar } analytics { __typename ...clientSideAnalytics } }  fragment forwardEmailSheetToolbarWrapper on TripsUIForwardEmailSheetToolbarWrapper { toolbar { __typename ...tripsUISheetToolbar } }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment manageExternalItemsForwardEmailActionCard on TripsUIManageExternalItemsForwardEmailActionCard { primary secondaries }  fragment copyTextToClipboardButton on TripsUICopyTextToClipboardButton { button { __typename ...tripsUIButton } content }  fragment manageExternalItemsForwardEmailAction on TripsUIManageExternalItemsForwardEmailAction { analytics { __typename ...clientSideAnalytics } toolbarWrapper { __typename ...forwardEmailSheetToolbarWrapper } primary badge { __typename ...egdsStandardBadge } card { __typename ...manageExternalItemsForwardEmailActionCard } copyEmailButton { __typename ...copyTextToClipboardButton } toast { __typename ...tripsUIToast } }  fragment manageExternalItemsEntryPointAction on TripsUIManageExternalItemsEntryPointAction { __typename ...manageExternalItemsEntryPointLinkEmailAction ...manageExternalItemsEntryPointManageItemsAction ...manageExternalItemsEntryPointOnboardingAction ...manageExternalItemsEntryPointEmptyStateAction ...manageExternalItemsForwardEmailAction }  fragment entryPointCardBottomSection on TripsUIManageExternalItemsEntryPointCardBottomSection { icon { __typename ...icon } text }  fragment manageExternalItemsEntryPointCard on TripsUIManageExternalItemsEntryPointCard { primary secondaries border backgroundTheme accessibility leftGraphic { __typename ...manageExternalItemsEntryPointGraphic } rightGraphic { __typename ...manageExternalItemsEntryPointGraphic } analytics { __typename ...clientSideImpressionEventAnalytics } action { __typename ...manageExternalItemsEntryPointAction } bottomSection { __typename ...entryPointCardBottomSection } }  fragment manageExternalItemsResponse on TripsUIManageExternalItemsResponse { __typename ...manageExternalItemsEntryPointCard }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripManageExternalItemsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lpb0/a$b;", "Lma/y0$a;", "Lpb0/a$c;", "tripManageExternalItems", "<init>", "(Lpb0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpb0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpb0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pb0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripManageExternalItems tripManageExternalItems;

        public Data(TripManageExternalItems tripManageExternalItems) {
            this.tripManageExternalItems = tripManageExternalItems;
        }

        /* renamed from: a, reason: from getter */
        public final TripManageExternalItems getTripManageExternalItems() {
            return this.tripManageExternalItems;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripManageExternalItems, ((Data) other).tripManageExternalItems);
        }

        public int hashCode() {
            TripManageExternalItems tripManageExternalItems = this.tripManageExternalItems;
            if (tripManageExternalItems == null) {
                return 0;
            }
            return tripManageExternalItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripManageExternalItems=" + this.tripManageExternalItems + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripManageExternalItemsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpb0/a$c;", "", "", "__typename", "Lrb0/g2;", "manageExternalItemsResponse", "<init>", "(Ljava/lang/String;Lrb0/g2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/g2;", "()Lrb0/g2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pb0.a$c, reason: from toString */
    public static final /* data */ class TripManageExternalItems {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageExternalItemsResponse manageExternalItemsResponse;

        public TripManageExternalItems(@NotNull String __typename, @NotNull ManageExternalItemsResponse manageExternalItemsResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageExternalItemsResponse, "manageExternalItemsResponse");
            this.__typename = __typename;
            this.manageExternalItemsResponse = manageExternalItemsResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageExternalItemsResponse getManageExternalItemsResponse() {
            return this.manageExternalItemsResponse;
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
            if (!(other instanceof TripManageExternalItems)) {
                return false;
            }
            TripManageExternalItems tripManageExternalItems = (TripManageExternalItems) other;
            return Intrinsics.m123810e(this.__typename, tripManageExternalItems.__typename) && Intrinsics.m123810e(this.manageExternalItemsResponse, tripManageExternalItems.manageExternalItemsResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageExternalItemsResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripManageExternalItems(__typename=" + this.__typename + ", manageExternalItemsResponse=" + this.manageExternalItemsResponse + ")";
        }
    }

    public SharedUIAndroid_TripManageExternalItemsQuery(@NotNull ContextInput context, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.context = context;
        this.tripId = tripId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C62180a.f247493a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m187031a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripManageExternalItemsQuery)) {
            return false;
        }
        SharedUIAndroid_TripManageExternalItemsQuery sharedUIAndroid_TripManageExternalItemsQuery = (SharedUIAndroid_TripManageExternalItemsQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripManageExternalItemsQuery.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripManageExternalItemsQuery.tripId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.tripId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "2f0d9be5bdce7d5f7bab80a6ceb756288aac5e6958103d067a4907161f6b7498";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripManageExternalItemsQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C72053a.f288848a.m224857a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C62182c.f247499a.m193757a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripManageExternalItemsQuery(context=" + this.context + ", tripId=" + this.tripId + ")";
    }
}
