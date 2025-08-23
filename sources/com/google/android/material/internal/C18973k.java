package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import vl3.AbstractC78031f;
import vl3.C78029d;

/* compiled from: TextDrawableHelper.java */
/* renamed from: com.google.android.material.internal.k */
/* loaded from: classes10.dex */
public class C18973k {

    /* renamed from: c */
    public float f62398c;

    /* renamed from: f */
    public C78029d f62401f;

    /* renamed from: a */
    public final TextPaint f62396a = new TextPaint(1);

    /* renamed from: b */
    public final AbstractC78031f f62397b = new a();

    /* renamed from: d */
    public boolean f62399d = true;

    /* renamed from: e */
    public WeakReference<b> f62400e = new WeakReference<>(null);

    /* compiled from: TextDrawableHelper.java */
    /* renamed from: com.google.android.material.internal.k$a */
    public class a extends AbstractC78031f {
        public a() {
        }

        @Override // vl3.AbstractC78031f
        /* renamed from: a */
        public void mo50457a(int i14) {
            C18973k.this.f62399d = true;
            b bVar = (b) C18973k.this.f62400e.get();
            if (bVar != null) {
                bVar.mo49894a();
            }
        }

        @Override // vl3.AbstractC78031f
        /* renamed from: b */
        public void mo50458b(@NonNull Typeface typeface, boolean z14) {
            if (z14) {
                return;
            }
            C18973k.this.f62399d = true;
            b bVar = (b) C18973k.this.f62400e.get();
            if (bVar != null) {
                bVar.mo49894a();
            }
        }
    }

    /* compiled from: TextDrawableHelper.java */
    /* renamed from: com.google.android.material.internal.k$b */
    public interface b {
        /* renamed from: a */
        void mo49894a();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C18973k(b bVar) {
        m51096g(bVar);
    }

    /* renamed from: c */
    public final float m51092c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f62396a.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d */
    public C78029d m51093d() {
        return this.f62401f;
    }

    @NonNull
    /* renamed from: e */
    public TextPaint m51094e() {
        return this.f62396a;
    }

    /* renamed from: f */
    public float m51095f(String str) {
        if (!this.f62399d) {
            return this.f62398c;
        }
        float fM51092c = m51092c(str);
        this.f62398c = fM51092c;
        this.f62399d = false;
        return fM51092c;
    }

    /* renamed from: g */
    public void m51096g(b bVar) {
        this.f62400e = new WeakReference<>(bVar);
    }

    /* renamed from: h */
    public void m51097h(C78029d c78029d, Context context) {
        if (this.f62401f != c78029d) {
            this.f62401f = c78029d;
            if (c78029d != null) {
                c78029d.m245214o(context, this.f62396a, this.f62397b);
                b bVar = this.f62400e.get();
                if (bVar != null) {
                    this.f62396a.drawableState = bVar.getState();
                }
                c78029d.m245213n(context, this.f62396a, this.f62397b);
                this.f62399d = true;
            }
            b bVar2 = this.f62400e.get();
            if (bVar2 != null) {
                bVar2.mo49894a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    /* renamed from: i */
    public void m51098i(boolean z14) {
        this.f62399d = z14;
    }

    /* renamed from: j */
    public void m51099j(Context context) {
        this.f62401f.m245213n(context, this.f62396a, this.f62397b);
    }
}
