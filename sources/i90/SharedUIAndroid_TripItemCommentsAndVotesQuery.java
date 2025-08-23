package i90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import j90.C36282a;
import j90.C36284c;
import k90.TripsUIComments;
import k90.TripsUICommentsAndVotesFailureResponse;
import k90.TripsUICommentsAndVotesTabs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m90.C46422a;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripItemCommentsAndVotesQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b-\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Li90/a;", "Lma/y0;", "Li90/a$b;", "Lmd0/u40;", "context", "", "tripId", "itemId", "Lma/w0;", "defaultTab", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i90.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripItemCommentsAndVotesQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f128529f = 8;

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
    public final AbstractC46506w0<String> defaultTab;

    /* compiled from: SharedUIAndroid_TripItemCommentsAndVotesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Li90/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i90.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m100880a() {
            return "query SharedUIAndroid_TripItemCommentsAndVotesQuery($context: ContextInput!, $tripId: String!, $itemId: String!, $defaultTab: String) { tripItemCommentsAndVotes(context: $context, tripId: $tripId, itemId: $itemId, defaultTab: $defaultTab) { __typename ...tripsUIComments ...tripsUICommentsAndVotesTabs ...tripsUICommentsAndVotesFailureResponse } }  fragment tripsUITextAvatar on TripsUITextAvatar { text }  fragment tripsUIAvatar on TripsUIAvatar { __typename ...tripsUITextAvatar }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDeleteTripItemCommentPrimer on TripsUIDeleteTripItemCommentPrimer { commentId itemId tripId }  fragment tripsUIConfirmDeleteButton on TripsUIConfirmDeleteButton { button { __typename ...tripsUIButton } errorToast { __typename ...tripsUIToast } primer { __typename ...tripsUIDeleteTripItemCommentPrimer } }  fragment tripsUIDeleteCommentDialogButton on TripsUIDeleteCommentDialogButton { __typename ... on TripsUICloseDialogButton { __typename ...tripsUICloseDialogButton } ... on TripsUIConfirmDeleteButton { __typename ...tripsUIConfirmDeleteButton } }  fragment tripsUIDeleteCommentDialog on TripsUIDeleteCommentDialog { content dialog { __typename ...tripsUIDialog } footerButtons { __typename ...tripsUIDeleteCommentDialogButton } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment tripsUIDeleteCommentMenuItem on TripsUIDeleteCommentMenuItem { dialog { __typename ...tripsUIDeleteCommentDialog } item { __typename ...tripsUIMenuItem } }  fragment tripsUISaveTripItemCommentPrimer on TripsUISaveTripItemCommentPrimer { commentId itemId tripId }  fragment tripsUIEditCommentMenuItem on TripsUIEditCommentMenuItem { comment item { __typename ...tripsUIMenuItem } primer { __typename ...tripsUISaveTripItemCommentPrimer } }  fragment tripsUICommentMenuItem on TripsUICommentMenuItem { __typename ... on TripsUIDeleteCommentDialog { __typename ...tripsUIDeleteCommentDialog } ... on TripsUIDeleteCommentMenuItem { __typename ...tripsUIDeleteCommentMenuItem } ... on TripsUIEditCommentMenuItem { __typename ...tripsUIEditCommentMenuItem } }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUICommentMenu on TripsUICommentMenu { items { __typename ...tripsUICommentMenuItem } menu { __typename ...tripsUIMenu } }  fragment tripsUIComment on TripsUIComment { avatar { __typename ...tripsUIAvatar } comment id menu { __typename ...tripsUICommentMenu } name timestamp }  fragment tripsUICommentsList on TripsUICommentsList { comments { __typename ...tripsUIComment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUITabContentEmpty on TripsUITabContentEmpty { icon { __typename ...icon } primary secondaries }  fragment tripsUICommentsTabContent on TripsUICommentsTabContent { __typename ...tripsUICommentsList ...tripsUITabContentEmpty }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment tripsUIMessagingCard on TripsUIMessagingCard { primary secondaries icon { __typename ...UIGraphicFragment } }  fragment tripsUIMessagingBannerCard on TripsUIMessagingBannerCard { __typename ...tripsUIMessagingCard theme }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextAreaInputField on EGDSTextAreaInputField { isDisabled: disabled egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsInputValidation } }  fragment tripsUIUpdateCommentPrimer on TripsUISaveCommentPrimer { commentId itemId tripId }  fragment tripsUIPostCommentButton on TripsUIPostCommentButton { button { __typename ...tripsUITertiaryButton } primer { __typename ...tripsUIUpdateCommentPrimer } }  fragment tripsUIPostCommentSection on TripsUIPostCommentSection { input { __typename ...egdsTextAreaInputField } postButton { __typename ...tripsUIPostCommentButton } }  fragment tripsUIComments on TripsUIComments { content { __typename ...tripsUICommentsTabContent } disclaimerBanner { __typename ...tripsUIMessagingBannerCard } postCommentSection { __typename ...tripsUIPostCommentSection } }  fragment tripsUITab on TripsUITab { analytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } name tabId }  fragment tripsUICommentsTab on TripsUICommentsTab { content { __typename ...tripsUIComments } tab { __typename ...tripsUITab } }  fragment tripsUIVoter on TripsUIVoter { avatar { __typename ...tripsUIAvatar } name }  fragment tripsUIVotes on TripsUIVotes { primary impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } voters { __typename ...tripsUIVoter } }  fragment tripsUIVotesTabContent on TripsUIVotesTabContent { __typename ...tripsUIVotes ...tripsUITabContentEmpty }  fragment tripsUIVotesTab on TripsUIVotesTab { content { __typename ...tripsUIVotesTabContent } tab { __typename ...tripsUITab } }  fragment tripsUICommentsAndVotesTabs on TripsUICommentsAndVotesTabs { defaultTab commentsTab { __typename ...tripsUICommentsTab } votesTab { __typename ...tripsUIVotesTab } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment tripsUICommentsAndVotesRetryPrimer on TripsUICommentsAndVotesRetryPrimer { itemId tripId }  fragment tripsUICommentsAndVotesRetryButton on TripsUICommentsAndVotesRetryButton { button { __typename ...tripsUIPrimaryButton analytics { __typename ...clientSideAnalytics } } primer { __typename ...tripsUICommentsAndVotesRetryPrimer } }  fragment tripsUICommentsAndVotesFailureResponse on TripsUICommentsAndVotesFailureResponse { primary secondaries retryButton { __typename ...tripsUICommentsAndVotesRetryButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripItemCommentsAndVotesQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Li90/a$b;", "Lma/y0$a;", "Li90/a$c;", "tripItemCommentsAndVotes", "<init>", "(Li90/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Li90/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li90/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i90.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemCommentsAndVotes tripItemCommentsAndVotes;

        public Data(@NotNull TripItemCommentsAndVotes tripItemCommentsAndVotes) {
            Intrinsics.checkNotNullParameter(tripItemCommentsAndVotes, "tripItemCommentsAndVotes");
            this.tripItemCommentsAndVotes = tripItemCommentsAndVotes;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemCommentsAndVotes getTripItemCommentsAndVotes() {
            return this.tripItemCommentsAndVotes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItemCommentsAndVotes, ((Data) other).tripItemCommentsAndVotes);
        }

        public int hashCode() {
            return this.tripItemCommentsAndVotes.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItemCommentsAndVotes=" + this.tripItemCommentsAndVotes + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemCommentsAndVotesQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Li90/a$c;", "", "", "__typename", "Lk90/n;", "tripsUIComments", "Lk90/y;", "tripsUICommentsAndVotesTabs", "Lk90/o;", "tripsUICommentsAndVotesFailureResponse", "<init>", "(Ljava/lang/String;Lk90/n;Lk90/y;Lk90/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lk90/n;", "()Lk90/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk90/y;", "()Lk90/y;", "Lk90/o;", "()Lk90/o;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i90.a$c, reason: from toString */
    public static final /* data */ class TripItemCommentsAndVotes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIComments tripsUIComments;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUICommentsAndVotesTabs tripsUICommentsAndVotesTabs;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsUICommentsAndVotesFailureResponse tripsUICommentsAndVotesFailureResponse;

        public TripItemCommentsAndVotes(@NotNull String __typename, TripsUIComments tripsUIComments, TripsUICommentsAndVotesTabs tripsUICommentsAndVotesTabs, TripsUICommentsAndVotesFailureResponse tripsUICommentsAndVotesFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIComments = tripsUIComments;
            this.tripsUICommentsAndVotesTabs = tripsUICommentsAndVotesTabs;
            this.tripsUICommentsAndVotesFailureResponse = tripsUICommentsAndVotesFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIComments getTripsUIComments() {
            return this.tripsUIComments;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUICommentsAndVotesFailureResponse getTripsUICommentsAndVotesFailureResponse() {
            return this.tripsUICommentsAndVotesFailureResponse;
        }

        /* renamed from: c, reason: from getter */
        public final TripsUICommentsAndVotesTabs getTripsUICommentsAndVotesTabs() {
            return this.tripsUICommentsAndVotesTabs;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripItemCommentsAndVotes)) {
                return false;
            }
            TripItemCommentsAndVotes tripItemCommentsAndVotes = (TripItemCommentsAndVotes) other;
            return Intrinsics.m123810e(this.__typename, tripItemCommentsAndVotes.__typename) && Intrinsics.m123810e(this.tripsUIComments, tripItemCommentsAndVotes.tripsUIComments) && Intrinsics.m123810e(this.tripsUICommentsAndVotesTabs, tripItemCommentsAndVotes.tripsUICommentsAndVotesTabs) && Intrinsics.m123810e(this.tripsUICommentsAndVotesFailureResponse, tripItemCommentsAndVotes.tripsUICommentsAndVotesFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIComments tripsUIComments = this.tripsUIComments;
            int iHashCode2 = (iHashCode + (tripsUIComments == null ? 0 : tripsUIComments.hashCode())) * 31;
            TripsUICommentsAndVotesTabs tripsUICommentsAndVotesTabs = this.tripsUICommentsAndVotesTabs;
            int iHashCode3 = (iHashCode2 + (tripsUICommentsAndVotesTabs == null ? 0 : tripsUICommentsAndVotesTabs.hashCode())) * 31;
            TripsUICommentsAndVotesFailureResponse tripsUICommentsAndVotesFailureResponse = this.tripsUICommentsAndVotesFailureResponse;
            return iHashCode3 + (tripsUICommentsAndVotesFailureResponse != null ? tripsUICommentsAndVotesFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripItemCommentsAndVotes(__typename=" + this.__typename + ", tripsUIComments=" + this.tripsUIComments + ", tripsUICommentsAndVotesTabs=" + this.tripsUICommentsAndVotesTabs + ", tripsUICommentsAndVotesFailureResponse=" + this.tripsUICommentsAndVotesFailureResponse + ")";
        }
    }

    public SharedUIAndroid_TripItemCommentsAndVotesQuery(@NotNull ContextInput context, @NotNull String tripId, @NotNull String itemId, @NotNull AbstractC46506w0<String> defaultTab) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        this.context = context;
        this.tripId = tripId;
        this.itemId = itemId;
        this.defaultTab = defaultTab;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36282a.f139242a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m100877b() {
        return this.defaultTab;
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
        return INSTANCE.m100880a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripItemCommentsAndVotesQuery)) {
            return false;
        }
        SharedUIAndroid_TripItemCommentsAndVotesQuery sharedUIAndroid_TripItemCommentsAndVotesQuery = (SharedUIAndroid_TripItemCommentsAndVotesQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripItemCommentsAndVotesQuery.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripItemCommentsAndVotesQuery.tripId) && Intrinsics.m123810e(this.itemId, sharedUIAndroid_TripItemCommentsAndVotesQuery.itemId) && Intrinsics.m123810e(this.defaultTab, sharedUIAndroid_TripItemCommentsAndVotesQuery.defaultTab);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.itemId.hashCode()) * 31) + this.defaultTab.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d96e38c50d0ad10fc025979c4471a14dc880b9c078f69ed642fb53072dc67b70";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripItemCommentsAndVotesQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46422a.f186163a.m146236a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36284c.f139248a.m108506a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripItemCommentsAndVotesQuery(context=" + this.context + ", tripId=" + this.tripId + ", itemId=" + this.itemId + ", defaultTab=" + this.defaultTab + ")";
    }
}
