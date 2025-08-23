package com.google.android.material.timepicker;

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: MaxInputValidator.java */
/* renamed from: com.google.android.material.timepicker.b */
/* loaded from: classes10.dex */
public class C19103b implements InputFilter {

    /* renamed from: a */
    public int f63186a;

    public C19103b(int i14) {
        this.f63186a = i14;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i14, int i15, Spanned spanned, int i16, int i17) {
        try {
            StringBuilder sb4 = new StringBuilder(spanned);
            sb4.replace(i16, i17, charSequence.subSequence(i14, i15).toString());
            if (Integer.parseInt(sb4.toString()) <= this.f63186a) {
                return null;
            }
            return "";
        } catch (NumberFormatException unused) {
            return "";
        }
    }
}
