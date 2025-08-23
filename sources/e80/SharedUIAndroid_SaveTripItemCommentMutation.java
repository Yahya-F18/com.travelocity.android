package e80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import f80.C26563q0;
import f80.C26568s0;
import g80.TripsUIUpdateCommentFailureResponse;
import g80.TripsUIUpdateCommentSuccessResponse;
import i80.C33826m;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_SaveTripItemCommentMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003,*(B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010-\u001a\u0004\b/\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b(\u0010\u000eR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b,\u00101¨\u00063"}, m122960d2 = {"Le80/m;", "Lma/q0;", "Le80/m$b;", "Lmd0/u40;", "context", "", "tripId", "itemId", "comment", "Lma/w0;", "commentId", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Ljava/lang/String;", "e", "d", "Lma/w0;", "()Lma/w0;", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e80.m, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_SaveTripItemCommentMutation implements InterfaceC46494q0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f86325g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String comment;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> commentId;

    /* compiled from: SharedUIAndroid_SaveTripItemCommentMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Le80/m$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.m$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m71832a() {
            return "mutation SharedUIAndroid_SaveTripItemComment($context: ContextInput!, $tripId: String!, $itemId: String!, $comment: String!, $commentId: String) { saveTripItemComment(context: $context, tripId: $tripId, itemId: $itemId, comment: $comment, commentId: $commentId) { __typename ...tripsUIUpdateCommentFailureResponse ...tripsUIUpdateCommentSuccessResponse } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIUpdateCommentFailureResponse on TripsUISaveTripItemCommentFailureResponse { toast { __typename ...tripsUIToast } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripsUIActionCount on TripsUIActionCount { accessibility analytics { __typename ...clientSideAnalytics } count icon { __typename ...icon } id impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } timestamp }  fragment tripsUITextAvatar on TripsUITextAvatar { text }  fragment tripsUIAvatar on TripsUIAvatar { __typename ...tripsUITextAvatar }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIDeleteTripItemCommentPrimer on TripsUIDeleteTripItemCommentPrimer { commentId itemId tripId }  fragment tripsUIConfirmDeleteButton on TripsUIConfirmDeleteButton { button { __typename ...tripsUIButton } errorToast { __typename ...tripsUIToast } primer { __typename ...tripsUIDeleteTripItemCommentPrimer } }  fragment tripsUIDeleteCommentDialogButton on TripsUIDeleteCommentDialogButton { __typename ... on TripsUICloseDialogButton { __typename ...tripsUICloseDialogButton } ... on TripsUIConfirmDeleteButton { __typename ...tripsUIConfirmDeleteButton } }  fragment tripsUIDeleteCommentDialog on TripsUIDeleteCommentDialog { content dialog { __typename ...tripsUIDialog } footerButtons { __typename ...tripsUIDeleteCommentDialogButton } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment tripsUIDeleteCommentMenuItem on TripsUIDeleteCommentMenuItem { dialog { __typename ...tripsUIDeleteCommentDialog } item { __typename ...tripsUIMenuItem } }  fragment tripsUISaveTripItemCommentPrimer on TripsUISaveTripItemCommentPrimer { commentId itemId tripId }  fragment tripsUIEditCommentMenuItem on TripsUIEditCommentMenuItem { comment item { __typename ...tripsUIMenuItem } primer { __typename ...tripsUISaveTripItemCommentPrimer } }  fragment tripsUICommentMenuItem on TripsUICommentMenuItem { __typename ... on TripsUIDeleteCommentDialog { __typename ...tripsUIDeleteCommentDialog } ... on TripsUIDeleteCommentMenuItem { __typename ...tripsUIDeleteCommentMenuItem } ... on TripsUIEditCommentMenuItem { __typename ...tripsUIEditCommentMenuItem } }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUICommentMenu on TripsUICommentMenu { items { __typename ...tripsUICommentMenuItem } menu { __typename ...tripsUIMenu } }  fragment tripsUIComment on TripsUIComment { avatar { __typename ...tripsUIAvatar } comment id menu { __typename ...tripsUICommentMenu } name timestamp }  fragment tripsUIUpdateCommentSuccessResponse on TripsUISaveTripItemCommentSuccessResponse { actionCount { __typename ...tripsUIActionCount } comments { __typename ...tripsUIComment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_SaveTripItemCommentMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Le80/m$b;", "Lma/q0$a;", "Le80/m$c;", "saveTripItemComment", "<init>", "(Le80/m$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le80/m$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le80/m$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.m$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SaveTripItemComment saveTripItemComment;

        public Data(@NotNull SaveTripItemComment saveTripItemComment) {
            Intrinsics.checkNotNullParameter(saveTripItemComment, "saveTripItemComment");
            this.saveTripItemComment = saveTripItemComment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SaveTripItemComment getSaveTripItemComment() {
            return this.saveTripItemComment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.saveTripItemComment, ((Data) other).saveTripItemComment);
        }

        public int hashCode() {
            return this.saveTripItemComment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(saveTripItemComment=" + this.saveTripItemComment + ")";
        }
    }

    /* compiled from: SharedUIAndroid_SaveTripItemCommentMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Le80/m$c;", "", "", "__typename", "Lg80/v0;", "tripsUIUpdateCommentFailureResponse", "Lg80/y0;", "tripsUIUpdateCommentSuccessResponse", "<init>", "(Ljava/lang/String;Lg80/v0;Lg80/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lg80/v0;", "()Lg80/v0;", "Lg80/y0;", "()Lg80/y0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e80.m$c, reason: from toString */
    public static final /* data */ class SaveTripItemComment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIUpdateCommentSuccessResponse tripsUIUpdateCommentSuccessResponse;

        public SaveTripItemComment(@NotNull String __typename, TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponse, TripsUIUpdateCommentSuccessResponse tripsUIUpdateCommentSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIUpdateCommentFailureResponse = tripsUIUpdateCommentFailureResponse;
            this.tripsUIUpdateCommentSuccessResponse = tripsUIUpdateCommentSuccessResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIUpdateCommentFailureResponse getTripsUIUpdateCommentFailureResponse() {
            return this.tripsUIUpdateCommentFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIUpdateCommentSuccessResponse getTripsUIUpdateCommentSuccessResponse() {
            return this.tripsUIUpdateCommentSuccessResponse;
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
            if (!(other instanceof SaveTripItemComment)) {
                return false;
            }
            SaveTripItemComment saveTripItemComment = (SaveTripItemComment) other;
            return Intrinsics.m123810e(this.__typename, saveTripItemComment.__typename) && Intrinsics.m123810e(this.tripsUIUpdateCommentFailureResponse, saveTripItemComment.tripsUIUpdateCommentFailureResponse) && Intrinsics.m123810e(this.tripsUIUpdateCommentSuccessResponse, saveTripItemComment.tripsUIUpdateCommentSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponse = this.tripsUIUpdateCommentFailureResponse;
            int iHashCode2 = (iHashCode + (tripsUIUpdateCommentFailureResponse == null ? 0 : tripsUIUpdateCommentFailureResponse.hashCode())) * 31;
            TripsUIUpdateCommentSuccessResponse tripsUIUpdateCommentSuccessResponse = this.tripsUIUpdateCommentSuccessResponse;
            return iHashCode2 + (tripsUIUpdateCommentSuccessResponse != null ? tripsUIUpdateCommentSuccessResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SaveTripItemComment(__typename=" + this.__typename + ", tripsUIUpdateCommentFailureResponse=" + this.tripsUIUpdateCommentFailureResponse + ", tripsUIUpdateCommentSuccessResponse=" + this.tripsUIUpdateCommentSuccessResponse + ")";
        }
    }

    public SharedUIAndroid_SaveTripItemCommentMutation(@NotNull ContextInput context, @NotNull String tripId, @NotNull String itemId, @NotNull String comment, @NotNull AbstractC46506w0<String> commentId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        this.context = context;
        this.tripId = tripId;
        this.itemId = itemId;
        this.comment = comment;
        this.commentId = commentId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C26563q0.f96907a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m71828b() {
        return this.commentId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m71832a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_SaveTripItemCommentMutation)) {
            return false;
        }
        SharedUIAndroid_SaveTripItemCommentMutation sharedUIAndroid_SaveTripItemCommentMutation = (SharedUIAndroid_SaveTripItemCommentMutation) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_SaveTripItemCommentMutation.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_SaveTripItemCommentMutation.tripId) && Intrinsics.m123810e(this.itemId, sharedUIAndroid_SaveTripItemCommentMutation.itemId) && Intrinsics.m123810e(this.comment, sharedUIAndroid_SaveTripItemCommentMutation.comment) && Intrinsics.m123810e(this.commentId, sharedUIAndroid_SaveTripItemCommentMutation.commentId);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.itemId.hashCode()) * 31) + this.comment.hashCode()) * 31) + this.commentId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6e8b1d62bb435904e096ec2731f1c20b92d76d52bf5329d0e4f1691e6e08800c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_SaveTripItemComment";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33826m.f127868a.m100584a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C26568s0.f96920a.m78875a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_SaveTripItemCommentMutation(context=" + this.context + ", tripId=" + this.tripId + ", itemId=" + this.itemId + ", comment=" + this.comment + ", commentId=" + this.commentId + ")";
    }
}
