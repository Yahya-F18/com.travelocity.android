package com.expedia.bookings.loyalty.onboarding;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingSection;
import com.expedia.util.RouterBucketingUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingSectionSource.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001Bu\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001eJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b!\u0010\u001aJ\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0017¢\u0006\u0004\b#\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010&R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionSource;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lmr3/a;", "Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingInitialSection;", "universalOnboardingInitialSection", "Lcom/expedia/bookings/loyalty/onboarding/UniversalLoginSection;", "universalLoginSection", "Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingPostSection;", "universalOnboardingPostSection", "Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingContextualSection;", "universalOnboardingContextualSection", "Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingSection;", "oiOnboardingSection", "Lcom/expedia/bookings/loyalty/onboarding/HybridLoginOnboardingSection;", "hybridLoginOnboardingSection", "Lcom/expedia/bookings/loyalty/onboarding/HybridLoginEligibilityProvider;", "hybridLoginEligibilityProvider", "Lcom/expedia/util/RouterBucketingUtil;", "routerBucketingUtil", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lmr3/a;Lmr3/a;Lmr3/a;Lmr3/a;Lmr3/a;Lmr3/a;Lcom/expedia/bookings/loyalty/onboarding/HybridLoginEligibilityProvider;Lcom/expedia/util/RouterBucketingUtil;)V", "", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "getOneKeyOnboardingFlowSections", "()Ljava/util/List;", "getOneIdentityOnboardingFlowSections", "", "isFullScreenHybridLoginEnabled", "()Z", "isOneKeyOnboardingFlowEnabled", "isOneIdentityOnboardingFlowEnabled", "prepareSections", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionPrefetcher;", "generatePrefetchers", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lmr3/a;", "Lcom/expedia/bookings/loyalty/onboarding/HybridLoginEligibilityProvider;", "Lcom/expedia/util/RouterBucketingUtil;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OnboardingSectionSource {
    public static final int $stable = 8;

    @NotNull
    private final HybridLoginEligibilityProvider hybridLoginEligibilityProvider;

    @NotNull
    private final InterfaceC53109a<HybridLoginOnboardingSection> hybridLoginOnboardingSection;

    @NotNull
    private final InterfaceC53109a<OneIdentityOnboardingSection> oiOnboardingSection;

    @NotNull
    private final RouterBucketingUtil routerBucketingUtil;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC53109a<UniversalLoginSection> universalLoginSection;

    @NotNull
    private final InterfaceC53109a<UniversalOnboardingContextualSection> universalOnboardingContextualSection;

    @NotNull
    private final InterfaceC53109a<UniversalOnboardingInitialSection> universalOnboardingInitialSection;

    @NotNull
    private final InterfaceC53109a<UniversalOnboardingPostSection> universalOnboardingPostSection;

    public OnboardingSectionSource(@NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC53109a<UniversalOnboardingInitialSection> universalOnboardingInitialSection, @NotNull InterfaceC53109a<UniversalLoginSection> universalLoginSection, @NotNull InterfaceC53109a<UniversalOnboardingPostSection> universalOnboardingPostSection, @NotNull InterfaceC53109a<UniversalOnboardingContextualSection> universalOnboardingContextualSection, @NotNull InterfaceC53109a<OneIdentityOnboardingSection> oiOnboardingSection, @NotNull InterfaceC53109a<HybridLoginOnboardingSection> hybridLoginOnboardingSection, @NotNull HybridLoginEligibilityProvider hybridLoginEligibilityProvider, @NotNull RouterBucketingUtil routerBucketingUtil) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(universalOnboardingInitialSection, "universalOnboardingInitialSection");
        Intrinsics.checkNotNullParameter(universalLoginSection, "universalLoginSection");
        Intrinsics.checkNotNullParameter(universalOnboardingPostSection, "universalOnboardingPostSection");
        Intrinsics.checkNotNullParameter(universalOnboardingContextualSection, "universalOnboardingContextualSection");
        Intrinsics.checkNotNullParameter(oiOnboardingSection, "oiOnboardingSection");
        Intrinsics.checkNotNullParameter(hybridLoginOnboardingSection, "hybridLoginOnboardingSection");
        Intrinsics.checkNotNullParameter(hybridLoginEligibilityProvider, "hybridLoginEligibilityProvider");
        Intrinsics.checkNotNullParameter(routerBucketingUtil, "routerBucketingUtil");
        this.tnLEvaluator = tnLEvaluator;
        this.universalOnboardingInitialSection = universalOnboardingInitialSection;
        this.universalLoginSection = universalLoginSection;
        this.universalOnboardingPostSection = universalOnboardingPostSection;
        this.universalOnboardingContextualSection = universalOnboardingContextualSection;
        this.oiOnboardingSection = oiOnboardingSection;
        this.hybridLoginOnboardingSection = hybridLoginOnboardingSection;
        this.hybridLoginEligibilityProvider = hybridLoginEligibilityProvider;
        this.routerBucketingUtil = routerBucketingUtil;
    }

    private final List<OnboardingSection> getOneIdentityOnboardingFlowSections() {
        return isFullScreenHybridLoginEnabled() ? C41063f.m123530q(this.hybridLoginOnboardingSection.get(), this.oiOnboardingSection.get()) : C41063f.m123530q(this.universalOnboardingInitialSection.get(), this.universalLoginSection.get(), this.oiOnboardingSection.get());
    }

    private final List<OnboardingSection> getOneKeyOnboardingFlowSections() {
        return isFullScreenHybridLoginEnabled() ? C41063f.m123530q(this.hybridLoginOnboardingSection.get(), this.oiOnboardingSection.get(), this.universalOnboardingPostSection.get(), this.universalOnboardingContextualSection.get()) : C41063f.m123530q(this.universalOnboardingInitialSection.get(), this.universalLoginSection.get(), this.oiOnboardingSection.get(), this.universalOnboardingPostSection.get(), this.universalOnboardingContextualSection.get());
    }

    private final boolean isFullScreenHybridLoginEnabled() {
        return this.hybridLoginEligibilityProvider.isUserEligibleToSeeHybridLogin() && this.tnLEvaluator.isVariant(TnLMVTValue.HYBRID_LOGIN_FULL_SCREEN_EXPERIENCE, true);
    }

    private final boolean isOneIdentityOnboardingFlowEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.ONBOARDING_FLOW_ONEIDENTITY, true);
    }

    private final boolean isOneKeyOnboardingFlowEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.ONBOARDING_FLOW_ONEKEY, true);
    }

    @NotNull
    public final List<OnboardingSectionPrefetcher> generatePrefetchers() {
        ArrayList arrayList = new ArrayList();
        if (this.routerBucketingUtil.isOnboardingPrefetchPostSectionEnabled()) {
            UniversalOnboardingPostSection universalOnboardingPostSection = this.universalOnboardingPostSection.get();
            Intrinsics.checkNotNullExpressionValue(universalOnboardingPostSection, "get(...)");
            arrayList.add(universalOnboardingPostSection);
        }
        if (this.routerBucketingUtil.isOnboardingPrefetchInitialSectionEnabled()) {
            UniversalOnboardingInitialSection universalOnboardingInitialSection = this.universalOnboardingInitialSection.get();
            Intrinsics.checkNotNullExpressionValue(universalOnboardingInitialSection, "get(...)");
            arrayList.add(universalOnboardingInitialSection);
        }
        return arrayList;
    }

    @NotNull
    public final List<OnboardingSection> prepareSections() {
        return isOneKeyOnboardingFlowEnabled() ? getOneKeyOnboardingFlowSections() : isOneIdentityOnboardingFlowEnabled() ? getOneIdentityOnboardingFlowSections() : C41063f.m123527n();
    }
}
