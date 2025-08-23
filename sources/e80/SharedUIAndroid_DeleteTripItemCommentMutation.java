package e80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import f80.C26571u;
import f80.C26575w;
import g80.TripsUIDeleteTripItemCommentResponse;
import i80.C33820g;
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

/* compiled from: SharedUIAndroid_DeleteTripItemCommentMutation.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(+&B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b+\u0010\fR\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b,\u0010\f¨\u0006."}, m122960d2 = {"Le80/g;", "Lma/q0;", "Le80/g$b;", "", "commentId", "Lmd0/u40;", "context", "itemId", "tripId", "<init>", "(Ljava/lang/String;Lmd0/u40;Ljava/lang/String;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e80.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_DeleteTripItemCommentMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f86266f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String commentId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* compiled from: SharedUIAndroid_DeleteTripItemCommentMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Le80/g$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m71778a() {
            return "mutation SharedUIAndroid_DeleteTripItemCommentMutation($commentId: String!, $context: ContextInput!, $itemId: String!, $tripId: String!) { deleteTripItemComment(commentId: $commentId, context: $context, itemId: $itemId, tripId: $tripId) { __typename ...tripsUIDeleteTripItemCommentResponse } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDeleteTripItemCommentFailureResponse on TripsUIDeleteTripItemCommentFailureResponse { toast { __typename ...tripsUIToast } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripsUIActionCount on TripsUIActionCount { accessibility analytics { __typename ...clientSideAnalytics } count icon { __typename ...icon } id impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } timestamp }  fragment tripsUITextAvatar on TripsUITextAvatar { text }  fragment tripsUIAvatar on TripsUIAvatar { __typename ...tripsUITextAvatar }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIDeleteTripItemCommentPrimer on TripsUIDeleteTripItemCommentPrimer { commentId itemId tripId }  fragment tripsUIConfirmDeleteButton on TripsUIConfirmDeleteButton { button { __typename ...tripsUIButton } errorToast { __typename ...tripsUIToast } primer { __typename ...tripsUIDeleteTripItemCommentPrimer } }  fragment tripsUIDeleteCommentDialogButton on TripsUIDeleteCommentDialogButton { __typename ... on TripsUICloseDialogButton { __typename ...tripsUICloseDialogButton } ... on TripsUIConfirmDeleteButton { __typename ...tripsUIConfirmDeleteButton } }  fragment tripsUIDeleteCommentDialog on TripsUIDeleteCommentDialog { content dialog { __typename ...tripsUIDialog } footerButtons { __typename ...tripsUIDeleteCommentDialogButton } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment tripsUIDeleteCommentMenuItem on TripsUIDeleteCommentMenuItem { dialog { __typename ...tripsUIDeleteCommentDialog } item { __typename ...tripsUIMenuItem } }  fragment tripsUISaveTripItemCommentPrimer on TripsUISaveTripItemCommentPrimer { commentId itemId tripId }  fragment tripsUIEditCommentMenuItem on TripsUIEditCommentMenuItem { comment item { __typename ...tripsUIMenuItem } primer { __typename ...tripsUISaveTripItemCommentPrimer } }  fragment tripsUICommentMenuItem on TripsUICommentMenuItem { __typename ... on TripsUIDeleteCommentDialog { __typename ...tripsUIDeleteCommentDialog } ... on TripsUIDeleteCommentMenuItem { __typename ...tripsUIDeleteCommentMenuItem } ... on TripsUIEditCommentMenuItem { __typename ...tripsUIEditCommentMenuItem } }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUICommentMenu on TripsUICommentMenu { items { __typename ...tripsUICommentMenuItem } menu { __typename ...tripsUIMenu } }  fragment tripsUIComment on TripsUIComment { avatar { __typename ...tripsUIAvatar } comment id menu { __typename ...tripsUICommentMenu } name timestamp }  fragment tripsUIDeleteTripItemCommentSuccessResponse on TripsUIDeleteTripItemCommentSuccessResponse { actionCount { __typename ...tripsUIActionCount } comments { __typename ...tripsUIComment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIDeleteTripItemCommentResponse on TripsUIDeleteTripItemCommentResponse { __typename ... on TripsUIDeleteTripItemCommentFailureResponse { __typename ...tripsUIDeleteTripItemCommentFailureResponse } ... on TripsUIDeleteTripItemCommentSuccessResponse { __typename ...tripsUIDeleteTripItemCommentSuccessResponse } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_DeleteTripItemCommentMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Le80/g$b;", "Lma/q0$a;", "Le80/g$c;", "deleteTripItemComment", "<init>", "(Le80/g$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le80/g$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le80/g$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.g$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DeleteTripItemComment deleteTripItemComment;

        public Data(@NotNull DeleteTripItemComment deleteTripItemComment) {
            Intrinsics.checkNotNullParameter(deleteTripItemComment, "deleteTripItemComment");
            this.deleteTripItemComment = deleteTripItemComment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DeleteTripItemComment getDeleteTripItemComment() {
            return this.deleteTripItemComment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.deleteTripItemComment, ((Data) other).deleteTripItemComment);
        }

        public int hashCode() {
            return this.deleteTripItemComment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(deleteTripItemComment=" + this.deleteTripItemComment + ")";
        }
    }

    /* compiled from: SharedUIAndroid_DeleteTripItemCommentMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le80/g$c;", "", "", "__typename", "Lg80/t;", "tripsUIDeleteTripItemCommentResponse", "<init>", "(Ljava/lang/String;Lg80/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lg80/t;", "()Lg80/t;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.g$c, reason: from toString */
    public static final /* data */ class DeleteTripItemComment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDeleteTripItemCommentResponse tripsUIDeleteTripItemCommentResponse;

        public DeleteTripItemComment(@NotNull String __typename, @NotNull TripsUIDeleteTripItemCommentResponse tripsUIDeleteTripItemCommentResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDeleteTripItemCommentResponse, "tripsUIDeleteTripItemCommentResponse");
            this.__typename = __typename;
            this.tripsUIDeleteTripItemCommentResponse = tripsUIDeleteTripItemCommentResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDeleteTripItemCommentResponse getTripsUIDeleteTripItemCommentResponse() {
            return this.tripsUIDeleteTripItemCommentResponse;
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
            if (!(other instanceof DeleteTripItemComment)) {
                return false;
            }
            DeleteTripItemComment deleteTripItemComment = (DeleteTripItemComment) other;
            return Intrinsics.m123810e(this.__typename, deleteTripItemComment.__typename) && Intrinsics.m123810e(this.tripsUIDeleteTripItemCommentResponse, deleteTripItemComment.tripsUIDeleteTripItemCommentResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDeleteTripItemCommentResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeleteTripItemComment(__typename=" + this.__typename + ", tripsUIDeleteTripItemCommentResponse=" + this.tripsUIDeleteTripItemCommentResponse + ")";
        }
    }

    public SharedUIAndroid_DeleteTripItemCommentMutation(@NotNull String commentId, @NotNull ContextInput context, @NotNull String itemId, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.commentId = commentId;
        this.context = context;
        this.itemId = itemId;
        this.tripId = tripId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCommentId() {
        return this.commentId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C26571u.f96925a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m71778a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_DeleteTripItemCommentMutation)) {
            return false;
        }
        SharedUIAndroid_DeleteTripItemCommentMutation sharedUIAndroid_DeleteTripItemCommentMutation = (SharedUIAndroid_DeleteTripItemCommentMutation) other;
        return Intrinsics.m123810e(this.commentId, sharedUIAndroid_DeleteTripItemCommentMutation.commentId) && Intrinsics.m123810e(this.context, sharedUIAndroid_DeleteTripItemCommentMutation.context) && Intrinsics.m123810e(this.itemId, sharedUIAndroid_DeleteTripItemCommentMutation.itemId) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_DeleteTripItemCommentMutation.tripId);
    }

    public int hashCode() {
        return (((((this.commentId.hashCode() * 31) + this.context.hashCode()) * 31) + this.itemId.hashCode()) * 31) + this.tripId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b1311f3beb0c9a9693c11dcb28c73fcdcd9a7c57f95d1a8e2c9da3a9a555ff1d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_DeleteTripItemCommentMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33820g.f127840a.m100578a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C26575w.f96937a.m78887a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_DeleteTripItemCommentMutation(commentId=" + this.commentId + ", context=" + this.context + ", itemId=" + this.itemId + ", tripId=" + this.tripId + ")";
    }
}
