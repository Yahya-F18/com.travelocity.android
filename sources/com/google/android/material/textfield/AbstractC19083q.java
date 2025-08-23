package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;
import p438n3.C53638c;
import p438n3.C53645j;

/* compiled from: EndIconDelegate.java */
/* renamed from: com.google.android.material.textfield.q */
/* loaded from: classes10.dex */
public abstract class AbstractC19083q {

    /* renamed from: a */
    public final TextInputLayout f63079a;

    /* renamed from: b */
    public final EndCompoundLayout f63080b;

    /* renamed from: c */
    public final Context f63081c;

    /* renamed from: d */
    public final CheckableImageButton f63082d;

    public AbstractC19083q(@NonNull EndCompoundLayout endCompoundLayout) {
        this.f63079a = endCompoundLayout.f62909d;
        this.f63080b = endCompoundLayout;
        this.f63081c = endCompoundLayout.getContext();
        this.f63082d = endCompoundLayout.m51785r();
    }

    /* renamed from: c */
    public int mo51938c() {
        return 0;
    }

    /* renamed from: d */
    public int mo51939d() {
        return 0;
    }

    /* renamed from: e */
    public View.OnFocusChangeListener mo51940e() {
        return null;
    }

    /* renamed from: f */
    public View.OnClickListener mo51941f() {
        return null;
    }

    /* renamed from: g */
    public View.OnFocusChangeListener mo51942g() {
        return null;
    }

    /* renamed from: h */
    public C53638c.a mo51963h() {
        return null;
    }

    /* renamed from: i */
    public boolean mo51964i(int i14) {
        return true;
    }

    /* renamed from: j */
    public boolean mo51965j() {
        return false;
    }

    /* renamed from: k */
    public boolean mo51966k() {
        return false;
    }

    /* renamed from: l */
    public boolean mo51967l() {
        return false;
    }

    /* renamed from: m */
    public boolean mo51968m() {
        return false;
    }

    /* renamed from: r */
    public final void m51974r() {
        this.f63080b.m51741K(false);
    }

    /* renamed from: t */
    public boolean mo51971t() {
        return false;
    }

    /* renamed from: s */
    public void mo51945s() {
    }

    /* renamed from: u */
    public void mo51946u() {
    }

    /* renamed from: a */
    public void mo51937a(Editable editable) {
    }

    /* renamed from: n */
    public void mo51943n(EditText editText) {
    }

    /* renamed from: q */
    public void mo51944q(boolean z14) {
    }

    /* renamed from: o */
    public void mo51969o(View view, @NonNull C53645j c53645j) {
    }

    /* renamed from: p */
    public void mo51970p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: b */
    public void mo51973b(CharSequence charSequence, int i14, int i15, int i16) {
    }
}
