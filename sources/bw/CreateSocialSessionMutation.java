package bw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20745f;
import cw.C20748g;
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
import md0.OpenIdConnectInput;
import md0.hk1;
import md0.ol1;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p191dw.SocialSessionResponse;
import p300hw.C33161b;
import qa.InterfaceC62145g;

/* compiled from: CreateSocialSessionMutation.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00030-*BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b0\u0010/R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b1\u0010/¨\u00063"}, m122960d2 = {"Lbw/b;", "Lma/q0;", "Lbw/b$c;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/hk1;", "identityLoginType", "Lmd0/ol1;", "identitySocialType", "Lmd0/zi2;", "openIdConnectInput", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class CreateSocialSessionMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f36986f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<hk1> identityLoginType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ol1> identitySocialType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<OpenIdConnectInput> openIdConnectInput;

    /* compiled from: CreateSocialSessionMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30156a() {
            return "mutation CreateSocialSession($context: ContextInput!, $identityLoginType: IdentityLoginType, $identitySocialType: IdentitySocialType, $openIdConnectInput: OpenIdConnectInput) { createSocialSession(context: $context, identityLoginType: $identityLoginType, identitySocialType: $identitySocialType, openIdConnectInput: $openIdConnectInput) { __typename ...socialSessionResponse } }  fragment identityLoyaltyAmount on LoyaltyAmount { amount currencyCode formattedPrice formattedWholePrice roundedAmount }  fragment identityTierCreditsDetails on TierMaintenanceAndProgressCriteria { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityCurrentTierCredits on CurrentTierCredits { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...identityTierCreditsDetails } currentTierCredits { __typename ...identityCurrentTierCredits } currentTierCreditsEndDate enrolledInRewardsDate isAllowedToShopWithPoints isUserOneKey loyaltyAccountNumber loyaltyAmountAvailable loyaltyMembershipActive loyaltyMembershipName loyaltyMembershipNumber loyaltyMonetaryValue { __typename ...identityLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName reqUpgradeCredits { __typename ...identityTierCreditsDetails } tierProgressionCredit { __typename ...identityTierCreditsDetails } }  fragment identityProfile on Profile { emailAddress expUserId firstName lastName middleName tuid }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment clickStreamAnalytics on IdentityAnalyticsEvent { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent }  fragment socialSessionSuccessResponse on SocialSessionSuccessResponse { loyaltyMembershipInfo { __typename ...identityLoyaltyMembershipInfo } nonce onboardingAction profile { __typename ...identityProfile } analytics { __typename ...clickStreamAnalytics } }  fragment socialSessionFailureResponse on SocialSessionFailureResponse { analytics { __typename ...clickStreamAnalytics } }  fragment socialSessionResponse on SocialSessionResponse { __typename ...socialSessionSuccessResponse ...socialSessionFailureResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreateSocialSessionMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbw/b$b;", "", "", "__typename", "Ldw/i9;", "socialSessionResponse", "<init>", "(Ljava/lang/String;Ldw/i9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/i9;", "()Ldw/i9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.b$b, reason: from toString */
    public static final /* data */ class CreateSocialSession {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SocialSessionResponse socialSessionResponse;

        public CreateSocialSession(@NotNull String __typename, @NotNull SocialSessionResponse socialSessionResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(socialSessionResponse, "socialSessionResponse");
            this.__typename = __typename;
            this.socialSessionResponse = socialSessionResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SocialSessionResponse getSocialSessionResponse() {
            return this.socialSessionResponse;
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
            if (!(other instanceof CreateSocialSession)) {
                return false;
            }
            CreateSocialSession createSocialSession = (CreateSocialSession) other;
            return Intrinsics.m123810e(this.__typename, createSocialSession.__typename) && Intrinsics.m123810e(this.socialSessionResponse, createSocialSession.socialSessionResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.socialSessionResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateSocialSession(__typename=" + this.__typename + ", socialSessionResponse=" + this.socialSessionResponse + ")";
        }
    }

    /* compiled from: CreateSocialSessionMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/b$c;", "Lma/q0$a;", "Lbw/b$b;", "createSocialSession", "<init>", "(Lbw/b$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/b$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CreateSocialSession createSocialSession;

        public Data(CreateSocialSession createSocialSession) {
            this.createSocialSession = createSocialSession;
        }

        /* renamed from: a, reason: from getter */
        public final CreateSocialSession getCreateSocialSession() {
            return this.createSocialSession;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.createSocialSession, ((Data) other).createSocialSession);
        }

        public int hashCode() {
            CreateSocialSession createSocialSession = this.createSocialSession;
            if (createSocialSession == null) {
                return 0;
            }
            return createSocialSession.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(createSocialSession=" + this.createSocialSession + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreateSocialSessionMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends hk1> identityLoginType, @NotNull AbstractC46506w0<? extends ol1> identitySocialType, @NotNull AbstractC46506w0<OpenIdConnectInput> openIdConnectInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityLoginType, "identityLoginType");
        Intrinsics.checkNotNullParameter(identitySocialType, "identitySocialType");
        Intrinsics.checkNotNullParameter(openIdConnectInput, "openIdConnectInput");
        this.context = context;
        this.identityLoginType = identityLoginType;
        this.identitySocialType = identitySocialType;
        this.openIdConnectInput = openIdConnectInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C20745f.f71525a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<hk1> m30153b() {
        return this.identityLoginType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ol1> m30154c() {
        return this.identitySocialType;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<OpenIdConnectInput> m30155d() {
        return this.openIdConnectInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30156a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateSocialSessionMutation)) {
            return false;
        }
        CreateSocialSessionMutation createSocialSessionMutation = (CreateSocialSessionMutation) other;
        return Intrinsics.m123810e(this.context, createSocialSessionMutation.context) && Intrinsics.m123810e(this.identityLoginType, createSocialSessionMutation.identityLoginType) && Intrinsics.m123810e(this.identitySocialType, createSocialSessionMutation.identitySocialType) && Intrinsics.m123810e(this.openIdConnectInput, createSocialSessionMutation.openIdConnectInput);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.identityLoginType.hashCode()) * 31) + this.identitySocialType.hashCode()) * 31) + this.openIdConnectInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5ec29d800c6733f4e7fbcd34b50bb7f074c13c24c386a5277457a692d9fc0c01";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreateSocialSession";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33161b.f124956a.m98290a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20748g.f71534a.m60740a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreateSocialSessionMutation(context=" + this.context + ", identityLoginType=" + this.identityLoginType + ", identitySocialType=" + this.identitySocialType + ", openIdConnectInput=" + this.openIdConnectInput + ")";
    }
}
