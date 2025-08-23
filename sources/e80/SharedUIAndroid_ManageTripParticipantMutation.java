package e80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import f80.C26524d0;
import f80.C26530f0;
import g80.TripsUIManageTripParticipantResponse;
import i80.C33823j;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_ManageTripParticipantMutation.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003)+&B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b+\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b,\u0010\f¨\u0006."}, m122960d2 = {"Le80/j;", "Lma/q0;", "Le80/j$b;", "Lmd0/u40;", "context", "", "operationType", "tripId", "userId", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e80.j, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_ManageTripParticipantMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f86291f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String operationType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String userId;

    /* compiled from: SharedUIAndroid_ManageTripParticipantMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Le80/j$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m71800a() {
            return "mutation SharedUIAndroid_ManageTripParticipantMutation($context: ContextInput!, $operationType: String!, $tripId: String!, $userId: String!) { manageTripParticipant(context: $context, operationType: $operationType, tripId: $tripId, userId: $userId) { __typename ...tripsUIManageTripParticipantResponse } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUILeaveTripSuccessResponse on TripsUILeaveTripSuccessResponse { link { __typename ...httpURI } toast { __typename ...tripsUIToast } }  fragment tripsUIManageTripParticipantFailureResponse on TripsUIManageTripParticipantFailureResponse { toast { __typename ...tripsUIToast } }  fragment tripsUITextAvatar on TripsUITextAvatar { text }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIManageParticipantPrimer on TripsUIManageParticipantPrimer { operationType tripId userId }  fragment tripsUILeaveTripButton on TripsUILeaveTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIManageParticipantPrimer } }  fragment tripsUIRemoveParticipantButton on TripsUIRemoveParticipantButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIManageParticipantPrimer } }  fragment tripsUIManagePendingInvitePrimer on TripsUIManagePendingInvitePrimer { emailId tripId }  fragment tripsUIRemovePendingInviteButton on TripsUIRemovePendingInviteButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIManagePendingInvitePrimer } }  fragment tripsUIManageParticipantConfirmationDialogFooterButton on TripsUIManageParticipantConfirmationDialogFooterButton { __typename ...tripsUICloseDialogButton ...tripsUILeaveTripButton ...tripsUIRemoveParticipantButton ...tripsUIRemovePendingInviteButton }  fragment tripsUIManageParticipantConfirmationDialogFooter on TripsUIManageParticipantConfirmationDialogFooter { buttons { __typename ...tripsUIManageParticipantConfirmationDialogFooterButton } layout }  fragment tripsUIManageParticipantConfirmationDialog on TripsUIManageParticipantConfirmationDialog { content dialog { __typename ...tripsUIDialog } footer { __typename ...tripsUIManageParticipantConfirmationDialogFooter } primary }  fragment tripsUIManageParticipantButton on TripsUIManageParticipantButton { button { __typename ...tripsUIButton } dialog { __typename ...tripsUIManageParticipantConfirmationDialog } }  fragment tripsUIManageParticipantsSheetSectionItem on TripsUIManageParticipantsSheetSectionItem { avatar { __typename ...tripsUITextAvatar } manageParticipantButton { __typename ...tripsUIManageParticipantButton } text }  fragment tripsUIManageParticipantsSheetSection on TripsUIManageParticipantsSheetSection { content items { __typename ...tripsUIManageParticipantsSheetSectionItem } }  fragment tripsUIRemoveTripParticipantSuccessResponse on TripsUIRemoveTripParticipantSuccessResponse { sections { __typename ...tripsUIManageParticipantsSheetSection } toast { __typename ...tripsUIToast } }  fragment tripsUIManageTripParticipantResponse on TripsUIManageTripParticipantResponse { __typename ...tripsUILeaveTripSuccessResponse ...tripsUIManageTripParticipantFailureResponse ...tripsUIRemoveTripParticipantSuccessResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_ManageTripParticipantMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Le80/j$b;", "Lma/q0$a;", "Le80/j$c;", "manageTripParticipant", "<init>", "(Le80/j$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le80/j$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le80/j$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.j$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageTripParticipant manageTripParticipant;

        public Data(@NotNull ManageTripParticipant manageTripParticipant) {
            Intrinsics.checkNotNullParameter(manageTripParticipant, "manageTripParticipant");
            this.manageTripParticipant = manageTripParticipant;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageTripParticipant getManageTripParticipant() {
            return this.manageTripParticipant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.manageTripParticipant, ((Data) other).manageTripParticipant);
        }

        public int hashCode() {
            return this.manageTripParticipant.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(manageTripParticipant=" + this.manageTripParticipant + ")";
        }
    }

    /* compiled from: SharedUIAndroid_ManageTripParticipantMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le80/j$c;", "", "", "__typename", "Lg80/p0;", "tripsUIManageTripParticipantResponse", "<init>", "(Ljava/lang/String;Lg80/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lg80/p0;", "()Lg80/p0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.j$c, reason: from toString */
    public static final /* data */ class ManageTripParticipant {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIManageTripParticipantResponse tripsUIManageTripParticipantResponse;

        public ManageTripParticipant(@NotNull String __typename, @NotNull TripsUIManageTripParticipantResponse tripsUIManageTripParticipantResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIManageTripParticipantResponse, "tripsUIManageTripParticipantResponse");
            this.__typename = __typename;
            this.tripsUIManageTripParticipantResponse = tripsUIManageTripParticipantResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIManageTripParticipantResponse getTripsUIManageTripParticipantResponse() {
            return this.tripsUIManageTripParticipantResponse;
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
            if (!(other instanceof ManageTripParticipant)) {
                return false;
            }
            ManageTripParticipant manageTripParticipant = (ManageTripParticipant) other;
            return Intrinsics.m123810e(this.__typename, manageTripParticipant.__typename) && Intrinsics.m123810e(this.tripsUIManageTripParticipantResponse, manageTripParticipant.tripsUIManageTripParticipantResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIManageTripParticipantResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageTripParticipant(__typename=" + this.__typename + ", tripsUIManageTripParticipantResponse=" + this.tripsUIManageTripParticipantResponse + ")";
        }
    }

    public SharedUIAndroid_ManageTripParticipantMutation(@NotNull ContextInput context, @NotNull String operationType, @NotNull String tripId, @NotNull String userId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.context = context;
        this.operationType = operationType;
        this.tripId = tripId;
        this.userId = userId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C26524d0.f96808a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOperationType() {
        return this.operationType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m71800a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_ManageTripParticipantMutation)) {
            return false;
        }
        SharedUIAndroid_ManageTripParticipantMutation sharedUIAndroid_ManageTripParticipantMutation = (SharedUIAndroid_ManageTripParticipantMutation) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_ManageTripParticipantMutation.context) && Intrinsics.m123810e(this.operationType, sharedUIAndroid_ManageTripParticipantMutation.operationType) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_ManageTripParticipantMutation.tripId) && Intrinsics.m123810e(this.userId, sharedUIAndroid_ManageTripParticipantMutation.userId);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.operationType.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.userId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a6f3c4b68225790c5f744901a4521e4ed7fa8644b0a2bec903571a027c14c035";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_ManageTripParticipantMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33823j.f127852a.m100581a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C26530f0.f96824a.m78808a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_ManageTripParticipantMutation(context=" + this.context + ", operationType=" + this.operationType + ", tripId=" + this.tripId + ", userId=" + this.userId + ")";
    }
}
