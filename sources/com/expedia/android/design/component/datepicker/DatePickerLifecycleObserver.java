package com.expedia.android.design.component.datepicker;

import android.content.DialogInterface;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatePickerLifecycleObserver.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BA\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/DatePickerLifecycleObserver;", "S", "Landroidx/lifecycle/u;", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "positiveButtonListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "negativeButtonClickListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "onCancelListener", "Landroid/content/DialogInterface$OnDismissListener;", "onDismissListener", "<init>", "(Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;Landroid/content/DialogInterface$OnDismissListener;)V", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "Landroid/content/DialogInterface$OnDismissListener;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DatePickerLifecycleObserver<S> implements InterfaceC4139u {
    private final UDSPickerOnNegativeButtonClickListener<S> negativeButtonClickListener;
    private final UDSPickerOnCancelListener<S> onCancelListener;
    private final DialogInterface.OnDismissListener onDismissListener;
    private final UDSPickerOnPositiveButtonClickListener<S> positiveButtonListener;

    public DatePickerLifecycleObserver(UDSPickerOnPositiveButtonClickListener<S> uDSPickerOnPositiveButtonClickListener, UDSPickerOnNegativeButtonClickListener<S> uDSPickerOnNegativeButtonClickListener, UDSPickerOnCancelListener<S> uDSPickerOnCancelListener, DialogInterface.OnDismissListener onDismissListener) {
        this.positiveButtonListener = uDSPickerOnPositiveButtonClickListener;
        this.negativeButtonClickListener = uDSPickerOnNegativeButtonClickListener;
        this.onCancelListener = uDSPickerOnCancelListener;
        this.onDismissListener = onDismissListener;
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        UDSDatePickerListeners uDSDatePickerListeners = source instanceof UDSDatePickerListeners ? (UDSDatePickerListeners) source : null;
        if (uDSDatePickerListeners == null) {
            return;
        }
        if (event == AbstractC4126q.a.ON_START) {
            uDSDatePickerListeners.setPositiveButtonClickListener(this.positiveButtonListener);
            uDSDatePickerListeners.setNegativeButtonClickListener(this.negativeButtonClickListener);
            uDSDatePickerListeners.setOnCancelListener(this.onCancelListener);
            uDSDatePickerListeners.setOnDismissListener(this.onDismissListener);
            return;
        }
        if (event == AbstractC4126q.a.ON_STOP) {
            uDSDatePickerListeners.setPositiveButtonClickListener(null);
            uDSDatePickerListeners.setNegativeButtonClickListener(null);
            uDSDatePickerListeners.setOnCancelListener(null);
            uDSDatePickerListeners.setOnDismissListener(null);
        }
    }
}
