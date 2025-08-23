package com.expedia.p148vm;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULViewModelExtensions.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"toLoginScenarioType", "", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ULViewModelExtensionsKt {
    @NotNull
    public static final String toLoginScenarioType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Intrinsics.m123810e(str, "SIGNIN") ? OneKeyLoyaltyFragment.SIGN_IN : Intrinsics.m123810e(str, "SIGNUP") ? "SIGN_UP" : str;
    }
}
