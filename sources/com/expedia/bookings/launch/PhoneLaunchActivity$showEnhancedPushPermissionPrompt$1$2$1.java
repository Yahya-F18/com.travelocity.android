package com.expedia.bookings.launch;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: PhoneLaunchActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class PhoneLaunchActivity$showEnhancedPushPermissionPrompt$1$2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public PhoneLaunchActivity$showEnhancedPushPermissionPrompt$1$2$1(Object obj) {
        super(1, obj, PhoneLaunchActivity.class, "onPushPermissionSoftPromptDismissed", "onPushPermissionSoftPromptDismissed(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.f159932a;
    }

    public final void invoke(boolean z14) {
        ((PhoneLaunchActivity) this.receiver).onPushPermissionSoftPromptDismissed(z14);
    }
}
