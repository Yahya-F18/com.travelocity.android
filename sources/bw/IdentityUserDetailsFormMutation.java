package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20763l0;
import cw.C20767n0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.UserDetailsAndConsentRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p191dw.UserDetailsAndConsentSubmitFailureResponse;
import p191dw.UserDetailsAndConsentSubmitSuccessResponse;
import p300hw.C33172m;
import qa.InterfaceC62145g;

/* compiled from: IdentityUserDetailsFormMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(+%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lbw/m;", "Lma/q0;", "Lbw/m$b;", "Lmd0/u40;", "context", "Lmd0/oz4;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/oz4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/oz4;", "()Lmd0/oz4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.m, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityUserDetailsFormMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f37074d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UserDetailsAndConsentRequestInput request;

    /* compiled from: IdentityUserDetailsFormMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/m$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.m$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30231a() {
            return "mutation identityUserDetailsFormMutation($context: ContextInput!, $request: UserDetailsAndConsentRequestInput!) { userDetailsAndConsentSubmit(context: $context, request: $request) { __typename ...userDetailsAndConsentSubmitSuccessResponse ...userDetailsAndConsentSubmitFailureResponse } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment identityLoyaltyAmount on LoyaltyAmount { amount currencyCode formattedPrice formattedWholePrice roundedAmount }  fragment identityTierCreditsDetails on TierMaintenanceAndProgressCriteria { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityCurrentTierCredits on CurrentTierCredits { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...identityTierCreditsDetails } currentTierCredits { __typename ...identityCurrentTierCredits } currentTierCreditsEndDate enrolledInRewardsDate isAllowedToShopWithPoints isUserOneKey loyaltyAccountNumber loyaltyAmountAvailable loyaltyMembershipActive loyaltyMembershipName loyaltyMembershipNumber loyaltyMonetaryValue { __typename ...identityLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName reqUpgradeCredits { __typename ...identityTierCreditsDetails } tierProgressionCredit { __typename ...identityTierCreditsDetails } }  fragment identityProfile on Profile { emailAddress expUserId firstName lastName middleName tuid }  fragment userDetailsAndConsentSubmitSuccessResponse on UserDetailsAndConsentSubmitSuccessResponse { authStepIdentifier authStepVariant backButtonATOWidgets { __typename ...identityAccountTakeOverWidgetAction } cmsToken emailMarketingConsent migrationContext migrationStepIdentifier outcomeAnalytics { __typename ...identityAnalyticsOutcomeEvent } redirectURL scenario success loyaltyMembershipInfo { __typename ...identityLoyaltyMembershipInfo } profile { __typename ...identityProfile } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment identityErrorSummaryBannerFragment on IdentityErrorSummaryBanner { __typename summary { __typename ...uiBanner } }  fragment userDetailsAndConsentSubmitFailureResponse on UserDetailsAndConsentSubmitFailureResponse { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } banner { __typename ...identityErrorSummaryBannerFragment } outcomeAnalytics { __typename ...identityAnalyticsOutcomeEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityUserDetailsFormMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/m$b;", "Lma/q0$a;", "Lbw/m$c;", "userDetailsAndConsentSubmit", "<init>", "(Lbw/m$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/m$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/m$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.m$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UserDetailsAndConsentSubmit userDetailsAndConsentSubmit;

        public Data(@NotNull UserDetailsAndConsentSubmit userDetailsAndConsentSubmit) {
            Intrinsics.checkNotNullParameter(userDetailsAndConsentSubmit, "userDetailsAndConsentSubmit");
            this.userDetailsAndConsentSubmit = userDetailsAndConsentSubmit;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UserDetailsAndConsentSubmit getUserDetailsAndConsentSubmit() {
            return this.userDetailsAndConsentSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.userDetailsAndConsentSubmit, ((Data) other).userDetailsAndConsentSubmit);
        }

        public int hashCode() {
            return this.userDetailsAndConsentSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(userDetailsAndConsentSubmit=" + this.userDetailsAndConsentSubmit + ")";
        }
    }

    /* compiled from: IdentityUserDetailsFormMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw/m$c;", "", "", "__typename", "Ldw/u9;", "userDetailsAndConsentSubmitSuccessResponse", "Ldw/p9;", "userDetailsAndConsentSubmitFailureResponse", "<init>", "(Ljava/lang/String;Ldw/u9;Ldw/p9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldw/u9;", "()Ldw/u9;", "Ldw/p9;", "()Ldw/p9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.m$c, reason: from toString */
    public static final /* data */ class UserDetailsAndConsentSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UserDetailsAndConsentSubmitSuccessResponse userDetailsAndConsentSubmitSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UserDetailsAndConsentSubmitFailureResponse userDetailsAndConsentSubmitFailureResponse;

        public UserDetailsAndConsentSubmit(@NotNull String __typename, UserDetailsAndConsentSubmitSuccessResponse userDetailsAndConsentSubmitSuccessResponse, UserDetailsAndConsentSubmitFailureResponse userDetailsAndConsentSubmitFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.userDetailsAndConsentSubmitSuccessResponse = userDetailsAndConsentSubmitSuccessResponse;
            this.userDetailsAndConsentSubmitFailureResponse = userDetailsAndConsentSubmitFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final UserDetailsAndConsentSubmitFailureResponse getUserDetailsAndConsentSubmitFailureResponse() {
            return this.userDetailsAndConsentSubmitFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final UserDetailsAndConsentSubmitSuccessResponse getUserDetailsAndConsentSubmitSuccessResponse() {
            return this.userDetailsAndConsentSubmitSuccessResponse;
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
            if (!(other instanceof UserDetailsAndConsentSubmit)) {
                return false;
            }
            UserDetailsAndConsentSubmit userDetailsAndConsentSubmit = (UserDetailsAndConsentSubmit) other;
            return Intrinsics.m123810e(this.__typename, userDetailsAndConsentSubmit.__typename) && Intrinsics.m123810e(this.userDetailsAndConsentSubmitSuccessResponse, userDetailsAndConsentSubmit.userDetailsAndConsentSubmitSuccessResponse) && Intrinsics.m123810e(this.userDetailsAndConsentSubmitFailureResponse, userDetailsAndConsentSubmit.userDetailsAndConsentSubmitFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UserDetailsAndConsentSubmitSuccessResponse userDetailsAndConsentSubmitSuccessResponse = this.userDetailsAndConsentSubmitSuccessResponse;
            int iHashCode2 = (iHashCode + (userDetailsAndConsentSubmitSuccessResponse == null ? 0 : userDetailsAndConsentSubmitSuccessResponse.hashCode())) * 31;
            UserDetailsAndConsentSubmitFailureResponse userDetailsAndConsentSubmitFailureResponse = this.userDetailsAndConsentSubmitFailureResponse;
            return iHashCode2 + (userDetailsAndConsentSubmitFailureResponse != null ? userDetailsAndConsentSubmitFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UserDetailsAndConsentSubmit(__typename=" + this.__typename + ", userDetailsAndConsentSubmitSuccessResponse=" + this.userDetailsAndConsentSubmitSuccessResponse + ", userDetailsAndConsentSubmitFailureResponse=" + this.userDetailsAndConsentSubmitFailureResponse + ")";
        }
    }

    public IdentityUserDetailsFormMutation(@NotNull ContextInput context, @NotNull UserDetailsAndConsentRequestInput request) {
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
        return C46463b.m146340d(C20763l0.f71567a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UserDetailsAndConsentRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30231a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityUserDetailsFormMutation)) {
            return false;
        }
        IdentityUserDetailsFormMutation identityUserDetailsFormMutation = (IdentityUserDetailsFormMutation) other;
        return Intrinsics.m123810e(this.context, identityUserDetailsFormMutation.context) && Intrinsics.m123810e(this.request, identityUserDetailsFormMutation.request);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "294e0d9934f3f9c374fa476fd0e3716d2b4bfcbe2704f8d2e281488e2345b4b5";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityUserDetailsFormMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33172m.f125000a.m98301a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20767n0.f71577a.m60771a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityUserDetailsFormMutation(context=" + this.context + ", request=" + this.request + ")";
    }
}
