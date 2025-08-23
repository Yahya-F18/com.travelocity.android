package com.expedia.android.design.component.datepicker;

import android.content.DialogInterface;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalendarBuilderExtensions.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.android.design.component.datepicker.CalendarBuilderExtensionsKt$sam$com_expedia_android_design_component_datepicker_UDSPickerOnCancelListener$0 */
/* loaded from: classes3.dex */
public final class C9682xb0cb09a3 implements UDSPickerOnCancelListener, FunctionAdapter {
    private final /* synthetic */ Function2 function;

    public C9682xb0cb09a3(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof UDSPickerOnCancelListener) && (obj instanceof FunctionAdapter)) {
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

    @Override // com.expedia.android.design.component.datepicker.UDSPickerOnCancelListener
    public final /* synthetic */ void onCancel(DialogInterface dialogInterface, Object obj) {
        this.function.invoke(dialogInterface, obj);
    }
}
