package ra0;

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
import sa0.C68120a;
import sa0.C68122c;
import ta0.TripsUIManageParticipantsResponse;
import va0.C77510a;

/* compiled from: SharedUIAndroid_TripManageParticipantsQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003&)$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(¨\u0006*"}, m122960d2 = {"Lra0/a;", "Lma/y0;", "Lra0/a$b;", "", "tripId", "Lmd0/u40;", "context", "<init>", "(Ljava/lang/String;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ra0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripManageParticipantsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f254826d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: SharedUIAndroid_TripManageParticipantsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lra0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ra0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m198782a() {
            return "query SharedUIAndroid_TripManageParticipantsQuery($tripId: String!, $context: ContextInput!) { tripManageParticipants(tripId: $tripId, context: $context) { __typename ...tripsUIManageParticipantsResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment tripsUIOpenInviteToTripShareSheetButton on TripsUIOpenInviteToTripShareSheetButton { button { __typename ...tripsUITertiaryButton } image { __typename ...image } link { __typename ...httpURI } messages tripName }  fragment tripsUIInviteToTripSheetPrimer on TripsUIInviteToTripSheetPrimer { tripId }  fragment tripsUIOpenInviteToTripSheetButton on TripsUIOpenInviteToTripSheetButton { button { __typename ...tripsUITertiaryButton } primer { __typename ...tripsUIInviteToTripSheetPrimer } }  fragment tripsUIInviteToTripButton on TripsUIInviteToTripButton { __typename ...tripsUIOpenInviteToTripShareSheetButton ...tripsUIOpenInviteToTripSheetButton }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment tripsUITextAvatar on TripsUITextAvatar { text }  fragment tripsUIAvatar on TripsUIAvatar { __typename ...tripsUITextAvatar }  fragment tripsUIParticipantAvatar on TripsUIParticipantAvatar { action { __typename ...UILinkActionFragment } avatarGroup { __typename ...tripsUIAvatar } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment tripsUIIconAvatarGroupItem on TripsUIIconAvatarGroupItem { icon { __typename ...iconFragment } }  fragment tripsUIImageAvatarGroupItem on TripsUIImageAvatarGroupItem { image { __typename ...image } }  fragment tripsUITextAvatarGroupItem on TripsUITextAvatarGroupItem { text }  fragment tripsUIAvatarGroupItem on TripsUIAvatarGroupItem { __typename ...tripsUIIconAvatarGroupItem ...tripsUIImageAvatarGroupItem ...tripsUITextAvatarGroupItem }  fragment tripsUIAvatarGroup on TripsUIAvatarGroup { items { __typename ...tripsUIAvatarGroupItem } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIManageParticipantPrimer on TripsUIManageParticipantPrimer { operationType tripId userId }  fragment tripsUILeaveTripButton on TripsUILeaveTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIManageParticipantPrimer } }  fragment tripsUIRemoveParticipantButton on TripsUIRemoveParticipantButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIManageParticipantPrimer } }  fragment tripsUIManagePendingInvitePrimer on TripsUIManagePendingInvitePrimer { emailId tripId }  fragment tripsUIRemovePendingInviteButton on TripsUIRemovePendingInviteButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIManagePendingInvitePrimer } }  fragment tripsUIManageParticipantConfirmationDialogFooterButton on TripsUIManageParticipantConfirmationDialogFooterButton { __typename ...tripsUICloseDialogButton ...tripsUILeaveTripButton ...tripsUIRemoveParticipantButton ...tripsUIRemovePendingInviteButton }  fragment tripsUIManageParticipantConfirmationDialogFooter on TripsUIManageParticipantConfirmationDialogFooter { buttons { __typename ...tripsUIManageParticipantConfirmationDialogFooterButton } layout }  fragment tripsUIManageParticipantConfirmationDialog on TripsUIManageParticipantConfirmationDialog { content dialog { __typename ...tripsUIDialog } footer { __typename ...tripsUIManageParticipantConfirmationDialogFooter } primary }  fragment tripsUIManageParticipantButton on TripsUIManageParticipantButton { button { __typename ...tripsUIButton } dialog { __typename ...tripsUIManageParticipantConfirmationDialog } }  fragment tripsUIManageParticipantsSheetSectionItem on TripsUIManageParticipantsSheetSectionItem { avatar { __typename ...tripsUITextAvatar } manageParticipantButton { __typename ...tripsUIManageParticipantButton } text }  fragment tripsUIManageParticipantsSheetSection on TripsUIManageParticipantsSheetSection { content items { __typename ...tripsUIManageParticipantsSheetSectionItem } }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIManageParticipantsSheetToolbar on TripsUIManageParticipantsSheetToolbar { toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUIManageParticipantsSheet on TripsUIManageParticipantsSheet { heading sections { __typename ...tripsUIManageParticipantsSheetSection } subHeading toolbar { __typename ...tripsUIManageParticipantsSheetToolbar } }  fragment tripsUIOpenManageParticipantsSheetAction on TripsUIOpenManageParticipantsSheetAction { accessibility analytics { __typename ...clientSideAnalytics } sheet { __typename ...tripsUIManageParticipantsSheet } }  fragment tripsUIParticipantsAvatarGroup on TripsUIParticipantsAvatarGroup { action { __typename ...uiLinkAction } avatarGroup { __typename ...tripsUIAvatarGroup } manageParticipantsAction { __typename ...tripsUIOpenManageParticipantsSheetAction } }  fragment tripsUIParticipantsAvatars on TripsUIParticipantAvatars { __typename ...tripsUIParticipantAvatar ...tripsUIParticipantsAvatarGroup }  fragment tripsUIManageParticipantsSuccessResponse on TripsUIManageParticipantsSuccessResponse { button { __typename ...tripsUIInviteToTripButton } participantAvatars { __typename ...tripsUIParticipantsAvatars } }  fragment tripsUIManageParticipantsResponse on TripsUIManageParticipantsResponse { __typename ...tripsUIManageParticipantsSuccessResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripManageParticipantsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lra0/a$b;", "Lma/y0$a;", "Lra0/a$c;", "tripManageParticipants", "<init>", "(Lra0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lra0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lra0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ra0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripManageParticipants tripManageParticipants;

        public Data(@NotNull TripManageParticipants tripManageParticipants) {
            Intrinsics.checkNotNullParameter(tripManageParticipants, "tripManageParticipants");
            this.tripManageParticipants = tripManageParticipants;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripManageParticipants getTripManageParticipants() {
            return this.tripManageParticipants;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripManageParticipants, ((Data) other).tripManageParticipants);
        }

        public int hashCode() {
            return this.tripManageParticipants.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripManageParticipants=" + this.tripManageParticipants + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripManageParticipantsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lra0/a$c;", "", "", "__typename", "Lta0/i0;", "tripsUIManageParticipantsResponse", "<init>", "(Ljava/lang/String;Lta0/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lta0/i0;", "()Lta0/i0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ra0.a$c, reason: from toString */
    public static final /* data */ class TripManageParticipants {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIManageParticipantsResponse tripsUIManageParticipantsResponse;

        public TripManageParticipants(@NotNull String __typename, @NotNull TripsUIManageParticipantsResponse tripsUIManageParticipantsResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIManageParticipantsResponse, "tripsUIManageParticipantsResponse");
            this.__typename = __typename;
            this.tripsUIManageParticipantsResponse = tripsUIManageParticipantsResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIManageParticipantsResponse getTripsUIManageParticipantsResponse() {
            return this.tripsUIManageParticipantsResponse;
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
            if (!(other instanceof TripManageParticipants)) {
                return false;
            }
            TripManageParticipants tripManageParticipants = (TripManageParticipants) other;
            return Intrinsics.m123810e(this.__typename, tripManageParticipants.__typename) && Intrinsics.m123810e(this.tripsUIManageParticipantsResponse, tripManageParticipants.tripsUIManageParticipantsResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIManageParticipantsResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripManageParticipants(__typename=" + this.__typename + ", tripsUIManageParticipantsResponse=" + this.tripsUIManageParticipantsResponse + ")";
        }
    }

    public SharedUIAndroid_TripManageParticipantsQuery(@NotNull String tripId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.tripId = tripId;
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
        return C46463b.m146340d(C68120a.f272483a, false, 1, null);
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
        return INSTANCE.m198782a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripManageParticipantsQuery)) {
            return false;
        }
        SharedUIAndroid_TripManageParticipantsQuery sharedUIAndroid_TripManageParticipantsQuery = (SharedUIAndroid_TripManageParticipantsQuery) other;
        return Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripManageParticipantsQuery.tripId) && Intrinsics.m123810e(this.context, sharedUIAndroid_TripManageParticipantsQuery.context);
    }

    public int hashCode() {
        return (this.tripId.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "859f989f813296678cf74a22478e19f4a915567f548234c4195ff089b57cfbce";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripManageParticipantsQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C77510a.f316031a.m243236a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68122c.f272489a.m213820a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripManageParticipantsQuery(tripId=" + this.tripId + ", context=" + this.context + ")";
    }
}
