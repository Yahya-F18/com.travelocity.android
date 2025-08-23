package com.quantummetric.instrument.internal;

import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.quantummetric.instrument.internal.C19945bm;
import com.quantummetric.instrument.internal.C19946bn;
import com.quantummetric.instrument.internal.C20005dq;

/* renamed from: com.quantummetric.instrument.internal.cb */
/* loaded from: classes11.dex */
public final class C19962cb extends C19963cc implements C19945bm.b {

    /* renamed from: A */
    private boolean f67102A;

    /* renamed from: I */
    private int f67103I;

    /* renamed from: J */
    private boolean f67104J;

    /* renamed from: K */
    private boolean f67105K;

    /* renamed from: L */
    private int f67106L;

    /* renamed from: M */
    private int f67107M;

    /* renamed from: p */
    boolean f67108p;

    /* renamed from: q */
    boolean f67109q;

    /* renamed from: r */
    boolean f67110r;

    /* renamed from: s */
    public boolean f67111s;

    /* renamed from: t */
    public boolean f67112t;

    /* renamed from: u */
    boolean f67113u;

    /* renamed from: v */
    public int f67114v;

    /* renamed from: w */
    public String[] f67115w;

    /* renamed from: x */
    public String f67116x;

    /* renamed from: y */
    public String f67117y;

    /* renamed from: z */
    short[] f67118z;

    public C19962cb(View view) {
        C20005dq.b bVarM57067b;
        super(view);
        this.f67114v = 0;
        this.f67118z = new short[2];
        try {
            TextView textView = (TextView) this.f67122E.get();
            if (textView != null) {
                this.f67104J = textView instanceof EditText;
                String strM57195a = C20020ed.m57195a((View) textView);
                if (C20020ed.m57232b(strM57195a)) {
                    bVarM57067b = null;
                } else {
                    this.f67105K = this.f67119B.m56928c(strM57195a) != null;
                    bVarM57067b = this.f67120C.m57052a((View) textView, strM57195a);
                }
                if (bVarM57067b == null && C20005dq.f67621a) {
                    bVarM57067b = this.f67120C.m57055a((C19963cc) this, textView.getClass().getSimpleName());
                }
                if (bVarM57067b == null && C20005dq.f67622b) {
                    bVarM57067b = this.f67120C.m57067b(this);
                }
                m56348a(bVarM57067b);
            }
        } catch (Exception unused) {
        }
        m56587m();
    }

    /* renamed from: m */
    private void m56587m() {
        View view = this.f67122E.get();
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            if (this.f67115w == null) {
                this.f67115w = new String[compoundDrawables.length];
            }
            int length = compoundDrawables.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                Drawable drawable = compoundDrawables[i14];
                if (drawable != null) {
                    this.f67110r = true;
                    this.f67107M = drawable.hashCode();
                    break;
                }
                i14++;
            }
            if (this.f67110r) {
                return;
            }
            this.f67110r = ((textView instanceof CompoundButton) && ((CompoundButton) textView).getButtonDrawable() != null) || ((textView instanceof CheckedTextView) && ((CheckedTextView) textView).getCheckMarkDrawable() != null) || m56586c(textView);
        }
    }

    /* renamed from: a */
    public final String m56588a(String str, C20001dm c20001dm) {
        return C19945bm.m56503a(str, this, c20001dm, (C19946bn.a) null);
    }

    @Override // com.quantummetric.instrument.internal.C19963cc
    /* renamed from: a_ */
    public final boolean mo56549a_(View view) {
        if (super.mo56549a_(view)) {
            return true;
        }
        return (view instanceof TextView) && this.f67103I != ((TextView) view).getCurrentTextColor();
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: b */
    public final void mo56511b(boolean z14) {
        this.f67109q = z14;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: c */
    public final boolean mo56513c() {
        return this.f66802e;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: d */
    public final void mo56514d() {
        this.f66802e = true;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: e */
    public final boolean mo56515e() {
        return this.f67102A;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: f */
    public final void mo56516f() {
        this.f67102A = true;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: g */
    public final boolean mo56517g() {
        return this.f67111s;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: h */
    public final Object mo56518h() {
        return this.f67122E.get();
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: i */
    public final short[] mo56519i() {
        return this.f67118z;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: j */
    public final boolean mo56520j() {
        return this.f67104J;
    }

    /* renamed from: k */
    public final boolean m56595k() {
        if (this.f67107M <= 0 || !(this.f67122E.get() instanceof TextView)) {
            return false;
        }
        boolean z14 = false;
        for (Drawable drawable : ((TextView) this.f67122E.get()).getCompoundDrawables()) {
            if (drawable != null) {
                z14 = this.f67107M != drawable.hashCode();
                if (z14) {
                    return z14;
                }
            }
        }
        return z14;
    }

    /* renamed from: l */
    public final View m56596l() {
        View view;
        View view2;
        TextView textView = (TextView) this.f67122E.get();
        if (!(textView instanceof EditText) || (view = (View) textView.getParent()) == null || (view2 = (View) view.getParent()) == null || !C20029j.m57338c(view2)) {
            return null;
        }
        return view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m56586c(android.widget.TextView r1) {
        /*
            int r0 = r1.getWidth()
            if (r0 <= 0) goto L24
            int r0 = r1.getHeight()
            if (r0 <= 0) goto L24
            boolean r0 = com.quantummetric.instrument.internal.C20029j.m57353i(r1)
            if (r0 == 0) goto L19
            androidx.appcompat.widget.SwitchCompat r1 = (androidx.appcompat.widget.SwitchCompat) r1
            android.graphics.drawable.Drawable r1 = r1.getThumbDrawable()
            goto L25
        L19:
            boolean r0 = r1 instanceof android.widget.Switch
            if (r0 == 0) goto L24
            android.widget.Switch r1 = (android.widget.Switch) r1
            android.graphics.drawable.Drawable r1 = r1.getThumbDrawable()
            goto L25
        L24:
            r1 = 0
        L25:
            if (r1 == 0) goto L29
            r1 = 1
            return r1
        L29:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19962cb.m56586c(android.widget.TextView):boolean");
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: a */
    public final void mo56508a(C20001dm c20001dm) {
        if (this.f67106L > 0) {
            c20001dm.m57008a((C20001dm) "style=\"").m57009a(C19994df.f67380T, C20020ed.m57222b(this.f67106L) + "px").m57008a((C20001dm) "\" ");
        }
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: b */
    public final boolean mo56512b() {
        return this.f67109q;
    }

    @Override // com.quantummetric.instrument.internal.C19963cc, com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a */
    public final void mo56349a(Object obj) {
        super.mo56349a(obj);
        if (obj instanceof TextView) {
            TextView textView = (TextView) obj;
            if (m56596l() != null) {
                this.f67112t = !C20020ed.m57232b(C19961ca.m56582b(r0));
                if (C20029j.m57343d((View) textView)) {
                    this.f67106L = textView.getCompoundPaddingLeft() - textView.getPaddingLeft();
                }
            }
            this.f67111s = m56594b(textView);
            this.f67103I = textView.getCurrentTextColor();
            boolean zM56591a = m56591a(textView);
            if (!this.f67113u) {
                boolean zM56561b = this.f67121D.m56561b(textView.hashCode());
                if (!zM56561b && (textView.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    this.f67121D.m56560a(textView.hashCode());
                    zM56561b = true;
                }
                this.f67113u = zM56561b;
                if (zM56561b && this.f67120C.m57071b(textView)) {
                    this.f67108p = true;
                }
            }
            if (zM56591a) {
                C19945bm.m56507b(this, textView.getText() != null ? textView.getText().toString() : "");
            }
        }
    }

    /* renamed from: b */
    public final boolean m56593b(View view) {
        return (view instanceof TextView) && this.f67103I != ((TextView) view).getCurrentTextColor();
    }

    /* renamed from: a */
    public final void m56589a(String str) {
        C19945bm.m56507b(this, str);
    }

    /* renamed from: b */
    public final boolean m56594b(TextView textView) {
        return (this.f67112t || textView == null || !C20020ed.m57232b(textView.getText().toString()) || textView.getHint() == null || C20020ed.m57232b(textView.getHint().toString())) ? false : true;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: a */
    public final void mo56509a(boolean z14) {
        this.f67108p = z14;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: a */
    public final boolean mo56510a() {
        return this.f67108p;
    }

    /* renamed from: a */
    public final boolean m56590a(View view, boolean z14) {
        boolean z15 = this.f67110r;
        boolean zM56595k = m56595k();
        m56587m();
        if (!zM56595k) {
            zM56595k = z15 != this.f67110r;
        }
        if (!zM56595k && z14 && (view instanceof TextView)) {
            TextView textView = (TextView) view;
            if ((textView instanceof CompoundButton) && ((CompoundButton) textView).getButtonDrawable() != null && C20020ed.m57232b(this.f67116x)) {
                return true;
            }
        }
        return zM56595k;
    }

    /* renamed from: a */
    public final boolean m56591a(TextView textView) {
        int iM57189a = C20020ed.m57189a(textView.getText());
        boolean z14 = iM57189a != this.f67114v;
        this.f67114v = iM57189a;
        if (this.f67105K) {
            this.f67119B.m56918a(textView, this);
        }
        return z14;
    }

    /* renamed from: a */
    public final boolean m56592a(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned) || charSequence.length() <= 1 || this.f67109q || this.f67108p || (this.f67122E.get() instanceof EditText)) {
            return false;
        }
        boolean zM56525a = false;
        for (Object obj : ((Spanned) charSequence).getSpans(0, charSequence.length(), Object.class)) {
            zM56525a = C19946bn.a.m56525a(obj);
            if (zM56525a) {
                break;
            }
        }
        return zM56525a;
    }
}
