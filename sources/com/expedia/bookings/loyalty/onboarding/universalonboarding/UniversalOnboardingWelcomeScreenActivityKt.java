package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import kotlin.Metadata;
import re.OneKeyUniversalOnboardingLinkFragment;

/* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lre/f70;", "", "linkValue", "(Lre/f70;)Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingWelcomeScreenActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String linkValue(OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment) {
        return oneKeyUniversalOnboardingLinkFragment.getLink().getLoyaltyEgdsStandardLinkFragment().getAction().getUILinkActionFragment().getResource().getValue();
    }
}
