package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3771b;
import p167d3.C21209a;
import p273h.C31123a;
import p423m3.C46023c1;

/* compiled from: AppCompatCheckedTextViewHelper.java */
/* renamed from: androidx.appcompat.widget.b */
/* loaded from: classes.dex */
public class C1680b {

    /* renamed from: a */
    @NonNull
    public final CheckedTextView f8258a;

    /* renamed from: b */
    public ColorStateList f8259b = null;

    /* renamed from: c */
    public PorterDuff.Mode f8260c = null;

    /* renamed from: d */
    public boolean f8261d = false;

    /* renamed from: e */
    public boolean f8262e = false;

    /* renamed from: f */
    public boolean f8263f;

    public C1680b(@NonNull CheckedTextView checkedTextView) {
        this.f8258a = checkedTextView;
    }

    /* renamed from: a */
    public void m5604a() {
        Drawable drawableM16586a = C3771b.m16586a(this.f8258a);
        if (drawableM16586a != null) {
            if (this.f8261d || this.f8262e) {
                Drawable drawableMutate = C21209a.m62335r(drawableM16586a).mutate();
                if (this.f8261d) {
                    C21209a.m62332o(drawableMutate, this.f8259b);
                }
                if (this.f8262e) {
                    C21209a.m62333p(drawableMutate, this.f8260c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f8258a.getDrawableState());
                }
                this.f8258a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* renamed from: b */
    public ColorStateList m5605b() {
        return this.f8259b;
    }

    /* renamed from: c */
    public PorterDuff.Mode m5606c() {
        return this.f8260c;
    }

    /* renamed from: d */
    public void m5607d(AttributeSet attributeSet, int i14) {
        int iM5671n;
        int iM5671n2;
        C1689f0 c1689f0M5657v = C1689f0.m5657v(this.f8258a.getContext(), attributeSet, C1533R.styleable.CheckedTextView, i14, 0);
        CheckedTextView checkedTextView = this.f8258a;
        C46023c1.m145017l0(checkedTextView, checkedTextView.getContext(), C1533R.styleable.CheckedTextView, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        try {
            if (c1689f0M5657v.m5676s(C1533R.styleable.CheckedTextView_checkMarkCompat) && (iM5671n2 = c1689f0M5657v.m5671n(C1533R.styleable.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f8258a;
                    checkedTextView2.setCheckMarkDrawable(C31123a.m92802b(checkedTextView2.getContext(), iM5671n2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (c1689f0M5657v.m5676s(C1533R.styleable.CheckedTextView_android_checkMark) && (iM5671n = c1689f0M5657v.m5671n(C1533R.styleable.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView3 = this.f8258a;
                checkedTextView3.setCheckMarkDrawable(C31123a.m92802b(checkedTextView3.getContext(), iM5671n));
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.CheckedTextView_checkMarkTint)) {
                C3771b.m16587b(this.f8258a, c1689f0M5657v.m5660c(C1533R.styleable.CheckedTextView_checkMarkTint));
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.CheckedTextView_checkMarkTintMode)) {
                C3771b.m16588c(this.f8258a, C1709r.m5827e(c1689f0M5657v.m5668k(C1533R.styleable.CheckedTextView_checkMarkTintMode, -1), null));
            }
            c1689f0M5657v.m5678x();
        } catch (Throwable th4) {
            c1689f0M5657v.m5678x();
            throw th4;
        }
    }

    /* renamed from: e */
    public void m5608e() {
        if (this.f8263f) {
            this.f8263f = false;
        } else {
            this.f8263f = true;
            m5604a();
        }
    }

    /* renamed from: f */
    public void m5609f(ColorStateList colorStateList) {
        this.f8259b = colorStateList;
        this.f8261d = true;
        m5604a();
    }

    /* renamed from: g */
    public void m5610g(PorterDuff.Mode mode) {
        this.f8260c = mode;
        this.f8262e = true;
        m5604a();
    }
}
