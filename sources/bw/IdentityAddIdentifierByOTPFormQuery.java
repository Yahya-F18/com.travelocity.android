package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20760k;
import cw.C20764m;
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
import md0.IdentityAddIdentifierByOTPFormRequestInput;
import md0.IdentityClientContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddIdentifierByOTPFormSuccessResponse;
import p300hw.C33163d;
import qa.InterfaceC62145g;

/* compiled from: IdentityAddIdentifierByOTPFormQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+.(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00062"}, m122960d2 = {"Lbw/d;", "Lma/y0;", "Lbw/d$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/rj1;", "identityClientContext", "Lmd0/bi1;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lma/w0;Lmd0/bi1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bi1;", "()Lmd0/bi1;", "d", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.d, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAddIdentifierByOTPFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f37002e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityClientContextInput> identityClientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityAddIdentifierByOTPFormRequestInput request;

    /* compiled from: IdentityAddIdentifierByOTPFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30169a() {
            return "query identityAddIdentifierByOTPForm($context: ContextInput!, $identityClientContext: IdentityClientContextInput, $request: IdentityAddIdentifierByOTPFormRequestInput!) { identityAddIdentifierByOTPForm(context: $context, identityClientContext: $identityClientContext, request: $request) { __typename ...identityAddIdentifierByOTPFormSuccessResponse } }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment loginIcon on Icon { id token }  fragment loginUIPrimaryButton on UIPrimaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identitySendCodeAction on IdentitySendCodeAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } sendCodeContext }  fragment identitySkipNowAction on IdentitySkipNowAction { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityVerifyOTPAction on IdentityVerifyOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityResendOTPAction on IdentityResendOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityVerifyEmailOTPAction on IdentityVerifyEmailOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifyEmailOTPContext }  fragment identityVerifyPasswordAction on IdentityVerifyPasswordAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifyPasswordContext }  fragment identityVerifySMSOTPAction on IdentityVerifySMSOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } verifySMSOTPContext }  fragment loginPrimaryButton on IdentityPrimaryButton { button { __typename ...loginUIPrimaryButton } action { __typename ...identitySendCodeAction ...identitySkipNowAction ...identityVerifyOTPAction ...identityResendOTPAction ...identityVerifyEmailOTPAction ...identityVerifyPasswordAction ...identityVerifySMSOTPAction } }  fragment loginEGDSNumberInputField on EGDSNumberInputField { __typename label value required placeholder }  fragment loginRegexValidationRule on IdentityRegexValidationRule { __typename regex errorMessage }  fragment identityMatchValidationRule on IdentityMatchValidationRule { matchString message theme }  fragment identityCustomValidationRule on IdentityCustomValidationRule { __typename ...identityMatchValidationRule }  fragment loginNumberInputField on IdentityNumberInputField { input { __typename ...loginEGDSNumberInputField } validations { __typename ...loginRegexValidationRule } customValidations { __typename ...identityCustomValidationRule } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment loginClientSideAnalytics on ClientSideAnalytics { __typename referrerId linkName }  fragment loginUITertiaryButton on UITertiaryButton { __typename primary accessibility egdsElementId disabled icon { __typename ...loginIcon } analytics { __typename ...loginClientSideAnalytics } }  fragment identityResendEmailOTPAction on IdentityResendEmailOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } resendEmailOTPContext }  fragment identityResendSMSOTPAction on IdentityResendSMSOTPAction { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } resendSMSOTPContext }  fragment identityResendCodeButton on IdentityResendCodeButton { __typename button { __typename ...loginUITertiaryButton } description timerText maxTimerInSeconds action { __typename ...identitySendCodeAction ...identitySkipNowAction ...identityVerifyOTPAction ...identityResendOTPAction ...identityResendEmailOTPAction ...identityResendSMSOTPAction } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment UIToolbarActionsFragment on UIToolbarActions { __typename primary { __typename ...uiTertiaryButtonFragment } secondaries { __typename ...uiTertiaryButtonFragment } }  fragment uiToolbarFragment on UIToolbar { __typename primary secondaries actions { __typename ...UIToolbarActionsFragment } }  fragment identityToolbar on IdentityToolbar { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } toolbar { __typename ...uiToolbarFragment } }  fragment identityAddIdentifierByOTPFormSuccessResponse on IdentityAddIdentifierByOTPFormSuccessResponse { heading description analytics { __typename ...loginAnalyticsInteractionEvent ...loginAnalyticsImpressionEvent } continueButton { __typename ...loginPrimaryButton } oneTimePasscodeField { __typename ...loginNumberInputField } resendCodeButton { __typename ...identityResendCodeButton } toolbar { __typename ...identityToolbar } verifyOTPFormContext }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityAddIdentifierByOTPFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/d$b;", "Lma/y0$a;", "Lbw/d$c;", "identityAddIdentifierByOTPForm", "<init>", "(Lbw/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/d$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.d$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAddIdentifierByOTPForm identityAddIdentifierByOTPForm;

        public Data(@NotNull IdentityAddIdentifierByOTPForm identityAddIdentifierByOTPForm) {
            Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPForm, "identityAddIdentifierByOTPForm");
            this.identityAddIdentifierByOTPForm = identityAddIdentifierByOTPForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAddIdentifierByOTPForm getIdentityAddIdentifierByOTPForm() {
            return this.identityAddIdentifierByOTPForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityAddIdentifierByOTPForm, ((Data) other).identityAddIdentifierByOTPForm);
        }

        public int hashCode() {
            return this.identityAddIdentifierByOTPForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityAddIdentifierByOTPForm=" + this.identityAddIdentifierByOTPForm + ")";
        }
    }

    /* compiled from: IdentityAddIdentifierByOTPFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbw/d$c;", "", "", "__typename", "Ldw/s;", "identityAddIdentifierByOTPFormSuccessResponse", "<init>", "(Ljava/lang/String;Ldw/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/s;", "()Ldw/s;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.d$c, reason: from toString */
    public static final /* data */ class IdentityAddIdentifierByOTPForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse;

        public IdentityAddIdentifierByOTPForm(@NotNull String __typename, IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityAddIdentifierByOTPFormSuccessResponse = identityAddIdentifierByOTPFormSuccessResponse;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAddIdentifierByOTPFormSuccessResponse getIdentityAddIdentifierByOTPFormSuccessResponse() {
            return this.identityAddIdentifierByOTPFormSuccessResponse;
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
            if (!(other instanceof IdentityAddIdentifierByOTPForm)) {
                return false;
            }
            IdentityAddIdentifierByOTPForm identityAddIdentifierByOTPForm = (IdentityAddIdentifierByOTPForm) other;
            return Intrinsics.m123810e(this.__typename, identityAddIdentifierByOTPForm.__typename) && Intrinsics.m123810e(this.identityAddIdentifierByOTPFormSuccessResponse, identityAddIdentifierByOTPForm.identityAddIdentifierByOTPFormSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse = this.identityAddIdentifierByOTPFormSuccessResponse;
            return iHashCode + (identityAddIdentifierByOTPFormSuccessResponse == null ? 0 : identityAddIdentifierByOTPFormSuccessResponse.hashCode());
        }

        @NotNull
        public String toString() {
            return "IdentityAddIdentifierByOTPForm(__typename=" + this.__typename + ", identityAddIdentifierByOTPFormSuccessResponse=" + this.identityAddIdentifierByOTPFormSuccessResponse + ")";
        }
    }

    public IdentityAddIdentifierByOTPFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<IdentityClientContextInput> identityClientContext, @NotNull IdentityAddIdentifierByOTPFormRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientContext, "identityClientContext");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.identityClientContext = identityClientContext;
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
        return C46463b.m146340d(C20760k.f71560a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<IdentityClientContextInput> m30167b() {
        return this.identityClientContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final IdentityAddIdentifierByOTPFormRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30169a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddIdentifierByOTPFormQuery)) {
            return false;
        }
        IdentityAddIdentifierByOTPFormQuery identityAddIdentifierByOTPFormQuery = (IdentityAddIdentifierByOTPFormQuery) other;
        return Intrinsics.m123810e(this.context, identityAddIdentifierByOTPFormQuery.context) && Intrinsics.m123810e(this.identityClientContext, identityAddIdentifierByOTPFormQuery.identityClientContext) && Intrinsics.m123810e(this.request, identityAddIdentifierByOTPFormQuery.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.identityClientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "91711213fa94a2a07fec0020edbc0adf2e8bb3c62791d43df1c272fbd3c4a1d5";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityAddIdentifierByOTPForm";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C33163d.f124964a.m98292a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20764m.f71570a.m60766a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityAddIdentifierByOTPFormQuery(context=" + this.context + ", identityClientContext=" + this.identityClientContext + ", request=" + this.request + ")";
    }
}
