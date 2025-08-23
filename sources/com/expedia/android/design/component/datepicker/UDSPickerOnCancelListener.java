package com.expedia.android.design.component.datepicker;

import android.content.DialogInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PickerListeners.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "S", "", "onCancel", "", "dialogInterface", "Landroid/content/DialogInterface;", "selection", "(Landroid/content/DialogInterface;Ljava/lang/Object;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSPickerOnCancelListener<S> {
    void onCancel(@NotNull DialogInterface dialogInterface, S selection);
}
