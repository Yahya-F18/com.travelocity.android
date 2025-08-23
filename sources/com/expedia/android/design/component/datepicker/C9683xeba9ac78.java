package com.expedia.android.design.component.datepicker;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalendarBuilderExtensions.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.android.design.component.datepicker.CalendarBuilderExtensionsKt$sam$com_expedia_android_design_component_datepicker_UDSPickerOnNegativeButtonClickListener$0 */
/* loaded from: classes3.dex */
public final class C9683xeba9ac78 implements UDSPickerOnNegativeButtonClickListener, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    public C9683xeba9ac78(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof UDSPickerOnNegativeButtonClickListener) && (obj instanceof FunctionAdapter)) {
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

    @Override // com.expedia.android.design.component.datepicker.UDSPickerOnNegativeButtonClickListener
    public final /* synthetic */ void onNegativeButtonClick(Object obj) {
        this.function.invoke(obj);
    }
}
