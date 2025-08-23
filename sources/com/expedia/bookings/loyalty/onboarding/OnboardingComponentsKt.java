package com.expedia.bookings.loyalty.onboarding;

import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingComponents.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u001a\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\b"}, m122960d2 = {"getOnboardingKeyComponentsIds", "", "", "getPreSignInKeyComponentsIds", "getOnboardingKeyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "getPreSignInKeyComponents", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class OnboardingComponentsKt {
    @NotNull
    public static final Set<KeyComponent> getOnboardingKeyComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.UNIVERSAL_ONBOARDING_SCREEN_ID, OnboardingComponentId.UNIVERSAL_ONBOARDING_VIEW_ID, C41062e.m123518e("universalOnboardingView"), null, 8, null));
    }

    @NotNull
    public static final List<String> getOnboardingKeyComponentsIds() {
        Set<KeyComponent> onboardingKeyComponents = getOnboardingKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(onboardingKeyComponents, 10));
        Iterator<T> it = onboardingKeyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public static final Set<KeyComponent> getPreSignInKeyComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.ONBOARDING_PRE_SIGNIN_SCREEN_ID, OnboardingComponentId.PRE_SIGN_IN_VIEW_ID, C41062e.m123518e("preSignInView"), null, 8, null));
    }

    @NotNull
    public static final List<String> getPreSignInKeyComponentsIds() {
        Set<KeyComponent> preSignInKeyComponents = getPreSignInKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(preSignInKeyComponents, 10));
        Iterator<T> it = preSignInKeyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
