package k70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l70.C43204a;
import l70.C43206c;
import m70.TripsUIBookingSummaryFailureResponse;
import m70.TripsUIBookingSummarySuccessResponse;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.TripViewIdInput;
import md0.v33;
import o70.C57034a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: AndroidSharedUI_TripBookingSummaryQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003),'B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b'\u0010/¨\u00061"}, m122960d2 = {"Lk70/a;", "Lma/y0;", "Lk70/a$b;", "Lmd0/cs3;", "primaryId", "Lma/w0;", "secondaryId", "Lmd0/u40;", "context", "<init>", "(Lmd0/cs3;Lma/w0;Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/cs3;", "b", "()Lmd0/cs3;", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "Lmd0/u40;", "()Lmd0/u40;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k70.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AndroidSharedUI_TripBookingSummaryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f150080e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripViewIdInput primaryId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripViewIdInput> secondaryId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: AndroidSharedUI_TripBookingSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lk70/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k70.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m115985a() {
            return "query AndroidSharedUI_TripBookingSummaryQuery($primaryId: TripViewIdInput!, $secondaryId: TripViewIdInput, $context: ContextInput!) { tripBookingSummary(primaryId: $primaryId, secondaryId: $secondaryId, context: $context) { __typename ...tripsUIBookingSummarySuccessResponse ...tripsUIBookingSummaryFailureResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsBookingInformationFragment on TripsBookingInformation { bookingInfoLabel value accessibilityLabel: customerSupportAccessibility }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICopyActionFragment on TripsUICopyAction { toast { __typename ...tripsUIToast } analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } text }  fragment tripsUICopyTextButtonFragment on TripsUICopyTextButton { button { __typename ...tripsUITertiaryButton } action { __typename ...tripsUICopyActionFragment } }  fragment bookingSummaryInformationFragment on BookingSummaryInformation { bookingInformation { __typename ...tripsBookingInformationFragment } copyTextButton { __typename ...tripsUICopyTextButtonFragment } }  fragment tripsUITextAvatar on TripsUITextAvatar { text }  fragment tripsUIAvatar on TripsUIAvatar { __typename ...tripsUITextAvatar }  fragment tripsUIBookedByInfoFragment on TripsUIBookedByInfo { graphic { __typename ...tripsUIAvatar } primary secondaries }  fragment tripsVAInitAction on TripsVAInitAction { text applicationName analytics { __typename ...uisPrimeClientSideAnalytics } clientOverrides { __typename conversationProperties { __typename launchPoint skipWelcome } enableAutoOpenChatWidget enableProactiveConversation intentArguments { __typename id value } subscribedEvents } accessibilityVA: accessibility clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment coordinatesFragment on Coordinates { latitude longitude }  fragment tripsUIMapDataFragment on TripsUIMapData { center { __typename ...coordinatesFragment } zoom }  fragment tripsUIMapDirectionsActionFragment on TripsUIMapDirectionsAction { mapAnalytics: analytics { __typename ...clientSideAnalytics } url data { __typename ...tripsUIMapDataFragment } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment tripsUIOpenMenuItemFragment on TripsUIOpenMenuItem { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } action { __typename ...tripsVAInitAction ...uiLinkAction } }  fragment tripsUIOpenMenuFragment on TripsUIOpenMenuAction { menu { __typename ...tripsUIMenu } items { __typename ...tripsUIOpenMenuItemFragment } openMenuAnalytics: analytics { __typename ...clientSideAnalytics } }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIBookingSummaryActionCardFragment on TripsUIBookingSummaryActionCard { primary graphic { __typename ...icon } action { __typename ...tripsVAInitAction ...uiLinkAction ...tripsUIMapDirectionsActionFragment ...tripsUIOpenMenuFragment ...tripsUiLinkAction } accessibility }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment tripsUITravelDetailFragment on TripsUITravelDetail { initialTravelDetail { __typename ...EGDSStylizedTextFragment } icon { __typename ...icon } finalTravelDetail { __typename ...EGDSStylizedTextFragment } }  fragment tripsUIOpenSheetActionFragment on TripsUIOpenSheetAction { primary secondaries accessibility impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } openSheetAnalytics: analytics { __typename ...clientSideAnalytics } }  fragment tripsUIBookingSummaryCTAFragment on TripsUIBookingSummaryCTA { button { __typename ...tripsUIButton } action { __typename ...uiLinkAction ...tripsUIOpenSheetActionFragment ...tripsUIOpenMenuFragment } }  fragment tripsUIBookingSummaryContentFragment on TripsUIBookingSummaryContent { primary secondaries { text accessibility } additionalInformation { text accessibility } bookingSummaryInformation { __typename ...bookingSummaryInformationFragment } bookedByInfo { __typename ...tripsUIBookedByInfoFragment } actionCards { __typename ...tripsUIBookingSummaryActionCardFragment } bookingElements { __typename ...tripsUITravelDetailFragment } bookingSummaryCTAs { __typename ...tripsUIBookingSummaryCTAFragment } }  fragment TripsUIDivider on TripsUIDivider { style placement }  fragment tripsUIBookingSummarySuccessResponse on TripsUIBookingSummarySuccessResponse { heading badge { __typename ...egdsStandardBadge } content { __typename ...tripsUIBookingSummaryContentFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } clickstreamImpressionAnalytics { __typename ...tripsUIClickstreamAnalytics } divider { __typename ...TripsUIDivider } accessibility }  fragment tripsUIRefreshAction on TripsUIRefreshAction { accessibility analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } primary }  fragment tripsUIBookingSummaryFailureResponse on TripsUIBookingSummaryFailureResponse { text refreshButton { __typename ...tripsUIRefreshAction } divider { __typename ...TripsUIDivider } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } accessibility }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidSharedUI_TripBookingSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lk70/a$b;", "Lma/y0$a;", "Lk70/a$c;", "tripBookingSummary", "<init>", "(Lk70/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lk70/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lk70/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k70.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripBookingSummary tripBookingSummary;

        public Data(@NotNull TripBookingSummary tripBookingSummary) {
            Intrinsics.checkNotNullParameter(tripBookingSummary, "tripBookingSummary");
            this.tripBookingSummary = tripBookingSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripBookingSummary getTripBookingSummary() {
            return this.tripBookingSummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripBookingSummary, ((Data) other).tripBookingSummary);
        }

        public int hashCode() {
            return this.tripBookingSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripBookingSummary=" + this.tripBookingSummary + ")";
        }
    }

    /* compiled from: AndroidSharedUI_TripBookingSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lk70/a$c;", "", "", "__typename", "Lm70/f0;", "tripsUIBookingSummarySuccessResponse", "Lm70/a0;", "tripsUIBookingSummaryFailureResponse", "<init>", "(Ljava/lang/String;Lm70/f0;Lm70/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lm70/f0;", "()Lm70/f0;", "Lm70/a0;", "()Lm70/a0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k70.a$c, reason: from toString */
    public static final /* data */ class TripBookingSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIBookingSummarySuccessResponse tripsUIBookingSummarySuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIBookingSummaryFailureResponse tripsUIBookingSummaryFailureResponse;

        public TripBookingSummary(@NotNull String __typename, TripsUIBookingSummarySuccessResponse tripsUIBookingSummarySuccessResponse, TripsUIBookingSummaryFailureResponse tripsUIBookingSummaryFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIBookingSummarySuccessResponse = tripsUIBookingSummarySuccessResponse;
            this.tripsUIBookingSummaryFailureResponse = tripsUIBookingSummaryFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIBookingSummaryFailureResponse getTripsUIBookingSummaryFailureResponse() {
            return this.tripsUIBookingSummaryFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIBookingSummarySuccessResponse getTripsUIBookingSummarySuccessResponse() {
            return this.tripsUIBookingSummarySuccessResponse;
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
            if (!(other instanceof TripBookingSummary)) {
                return false;
            }
            TripBookingSummary tripBookingSummary = (TripBookingSummary) other;
            return Intrinsics.m123810e(this.__typename, tripBookingSummary.__typename) && Intrinsics.m123810e(this.tripsUIBookingSummarySuccessResponse, tripBookingSummary.tripsUIBookingSummarySuccessResponse) && Intrinsics.m123810e(this.tripsUIBookingSummaryFailureResponse, tripBookingSummary.tripsUIBookingSummaryFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIBookingSummarySuccessResponse tripsUIBookingSummarySuccessResponse = this.tripsUIBookingSummarySuccessResponse;
            int iHashCode2 = (iHashCode + (tripsUIBookingSummarySuccessResponse == null ? 0 : tripsUIBookingSummarySuccessResponse.hashCode())) * 31;
            TripsUIBookingSummaryFailureResponse tripsUIBookingSummaryFailureResponse = this.tripsUIBookingSummaryFailureResponse;
            return iHashCode2 + (tripsUIBookingSummaryFailureResponse != null ? tripsUIBookingSummaryFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripBookingSummary(__typename=" + this.__typename + ", tripsUIBookingSummarySuccessResponse=" + this.tripsUIBookingSummarySuccessResponse + ", tripsUIBookingSummaryFailureResponse=" + this.tripsUIBookingSummaryFailureResponse + ")";
        }
    }

    public AndroidSharedUI_TripBookingSummaryQuery(@NotNull TripViewIdInput primaryId, @NotNull AbstractC46506w0<TripViewIdInput> secondaryId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(secondaryId, "secondaryId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.primaryId = primaryId;
        this.secondaryId = secondaryId;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C43204a.f172725a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripViewIdInput getPrimaryId() {
        return this.primaryId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TripViewIdInput> m115984c() {
        return this.secondaryId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m115985a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidSharedUI_TripBookingSummaryQuery)) {
            return false;
        }
        AndroidSharedUI_TripBookingSummaryQuery androidSharedUI_TripBookingSummaryQuery = (AndroidSharedUI_TripBookingSummaryQuery) other;
        return Intrinsics.m123810e(this.primaryId, androidSharedUI_TripBookingSummaryQuery.primaryId) && Intrinsics.m123810e(this.secondaryId, androidSharedUI_TripBookingSummaryQuery.secondaryId) && Intrinsics.m123810e(this.context, androidSharedUI_TripBookingSummaryQuery.context);
    }

    public int hashCode() {
        return (((this.primaryId.hashCode() * 31) + this.secondaryId.hashCode()) * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "84f2f08060b5ebb9e716b374a79d9870249f838f6bf97f2cfde02af6222f4069";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AndroidSharedUI_TripBookingSummaryQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C57034a.f226041a.m177850a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C43206c.f172731a.m136378a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidSharedUI_TripBookingSummaryQuery(primaryId=" + this.primaryId + ", secondaryId=" + this.secondaryId + ", context=" + this.context + ")";
    }
}
