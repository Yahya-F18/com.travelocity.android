package com.expedia.bookings.loyalty.onboarding;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalOnboardingPrefetchHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingPrefetchHandler;", "", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionSource;", "onboardingSectionSource", "Lxv3/o0;", "ioScope", "<init>", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionSource;Lxv3/o0;)V", "", "prefetch", "()V", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionSource;", "Lxv3/o0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class UniversalOnboardingPrefetchHandler {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final OnboardingSectionSource onboardingSectionSource;

    public UniversalOnboardingPrefetchHandler(@NotNull OnboardingSectionSource onboardingSectionSource, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(onboardingSectionSource, "onboardingSectionSource");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.onboardingSectionSource = onboardingSectionSource;
        this.ioScope = ioScope;
    }

    public final void prefetch() {
        Iterator<T> it = this.onboardingSectionSource.generatePrefetchers().iterator();
        while (it.hasNext()) {
            C84086k.m264625d(this.ioScope, null, null, new UniversalOnboardingPrefetchHandler$prefetch$1$1((OnboardingSectionPrefetcher) it.next(), null), 3, null);
        }
    }
}
