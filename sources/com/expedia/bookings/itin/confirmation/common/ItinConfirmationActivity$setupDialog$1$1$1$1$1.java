package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$setupDialog$1$1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ItinConfirmationActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class ItinConfirmationActivity$setupDialog$1$1$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ InterfaceC53449i1<Boolean> $dismissClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinConfirmationActivity$setupDialog$1$1$1$1$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        super(0, Intrinsics.Kotlin.class, "clickDismiss", "invoke$clickDismiss(Landroidx/compose/runtime/MutableState;)V", 0);
        this.$dismissClicked = interfaceC53449i1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ItinConfirmationActivity$setupDialog$1$1.C114031.invoke$clickDismiss(this.$dismissClicked);
    }
}
