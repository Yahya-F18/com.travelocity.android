package com.expedia.bookings.activity;

import b23.AbstractC5920q0;
import com.expedia.p148vm.UniversalLoginViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UniversalLoginActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class UniversalLoginActivity$navigateToUniversalLoginV2$1$1$1$1$1 extends FunctionReferenceImpl implements Function1<AbstractC5920q0, Unit> {
    public UniversalLoginActivity$navigateToUniversalLoginV2$1$1$1$1$1(Object obj) {
        super(1, obj, UniversalLoginViewModel.class, "universalLoginActionHandler", "universalLoginActionHandler(Lcom/eg/universal_login/ui/model/ULAction;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC5920q0 abstractC5920q0) {
        invoke2(abstractC5920q0);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC5920q0 p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((UniversalLoginViewModel) this.receiver).universalLoginActionHandler(p04);
    }
}
