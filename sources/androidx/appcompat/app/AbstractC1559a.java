package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import p330j.AbstractC35845b;

/* compiled from: ActionBar.java */
/* renamed from: androidx.appcompat.app.a */
/* loaded from: classes.dex */
public abstract class AbstractC1559a {

    /* compiled from: ActionBar.java */
    /* renamed from: androidx.appcompat.app.a$b */
    public interface b {
        void onMenuVisibilityChanged(boolean z14);
    }

    /* compiled from: ActionBar.java */
    @Deprecated
    /* renamed from: androidx.appcompat.app.a$c */
    public static abstract class c {
        /* renamed from: a */
        public abstract CharSequence m5026a();

        /* renamed from: b */
        public abstract View m5027b();

        /* renamed from: c */
        public abstract Drawable m5028c();

        /* renamed from: d */
        public abstract CharSequence m5029d();

        /* renamed from: e */
        public abstract void m5030e();
    }

    /* renamed from: A */
    public abstract void mo5002A(CharSequence charSequence);

    /* renamed from: B */
    public abstract void mo5003B();

    /* renamed from: C */
    public AbstractC35845b mo5004C(AbstractC35845b.a aVar) {
        return null;
    }

    /* renamed from: f */
    public boolean mo5005f() {
        return false;
    }

    /* renamed from: g */
    public abstract boolean mo5006g();

    /* renamed from: h */
    public abstract void mo5007h(boolean z14);

    /* renamed from: i */
    public abstract int mo5008i();

    /* renamed from: j */
    public abstract Context mo5009j();

    /* renamed from: k */
    public abstract void mo5010k();

    /* renamed from: l */
    public boolean mo5011l() {
        return false;
    }

    /* renamed from: o */
    public abstract boolean mo5014o(int i14, KeyEvent keyEvent);

    /* renamed from: p */
    public boolean mo5015p(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: q */
    public boolean mo5016q() {
        return false;
    }

    /* renamed from: r */
    public abstract void mo5017r(Drawable drawable);

    /* renamed from: s */
    public abstract void mo5018s(boolean z14);

    /* renamed from: t */
    public abstract void mo5019t(boolean z14);

    /* renamed from: u */
    public abstract void mo5020u(boolean z14);

    /* renamed from: v */
    public abstract void mo5021v(boolean z14);

    /* renamed from: w */
    public abstract void mo5022w(float f14);

    /* renamed from: x */
    public abstract void mo5023x(int i14);

    /* renamed from: y */
    public abstract void mo5024y(boolean z14);

    /* renamed from: z */
    public abstract void mo5025z(CharSequence charSequence);

    /* compiled from: ActionBar.java */
    /* renamed from: androidx.appcompat.app.a$a */
    public static class a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f7543a;

        public a(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7543a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.ActionBarLayout);
            this.f7543a = typedArrayObtainStyledAttributes.getInt(C1533R.styleable.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i14, int i15) {
            super(i14, i15);
            this.f7543a = 8388627;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f7543a = 0;
            this.f7543a = aVar.f7543a;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7543a = 0;
        }
    }

    /* renamed from: n */
    public void mo5013n() {
    }

    /* renamed from: m */
    public void mo5012m(Configuration configuration) {
    }
}
