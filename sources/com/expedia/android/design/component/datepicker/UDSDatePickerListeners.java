package com.expedia.android.design.component.datepicker;

import android.content.DialogInterface;
import kotlin.Metadata;

/* compiled from: UDSDatePickerListeners.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R \u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/UDSDatePickerListeners;", "S", "", "positiveButtonClickListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "getPositiveButtonClickListener", "()Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "setPositiveButtonClickListener", "(Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;)V", "negativeButtonClickListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "getNegativeButtonClickListener", "()Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "setNegativeButtonClickListener", "(Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;)V", "onCancelListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "getOnCancelListener", "()Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "setOnCancelListener", "(Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;)V", "onDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "getOnDismissListener", "()Landroid/content/DialogInterface$OnDismissListener;", "setOnDismissListener", "(Landroid/content/DialogInterface$OnDismissListener;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSDatePickerListeners<S> {
    UDSPickerOnNegativeButtonClickListener<S> getNegativeButtonClickListener();

    UDSPickerOnCancelListener<S> getOnCancelListener();

    DialogInterface.OnDismissListener getOnDismissListener();

    UDSPickerOnPositiveButtonClickListener<S> getPositiveButtonClickListener();

    void setNegativeButtonClickListener(UDSPickerOnNegativeButtonClickListener<S> uDSPickerOnNegativeButtonClickListener);

    void setOnCancelListener(UDSPickerOnCancelListener<S> uDSPickerOnCancelListener);

    void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener);

    void setPositiveButtonClickListener(UDSPickerOnPositiveButtonClickListener<S> uDSPickerOnPositiveButtonClickListener);
}
