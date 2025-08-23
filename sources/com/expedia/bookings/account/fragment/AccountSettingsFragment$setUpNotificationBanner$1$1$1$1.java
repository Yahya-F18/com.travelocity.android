package com.expedia.bookings.account.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountSettingsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class AccountSettingsFragment$setUpNotificationBanner$1$1$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AccountSettingsFragment$setUpNotificationBanner$1$1$1$1(Object obj) {
        super(1, obj, AccountSettingsFragment.class, "handleLinkClick", "handleLinkClick(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((AccountSettingsFragment) this.receiver).handleLinkClick(p04);
    }
}
