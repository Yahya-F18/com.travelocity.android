package j03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import k03.C38584d;
import k03.C38586f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import o03.IdentityResponse;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import w03.C78661b;
import x03.C81278c3;
import x03.ContextInput;
import x03.IdentityClientInfoInput;
import x03.IdentitySubmitRequestInput;

/* compiled from: IdentityFormSubmitMutation.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(*.B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b(\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00062"}, m122960d2 = {"Lj03/b;", "Lma/q0;", "Lj03/b$b;", "Lx03/i;", "context", "Lma/w0;", "Lx03/d1;", "clientInfo", "Lx03/j2;", "submitRequest", "<init>", "(Lx03/i;Lma/w0;Lx03/j2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx03/i;", "b", "()Lx03/i;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx03/j2;", "()Lx03/j2;", "d", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j03.b, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityFormSubmitMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityClientInfoInput> clientInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentitySubmitRequestInput submitRequest;

    /* compiled from: IdentityFormSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lj03/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m107307a() {
            return "mutation identityFormSubmit($context: ContextInput!, $clientInfo: IdentityClientInfoInput, $submitRequest: IdentitySubmitRequestInput!) { identityFormSubmit(context: $context, identityClientInfo: $clientInfo, submitRequest: $submitRequest) { __typename ...identityResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { __typename referrerId linkName }  fragment sessionAction on IdentitySessionAction { session { name value domain expires httpOnly maxAge path secure } accessibility analytics { __typename ...clientSideAnalytics } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityATOWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identityRequestInputPair on IdentityRequestInputPair { __typename key value }  fragment identitySaveCredentialsInputIdsMapping on IdentitySaveCredentialsInputIdsMapping { userName password }  fragment identityAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment identityAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment identitySubmitAction on IdentitySubmitAction { accessibility analytics { __typename ...clientSideAnalytics } context atoActions { __typename ...identityATOWidgetAction } inputIds migrationContext requestInputPairList { __typename ...identityRequestInputPair } saveCredentialsInputIds { __typename ...identitySaveCredentialsInputIdsMapping } retrieveAtoLayout clickStreamAnalytics { __typename ...identityAnalyticsImpressionEvent ...identityAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent } }  fragment clientSideImpressionAnalytics on ClientSideImpressionEventAnalytics { __typename referrerId linkName }  fragment identitySignInInputIdsMapping on IdentitySignInInputIdsMapping { userName password }  fragment identityOneTapSelection on IdentityOneTapSelection { emailInputId googleSocialButtonId submitAction { __typename ...identitySubmitAction } submitButtonId clientSideImpressionEventAnalytics { __typename ...clientSideImpressionAnalytics } cancelAnalytics { __typename ...clientSideAnalytics } inputIdsMapping { __typename ...identitySignInInputIdsMapping } clientFailureAnalytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { __typename description id token withBackground size title theme }  fragment tertiaryButton on UITertiaryButton { __typename accessibility disabled egdsElementId icon { __typename ...icon } primary }  fragment toolbarAction on UIToolbarActions { __typename primary { __typename ...tertiaryButton } secondaries { __typename ...tertiaryButton } }  fragment blockProperties on IdentityBasicBlockProperties { alignment topSpace bottomSpace internalSpace hidden enabled }  fragment heading on EGDSHeading { egdsElementId headingType text }  fragment dismissAction on EGDSDismissAction { __typename label accessibility analytics { __typename ...clientSideAnalytics } }  fragment errorStandardMessageCard on EGDSStandardMessagingCard { __typename egdsElementId heading graphic { __typename ...icon } dismiss { __typename ...dismissAction } }  fragment requiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment regexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment minLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment maxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment forbiddenInputsValidation on IdentityForbiddenInputsValidation { errorMessage inputIds }  fragment regexCustomValidation on IdentityRegexCustomValidation { title pattern errorMessage successAccessibilityMessage }  fragment commonWordsValidation on IdentityCommonWordsValidation { errorMessage }  fragment validations on EGDSInputValidation { __typename ...requiredInputValidation ...regexInputValidation ...minLengthInputValidation ...maxLengthInputValidation ...forbiddenInputsValidation ...regexCustomValidation ...commonWordsValidation }  fragment emailInput on EGDSEmailInputField { egdsElementId placeholder stringLabel: label instructions value autofill validations { __typename ...validations } readOnly }  fragment passwordInput on EGDSPasswordInputField { egdsElementId placeholder stringLabel: label instructions value passwordVisible autofill validations { __typename ...validations } }  fragment stateField on IdentityValidationState { strengthIndicator validationSum stateAccessibilityMessage }  fragment progressBarField on IdentityProgressBar { title states { __typename ...stateField } }  fragment validationsListItems on IdentityValidationList { title icon validations { __typename ...validations } }  fragment passwordStrengthInput on IdentityPasswordStrengthComponent { passwordInput { __typename ...passwordInput } progressBar { __typename ...progressBarField } includeValidationsList { __typename ...validationsListItems } excludeValidationsList { __typename ...validationsListItems } defaultAccessibilityMessage errorAccessibilityMessage }  fragment textInput on EGDSTextInputField { egdsElementId placeholder stringLabel: label instructions value autofill validations { __typename ...validations } }  fragment plainText on EGDSPlainText { text }  fragment linkAction on UILinkAction { target resource { value } accessibility analytics { __typename ...clientSideAnalytics } }  fragment link on EGDSInlineLink { text size action { __typename ...linkAction } }  fragment spannableText on EGDSSpannableText { egdsElementId text contents { __typename ...plainText ...link } }  fragment checkBox on EGDSBasicCheckBox { egdsElementId name state enabled required egdsTextLabel: label { __typename ...plainText ...spannableText } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment primaryButton on UIPrimaryButton { primary icon { id token } analytics { __typename ...clientSideAnalytics } }  fragment noErrorRule on IdentityNoErrorRule { __typename elements }  fragment visibilityRule on IdentityVisibilityRule { __typename initialVisibility elements }  fragment availabilityRule on IdentityAvailabilityRule { __typename elements initialAvailability }  fragment clickStreamAnalytics on IdentityAnalyticsEvent { __typename ...identityAnalyticsImpressionEvent ...identityAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent }  fragment identityOtherOptionsSignInAction on IdentityOtherOptionsSignInAction { analytics { __typename ...clientSideAnalytics } accessibility redirectionLayout interactionAnalytics { __typename ...clickStreamAnalytics } analyticsPayloadType }  fragment identityLegalPopupAction on IdentityLegalPopupAction { analytics { __typename ...clientSideAnalytics } accessibility }  fragment identityButton on IdentityButton { egdsElementId element { __typename ...primaryButton ...tertiaryButton } rules { __typename ...noErrorRule ...visibilityRule ...availabilityRule } action { __typename ...identitySubmitAction ...identityOtherOptionsSignInAction ...identityLegalPopupAction } }  fragment mark on Mark { __typename id description token }  fragment identitySubmitPreAction on IdentitySubmitPreAction { showLegalPopup }  fragment identitySocialSubmitAction on IdentitySocialSubmitAction { __typename socialType nonce inputIds accessibility analytics { __typename ...clientSideAnalytics } cancelAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } clientFailureAnalytics { __typename ...clientSideAnalytics } atoActions { __typename ...identityATOWidgetAction } context requestInputPairList { __typename ...identityRequestInputPair } retrieveAtoLayout clickStreamAnalytics { __typename ...identityAnalyticsImpressionEvent ...identityAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent } preAction { __typename ...identitySubmitPreAction } popupShownAnalytics { __typename ...clientSideAnalytics } analyticsPayloadType }  fragment identitySocialSignInInputIdsMapping on IdentitySocialSignInInputIdsMapping { firstName lastName }  fragment identitySocialButton on IdentitySocialButton { __typename label egdsElementId mark { __typename ...mark } action { __typename ...identitySocialSubmitAction } inputIdsMapping { __typename ...identitySocialSignInInputIdsMapping } type }  fragment consentNestedCheckBox on IdentityConsentNestedCheckBox { __typename selectAllCheckbox { __typename ...checkBox } subCheckboxes { __typename ...checkBox } validationRules { __typename ...requiredInputValidation } }  fragment standardLink on EGDSStandardLink { text size disabled egdsElementId iconPosition action { __typename ...linkAction } icon { __typename ...icon } }  fragment identityTraderInfoComponent on IdentityTraderInfoComponent { contents heading }  fragment identityTraderInfoAction on IdentityTraderInfoAction { actionResponse { __typename ...identityTraderInfoComponent } analytics { __typename ...clientSideAnalytics } }  fragment identityTraderInfoLink on IdentityTraderInfoLink { label action { __typename ...identityTraderInfoAction } }  fragment identityInfoLinkComponent on IdentityInfoLinkComponent { contactUs { __typename ...standardLink } traderInformation { __typename ...identityTraderInfoLink } deleteData { __typename ...standardLink } }  fragment identityImg on Image { aspectRatio description thumbnailClickAnalytics { __typename ...clientSideAnalytics } url }  fragment uiToolBar on UIToolbar { __typename actions { __typename ...toolbarAction } }  fragment identityImage on IdentityImage { __typename image { __typename ...identityImg } overlayToolbar { __typename ...uiToolBar } analyticsPayloadType overlayToolbarAnalytics { __typename ...clickStreamAnalytics } }  fragment uiAction on UIAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment uiTertiaryButton on UITertiaryButton { accessibility action { __typename ...uiAction } analytics { __typename ...clientSideAnalytics } disabled icon { __typename ...icon } primary }  fragment identityResendButton on IdentityResendButton { action { __typename ...identitySubmitAction } buttonElement { __typename ...uiTertiaryButton } egdsElementId maxTimerInSeconds infoText timerText }  fragment egdsNumberInputField on EGDSNumberInputField { __typename egdsElementId errorMessage instructions max min placeholder readOnly stringLabelNullable: label step validations { __typename ...validations } value }  fragment identityText on IdentityText { egdsElementId plainText: text { __typename ...plainText } }  fragment identityImageGallery on IdentityImageGallery { brandLogoLockup { __typename ...mark } markTokenList placement }  fragment egdsToast on EGDSToast { egdsElementId text }  fragment identityLegalConsentNestedCheckBox on IdentityLegalConsentNestedCheckBox { egdsElementId rootCheckBox { __typename ...checkBox } subCheckboxes { __typename ...checkBox } validationRules { __typename ...requiredInputValidation } }  fragment EGDSSheetTypePerViewSize on EGDSSheetTypePerViewSize { sheetType viewSize }  fragment EGDSSheet on EGDSSheet { sheetTypes { __typename ...EGDSSheetTypePerViewSize } }  fragment identitySpannableTextField on IdentitySpannableTextField { text { __typename ...spannableText } interactionAnalytics { __typename ...clickStreamAnalytics } }  fragment identityLegalConsentPopupComponent on IdentityLegalConsentPopupComponent { egdsElementId consentCheckBox { __typename ...identityLegalConsentNestedCheckBox } continueButton { __typename ...identityButton } cancelButton { __typename ...identityButton } egdsSheet { __typename ...EGDSSheet } regulationInformationText { __typename ...identityText } termsAndConditionsText { __typename ...identitySpannableTextField } }  fragment basicBlock on IdentityBasicBlock { egdsElementId properties { __typename ...blockProperties } elements { __typename ...heading ...errorStandardMessageCard ...emailInput ...passwordInput ...passwordStrengthInput ...textInput ...checkBox ...spannableText ...identityButton ...identitySocialButton ...consentNestedCheckBox ...identityInfoLinkComponent ...identityImage ...identityResendButton ...egdsNumberInputField ...identityText ...standardLink ...identityImageGallery ...egdsToast ...identityLegalConsentPopupComponent } }  fragment section on IdentityLayoutSection { blocks { __typename ...basicBlock } layoutSpace { leftSpace rightSpace bottomSpace maxWidth } }  fragment identitySingleColumnComponentLayout on IdentitySingleColumnComponentLayout { egdsElementId identityOneTapSelection { __typename ...identityOneTapSelection } toolbar { actions { __typename ...toolbarAction } } top { __typename ...section } main { __typename ...section } popupLayoutSection { __typename ...section } }  fragment identitySuccessComponentLayout on IdentitySuccessComponentLayout { __typename primary secondary icon { __typename ...icon } }  fragment layout on IdentityComponentLayout { __typename ...identitySingleColumnComponentLayout ...identitySuccessComponentLayout }  fragment identityComponentLayout on IdentityComponentLayout { __typename ...layout }  fragment travelerProfile on Profile { tuid expUserId firstName middleName lastName emailAddress }  fragment tierMaintenanceAndProgressCriteria on TierMaintenanceAndProgressCriteria { __typename hotelNights tierName }  fragment travelerLoyaltyAmount on LoyaltyAmount { __typename amount currencyCode formattedPrice }  fragment travelerLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...tierMaintenanceAndProgressCriteria } enrolledInRewardsDate isAllowedToShopWithPoints loyaltyMembershipActive loyaltyMonetaryValue { __typename ...travelerLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName tierProgressionCredit { __typename ...tierMaintenanceAndProgressCriteria } isUserOneKey }  fragment migrationFlowContext on MigrationFlowContext { email flowIdentifier flowScenario }  fragment identitySuccessResponse on IdentitySuccessResponse { identitySessionAction { __typename ...sessionAction } identityComponentLayout { __typename ...identityComponentLayout } clientSideImpressionEventAnalytics { __typename ...clientSideImpressionAnalytics } identityRedirectAction { __typename ...linkAction } identitySuccessType identityLoginScenario profile { __typename ...travelerProfile } loyaltyMembershipInfo { __typename ...travelerLoyaltyMembershipInfo } analytics { __typename ...clickStreamAnalytics } flowContext { __typename ...migrationFlowContext } analyticsPayloadType isNumberCollectionEnabled }  fragment errorFieldSummary on IdentityUpdateErrorSummary { blockId elementId errorText heading }  fragment identityErrorResponse on IdentityErrorResponse { updateAction { actionForElement action { __typename ...identitySubmitAction } } errorFields { __typename ...errorFieldSummary } clientSideImpressionEventAnalytics { __typename ...clientSideImpressionAnalytics } }  fragment identityResendPasscodeSubmitResponse on IdentityResendPasscodeSubmitResponse { __typename }  fragment identityRetrieveATOResponse on IdentityRetrieveATOResponse { status atoActions { __typename ...identityATOWidgetAction } }  fragment identityResponse on IdentityResponse { __typename ...identitySuccessResponse ...identityErrorResponse ...identityResendPasscodeSubmitResponse ...identityRetrieveATOResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityFormSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lj03/b$b;", "Lma/q0$a;", "Lj03/b$c;", "identityFormSubmit", "<init>", "(Lj03/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lj03/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lj03/b$c;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityFormSubmit identityFormSubmit;

        public Data(IdentityFormSubmit identityFormSubmit) {
            this.identityFormSubmit = identityFormSubmit;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityFormSubmit getIdentityFormSubmit() {
            return this.identityFormSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityFormSubmit, ((Data) other).identityFormSubmit);
        }

        public int hashCode() {
            IdentityFormSubmit identityFormSubmit = this.identityFormSubmit;
            if (identityFormSubmit == null) {
                return 0;
            }
            return identityFormSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityFormSubmit=" + this.identityFormSubmit + ")";
        }
    }

    /* compiled from: IdentityFormSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj03/b$c;", "", "", "__typename", "Lo03/f4;", "identityResponse", "<init>", "(Ljava/lang/String;Lo03/f4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/f4;", "()Lo03/f4;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.b$c, reason: from toString */
    public static final /* data */ class IdentityFormSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityResponse identityResponse;

        public IdentityFormSubmit(@NotNull String __typename, @NotNull IdentityResponse identityResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityResponse, "identityResponse");
            this.__typename = __typename;
            this.identityResponse = identityResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityResponse getIdentityResponse() {
            return this.identityResponse;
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
            if (!(other instanceof IdentityFormSubmit)) {
                return false;
            }
            IdentityFormSubmit identityFormSubmit = (IdentityFormSubmit) other;
            return Intrinsics.m123810e(this.__typename, identityFormSubmit.__typename) && Intrinsics.m123810e(this.identityResponse, identityFormSubmit.identityResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentityFormSubmit(__typename=" + this.__typename + ", identityResponse=" + this.identityResponse + ")";
        }
    }

    public IdentityFormSubmitMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<IdentityClientInfoInput> clientInfo, @NotNull IdentitySubmitRequestInput submitRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(submitRequest, "submitRequest");
        this.context = context;
        this.clientInfo = clientInfo;
        this.submitRequest = submitRequest;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<IdentityClientInfoInput> m107304a() {
        return this.clientInfo;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C38584d.f149224a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final IdentitySubmitRequestInput getSubmitRequest() {
        return this.submitRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m107307a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityFormSubmitMutation)) {
            return false;
        }
        IdentityFormSubmitMutation identityFormSubmitMutation = (IdentityFormSubmitMutation) other;
        return Intrinsics.m123810e(this.context, identityFormSubmitMutation.context) && Intrinsics.m123810e(this.clientInfo, identityFormSubmitMutation.clientInfo) && Intrinsics.m123810e(this.submitRequest, identityFormSubmitMutation.submitRequest);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientInfo.hashCode()) * 31) + this.submitRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b4c8b194de883bb1491b42409844ac0f5423c4c72cbc896413f516aad61fa36a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityFormSubmit";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", C81278c3.INSTANCE.m257000a()).m146486e(C78661b.f322315a.m247014a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C38586f.f149228a.m115443a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityFormSubmitMutation(context=" + this.context + ", clientInfo=" + this.clientInfo + ", submitRequest=" + this.submitRequest + ")";
    }
}
