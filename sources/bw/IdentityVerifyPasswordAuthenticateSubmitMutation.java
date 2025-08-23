package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20783v0;
import cw.C20787x0;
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
import md0.IdentityClientContextInput;
import md0.IdentityVerifyPasswordPAuthenticationRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityVerifyPasswordAuthenticationFailureResponse;
import p191dw.IdentityVerifyPasswordAuthenticationSuccessResponse;
import p300hw.C33175p;
import qa.InterfaceC62145g;

/* compiled from: IdentityVerifyPasswordAuthenticateSubmitMutation.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+.(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00062"}, m122960d2 = {"Lbw/p;", "Lma/q0;", "Lbw/p$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/rj1;", "identityClientContext", "Lmd0/um1;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lma/w0;Lmd0/um1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/um1;", "()Lmd0/um1;", "d", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.p, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityVerifyPasswordAuthenticateSubmitMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f37103e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityClientContextInput> identityClientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityVerifyPasswordPAuthenticationRequestInput request;

    /* compiled from: IdentityVerifyPasswordAuthenticateSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/p$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30258a() {
            return "mutation identityVerifyPasswordAuthenticateSubmit($context: ContextInput!, $identityClientContext: IdentityClientContextInput, $request: IdentityVerifyPasswordPAuthenticationRequestInput!) { identityVerifyPasswordAuthenticateSubmit(context: $context, identityClientContext: $identityClientContext, request: $request) { __typename ...identityVerifyPasswordAuthenticationFailureResponse ...identityVerifyPasswordAuthenticationSuccessResponse } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment identityErrorSummaryBannerFragment on IdentityErrorSummaryBanner { __typename summary { __typename ...uiBanner } }  fragment identityVerifyPasswordAuthenticationFailureResponse on IdentityVerifyPasswordAuthenticationFailureResponse { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent } banner { __typename ...identityErrorSummaryBannerFragment } }  fragment identityLoyaltyAmount on LoyaltyAmount { amount currencyCode formattedPrice formattedWholePrice roundedAmount }  fragment identityTierCreditsDetails on TierMaintenanceAndProgressCriteria { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityCurrentTierCredits on CurrentTierCredits { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...identityTierCreditsDetails } currentTierCredits { __typename ...identityCurrentTierCredits } currentTierCreditsEndDate enrolledInRewardsDate isAllowedToShopWithPoints isUserOneKey loyaltyAccountNumber loyaltyAmountAvailable loyaltyMembershipActive loyaltyMembershipName loyaltyMembershipNumber loyaltyMonetaryValue { __typename ...identityLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName reqUpgradeCredits { __typename ...identityTierCreditsDetails } tierProgressionCredit { __typename ...identityTierCreditsDetails } }  fragment identityProfile on Profile { emailAddress expUserId firstName lastName middleName tuid }  fragment identityVerifyPasswordAuthenticationSuccessResponse on IdentityVerifyPasswordAuthenticationSuccessResponse { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent } loyaltyMembershipInfo { __typename ...identityLoyaltyMembershipInfo } profile { __typename ...identityProfile } success redirectionContext flowType loginType pageName loginStepIdentifier authStepVariant cmsToken flowScenario }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityVerifyPasswordAuthenticateSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/p$b;", "Lma/q0$a;", "Lbw/p$c;", "identityVerifyPasswordAuthenticateSubmit", "<init>", "(Lbw/p$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/p$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/p$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.p$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityVerifyPasswordAuthenticateSubmit identityVerifyPasswordAuthenticateSubmit;

        public Data(IdentityVerifyPasswordAuthenticateSubmit identityVerifyPasswordAuthenticateSubmit) {
            this.identityVerifyPasswordAuthenticateSubmit = identityVerifyPasswordAuthenticateSubmit;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityVerifyPasswordAuthenticateSubmit getIdentityVerifyPasswordAuthenticateSubmit() {
            return this.identityVerifyPasswordAuthenticateSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityVerifyPasswordAuthenticateSubmit, ((Data) other).identityVerifyPasswordAuthenticateSubmit);
        }

        public int hashCode() {
            IdentityVerifyPasswordAuthenticateSubmit identityVerifyPasswordAuthenticateSubmit = this.identityVerifyPasswordAuthenticateSubmit;
            if (identityVerifyPasswordAuthenticateSubmit == null) {
                return 0;
            }
            return identityVerifyPasswordAuthenticateSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityVerifyPasswordAuthenticateSubmit=" + this.identityVerifyPasswordAuthenticateSubmit + ")";
        }
    }

    /* compiled from: IdentityVerifyPasswordAuthenticateSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw/p$c;", "", "", "__typename", "Ldw/h6;", "identityVerifyPasswordAuthenticationFailureResponse", "Ldw/m6;", "identityVerifyPasswordAuthenticationSuccessResponse", "<init>", "(Ljava/lang/String;Ldw/h6;Ldw/m6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldw/h6;", "()Ldw/h6;", "Ldw/m6;", "()Ldw/m6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.p$c, reason: from toString */
    public static final /* data */ class IdentityVerifyPasswordAuthenticateSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityVerifyPasswordAuthenticationFailureResponse identityVerifyPasswordAuthenticationFailureResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityVerifyPasswordAuthenticationSuccessResponse identityVerifyPasswordAuthenticationSuccessResponse;

        public IdentityVerifyPasswordAuthenticateSubmit(@NotNull String __typename, IdentityVerifyPasswordAuthenticationFailureResponse identityVerifyPasswordAuthenticationFailureResponse, IdentityVerifyPasswordAuthenticationSuccessResponse identityVerifyPasswordAuthenticationSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityVerifyPasswordAuthenticationFailureResponse = identityVerifyPasswordAuthenticationFailureResponse;
            this.identityVerifyPasswordAuthenticationSuccessResponse = identityVerifyPasswordAuthenticationSuccessResponse;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityVerifyPasswordAuthenticationFailureResponse getIdentityVerifyPasswordAuthenticationFailureResponse() {
            return this.identityVerifyPasswordAuthenticationFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityVerifyPasswordAuthenticationSuccessResponse getIdentityVerifyPasswordAuthenticationSuccessResponse() {
            return this.identityVerifyPasswordAuthenticationSuccessResponse;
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
            if (!(other instanceof IdentityVerifyPasswordAuthenticateSubmit)) {
                return false;
            }
            IdentityVerifyPasswordAuthenticateSubmit identityVerifyPasswordAuthenticateSubmit = (IdentityVerifyPasswordAuthenticateSubmit) other;
            return Intrinsics.m123810e(this.__typename, identityVerifyPasswordAuthenticateSubmit.__typename) && Intrinsics.m123810e(this.identityVerifyPasswordAuthenticationFailureResponse, identityVerifyPasswordAuthenticateSubmit.identityVerifyPasswordAuthenticationFailureResponse) && Intrinsics.m123810e(this.identityVerifyPasswordAuthenticationSuccessResponse, identityVerifyPasswordAuthenticateSubmit.identityVerifyPasswordAuthenticationSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityVerifyPasswordAuthenticationFailureResponse identityVerifyPasswordAuthenticationFailureResponse = this.identityVerifyPasswordAuthenticationFailureResponse;
            int iHashCode2 = (iHashCode + (identityVerifyPasswordAuthenticationFailureResponse == null ? 0 : identityVerifyPasswordAuthenticationFailureResponse.hashCode())) * 31;
            IdentityVerifyPasswordAuthenticationSuccessResponse identityVerifyPasswordAuthenticationSuccessResponse = this.identityVerifyPasswordAuthenticationSuccessResponse;
            return iHashCode2 + (identityVerifyPasswordAuthenticationSuccessResponse != null ? identityVerifyPasswordAuthenticationSuccessResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IdentityVerifyPasswordAuthenticateSubmit(__typename=" + this.__typename + ", identityVerifyPasswordAuthenticationFailureResponse=" + this.identityVerifyPasswordAuthenticationFailureResponse + ", identityVerifyPasswordAuthenticationSuccessResponse=" + this.identityVerifyPasswordAuthenticationSuccessResponse + ")";
        }
    }

    public IdentityVerifyPasswordAuthenticateSubmitMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<IdentityClientContextInput> identityClientContext, @NotNull IdentityVerifyPasswordPAuthenticationRequestInput request) {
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
        return C46463b.m146340d(C20783v0.f71613a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<IdentityClientContextInput> m30256b() {
        return this.identityClientContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final IdentityVerifyPasswordPAuthenticationRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30258a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityVerifyPasswordAuthenticateSubmitMutation)) {
            return false;
        }
        IdentityVerifyPasswordAuthenticateSubmitMutation identityVerifyPasswordAuthenticateSubmitMutation = (IdentityVerifyPasswordAuthenticateSubmitMutation) other;
        return Intrinsics.m123810e(this.context, identityVerifyPasswordAuthenticateSubmitMutation.context) && Intrinsics.m123810e(this.identityClientContext, identityVerifyPasswordAuthenticateSubmitMutation.identityClientContext) && Intrinsics.m123810e(this.request, identityVerifyPasswordAuthenticateSubmitMutation.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.identityClientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e8f2f9dbbb6c73b6e421a32c3c92645d0782798e4223d62b147fcdf687a7c9b5";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityVerifyPasswordAuthenticateSubmit";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33175p.f125013a.m98304a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20787x0.f71625a.m60805a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityVerifyPasswordAuthenticateSubmitMutation(context=" + this.context + ", identityClientContext=" + this.identityClientContext + ", request=" + this.request + ")";
    }
}
