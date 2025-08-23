package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20769o0;
import cw.C20775r0;
import java.io.IOException;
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
import md0.IdentityUserDetailsFormRequestInput;
import md0.UserCommunicationConsentSectionRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityUserDetailsFormErrorResponse;
import p191dw.IdentityUserDetailsFormSuccessResponse;
import p251fw.UserCommunicationConsentSectionResponse;
import p300hw.C33173n;
import qa.InterfaceC62145g;

/* compiled from: IdentityUserDetailsFormQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*-/(B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b(\u0010.¨\u00060"}, m122960d2 = {"Lbw/n;", "Lma/y0;", "Lbw/n$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/dm1;", ReqResponseLog.KEY_REQUEST, "Lmd0/mz4;", "consentRequest", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "d", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.n, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityUserDetailsFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f37082e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityUserDetailsFormRequestInput> request;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UserCommunicationConsentSectionRequestInput> consentRequest;

    /* compiled from: IdentityUserDetailsFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/n$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.n$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30239a() {
            return "query identityUserDetailsFormQuery($context: ContextInput!, $request: IdentityUserDetailsFormRequestInput, $consentRequest: UserCommunicationConsentSectionRequestInput) { identityUserDetailsForm(context: $context, request: $request) { __typename ...identityUserDetailsFormSuccessResponse ...identityUserDetailsFormErrorResponse } userCommunicationConsentSection(context: $context, request: $consentRequest) { __typename ...userCommunicationConsentSectionResponse } }  fragment egdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment loginRegexValidationRule on IdentityRegexValidationRule { __typename regex errorMessage }  fragment identityTextInputField on IdentityTextInputField { input { __typename ...egdsTextInputField } interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } regexValidations { __typename ...loginRegexValidationRule } }  fragment identityUserDetailsNameField on IdentityUserDetailsNameField { firstName { __typename ...identityTextInputField } lastName { __typename ...identityTextInputField } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identityUserDetailsSubmitAction on IdentityUserDetailsSubmitAction { interactionAnalytics { __typename ...loginAnalyticsInteractionEvent } accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } }  fragment loginIcon on Icon { id token }  fragment loginUIPrimaryButton on UIPrimaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identityUserDetailsSubmitButton on IdentityUserDetailsSubmitButton { submitAction { __typename ...identityUserDetailsSubmitAction } button { __typename ...loginUIPrimaryButton } }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment UIToolbarActionsFragment on UIToolbarActions { __typename primary { __typename ...uiTertiaryButtonFragment } secondaries { __typename ...uiTertiaryButtonFragment } }  fragment uiToolbarFragment on UIToolbar { __typename primary secondaries actions { __typename ...UIToolbarActionsFragment } }  fragment identityToolbar on IdentityToolbar { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } toolbar { __typename ...uiToolbarFragment } }  fragment identityUserDetailsFormSuccessResponse on IdentityUserDetailsFormSuccessResponse { heading description nameField { __typename ...identityUserDetailsNameField } continueButton { __typename ...identityUserDetailsSubmitButton } impressionAnalytics { __typename ...loginAnalyticsImpressionEvent } toolbar { __typename ...identityToolbar } }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment identityUserDetailsFormErrorResponse on IdentityUserDetailsFormErrorResponse { outcomeAnalytics { __typename ...identityAnalyticsOutcomeEvent } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment identityEGDSBasicCheckBoxFragment on EGDSBasicCheckBox { description egdsElementId enabled errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } value }  fragment identityBasicCheckBoxFragment on IdentityBasicCheckBox { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent } input { __typename ...identityEGDSBasicCheckBoxFragment } }  fragment userCommunicationConsentSectionResponse on UserCommunicationConsentSectionResponse { __typename marketingConsent { __typename ...identityBasicCheckBoxFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityUserDetailsFormQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw/n$b;", "Lma/y0$a;", "Lbw/n$c;", "identityUserDetailsForm", "Lbw/n$d;", "userCommunicationConsentSection", "<init>", "(Lbw/n$c;Lbw/n$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/n$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/n$c;", "e", "Lbw/n$d;", "b", "()Lbw/n$d;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.n$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityUserDetailsForm identityUserDetailsForm;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final UserCommunicationConsentSection userCommunicationConsentSection;

        public Data(@NotNull IdentityUserDetailsForm identityUserDetailsForm, UserCommunicationConsentSection userCommunicationConsentSection) {
            Intrinsics.checkNotNullParameter(identityUserDetailsForm, "identityUserDetailsForm");
            this.identityUserDetailsForm = identityUserDetailsForm;
            this.userCommunicationConsentSection = userCommunicationConsentSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityUserDetailsForm getIdentityUserDetailsForm() {
            return this.identityUserDetailsForm;
        }

        /* renamed from: b, reason: from getter */
        public final UserCommunicationConsentSection getUserCommunicationConsentSection() {
            return this.userCommunicationConsentSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.identityUserDetailsForm, data.identityUserDetailsForm) && Intrinsics.m123810e(this.userCommunicationConsentSection, data.userCommunicationConsentSection);
        }

        public int hashCode() {
            int iHashCode = this.identityUserDetailsForm.hashCode() * 31;
            UserCommunicationConsentSection userCommunicationConsentSection = this.userCommunicationConsentSection;
            return iHashCode + (userCommunicationConsentSection == null ? 0 : userCommunicationConsentSection.hashCode());
        }

        @NotNull
        public String toString() {
            return "Data(identityUserDetailsForm=" + this.identityUserDetailsForm + ", userCommunicationConsentSection=" + this.userCommunicationConsentSection + ")";
        }
    }

    /* compiled from: IdentityUserDetailsFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw/n$c;", "", "", "__typename", "Ldw/f5;", "identityUserDetailsFormSuccessResponse", "Ldw/c5;", "identityUserDetailsFormErrorResponse", "<init>", "(Ljava/lang/String;Ldw/f5;Ldw/c5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldw/f5;", "()Ldw/f5;", "Ldw/c5;", "()Ldw/c5;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.n$c, reason: from toString */
    public static final /* data */ class IdentityUserDetailsForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityUserDetailsFormErrorResponse identityUserDetailsFormErrorResponse;

        public IdentityUserDetailsForm(@NotNull String __typename, IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse, IdentityUserDetailsFormErrorResponse identityUserDetailsFormErrorResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityUserDetailsFormSuccessResponse = identityUserDetailsFormSuccessResponse;
            this.identityUserDetailsFormErrorResponse = identityUserDetailsFormErrorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityUserDetailsFormErrorResponse getIdentityUserDetailsFormErrorResponse() {
            return this.identityUserDetailsFormErrorResponse;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityUserDetailsFormSuccessResponse getIdentityUserDetailsFormSuccessResponse() {
            return this.identityUserDetailsFormSuccessResponse;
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
            if (!(other instanceof IdentityUserDetailsForm)) {
                return false;
            }
            IdentityUserDetailsForm identityUserDetailsForm = (IdentityUserDetailsForm) other;
            return Intrinsics.m123810e(this.__typename, identityUserDetailsForm.__typename) && Intrinsics.m123810e(this.identityUserDetailsFormSuccessResponse, identityUserDetailsForm.identityUserDetailsFormSuccessResponse) && Intrinsics.m123810e(this.identityUserDetailsFormErrorResponse, identityUserDetailsForm.identityUserDetailsFormErrorResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse = this.identityUserDetailsFormSuccessResponse;
            int iHashCode2 = (iHashCode + (identityUserDetailsFormSuccessResponse == null ? 0 : identityUserDetailsFormSuccessResponse.hashCode())) * 31;
            IdentityUserDetailsFormErrorResponse identityUserDetailsFormErrorResponse = this.identityUserDetailsFormErrorResponse;
            return iHashCode2 + (identityUserDetailsFormErrorResponse != null ? identityUserDetailsFormErrorResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IdentityUserDetailsForm(__typename=" + this.__typename + ", identityUserDetailsFormSuccessResponse=" + this.identityUserDetailsFormSuccessResponse + ", identityUserDetailsFormErrorResponse=" + this.identityUserDetailsFormErrorResponse + ")";
        }
    }

    /* compiled from: IdentityUserDetailsFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbw/n$d;", "", "", "__typename", "Lfw/z9;", "userCommunicationConsentSectionResponse", "<init>", "(Ljava/lang/String;Lfw/z9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/z9;", "()Lfw/z9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.n$d, reason: from toString */
    public static final /* data */ class UserCommunicationConsentSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UserCommunicationConsentSectionResponse userCommunicationConsentSectionResponse;

        public UserCommunicationConsentSection(@NotNull String __typename, @NotNull UserCommunicationConsentSectionResponse userCommunicationConsentSectionResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(userCommunicationConsentSectionResponse, "userCommunicationConsentSectionResponse");
            this.__typename = __typename;
            this.userCommunicationConsentSectionResponse = userCommunicationConsentSectionResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UserCommunicationConsentSectionResponse getUserCommunicationConsentSectionResponse() {
            return this.userCommunicationConsentSectionResponse;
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
            if (!(other instanceof UserCommunicationConsentSection)) {
                return false;
            }
            UserCommunicationConsentSection userCommunicationConsentSection = (UserCommunicationConsentSection) other;
            return Intrinsics.m123810e(this.__typename, userCommunicationConsentSection.__typename) && Intrinsics.m123810e(this.userCommunicationConsentSectionResponse, userCommunicationConsentSection.userCommunicationConsentSectionResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.userCommunicationConsentSectionResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserCommunicationConsentSection(__typename=" + this.__typename + ", userCommunicationConsentSectionResponse=" + this.userCommunicationConsentSectionResponse + ")";
        }
    }

    public IdentityUserDetailsFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<IdentityUserDetailsFormRequestInput> request, @NotNull AbstractC46506w0<UserCommunicationConsentSectionRequestInput> consentRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(consentRequest, "consentRequest");
        this.context = context;
        this.request = request;
        this.consentRequest = consentRequest;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<UserCommunicationConsentSectionRequestInput> m30236a() {
        return this.consentRequest;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C20769o0.f71581a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<IdentityUserDetailsFormRequestInput> m30238c() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30239a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityUserDetailsFormQuery)) {
            return false;
        }
        IdentityUserDetailsFormQuery identityUserDetailsFormQuery = (IdentityUserDetailsFormQuery) other;
        return Intrinsics.m123810e(this.context, identityUserDetailsFormQuery.context) && Intrinsics.m123810e(this.request, identityUserDetailsFormQuery.request) && Intrinsics.m123810e(this.consentRequest, identityUserDetailsFormQuery.consentRequest);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.request.hashCode()) * 31) + this.consentRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d49b5046e48dcd8d03cdedc91ad8e69b19e4391b270e43b3874185c999f688c3";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityUserDetailsFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C33173n.f125004a.m98302a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20775r0.f71597a.m60785a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityUserDetailsFormQuery(context=" + this.context + ", request=" + this.request + ", consentRequest=" + this.consentRequest + ")";
    }
}
