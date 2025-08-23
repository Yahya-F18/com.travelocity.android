package com.expedia.bookings.androidcommon.reviews;

import androidx.compose.material.EnumC2708a1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewSheetController.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class ReviewSheetControllerImpl$drawerState$1 extends FunctionReferenceImpl implements Function1<EnumC2708a1, Boolean> {
    public ReviewSheetControllerImpl$drawerState$1(Object obj) {
        super(1, obj, ReviewSheetControllerImpl.class, "onDrawerStateChange", "onDrawerStateChange(Landroidx/compose/material/DrawerValue;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(EnumC2708a1 p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        return Boolean.valueOf(((ReviewSheetControllerImpl) this.receiver).onDrawerStateChange(p04));
    }
}
