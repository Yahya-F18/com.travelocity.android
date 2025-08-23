package com.quantummetric.instrument.internal;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.internal.C18963a;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: com.quantummetric.instrument.internal.ca */
/* loaded from: classes11.dex */
public final class C19961ca extends C19963cc {

    /* renamed from: q */
    public static boolean f67090q = true;

    /* renamed from: A */
    private float f67091A;

    /* renamed from: p */
    public String f67092p;

    /* renamed from: r */
    private boolean f67093r;

    /* renamed from: s */
    private boolean f67094s;

    /* renamed from: t */
    private float f67095t;

    /* renamed from: u */
    private int f67096u;

    /* renamed from: v */
    private int f67097v;

    /* renamed from: w */
    private float f67098w;

    /* renamed from: x */
    private float f67099x;

    /* renamed from: y */
    private float f67100y;

    /* renamed from: z */
    private float f67101z;

    public C19961ca(View view) {
        super(view);
        this.f67101z = -1.0f;
        this.f67091A = -1.0f;
        this.f67092p = m56582b(view);
        super.mo56349a(view);
        if (C20020ed.m57232b(this.f67092p)) {
            return;
        }
        m56584d();
    }

    /* renamed from: a */
    private void m56580a(View view, EditText editText) {
        boolean z14 = true;
        if (C20029j.m57338c(view)) {
            try {
                if (((TextInputLayout) view).getBoxBackgroundMode() == 1) {
                    z14 = false;
                }
            } catch (Throwable unused) {
            }
        }
        if (view.getHeight() > this.f67098w) {
            this.f67100y = z14 ? (view.getHeight() - this.f67098w) / 2.0f : editText.getCompoundPaddingTop();
        }
        this.f67095t = C20020ed.m57222b(view.getPaddingLeft() + editText.getTotalPaddingLeft());
    }

    /* renamed from: b */
    public static String m56582b(View view) {
        if (!C20029j.m57338c(view)) {
            return "";
        }
        try {
            CharSequence hint = ((TextInputLayout) view).getHint();
            return hint != null ? hint.toString() : "";
        } catch (NoSuchMethodError unused) {
            return "";
        }
    }

    /* renamed from: c */
    private static EditText m56583c(View view) {
        try {
            if (C20029j.m57338c(view)) {
                return ((TextInputLayout) view).getEditText();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private void m56584d() {
        View view = this.f67122E.get();
        try {
            EditText editTextM56583c = m56583c(view);
            if (editTextM56583c != null) {
                this.f67093r = editTextM56583c.getText() == null || C20020ed.m57232b(editTextM56583c.getText().toString());
                if (C20020ed.m57232b(this.f67092p) && editTextM56583c.getHint() != null) {
                    this.f67092p = editTextM56583c.getHint().toString();
                }
                m56581a(editTextM56583c);
                m56580a(view, editTextM56583c);
                if (f67090q && C20029j.m57331b()) {
                    C18963a c18963a = (C18963a) C19905aa.m56163a(view, (Class<?>) TextInputLayout.class, "collapsingTextHelper");
                    this.f67101z = ((Float) C19905aa.m56163a(c18963a, (Class<?>) C18963a.class, "collapsedDrawX")).floatValue();
                    this.f67091A = ((Float) C19905aa.m56163a(c18963a, (Class<?>) C18963a.class, "collapsedDrawY")).floatValue();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m56581a(@NonNull EditText editText) {
        if (this.f67099x == 0.0f) {
            int currentHintTextColor = editText.getCurrentHintTextColor();
            this.f67097v = currentHintTextColor;
            if (currentHintTextColor == 0 && (this.f67122E.get() instanceof TextInputLayout)) {
                try {
                    ColorStateList defaultHintTextColor = ((TextInputLayout) this.f67122E.get()).getDefaultHintTextColor();
                    if (defaultHintTextColor != null) {
                        this.f67097v = defaultHintTextColor.getDefaultColor();
                    }
                } catch (Throwable unused) {
                }
            }
            this.f67096u = this.f67097v;
            float textSize = editText.getTextSize();
            this.f67098w = textSize;
            this.f67099x = (textSize * 3.0f) / 4.0f;
            this.f67094s = editText.getMaxLines() == 1;
        }
    }

    /* renamed from: c */
    public final String m56585c() {
        float f14;
        C20001dm c20001dm = new C20001dm();
        if (!C20020ed.m57232b(this.f67092p)) {
            float fM57222b = this.f67095t;
            if (this.f67093r) {
                f14 = this.f67100y;
                c20001dm.m57010a(C19994df.f67368H, (String) Integer.valueOf(C20020ed.m57222b(this.f67098w)), C19994df.f67397e).m57009a(C19994df.f67367G, C20020ed.m57225b(this.f67096u));
            } else {
                c20001dm.m57009a(C19994df.f67367G, C20020ed.m57225b(this.f67097v)).m57010a(C19994df.f67368H, (String) Integer.valueOf(C20020ed.m57222b(this.f67099x)), C19994df.f67397e);
                float f15 = this.f67101z;
                if (f15 >= 0.0f) {
                    fM57222b = C20020ed.m57222b(f15);
                }
                f14 = this.f67091A;
                if (f14 < 0.0f) {
                    f14 = 0.0f;
                }
            }
            c20001dm.m57011a(C19994df.f67388aa, Float.valueOf(fM57222b), C19994df.f67397e, fM57222b > 0.0f).m57011a(C19994df.f67389ab, Integer.valueOf(C20020ed.m57222b(f14)), C19994df.f67397e, f14 > 0.0f).m57009a(C19994df.f67393af, (String) 1).m57009a("position", "absolute");
            if (this.f67094s) {
                c20001dm.m57009a("white-space", "nowrap");
            }
        }
        return c20001dm.toString();
    }

    @Override // com.quantummetric.instrument.internal.C19963cc, com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a */
    public final void mo56349a(Object obj) {
        super.mo56349a(obj);
        if (C20020ed.m57232b(this.f67092p)) {
            return;
        }
        m56584d();
    }
}
