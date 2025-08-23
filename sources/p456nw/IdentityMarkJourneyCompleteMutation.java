package p456nw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.AccountMergeRequestContextInput;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p495ow.C58440a;
import p495ow.C58442c;
import pw.IdentityMarkJourneyCompleteResponseFragment;
import qa.InterfaceC62145g;
import rw.C66088a;

/* compiled from: IdentityMarkJourneyCompleteMutation.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(,&B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b&\u0010+¨\u0006-"}, m122960d2 = {"Lnw/a;", "Lma/q0;", "Lnw/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/q;", "accountMergeContext", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nw.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityMarkJourneyCompleteMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f223253d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AccountMergeRequestContextInput> accountMergeContext;

    /* compiled from: IdentityMarkJourneyCompleteMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lnw/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nw.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m175475a() {
            return "mutation identityMarkJourneyCompleteMutation($context: ContextInput!, $accountMergeContext: AccountMergeRequestContextInput) { identityMarkJourneyComplete(context: $context, accountMergeContext: $accountMergeContext) { __typename ...identityMarkJourneyCompleteResponseFragment } }  fragment identityLoyaltyAmount on LoyaltyAmount { amount currencyCode formattedPrice formattedWholePrice roundedAmount }  fragment identityTierCreditsDetails on TierMaintenanceAndProgressCriteria { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityCurrentTierCredits on CurrentTierCredits { amount { __typename ...identityLoyaltyAmount } hotelNights points tierName tripItems }  fragment identityLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...identityTierCreditsDetails } currentTierCredits { __typename ...identityCurrentTierCredits } currentTierCreditsEndDate enrolledInRewardsDate isAllowedToShopWithPoints isUserOneKey loyaltyAccountNumber loyaltyAmountAvailable loyaltyMembershipActive loyaltyMembershipName loyaltyMembershipNumber loyaltyMonetaryValue { __typename ...identityLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName reqUpgradeCredits { __typename ...identityTierCreditsDetails } tierProgressionCredit { __typename ...identityTierCreditsDetails } }  fragment identityProfile on Profile { emailAddress expUserId firstName lastName middleName tuid }  fragment identityRedirectionContext on IdentityRedirectionContext { authStepIdentifier authStepVariant cmsToken flowScenario redirectURL }  fragment identityMarkJourneyCompleteResponseFragment on AccountMergeMutationResponse { __typename redirectURL success outcomeAnalytics migrationContext migrationStepIdentifier loyaltyMembershipInfo { __typename ...identityLoyaltyMembershipInfo } profile { __typename ...identityProfile } redirectionContext { __typename ...identityRedirectionContext } }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityMarkJourneyCompleteMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lnw/a$b;", "Lma/q0$a;", "Lnw/a$c;", "identityMarkJourneyComplete", "<init>", "(Lnw/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnw/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnw/a$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nw.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityMarkJourneyComplete identityMarkJourneyComplete;

        public Data(@NotNull IdentityMarkJourneyComplete identityMarkJourneyComplete) {
            Intrinsics.checkNotNullParameter(identityMarkJourneyComplete, "identityMarkJourneyComplete");
            this.identityMarkJourneyComplete = identityMarkJourneyComplete;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityMarkJourneyComplete getIdentityMarkJourneyComplete() {
            return this.identityMarkJourneyComplete;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityMarkJourneyComplete, ((Data) other).identityMarkJourneyComplete);
        }

        public int hashCode() {
            return this.identityMarkJourneyComplete.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityMarkJourneyComplete=" + this.identityMarkJourneyComplete + ")";
        }
    }

    /* compiled from: IdentityMarkJourneyCompleteMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnw/a$c;", "", "", "__typename", "Lpw/a;", "identityMarkJourneyCompleteResponseFragment", "<init>", "(Ljava/lang/String;Lpw/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpw/a;", "()Lpw/a;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nw.a$c, reason: from toString */
    public static final /* data */ class IdentityMarkJourneyComplete {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityMarkJourneyCompleteResponseFragment identityMarkJourneyCompleteResponseFragment;

        public IdentityMarkJourneyComplete(@NotNull String __typename, @NotNull IdentityMarkJourneyCompleteResponseFragment identityMarkJourneyCompleteResponseFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityMarkJourneyCompleteResponseFragment, "identityMarkJourneyCompleteResponseFragment");
            this.__typename = __typename;
            this.identityMarkJourneyCompleteResponseFragment = identityMarkJourneyCompleteResponseFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityMarkJourneyCompleteResponseFragment getIdentityMarkJourneyCompleteResponseFragment() {
            return this.identityMarkJourneyCompleteResponseFragment;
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
            if (!(other instanceof IdentityMarkJourneyComplete)) {
                return false;
            }
            IdentityMarkJourneyComplete identityMarkJourneyComplete = (IdentityMarkJourneyComplete) other;
            return Intrinsics.m123810e(this.__typename, identityMarkJourneyComplete.__typename) && Intrinsics.m123810e(this.identityMarkJourneyCompleteResponseFragment, identityMarkJourneyComplete.identityMarkJourneyCompleteResponseFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityMarkJourneyCompleteResponseFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentityMarkJourneyComplete(__typename=" + this.__typename + ", identityMarkJourneyCompleteResponseFragment=" + this.identityMarkJourneyCompleteResponseFragment + ")";
        }
    }

    public IdentityMarkJourneyCompleteMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<AccountMergeRequestContextInput> accountMergeContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountMergeContext, "accountMergeContext");
        this.context = context;
        this.accountMergeContext = accountMergeContext;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AccountMergeRequestContextInput> m175473a() {
        return this.accountMergeContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C58440a.f232447a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m175475a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityMarkJourneyCompleteMutation)) {
            return false;
        }
        IdentityMarkJourneyCompleteMutation identityMarkJourneyCompleteMutation = (IdentityMarkJourneyCompleteMutation) other;
        return Intrinsics.m123810e(this.context, identityMarkJourneyCompleteMutation.context) && Intrinsics.m123810e(this.accountMergeContext, identityMarkJourneyCompleteMutation.accountMergeContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.accountMergeContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e7db6b175970c4f522d85921868a546a99448c01412cc9502c954317f5e27416";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityMarkJourneyCompleteMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C66088a.f265401a.m207310a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C58442c.f232453a.m182706a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityMarkJourneyCompleteMutation(context=" + this.context + ", accountMergeContext=" + this.accountMergeContext + ")";
    }
}
