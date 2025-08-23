package p317ic;

import com.expedia.cars.utils.ReqResponseLog;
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
import mc.C46607k;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesVideoUploadRequestInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p345jc.C36405i0;
import p345jc.C36408j0;
import p378kc.AffiliatesVideoResponse;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesVideoUploadFormQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-')B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lic/k;", "Lma/y0;", "Lic/k$c;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "Lmd0/oj;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/s7;Lmd0/oj;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/oj;", "()Lmd0/oj;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.k, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesVideoUploadFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f129117e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesVideoUploadRequestInput request;

    /* compiled from: AffiliatesVideoUploadFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lic/k$a;", "", "", "__typename", "Lkc/qv;", "affiliatesVideoResponse", "<init>", "(Ljava/lang/String;Lkc/qv;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/qv;", "()Lkc/qv;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.k$a, reason: from toString */
    public static final /* data */ class AffiliatesVideo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesVideoResponse affiliatesVideoResponse;

        public AffiliatesVideo(@NotNull String __typename, @NotNull AffiliatesVideoResponse affiliatesVideoResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesVideoResponse, "affiliatesVideoResponse");
            this.__typename = __typename;
            this.affiliatesVideoResponse = affiliatesVideoResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesVideoResponse getAffiliatesVideoResponse() {
            return this.affiliatesVideoResponse;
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
            if (!(other instanceof AffiliatesVideo)) {
                return false;
            }
            AffiliatesVideo affiliatesVideo = (AffiliatesVideo) other;
            return Intrinsics.m123810e(this.__typename, affiliatesVideo.__typename) && Intrinsics.m123810e(this.affiliatesVideoResponse, affiliatesVideo.affiliatesVideoResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesVideoResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesVideo(__typename=" + this.__typename + ", affiliatesVideoResponse=" + this.affiliatesVideoResponse + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/k$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.k$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101256a() {
            return "query AffiliatesVideoUploadFormQuery($context: ContextInput!, $clientContext: AffiliatesClientContextInput!, $request: AffiliatesVideoUploadRequestInput!) { affiliatesVideo(context: $context, clientContext: $clientContext) { __typename ...AffiliatesVideoResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment affiliateAnalyticEvent on AffiliatesAnalyticEvent { eventVersion eventName payload }  fragment affiliatesShowDialogAction on AffiliatesShowDialogAction { analytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelActionFragment on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent } }  fragment affiliatesNavigationButtonFragment on AffiliatesButton { button { icon { __typename ...icon } primary accessibility disabled } action { __typename ...affiliatesShowDialogAction ...affiliatesCloseAction ...affiliatesCancelActionFragment } }  fragment affiliatesNavigationBarFragment on AffiliatesNavigationBar { leadingButton { __typename ...affiliatesNavigationButtonFragment } navigationTitle }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenNativeSettingsAction on AffiliatesOpenNativeSettingsAction { analytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesSubmitAction on AffiliatesSubmitAction { analytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesSelectVideoAction on AffiliatesSelectVideoAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment affiliateVideoUploadButton on AffiliatesButton { action { __typename ...affiliatesCloseAction ...affiliatesBackAction ...affiliatesOpenNativeSettingsAction ...affiliatesSubmitAction ...affiliatesSelectVideoAction ...affiliatesShowDialogAction } button { __typename ...egdsButton } }  fragment affiliateVideoUploadDialog on AffiliatesDialog { content { __typename ...affiliatesSpannableText } primaryButton { __typename ...affiliateVideoUploadButton } secondaryButton { __typename ...affiliateVideoUploadButton } title }  fragment affiliatesFileUploadValidationBannerFragment on UIBanner { egdsElementId fullWidth heading icon { __typename ...icon } message }  fragment affiliatesFileFormatValidation on AffiliatesFileFormatValidation { accept banner { __typename ...affiliatesFileUploadValidationBannerFragment } validationFailureAnalytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesFileSizeValidation on AffiliatesFileSizeValidation { sizeInMb banner { __typename ...affiliatesFileUploadValidationBannerFragment } validationFailureAnalytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesVideoDimensionsValidation on AffiliatesVideoDimensionsValidation { dimensions { height width } banner { __typename ...affiliatesFileUploadValidationBannerFragment } validationFailureAnalytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesVideoLengthValidation on AffiliatesVideoLengthValidation { minLengthInSeconds maxLengthInSeconds banner { __typename ...affiliatesFileUploadValidationBannerFragment } validationFailureAnalytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesVideoAspectRatioValidation on AffiliatesVideoAspectRatioValidation { aspectRatio banner { __typename ...affiliatesFileUploadValidationBannerFragment } validationFailureAnalytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesFileUploadValidationFragment on AffiliatesFileUploadValidation { __typename ...affiliatesFileFormatValidation ...affiliatesFileSizeValidation ...affiliatesVideoDimensionsValidation ...affiliatesVideoLengthValidation ...affiliatesVideoAspectRatioValidation }  fragment affiliatesMultiValidationFailureErrorFragment on AffiliatesMultiValidationFailureError { banner { __typename ...affiliatesFileUploadValidationBannerFragment } validationFailureAnalytics { __typename ...affiliateAnalyticEvent } }  fragment affiliatesExpandoTextActionFragment on AffiliatesExpandoTextAction { analytics { __typename ...affiliatesInteractionAnalyticEvent } }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment affiliatesSpannableExpandoTextFragment on AffiliatesSpannableExpandoText { collapseAction { __typename ...affiliatesExpandoTextActionFragment } expandAction { __typename ...affiliatesExpandoTextActionFragment } expandedText { __typename ...affiliatesSpannableText } textControl { __typename ...egdsExpandoPeekFragment } }  fragment affiliatesVideoContentGuidelinesFragment on AffiliatesVideoContentGuidelinesComponent { guidelines { __typename ...affiliatesSpannableExpandoTextFragment } footer { __typename ...affiliatesSpannableText } }  fragment affiliatesVideoUploadHomeScreenFragment on AffiliatesVideoUploadHomeScreen { navigationBar { __typename ...affiliatesNavigationBarFragment } productImage { __typename ...image } heading { __typename ...affiliatesSpannableText } description { __typename ...affiliatesSpannableText } videoRequirementsButton { __typename ...affiliateVideoUploadButton } videoRequirementsDialog { __typename ...affiliateVideoUploadDialog } selectVideoButton { __typename ...affiliateVideoUploadButton } permissionDeniedDialog { __typename ...affiliateVideoUploadDialog } fileValidations { __typename ...affiliatesFileUploadValidationFragment } multiValidationFailureError { __typename ...affiliatesMultiValidationFailureErrorFragment } contentGuidelines { __typename ...affiliatesVideoContentGuidelinesFragment } }  fragment affiliatesSubmitVideoScreenFragment on AffiliatesSubmitVideoScreen { navigationBar { __typename ...affiliatesNavigationBarFragment } discardDialog { __typename ...affiliateVideoUploadDialog } submitButton { __typename ...affiliateVideoUploadButton } contentGuidelines { __typename ...affiliatesVideoContentGuidelinesFragment } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesVideoUploadingScreenFragment on AffiliatesVideoUploadingScreen { navigationBar { __typename ...affiliatesNavigationBarFragment } heading { __typename ...affiliatesSpannableText } description { __typename ...affiliatesSpannableText } cancelUploadDialog { __typename ...affiliateVideoUploadDialog } }  fragment affiliatesVideoUploadSuccessResponseFragment on AffiliatesVideoUploadSuccessResponse { homeScreen { __typename ...affiliatesVideoUploadHomeScreenFragment } submitVideoScreen { __typename ...affiliatesSubmitVideoScreenFragment } uploadingScreen { __typename ...affiliatesVideoUploadingScreenFragment } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } thumbnailWarningText thumbnailPlaceHolderImage { __typename ...image } }  fragment affiliatesErrorView on AffiliatesErrorView { heading icon { __typename ...icon } message { __typename ...affiliatesSpannableText } }  fragment affiliatesVideoUploadFailureResponseFragment on AffiliatesVideoUploadFailureResponse { navigationBar { __typename ...affiliatesNavigationBarFragment } errorView { __typename ...affiliatesErrorView } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment AffiliatesVideoResponse on AffiliatesVideoResponse { affiliatesVideoUploadForm(request: $request) { __typename ...affiliatesVideoUploadSuccessResponseFragment ...affiliatesVideoUploadFailureResponseFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AffiliatesVideoUploadFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/k$c;", "Lma/y0$a;", "Lic/k$a;", "affiliatesVideo", "<init>", "(Lic/k$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/k$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/k$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.k$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesVideo affiliatesVideo;

        public Data(@NotNull AffiliatesVideo affiliatesVideo) {
            Intrinsics.checkNotNullParameter(affiliatesVideo, "affiliatesVideo");
            this.affiliatesVideo = affiliatesVideo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesVideo getAffiliatesVideo() {
            return this.affiliatesVideo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.affiliatesVideo, ((Data) other).affiliatesVideo);
        }

        public int hashCode() {
            return this.affiliatesVideo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(affiliatesVideo=" + this.affiliatesVideo + ")";
        }
    }

    public AffiliatesVideoUploadFormQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext, @NotNull AffiliatesVideoUploadRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.clientContext = clientContext;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36405i0.f139727a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesVideoUploadRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101256a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesVideoUploadFormQuery)) {
            return false;
        }
        AffiliatesVideoUploadFormQuery affiliatesVideoUploadFormQuery = (AffiliatesVideoUploadFormQuery) other;
        return Intrinsics.m123810e(this.context, affiliatesVideoUploadFormQuery.context) && Intrinsics.m123810e(this.clientContext, affiliatesVideoUploadFormQuery.clientContext) && Intrinsics.m123810e(this.request, affiliatesVideoUploadFormQuery.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c6c27d2f6c7e226eaafee170950a5b671e25f16b02d8fb8dc927fd8d1853c78e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AffiliatesVideoUploadFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46607k.f187311a.m146842a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36408j0.f139736a.m108829a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AffiliatesVideoUploadFormQuery(context=" + this.context + ", clientContext=" + this.clientContext + ", request=" + this.request + ")";
    }
}
