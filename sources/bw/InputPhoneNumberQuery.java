package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20744e1;
import cw.C20750g1;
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
import md0.IdentityAddPhoneFormRequestInput;
import md0.IdentityClientContextInput;
import md0.IdentityClientInfoInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneFormFailureResponse;
import p191dw.IdentityAddPhoneFormNoActionSuccessResponse;
import p191dw.IdentityAddPhoneFormSuccessResponse;
import p191dw.IdentityAddPhoneReAuthenticationResponse;
import p300hw.C33178s;
import qa.InterfaceC62145g;

/* compiled from: InputPhoneNumberQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-0*B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105¨\u00067"}, m122960d2 = {"Lbw/s;", "Lma/y0;", "Lbw/s$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/rj1;", "identityClientContext", "Lmd0/sj1;", "identityClientInfo", "Lmd0/gi1;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lma/w0;Lmd0/sj1;Lmd0/gi1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/sj1;", "()Lmd0/sj1;", "d", "Lmd0/gi1;", "()Lmd0/gi1;", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InputPhoneNumberQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f37127f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityClientContextInput> identityClientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityClientInfoInput identityClientInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityAddPhoneFormRequestInput request;

    /* compiled from: InputPhoneNumberQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/s$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.s$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30280a() {
            return "query inputPhoneNumber($context: ContextInput!, $identityClientContext: IdentityClientContextInput, $identityClientInfo: IdentityClientInfoInput!, $request: IdentityAddPhoneFormRequestInput!) { identityAddPhoneCredentialForm(context: $context, identityClientContext: $identityClientContext, identityClientInfo: $identityClientInfo, request: $request) { __typename ...identityAddPhoneFormSuccessResponse ...identityAddPhoneFormNoActionSuccessResponse ...identityAddPhoneFormFailureResponse ...identityAddPhoneReAuthenticationResponse } }  fragment loginBasicSelect on EGDSBasicSelect { __typename label disabled readOnly options { __typename selected label value } }  fragment loginRegexValidationRule on IdentityRegexValidationRule { __typename regex errorMessage }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment loginIdentityBasicSelect on IdentityBasicSelect { input { __typename ...loginBasicSelect } validations { __typename ...loginRegexValidationRule } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment loginEGDSNumberInputField on EGDSNumberInputField { __typename label value required placeholder }  fragment identityMatchValidationRule on IdentityMatchValidationRule { matchString message theme }  fragment identityCustomValidationRule on IdentityCustomValidationRule { __typename ...identityMatchValidationRule }  fragment loginNumberInputField on IdentityNumberInputField { input { __typename ...loginEGDSNumberInputField } validations { __typename ...loginRegexValidationRule } customValidations { __typename ...identityCustomValidationRule } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment loginPhoneNumberField on IdentityPhoneNumberField { countryCode { __typename ...loginIdentityBasicSelect } phoneNumber { __typename ...loginNumberInputField } }  fragment loginIcon on Icon { id token }  fragment loginUIPrimaryButton on UIPrimaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identitySendCodeAction on IdentitySendCodeAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } sendCodeContext }  fragment identitySkipNowAction on IdentitySkipNowAction { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityVerifyOTPAction on IdentityVerifyOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityResendOTPAction on IdentityResendOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityVerifyEmailOTPAction on IdentityVerifyEmailOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifyEmailOTPContext }  fragment identityVerifyPasswordAction on IdentityVerifyPasswordAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifyPasswordContext }  fragment identityVerifySMSOTPAction on IdentityVerifySMSOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifySMSOTPContext }  fragment loginPrimaryButton on IdentityPrimaryButton { button { __typename ...loginUIPrimaryButton } action { __typename ...identitySendCodeAction ...identitySkipNowAction ...identityVerifyOTPAction ...identityResendOTPAction ...identityVerifyEmailOTPAction ...identityVerifyPasswordAction ...identityVerifySMSOTPAction } }  fragment loginClientSideAnalytics on ClientSideAnalytics { __typename referrerId linkName }  fragment loginUITertiaryButton on UITertiaryButton { __typename primary accessibility egdsElementId disabled icon { __typename ...loginIcon } analytics { __typename ...loginClientSideAnalytics } }  fragment identityResendEmailOTPAction on IdentityResendEmailOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } resendEmailOTPContext }  fragment loginTertiaryButton on IdentityTertiaryButton { button { __typename ...loginUITertiaryButton } action { __typename ...identitySendCodeAction ...identitySkipNowAction ...identityVerifyOTPAction ...identityResendOTPAction ...identityResendEmailOTPAction } }  fragment identityCancelAction on IdentityCancelAction { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityDeleteAction on IdentityDeleteAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } deleteContext }  fragment identityDeleteDialog on IdentityDeleteDialog { heading description cancelButton { button { __typename ...loginUITertiaryButton } action { __typename ...identityCancelAction } } deleteButton { button { __typename ...loginUIPrimaryButton } action { __typename ...identityDeleteAction } } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityDeleteDialogAction on IdentityDeleteDialogAction { dialog { __typename ...identityDeleteDialog } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment deletePhoneNumberButton on IdentityDeleteButton { button { __typename ...loginUITertiaryButton } clickAction { __typename ...identityDeleteDialogAction } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsIdentityStandardLink on EGDSStandardLink { text disabled linkTextSize: size egdsElementId iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment eGDSText on EGDSText { __typename ...egdsPlainText ...egdsIdentityStandardLink }  fragment eGDSSpannableTextItem on EGDSSpannableTextItem { __typename ...eGDSText }  fragment eGDSSpannableText on EGDSSpannableText { egdsElementId text inlineContent { __typename ...eGDSSpannableTextItem } }  fragment identityAnalyticsPair on IdentityAnalyticsPair { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } elementId }  fragment identitySpannableTextField on IdentitySpannableTextField { interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } text { __typename ...eGDSSpannableText } linkAnalytics { __typename ...identityAnalyticsPair } }  fragment identityAddPhoneFormSuccessResponse on IdentityAddPhoneFormSuccessResponse { heading description phoneNumberField { __typename ...loginPhoneNumberField } sendCodeButton { __typename ...loginPrimaryButton } skipNowButton { __typename ...loginTertiaryButton } deletePhoneNumberButton { __typename ...deletePhoneNumberButton } addPhoneFormContext privacyStatement { __typename ...identitySpannableTextField } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityAddPhoneFormNoActionSuccessResponse on IdentityAddPhoneFormNoActionSuccessResponse { __typename analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityAddPhoneFormFailureResponse on IdentityAddPhoneFormFailureResponse { __typename analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityAddPhoneReAuthenticationResponse on IdentityAddPhoneReAuthenticationResponse { __typename sendOTPContext accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: InputPhoneNumberQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/s$b;", "Lma/y0$a;", "Lbw/s$c;", "identityAddPhoneCredentialForm", "<init>", "(Lbw/s$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/s$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/s$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.s$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAddPhoneCredentialForm identityAddPhoneCredentialForm;

        public Data(@NotNull IdentityAddPhoneCredentialForm identityAddPhoneCredentialForm) {
            Intrinsics.checkNotNullParameter(identityAddPhoneCredentialForm, "identityAddPhoneCredentialForm");
            this.identityAddPhoneCredentialForm = identityAddPhoneCredentialForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAddPhoneCredentialForm getIdentityAddPhoneCredentialForm() {
            return this.identityAddPhoneCredentialForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityAddPhoneCredentialForm, ((Data) other).identityAddPhoneCredentialForm);
        }

        public int hashCode() {
            return this.identityAddPhoneCredentialForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityAddPhoneCredentialForm=" + this.identityAddPhoneCredentialForm + ")";
        }
    }

    /* compiled from: InputPhoneNumberQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0017\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Lbw/s$c;", "", "", "__typename", "Ldw/f0;", "identityAddPhoneFormSuccessResponse", "Ldw/c0;", "identityAddPhoneFormNoActionSuccessResponse", "Ldw/z;", "identityAddPhoneFormFailureResponse", "Ldw/n0;", "identityAddPhoneReAuthenticationResponse", "<init>", "(Ljava/lang/String;Ldw/f0;Ldw/c0;Ldw/z;Ldw/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ldw/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldw/f0;", "Ldw/c0;", "()Ldw/c0;", "d", "Ldw/z;", "()Ldw/z;", "Ldw/n0;", "()Ldw/n0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.s$c, reason: from toString */
    public static final /* data */ class IdentityAddPhoneCredentialForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneFormNoActionSuccessResponse identityAddPhoneFormNoActionSuccessResponse;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneFormFailureResponse identityAddPhoneFormFailureResponse;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse;

        public IdentityAddPhoneCredentialForm(@NotNull String __typename, IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, IdentityAddPhoneFormNoActionSuccessResponse identityAddPhoneFormNoActionSuccessResponse, IdentityAddPhoneFormFailureResponse identityAddPhoneFormFailureResponse, IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityAddPhoneFormSuccessResponse = identityAddPhoneFormSuccessResponse;
            this.identityAddPhoneFormNoActionSuccessResponse = identityAddPhoneFormNoActionSuccessResponse;
            this.identityAddPhoneFormFailureResponse = identityAddPhoneFormFailureResponse;
            this.identityAddPhoneReAuthenticationResponse = identityAddPhoneReAuthenticationResponse;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAddPhoneFormFailureResponse getIdentityAddPhoneFormFailureResponse() {
            return this.identityAddPhoneFormFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityAddPhoneFormNoActionSuccessResponse getIdentityAddPhoneFormNoActionSuccessResponse() {
            return this.identityAddPhoneFormNoActionSuccessResponse;
        }

        /* renamed from: c, reason: from getter */
        public final IdentityAddPhoneFormSuccessResponse getIdentityAddPhoneFormSuccessResponse() {
            return this.identityAddPhoneFormSuccessResponse;
        }

        /* renamed from: d, reason: from getter */
        public final IdentityAddPhoneReAuthenticationResponse getIdentityAddPhoneReAuthenticationResponse() {
            return this.identityAddPhoneReAuthenticationResponse;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityAddPhoneCredentialForm)) {
                return false;
            }
            IdentityAddPhoneCredentialForm identityAddPhoneCredentialForm = (IdentityAddPhoneCredentialForm) other;
            return Intrinsics.m123810e(this.__typename, identityAddPhoneCredentialForm.__typename) && Intrinsics.m123810e(this.identityAddPhoneFormSuccessResponse, identityAddPhoneCredentialForm.identityAddPhoneFormSuccessResponse) && Intrinsics.m123810e(this.identityAddPhoneFormNoActionSuccessResponse, identityAddPhoneCredentialForm.identityAddPhoneFormNoActionSuccessResponse) && Intrinsics.m123810e(this.identityAddPhoneFormFailureResponse, identityAddPhoneCredentialForm.identityAddPhoneFormFailureResponse) && Intrinsics.m123810e(this.identityAddPhoneReAuthenticationResponse, identityAddPhoneCredentialForm.identityAddPhoneReAuthenticationResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse = this.identityAddPhoneFormSuccessResponse;
            int iHashCode2 = (iHashCode + (identityAddPhoneFormSuccessResponse == null ? 0 : identityAddPhoneFormSuccessResponse.hashCode())) * 31;
            IdentityAddPhoneFormNoActionSuccessResponse identityAddPhoneFormNoActionSuccessResponse = this.identityAddPhoneFormNoActionSuccessResponse;
            int iHashCode3 = (iHashCode2 + (identityAddPhoneFormNoActionSuccessResponse == null ? 0 : identityAddPhoneFormNoActionSuccessResponse.hashCode())) * 31;
            IdentityAddPhoneFormFailureResponse identityAddPhoneFormFailureResponse = this.identityAddPhoneFormFailureResponse;
            int iHashCode4 = (iHashCode3 + (identityAddPhoneFormFailureResponse == null ? 0 : identityAddPhoneFormFailureResponse.hashCode())) * 31;
            IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse = this.identityAddPhoneReAuthenticationResponse;
            return iHashCode4 + (identityAddPhoneReAuthenticationResponse != null ? identityAddPhoneReAuthenticationResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IdentityAddPhoneCredentialForm(__typename=" + this.__typename + ", identityAddPhoneFormSuccessResponse=" + this.identityAddPhoneFormSuccessResponse + ", identityAddPhoneFormNoActionSuccessResponse=" + this.identityAddPhoneFormNoActionSuccessResponse + ", identityAddPhoneFormFailureResponse=" + this.identityAddPhoneFormFailureResponse + ", identityAddPhoneReAuthenticationResponse=" + this.identityAddPhoneReAuthenticationResponse + ")";
        }
    }

    public InputPhoneNumberQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<IdentityClientContextInput> identityClientContext, @NotNull IdentityClientInfoInput identityClientInfo, @NotNull IdentityAddPhoneFormRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientContext, "identityClientContext");
        Intrinsics.checkNotNullParameter(identityClientInfo, "identityClientInfo");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.identityClientContext = identityClientContext;
        this.identityClientInfo = identityClientInfo;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C20744e1.f71522a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<IdentityClientContextInput> m30277b() {
        return this.identityClientContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final IdentityClientInfoInput getIdentityClientInfo() {
        return this.identityClientInfo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final IdentityAddPhoneFormRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30280a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputPhoneNumberQuery)) {
            return false;
        }
        InputPhoneNumberQuery inputPhoneNumberQuery = (InputPhoneNumberQuery) other;
        return Intrinsics.m123810e(this.context, inputPhoneNumberQuery.context) && Intrinsics.m123810e(this.identityClientContext, inputPhoneNumberQuery.identityClientContext) && Intrinsics.m123810e(this.identityClientInfo, inputPhoneNumberQuery.identityClientInfo) && Intrinsics.m123810e(this.request, inputPhoneNumberQuery.request);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.identityClientContext.hashCode()) * 31) + this.identityClientInfo.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "14f337b7211538c3a70fe9dc6d743b30a71c9af2900e7e5b13908af0aae84dc2";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "inputPhoneNumber";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C33178s.f125025a.m98307a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20750g1.f71538a.m60743a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InputPhoneNumberQuery(context=" + this.context + ", identityClientContext=" + this.identityClientContext + ", identityClientInfo=" + this.identityClientInfo + ", request=" + this.request + ")";
    }
}
