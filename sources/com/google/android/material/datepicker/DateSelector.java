package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.internal.C18977o;
import java.util.Collection;
import p397l3.C42822e;

/* loaded from: classes10.dex */
public interface DateSelector<S> extends Parcelable {
    /* renamed from: L0 */
    static void m50635L0(@NonNull final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                DateSelector.m50636i0(editTextArr, view, z14);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        C18977o.m51130n(editTextArr[0]);
    }

    /* renamed from: i0 */
    static /* synthetic */ void m50636i0(EditText[] editTextArr, View view, boolean z14) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        C18977o.m51123g(view);
    }

    @NonNull
    /* renamed from: A */
    View mo50637A(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, @NonNull CalendarConstraints calendarConstraints, @NonNull AbstractC18938o<S> abstractC18938o);

    int getDefaultThemeResId(Context context);

    @NonNull
    Collection<Long> getSelectedDays();

    @NonNull
    Collection<C42822e<Long, Long>> getSelectedRanges();

    S getSelection();

    boolean isSelectionComplete();

    /* renamed from: l */
    String mo50638l();

    @NonNull
    /* renamed from: l0 */
    String mo50639l0(@NonNull Context context);

    void select(long j14);

    @NonNull
    /* renamed from: y0 */
    String mo50640y0(Context context);
}
