package bw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20732a1;
import cw.C20789y0;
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
import md0.IdentityClientContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p191dw.InitialAuthFormResponse;
import p300hw.C33176q;
import qa.InterfaceC62145g;

/* compiled from: InitialAuthFormQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003),&B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006-"}, m122960d2 = {"Lbw/q;", "Lma/y0;", "Lbw/q$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/rj1;", "identityClientContextInput", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.q, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InitialAuthFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f37112d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityClientContextInput> identityClientContextInput;

    /* compiled from: InitialAuthFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/q$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.q$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30265a() {
            return "query initialAuthForm($context: ContextInput!, $identityClientContextInput: IdentityClientContextInput) { initialAuthForm(context: $context, identityClientContext: $identityClientContextInput) { __typename ...initialAuthFormResponse } }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identityAuthenticateAction on IdentityAuthenticateAction { __typename interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } }  fragment loginIcon on Icon { id token }  fragment loginUIPrimaryButton on UIPrimaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identityAuthenticateButton on IdentityAuthenticateButton { __typename action { __typename ...identityAuthenticateAction } button { __typename ...loginUIPrimaryButton } }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment UIToolbarActionsFragment on UIToolbarActions { __typename primary { __typename ...uiTertiaryButtonFragment } secondaries { __typename ...uiTertiaryButtonFragment } }  fragment uiToolbarFragment on UIToolbar { __typename primary secondaries actions { __typename ...UIToolbarActionsFragment } }  fragment identityToolbar on IdentityToolbar { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } toolbar { __typename ...uiToolbarFragment } }  fragment egdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment egdsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment loginRegexValidationRule on IdentityRegexValidationRule { __typename regex errorMessage }  fragment identityTextInputField on IdentityTextInputField { input { __typename ...egdsTextInputField } interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } regexValidations { __typename ...loginRegexValidationRule } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsIdentityStandardLink on EGDSStandardLink { text disabled linkTextSize: size egdsElementId iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment eGDSText on EGDSText { __typename ...egdsPlainText ...egdsIdentityStandardLink }  fragment eGDSSpannableTextItem on EGDSSpannableTextItem { __typename ...eGDSText }  fragment eGDSSpannableText on EGDSSpannableText { egdsElementId text inlineContent { __typename ...eGDSSpannableTextItem } }  fragment identityAnalyticsPair on IdentityAnalyticsPair { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } elementId }  fragment identitySpannableTextField on IdentitySpannableTextField { interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } text { __typename ...eGDSSpannableText } linkAnalytics { __typename ...identityAnalyticsPair } }  fragment identityStandardLink on IdentityStandardLink { __typename link { __typename ...egdsIdentityStandardLink } interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } }  fragment loginEGDSSheetTypePerViewSize on EGDSSheetTypePerViewSize { __typename sheetType viewSize }  fragment loginEGDSSheet on EGDSSheet { __typename closeAccessibility closeText sheetTypes { __typename ...loginEGDSSheetTypePerViewSize } }  fragment regulationsFooterBlock on RegulationsFooterBlock { deleteData { __typename ...identityStandardLink } contactUs { __typename ...identityStandardLink } traderInformation { heading egdsSheet { __typename ...loginEGDSSheet } contentList interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } } }  fragment identityMark on Mark { __typename description id token }  fragment brandLogoLockup on BrandLogoLockup { markTokens { __typename ...identityMark } orientation }  fragment identitySubmitPreAction on IdentitySubmitPreAction { showLegalPopup }  fragment identitySocialAuthButtonAction on IdentitySocialAuthButtonAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } context inputIds interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } nonce retrieveAtoLayout preAction { __typename ...identitySubmitPreAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment identitySocialAuthButton on IdentitySocialAuthButton { action { __typename ...identitySocialAuthButtonAction } label mark { __typename ...mark } buttonType socialType }  fragment mainSocialAuthBlock on MainSocialAuthBlock { socialAuthButtons { __typename ...identitySocialAuthButton } separatorText }  fragment otherSocialAuthOptionsBlock on OtherSocialAuthOptionsBlock { otherOptionsText socialAuthButtons { __typename ...identitySocialAuthButton } }  fragment initialAuthEGDSBasicCheckBox on EGDSBasicCheckBox { state enabled required errorMessage egdsTextLabel: label { __typename ...egdsPlainText ...eGDSSpannableText } }  fragment IdentityBasicCheckBox on IdentityBasicCheckBox { analytics { __typename ...loginAnalyticsInteractionEvent } input { __typename ...initialAuthEGDSBasicCheckBox } linkAnalytics { __typename ...identityAnalyticsPair } }  fragment identityNestedCheckBox on IdentityNestedCheckBox { mainCheckBox { __typename ...IdentityBasicCheckBox } subCheckboxList { __typename ...IdentityBasicCheckBox } }  fragment identityCancelButton on IdentityCancelButton { button { primary accessibility } action { analytics { __typename ...loginAnalyticsInteractionEvent } } }  fragment identityLegalConsentPopup on IdentityLegalConsentPopup { consentCheckBox { __typename ...identityNestedCheckBox } cancelButton { __typename ...identityCancelButton } continueButton { __typename ...identityAuthenticateButton } egdsSheet { __typename ...loginEGDSSheet } googleDisclaimerText termsAndConditionsText { __typename ...identitySpannableTextField } }  fragment singleTapSheetAction on SingleTapSheetAction { impressionAnalytics { __typename ...loginAnalyticsImpressionEvent } closeButtonAnalytics { __typename ...loginAnalyticsInteractionEvent } }  fragment identitySingleTapComponent on IdentitySingleTapComponent { authenticateAction { __typename ...identityAuthenticateAction } singleTapSheetAction { __typename ...singleTapSheetAction } }  fragment initialAuthFormSuccessResponse on InitialAuthFormSuccessResponse { continueButton { __typename ...identityAuthenticateButton } toolbar { __typename ...identityToolbar } description emailInputField { __typename ...identityTextInputField } termsAndConditionsFooterText { __typename ...identitySpannableTextField } regulationsFooterBlock { __typename ...regulationsFooterBlock } heading impressionAnalytics { __typename ...loginAnalyticsImpressionEvent } logoLockupComponent { __typename ...brandLogoLockup } mainSocialAuthBlock { __typename ...mainSocialAuthBlock } otherSocialAuthOptionsBlock { __typename ...otherSocialAuthOptionsBlock } legalConsentPopup { __typename ...identityLegalConsentPopup } identitySingleTapComponent { __typename ...identitySingleTapComponent } }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment initialAuthFormFailureResponse on InitialAuthFormFailureResponse { outcomeAnalytics { __typename ...identityAnalyticsOutcomeEvent } }  fragment initialAuthFormResponse on InitialAuthFormResponse { __typename ...initialAuthFormSuccessResponse ...initialAuthFormFailureResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: InitialAuthFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/q$b;", "Lma/y0$a;", "Lbw/q$c;", "initialAuthForm", "<init>", "(Lbw/q$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/q$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/q$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.q$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InitialAuthForm initialAuthForm;

        public Data(@NotNull InitialAuthForm initialAuthForm) {
            Intrinsics.checkNotNullParameter(initialAuthForm, "initialAuthForm");
            this.initialAuthForm = initialAuthForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InitialAuthForm getInitialAuthForm() {
            return this.initialAuthForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.initialAuthForm, ((Data) other).initialAuthForm);
        }

        public int hashCode() {
            return this.initialAuthForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(initialAuthForm=" + this.initialAuthForm + ")";
        }
    }

    /* compiled from: InitialAuthFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbw/q$c;", "", "", "__typename", "Ldw/x6;", "initialAuthFormResponse", "<init>", "(Ljava/lang/String;Ldw/x6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/x6;", "()Ldw/x6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.q$c, reason: from toString */
    public static final /* data */ class InitialAuthForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InitialAuthFormResponse initialAuthFormResponse;

        public InitialAuthForm(@NotNull String __typename, @NotNull InitialAuthFormResponse initialAuthFormResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(initialAuthFormResponse, "initialAuthFormResponse");
            this.__typename = __typename;
            this.initialAuthFormResponse = initialAuthFormResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InitialAuthFormResponse getInitialAuthFormResponse() {
            return this.initialAuthFormResponse;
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
            if (!(other instanceof InitialAuthForm)) {
                return false;
            }
            InitialAuthForm initialAuthForm = (InitialAuthForm) other;
            return Intrinsics.m123810e(this.__typename, initialAuthForm.__typename) && Intrinsics.m123810e(this.initialAuthFormResponse, initialAuthForm.initialAuthFormResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.initialAuthFormResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "InitialAuthForm(__typename=" + this.__typename + ", initialAuthFormResponse=" + this.initialAuthFormResponse + ")";
        }
    }

    public InitialAuthFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<IdentityClientContextInput> identityClientContextInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientContextInput, "identityClientContextInput");
        this.context = context;
        this.identityClientContextInput = identityClientContextInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C20789y0.f71627a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<IdentityClientContextInput> m30264b() {
        return this.identityClientContextInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30265a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialAuthFormQuery)) {
            return false;
        }
        InitialAuthFormQuery initialAuthFormQuery = (InitialAuthFormQuery) other;
        return Intrinsics.m123810e(this.context, initialAuthFormQuery.context) && Intrinsics.m123810e(this.identityClientContextInput, initialAuthFormQuery.identityClientContextInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.identityClientContextInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a9cd03eca19d3222e50f33b6def1d7e69241e9db1c5749df7f9f094b68533b6e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "initialAuthForm";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C33176q.f125017a.m98305a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20732a1.f71496a.m60713a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InitialAuthFormQuery(context=" + this.context + ", identityClientContextInput=" + this.identityClientContextInput + ")";
    }
}
