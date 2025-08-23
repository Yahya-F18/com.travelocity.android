package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import aw3.InterfaceC5597e0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import re.OneKeyUniversalOnboardingContextualScreenFragment;
import re.OneKeyUniversalOnboardingWelcomeScreen;

/* compiled from: UniversalOnboardingRepository.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005R \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "", "Lkotlin/Result;", "", "fetchUniversalOnboardingData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUniversalOnboardingData", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/o70;", "getWelcomeScreenFlow", "()Law3/e0;", "welcomeScreenFlow", "Lre/p60;", "getContextualScreenFlow", "contextualScreenFlow", "", "getHasContextualData", "()Z", "hasContextualData", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UniversalOnboardingRepository {
    /* renamed from: fetchUniversalOnboardingData-IoAF18A, reason: not valid java name */
    Object mo279886fetchUniversalOnboardingDataIoAF18A(@NotNull Continuation<? super Result<Unit>> continuation);

    @NotNull
    InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingContextualScreenFragment>> getContextualScreenFlow();

    boolean getHasContextualData();

    @NotNull
    InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> getWelcomeScreenFlow();
}
