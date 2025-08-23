package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20753h1;
import cw.C20759j1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.IdentityClientContextInput;
import md0.OnDevicePasswordStorageRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p191dw.OnDevicePasswordStorageResponse;
import p300hw.C33179t;
import qa.InterfaceC62145g;

/* compiled from: OnDevicePasswordStorageAuthSubmitMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lbw/t;", "Lma/q0;", "Lbw/t$b;", "Lmd0/u40;", "context", "Lmd0/rj1;", "identityClientContext", "Lmd0/nh2;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/rj1;Lmd0/nh2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/rj1;", "()Lmd0/rj1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/nh2;", "()Lmd0/nh2;", "d", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.t, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class OnDevicePasswordStorageAuthSubmitMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f37139e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityClientContextInput identityClientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final OnDevicePasswordStorageRequestInput request;

    /* compiled from: OnDevicePasswordStorageAuthSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/t$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.t$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30290a() {
            return "mutation onDevicePasswordStorageAuthSubmit($context: ContextInput!, $identityClientContext: IdentityClientContextInput!, $request: OnDevicePasswordStorageRequestInput!) { onDevicePasswordStorageAuthSubmit(context: $context, identityClientContext: $identityClientContext, request: $request) { __typename ...onDevicePasswordStorageResponse } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identityLoyaltyAmount on LoyaltyAmount { amount currencyCode formattedPrice formattedWholePrice roundedAmount }  fragment identityTierCreditsDetails on TierMaintenanceAndProgressCriteria { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityCurrentTierCredits on CurrentTierCredits { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...identityTierCreditsDetails } currentTierCredits { __typename ...identityCurrentTierCredits } currentTierCreditsEndDate enrolledInRewardsDate isAllowedToShopWithPoints isUserOneKey loyaltyAccountNumber loyaltyAmountAvailable loyaltyMembershipActive loyaltyMembershipName loyaltyMembershipNumber loyaltyMonetaryValue { __typename ...identityLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName reqUpgradeCredits { __typename ...identityTierCreditsDetails } tierProgressionCredit { __typename ...identityTierCreditsDetails } }  fragment identityProfile on Profile { emailAddress expUserId firstName lastName middleName tuid }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment onDevicePasswordStorageSuccessResponse on OnDevicePasswordStorageSuccessResponse { success backButtonAtoWidgets { __typename ...identityAccountTakeOverWidgetAction } loyaltyMembershipInfo { __typename ...identityLoyaltyMembershipInfo } profile { __typename ...identityProfile } redirectionContext { flowScenario authStepIdentifier authStepVariant cmsToken } outcomeAnalytics { __typename ...identityAnalyticsOutcomeEvent } }  fragment onDevicePasswordStorageFallbackResponse on OnDevicePasswordStorageFallbackResponse { authenticationFlowVariant backButtonAtoWidgets { __typename ...identityAccountTakeOverWidgetAction } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment identityErrorSummaryBannerFragment on IdentityErrorSummaryBanner { __typename summary { __typename ...uiBanner } }  fragment onDevicePasswordStorageFailureResponse on OnDevicePasswordStorageFailureResponse { banner { __typename ...identityErrorSummaryBannerFragment } accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } outcomeAnalytics { __typename ...identityAnalyticsOutcomeEvent } }  fragment onDevicePasswordStorageResponse on OnDevicePasswordStorageResponse { __typename ...onDevicePasswordStorageSuccessResponse ...onDevicePasswordStorageFallbackResponse ...onDevicePasswordStorageFailureResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: OnDevicePasswordStorageAuthSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/t$b;", "Lma/q0$a;", "Lbw/t$c;", "onDevicePasswordStorageAuthSubmit", "<init>", "(Lbw/t$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/t$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/t$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.t$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnDevicePasswordStorageAuthSubmit onDevicePasswordStorageAuthSubmit;

        public Data(OnDevicePasswordStorageAuthSubmit onDevicePasswordStorageAuthSubmit) {
            this.onDevicePasswordStorageAuthSubmit = onDevicePasswordStorageAuthSubmit;
        }

        /* renamed from: a, reason: from getter */
        public final OnDevicePasswordStorageAuthSubmit getOnDevicePasswordStorageAuthSubmit() {
            return this.onDevicePasswordStorageAuthSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.onDevicePasswordStorageAuthSubmit, ((Data) other).onDevicePasswordStorageAuthSubmit);
        }

        public int hashCode() {
            OnDevicePasswordStorageAuthSubmit onDevicePasswordStorageAuthSubmit = this.onDevicePasswordStorageAuthSubmit;
            if (onDevicePasswordStorageAuthSubmit == null) {
                return 0;
            }
            return onDevicePasswordStorageAuthSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(onDevicePasswordStorageAuthSubmit=" + this.onDevicePasswordStorageAuthSubmit + ")";
        }
    }

    /* compiled from: OnDevicePasswordStorageAuthSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbw/t$c;", "", "", "__typename", "Ldw/i8;", "onDevicePasswordStorageResponse", "<init>", "(Ljava/lang/String;Ldw/i8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/i8;", "()Ldw/i8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.t$c, reason: from toString */
    public static final /* data */ class OnDevicePasswordStorageAuthSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnDevicePasswordStorageResponse onDevicePasswordStorageResponse;

        public OnDevicePasswordStorageAuthSubmit(@NotNull String __typename, @NotNull OnDevicePasswordStorageResponse onDevicePasswordStorageResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onDevicePasswordStorageResponse, "onDevicePasswordStorageResponse");
            this.__typename = __typename;
            this.onDevicePasswordStorageResponse = onDevicePasswordStorageResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnDevicePasswordStorageResponse getOnDevicePasswordStorageResponse() {
            return this.onDevicePasswordStorageResponse;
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
            if (!(other instanceof OnDevicePasswordStorageAuthSubmit)) {
                return false;
            }
            OnDevicePasswordStorageAuthSubmit onDevicePasswordStorageAuthSubmit = (OnDevicePasswordStorageAuthSubmit) other;
            return Intrinsics.m123810e(this.__typename, onDevicePasswordStorageAuthSubmit.__typename) && Intrinsics.m123810e(this.onDevicePasswordStorageResponse, onDevicePasswordStorageAuthSubmit.onDevicePasswordStorageResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onDevicePasswordStorageResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDevicePasswordStorageAuthSubmit(__typename=" + this.__typename + ", onDevicePasswordStorageResponse=" + this.onDevicePasswordStorageResponse + ")";
        }
    }

    public OnDevicePasswordStorageAuthSubmitMutation(@NotNull ContextInput context, @NotNull IdentityClientContextInput identityClientContext, @NotNull OnDevicePasswordStorageRequestInput request) {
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
        return C46463b.m146340d(C20753h1.f71543a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final IdentityClientContextInput getIdentityClientContext() {
        return this.identityClientContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final OnDevicePasswordStorageRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30290a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnDevicePasswordStorageAuthSubmitMutation)) {
            return false;
        }
        OnDevicePasswordStorageAuthSubmitMutation onDevicePasswordStorageAuthSubmitMutation = (OnDevicePasswordStorageAuthSubmitMutation) other;
        return Intrinsics.m123810e(this.context, onDevicePasswordStorageAuthSubmitMutation.context) && Intrinsics.m123810e(this.identityClientContext, onDevicePasswordStorageAuthSubmitMutation.identityClientContext) && Intrinsics.m123810e(this.request, onDevicePasswordStorageAuthSubmitMutation.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.identityClientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "174eb535da841a46c62246d1f30d9d9aec105383ebf04577d770df9cb52ea904";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "onDevicePasswordStorageAuthSubmit";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33179t.f125029a.m98308a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20759j1.f71559a.m60758a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "OnDevicePasswordStorageAuthSubmitMutation(context=" + this.context + ", identityClientContext=" + this.identityClientContext + ", request=" + this.request + ")";
    }
}
