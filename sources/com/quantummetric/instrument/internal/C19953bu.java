package com.quantummetric.instrument.internal;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.quantummetric.instrument.internal.C19915ak;
import java.lang.ref.WeakReference;

/* renamed from: com.quantummetric.instrument.internal.bu */
/* loaded from: classes11.dex */
public final class C19953bu extends C19963cc {

    /* renamed from: p */
    int f67058p;

    /* renamed from: q */
    private WeakReference<Drawable> f67059q;

    /* renamed from: r */
    private boolean f67060r;

    /* renamed from: s */
    private boolean f67061s;

    /* renamed from: t */
    private boolean f67062t;

    public C19953bu(View view) {
        super(view);
    }

    /* renamed from: a */
    private void m56543a(Drawable drawable) {
        View view = this.f67122E.get();
        this.f67060r = C20020ed.m57232b(this.f66811n) && (view instanceof ImageView) && m56545b(drawable) && view.getHeight() == 0 && view.getWidth() == 0;
    }

    /* renamed from: b */
    private static boolean m56545b(Drawable drawable) {
        if (drawable == null) {
            return false;
        }
        C19984cx.m56770d();
        if (C19984cx.m56751a(drawable)) {
            return true;
        }
        C19984cx.m56770d();
        return C19984cx.m56751a(drawable.getCurrent());
    }

    @Override // com.quantummetric.instrument.internal.C19963cc
    /* renamed from: a_ */
    public final boolean mo56549a_(View view) {
        return super.mo56549a_(view) || this.f67058p != ((ImageView) view).getImageAlpha();
    }

    /* renamed from: c */
    public final void m56550c() {
        this.f67062t = true;
    }

    @Override // com.quantummetric.instrument.internal.C19963cc
    /* renamed from: c_ */
    public final boolean mo56551c_() {
        View view = this.f67122E.get();
        if (view == null) {
            return false;
        }
        Drawable background = view.getBackground();
        return (background instanceof BitmapDrawable) || m56545b(background);
    }

    /* renamed from: d */
    public final boolean m56552d() {
        boolean z14 = this.f67060r && C20020ed.m57232b(this.f66811n);
        Drawable drawable = this.f67059q.get();
        ImageView imageView = (ImageView) this.f67122E.get();
        return !this.f67062t && (drawable != ((imageView == null || imageView.getDrawable() == null) ? null : imageView.getDrawable()) || z14 || C20029j.m57332b(drawable) || m56546b(this.f67122E.get()));
    }

    /* renamed from: e */
    public final void m56553e() {
        ImageView imageView = (ImageView) this.f67122E.get();
        Drawable drawable = (imageView == null || imageView.getDrawable() == null) ? null : imageView.getDrawable();
        WeakReference<Drawable> weakReference = this.f67059q;
        this.f67061s = weakReference == null || drawable != weakReference.get();
        WeakReference<Drawable> weakReference2 = new WeakReference<>(drawable);
        this.f67059q = weakReference2;
        m56543a(weakReference2.get());
    }

    /* renamed from: f */
    public final boolean m56554f() {
        WeakReference<Drawable> weakReference = this.f67059q;
        return (!(weakReference == null || weakReference.get() == null) || mo56551c_()) && C20029j.m57337c(this.f67059q.get());
    }

    /* renamed from: b */
    public static boolean m56546b(View view) {
        return (view instanceof ImageView) && (view.getParent() instanceof View) && C20029j.m57352h((View) view.getParent());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m56548a(C19981cu c19981cu, final InterfaceC19990db<String> interfaceC19990db) {
        WeakReference<Drawable> weakReference;
        if (!this.f67062t) {
            boolean z14 = (C20020ed.m57232b(this.f66811n) || this.f67061s || m56552d()) && ((ImageView) this.f67122E.get()) != null && !C20014dz.m57169b() && (!((weakReference = this.f67059q) == null || weakReference.get() == null) || mo56551c_());
            this.f67061s = false;
            if (z14) {
                ImageView imageView = (ImageView) this.f67122E.get();
                Drawable drawable = imageView.getDrawable() != null ? imageView.getDrawable() : imageView.getBackground();
                if (drawable != null) {
                    c19981cu.m56726a(this, drawable, this.f66811n, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.bu.1
                        @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                        /* renamed from: a */
                        public final /* synthetic */ void mo56149a(String str) {
                            String str2 = str;
                            C19953bu c19953bu = C19953bu.this;
                            c19953bu.f66811n = str2;
                            if (c19953bu.f67060r && !C20020ed.m57232b(str2)) {
                                C19953bu.m56547b(C19953bu.this);
                            }
                            C19915ak.AnonymousClass23 anonymousClass23 = interfaceC19990db;
                            if (anonymousClass23 != null) {
                                anonymousClass23.mo56149a(str2);
                            }
                        }
                    });
                    return;
                }
            }
        }
        if (interfaceC19990db != 0) {
            interfaceC19990db.mo56149a("");
        }
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m56547b(C19953bu c19953bu) {
        c19953bu.f67060r = false;
        return false;
    }

    @Override // com.quantummetric.instrument.internal.C19963cc, com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a */
    public final void mo56349a(Object obj) {
        super.mo56349a(obj);
        if (obj instanceof ImageView) {
            this.f67058p = ((ImageView) obj).getImageAlpha();
            m56553e();
        }
    }
}
