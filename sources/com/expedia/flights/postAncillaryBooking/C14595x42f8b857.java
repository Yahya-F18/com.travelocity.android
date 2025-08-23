package com.expedia.flights.postAncillaryBooking;

import androidx.view.InterfaceC4106k0;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightPostAncillaryMerchFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragmentKt$sam$androidx_lifecycle_Observer$0 */
/* loaded from: classes5.dex */
public final class C14595x42f8b857 implements InterfaceC4106k0, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    public C14595x42f8b857(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC4106k0) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @NotNull
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.view.InterfaceC4106k0
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
