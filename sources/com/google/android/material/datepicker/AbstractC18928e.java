package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18974l;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

/* compiled from: DateFormatTextWatcher.java */
/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes10.dex */
public abstract class AbstractC18928e extends C18974l {

    /* renamed from: d */
    @NonNull
    public final TextInputLayout f62000d;

    /* renamed from: e */
    public final DateFormat f62001e;

    /* renamed from: f */
    public final CalendarConstraints f62002f;

    /* renamed from: g */
    public final String f62003g;

    /* renamed from: h */
    public final Runnable f62004h;

    /* renamed from: i */
    public Runnable f62005i;

    public AbstractC18928e(final String str, DateFormat dateFormat, @NonNull TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f62001e = dateFormat;
        this.f62000d = textInputLayout;
        this.f62002f = calendarConstraints;
        this.f62003g = textInputLayout.getContext().getString(C18818R.string.mtrl_picker_out_of_range);
        this.f62004h = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC18928e.m50699b(this.f61996d, str);
            }
        };
    }

    /* renamed from: a */
    public static /* synthetic */ void m50698a(AbstractC18928e abstractC18928e, long j14) {
        abstractC18928e.getClass();
        abstractC18928e.f62000d.setError(String.format(abstractC18928e.f62003g, abstractC18928e.m50702g(C18930g.m50705c(j14))));
        abstractC18928e.mo50682d();
    }

    /* renamed from: b */
    public static /* synthetic */ void m50699b(AbstractC18928e abstractC18928e, String str) {
        TextInputLayout textInputLayout = abstractC18928e.f62000d;
        DateFormat dateFormat = abstractC18928e.f62001e;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(C18818R.string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(C18818R.string.mtrl_picker_invalid_format_use), abstractC18928e.m50702g(str)) + "\n" + String.format(context.getString(C18818R.string.mtrl_picker_invalid_format_example), abstractC18928e.m50702g(dateFormat.format(new Date(C18942s.m50804j().getTimeInMillis())))));
        abstractC18928e.mo50682d();
    }

    /* renamed from: c */
    public final Runnable m50700c(final long j14) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC18928e.m50698a(this.f61998d, j14);
            }
        };
    }

    /* renamed from: d */
    public abstract void mo50682d();

    /* renamed from: e */
    public abstract void mo50683e(Long l14);

    /* renamed from: f */
    public void m50701f(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000L);
    }

    /* renamed from: g */
    public final String m50702g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // com.google.android.material.internal.C18974l, android.text.TextWatcher
    public void onTextChanged(@NonNull CharSequence charSequence, int i14, int i15, int i16) throws ParseException {
        this.f62000d.removeCallbacks(this.f62004h);
        this.f62000d.removeCallbacks(this.f62005i);
        this.f62000d.setError(null);
        mo50683e(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.f62001e.parse(charSequence.toString());
            this.f62000d.setError(null);
            long time = date.getTime();
            if (this.f62002f.m50619g().isValid(time) && this.f62002f.m50626p(time)) {
                mo50683e(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableM50700c = m50700c(time);
            this.f62005i = runnableM50700c;
            m50701f(this.f62000d, runnableM50700c);
        } catch (ParseException unused) {
            m50701f(this.f62000d, this.f62004h);
        }
    }
}
