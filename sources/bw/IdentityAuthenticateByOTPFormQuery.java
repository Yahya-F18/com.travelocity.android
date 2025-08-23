package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20784w;
import cw.C20788y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.IdentityAuthenticateByOTPFormRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByOTPFormResponse;
import p300hw.C33167h;
import qa.InterfaceC62145g;

/* compiled from: IdentityAuthenticateByOTPFormQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(+%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lbw/h;", "Lma/y0;", "Lbw/h$b;", "Lmd0/u40;", "context", "Lmd0/ej1;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/ej1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/ej1;", "()Lmd0/ej1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.h, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAuthenticateByOTPFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f37036d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityAuthenticateByOTPFormRequestInput request;

    /* compiled from: IdentityAuthenticateByOTPFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/h$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30198a() {
            return "query identityAuthenticateByOTPForm($context: ContextInput!, $request: IdentityAuthenticateByOTPFormRequestInput!) { identityAuthenticateByOTPForm(context: $context, request: $request) { __typename ...identityAuthenticateByOTPFormResponse } }  fragment loginEGDSNumberInputField on EGDSNumberInputField { __typename label value required placeholder }  fragment loginRegexValidationRule on IdentityRegexValidationRule { __typename regex errorMessage }  fragment identityMatchValidationRule on IdentityMatchValidationRule { matchString message theme }  fragment identityCustomValidationRule on IdentityCustomValidationRule { __typename ...identityMatchValidationRule }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment loginNumberInputField on IdentityNumberInputField { input { __typename ...loginEGDSNumberInputField } validations { __typename ...loginRegexValidationRule } customValidations { __typename ...identityCustomValidationRule } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment loginIcon on Icon { id token }  fragment loginUIPrimaryButton on UIPrimaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identitySendCodeAction on IdentitySendCodeAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } sendCodeContext }  fragment identitySkipNowAction on IdentitySkipNowAction { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityVerifyOTPAction on IdentityVerifyOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityResendOTPAction on IdentityResendOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityVerifyEmailOTPAction on IdentityVerifyEmailOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifyEmailOTPContext }  fragment identityVerifyPasswordAction on IdentityVerifyPasswordAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifyPasswordContext }  fragment identityVerifySMSOTPAction on IdentityVerifySMSOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifySMSOTPContext }  fragment loginPrimaryButton on IdentityPrimaryButton { button { __typename ...loginUIPrimaryButton } action { __typename ...identitySendCodeAction ...identitySkipNowAction ...identityVerifyOTPAction ...identityResendOTPAction ...identityVerifyEmailOTPAction ...identityVerifyPasswordAction ...identityVerifySMSOTPAction } }  fragment loginClientSideAnalytics on ClientSideAnalytics { __typename referrerId linkName }  fragment loginUITertiaryButton on UITertiaryButton { __typename primary accessibility egdsElementId disabled icon { __typename ...loginIcon } analytics { __typename ...loginClientSideAnalytics } }  fragment identityResendEmailOTPAction on IdentityResendEmailOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } resendEmailOTPContext }  fragment identityResendSMSOTPAction on IdentityResendSMSOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } resendSMSOTPContext }  fragment identityResendCodeButton on IdentityResendCodeButton { __typename button { __typename ...loginUITertiaryButton } description timerText maxTimerInSeconds action { __typename ...identitySendCodeAction ...identitySkipNowAction ...identityVerifyOTPAction ...identityResendOTPAction ...identityResendEmailOTPAction ...identityResendSMSOTPAction } }  fragment loginUISecondaryButton on UISecondaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identitySendEmailOTPAction on IdentitySendEmailOTPAction { __typename sendEmailOTPContext accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityLoadVerifyPasswordAction on IdentityLoadVerifyPasswordAction { __typename loadVerifyPasswordContext analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identitySendSMSOTPAction on IdentitySendSMSOTPAction { __typename sendSMSOTPContext accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identitySecondaryButton on IdentitySecondaryButton { __typename button { __typename ...loginUISecondaryButton } action { __typename ...identitySendEmailOTPAction ...identityLoadVerifyPasswordAction ...identitySendSMSOTPAction } }  fragment loginEGDSSheetTypePerViewSize on EGDSSheetTypePerViewSize { __typename sheetType viewSize }  fragment loginEGDSSheet on EGDSSheet { __typename closeAccessibility closeText sheetTypes { __typename ...loginEGDSSheetTypePerViewSize } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment UIToolbarActionsFragment on UIToolbarActions { __typename primary { __typename ...uiTertiaryButtonFragment } secondaries { __typename ...uiTertiaryButtonFragment } }  fragment uiToolbarFragment on UIToolbar { __typename primary secondaries actions { __typename ...UIToolbarActionsFragment } }  fragment identityToolbar on IdentityToolbar { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } toolbar { __typename ...uiToolbarFragment } }  fragment identityButtonsSheet on IdentityButtonsSheet { __typename heading buttons { __typename ...identitySecondaryButton } sheet { __typename ...loginEGDSSheet } toolbar { __typename ...identityToolbar } }  fragment identityOpenSheetAction on IdentityOpenSheetAction { __typename sheet { __typename ...identityButtonsSheet } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityOtherOptionsButton on IdentityOtherOptionsButton { __typename button { __typename ...loginUITertiaryButton } clickAction { __typename ...identityOpenSheetAction } }  fragment loginTertiaryButton on IdentityTertiaryButton { button { __typename ...loginUITertiaryButton } action { __typename ...identitySendCodeAction ...identitySkipNowAction ...identityVerifyOTPAction ...identityResendOTPAction ...identityResendEmailOTPAction } }  fragment alternativeOTPButton on IdentityTertiaryButton { __typename button { __typename ...loginUITertiaryButton } action { __typename ...identitySendEmailOTPAction ...identitySendSMSOTPAction } }  fragment identityAuthenticateByOTPFormResponse on IdentityAuthenticateByOTPFormResponse { __typename heading description oneTimePasscodeField { __typename ...loginNumberInputField } continueButton { __typename ...loginPrimaryButton } resendCodeButton { __typename ...identityResendCodeButton } otherOptionsButton { __typename ...identityOtherOptionsButton } toolbar { __typename ...identityToolbar } usePasswordButton { __typename ...loginTertiaryButton } useAlternativeOTPButton { __typename ...alternativeOTPButton } analytics { __typename ...loginAnalyticsInteractionEvent ...loginAnalyticsImpressionEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityAuthenticateByOTPFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/h$b;", "Lma/y0$a;", "Lbw/h$c;", "identityAuthenticateByOTPForm", "<init>", "(Lbw/h$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/h$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/h$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.h$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAuthenticateByOTPForm identityAuthenticateByOTPForm;

        public Data(@NotNull IdentityAuthenticateByOTPForm identityAuthenticateByOTPForm) {
            Intrinsics.checkNotNullParameter(identityAuthenticateByOTPForm, "identityAuthenticateByOTPForm");
            this.identityAuthenticateByOTPForm = identityAuthenticateByOTPForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAuthenticateByOTPForm getIdentityAuthenticateByOTPForm() {
            return this.identityAuthenticateByOTPForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityAuthenticateByOTPForm, ((Data) other).identityAuthenticateByOTPForm);
        }

        public int hashCode() {
            return this.identityAuthenticateByOTPForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityAuthenticateByOTPForm=" + this.identityAuthenticateByOTPForm + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByOTPFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbw/h$c;", "", "", "__typename", "Ldw/t1;", "identityAuthenticateByOTPFormResponse", "<init>", "(Ljava/lang/String;Ldw/t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/t1;", "()Ldw/t1;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.h$c, reason: from toString */
    public static final /* data */ class IdentityAuthenticateByOTPForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse;

        public IdentityAuthenticateByOTPForm(@NotNull String __typename, @NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "identityAuthenticateByOTPFormResponse");
            this.__typename = __typename;
            this.identityAuthenticateByOTPFormResponse = identityAuthenticateByOTPFormResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAuthenticateByOTPFormResponse getIdentityAuthenticateByOTPFormResponse() {
            return this.identityAuthenticateByOTPFormResponse;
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
            if (!(other instanceof IdentityAuthenticateByOTPForm)) {
                return false;
            }
            IdentityAuthenticateByOTPForm identityAuthenticateByOTPForm = (IdentityAuthenticateByOTPForm) other;
            return Intrinsics.m123810e(this.__typename, identityAuthenticateByOTPForm.__typename) && Intrinsics.m123810e(this.identityAuthenticateByOTPFormResponse, identityAuthenticateByOTPForm.identityAuthenticateByOTPFormResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAuthenticateByOTPFormResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentityAuthenticateByOTPForm(__typename=" + this.__typename + ", identityAuthenticateByOTPFormResponse=" + this.identityAuthenticateByOTPFormResponse + ")";
        }
    }

    public IdentityAuthenticateByOTPFormQuery(@NotNull ContextInput context, @NotNull IdentityAuthenticateByOTPFormRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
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
        return C46463b.m146340d(C20784w.f71616a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final IdentityAuthenticateByOTPFormRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30198a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAuthenticateByOTPFormQuery)) {
            return false;
        }
        IdentityAuthenticateByOTPFormQuery identityAuthenticateByOTPFormQuery = (IdentityAuthenticateByOTPFormQuery) other;
        return Intrinsics.m123810e(this.context, identityAuthenticateByOTPFormQuery.context) && Intrinsics.m123810e(this.request, identityAuthenticateByOTPFormQuery.request);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "39d2ee15d83acc085a2eb4507b79d7ff840130d122a9407b46e56f84b8a578a5";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityAuthenticateByOTPForm";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C33167h.f124980a.m98296a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20788y.f71626a.m60806a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityAuthenticateByOTPFormQuery(context=" + this.context + ", request=" + this.request + ")";
    }
}
