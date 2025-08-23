package com.expedia.bookings.loyalty.onboarding.oneidentityonboarding;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import y72.InterfaceC84932h;

/* compiled from: OneIdentityAccountMergeActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class OneIdentityAccountMergeActivity$onCreate$1$1$2$1 extends FunctionReferenceImpl implements Function1<InterfaceC84932h, Unit> {
    public OneIdentityAccountMergeActivity$onCreate$1$1$2$1(Object obj) {
        super(1, obj, OneIdentityAccountMergeActivity.class, "onAction", "onAction(Lcom/eg/shareduicomponents/identity/merge/AccountMergeScreenAction;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC84932h interfaceC84932h) {
        invoke2(interfaceC84932h);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC84932h p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((OneIdentityAccountMergeActivity) this.receiver).onAction(p04);
    }
}
