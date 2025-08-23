package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.squareup.picasso.C20383s;
import com.squareup.picasso.C20385u;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RequestCreator.java */
/* renamed from: com.squareup.picasso.v */
/* loaded from: classes11.dex */
public class C20386v {

    /* renamed from: m */
    public static final AtomicInteger f69899m = new AtomicInteger();

    /* renamed from: a */
    public final C20383s f69900a;

    /* renamed from: b */
    public final C20385u.b f69901b;

    /* renamed from: c */
    public boolean f69902c;

    /* renamed from: d */
    public boolean f69903d;

    /* renamed from: e */
    public boolean f69904e = true;

    /* renamed from: f */
    public int f69905f;

    /* renamed from: g */
    public int f69906g;

    /* renamed from: h */
    public int f69907h;

    /* renamed from: i */
    public int f69908i;

    /* renamed from: j */
    public Drawable f69909j;

    /* renamed from: k */
    public Drawable f69910k;

    /* renamed from: l */
    public Object f69911l;

    public C20386v(C20383s c20383s, Uri uri, int i14) {
        if (c20383s.f69840m) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.f69900a = c20383s;
        this.f69901b = new C20385u.b(uri, i14, c20383s.f69837j);
    }

    /* renamed from: a */
    public C20386v m59271a() {
        this.f69901b.m59265b();
        return this;
    }

    /* renamed from: b */
    public C20386v m59272b() {
        this.f69901b.m59266c();
        return this;
    }

    /* renamed from: c */
    public final C20385u m59273c(long j14) {
        int andIncrement = f69899m.getAndIncrement();
        C20385u c20385uM59264a = this.f69901b.m59264a();
        c20385uM59264a.f69866a = andIncrement;
        c20385uM59264a.f69867b = j14;
        boolean z14 = this.f69900a.f69839l;
        if (z14) {
            C20369e0.m59196w("Main", "created", c20385uM59264a.m59263g(), c20385uM59264a.toString());
        }
        C20385u c20385uM59249x = this.f69900a.m59249x(c20385uM59264a);
        if (c20385uM59249x != c20385uM59264a) {
            c20385uM59249x.f69866a = andIncrement;
            c20385uM59249x.f69867b = j14;
            if (z14) {
                C20369e0.m59196w("Main", "changed", c20385uM59249x.m59260d(), "into " + c20385uM59249x);
            }
        }
        return c20385uM59249x;
    }

    /* renamed from: d */
    public C20386v m59274d() {
        this.f69903d = true;
        return this;
    }

    /* renamed from: e */
    public Bitmap m59275e() throws IOException {
        long jNanoTime = System.nanoTime();
        C20369e0.m59177d();
        if (this.f69903d) {
            throw new IllegalStateException("Fit cannot be used with get.");
        }
        if (!this.f69901b.m59267d()) {
            return null;
        }
        C20385u c20385uM59273c = m59273c(jNanoTime);
        C20374j c20374j = new C20374j(this.f69900a, c20385uM59273c, this.f69907h, this.f69908i, this.f69911l, C20369e0.m59183j(c20385uM59273c, new StringBuilder()));
        C20383s c20383s = this.f69900a;
        return RunnableC20364c.m59144g(c20383s, c20383s.f69832e, c20383s.cache, c20383s.f69833f, c20374j).m59162r();
    }

    /* renamed from: f */
    public final Drawable m59276f() {
        return this.f69905f != 0 ? this.f69900a.f69831d.getResources().getDrawable(this.f69905f) : this.f69909j;
    }

    /* renamed from: g */
    public void m59277g(ImageView imageView) {
        m59278h(imageView, null);
    }

    /* renamed from: h */
    public void m59278h(ImageView imageView, InterfaceC20368e interfaceC20368e) {
        Bitmap bitmapM59244r;
        long jNanoTime = System.nanoTime();
        C20369e0.m59176c();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (!this.f69901b.m59267d()) {
            this.f69900a.m59229c(imageView);
            if (this.f69904e) {
                PicassoDrawable.m59124d(imageView, m59276f());
                return;
            }
            return;
        }
        if (this.f69903d) {
            if (this.f69901b.m59268e()) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0) {
                if (this.f69904e) {
                    PicassoDrawable.m59124d(imageView, m59276f());
                }
                this.f69900a.m59232f(imageView, new ViewTreeObserverOnPreDrawListenerC20372h(this, imageView, interfaceC20368e));
                return;
            }
            this.f69901b.m59269f(width, height);
        }
        C20385u c20385uM59273c = m59273c(jNanoTime);
        String strM59182i = C20369e0.m59182i(c20385uM59273c);
        if (!EnumC20379o.m59216a(this.f69907h) || (bitmapM59244r = this.f69900a.m59244r(strM59182i)) == null) {
            if (this.f69904e) {
                PicassoDrawable.m59124d(imageView, m59276f());
            }
            this.f69900a.m59234h(new C20375k(this.f69900a, imageView, c20385uM59273c, this.f69907h, this.f69908i, this.f69906g, this.f69910k, strM59182i, this.f69911l, interfaceC20368e, this.f69902c));
            return;
        }
        this.f69900a.m59229c(imageView);
        C20383s c20383s = this.f69900a;
        Context context = c20383s.f69831d;
        C20383s.e eVar = C20383s.e.MEMORY;
        PicassoDrawable.m59123c(imageView, context, bitmapM59244r, eVar, this.f69902c, c20383s.f69838k);
        if (this.f69900a.f69839l) {
            C20369e0.m59196w("Main", "completed", c20385uM59273c.m59263g(), "from " + eVar);
        }
        if (interfaceC20368e != null) {
            interfaceC20368e.onSuccess();
        }
    }

    /* renamed from: i */
    public void m59279i(InterfaceC20361a0 interfaceC20361a0) {
        Bitmap bitmapM59244r;
        long jNanoTime = System.nanoTime();
        C20369e0.m59176c();
        if (interfaceC20361a0 == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (this.f69903d) {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
        if (!this.f69901b.m59267d()) {
            this.f69900a.m59230d(interfaceC20361a0);
            interfaceC20361a0.onPrepareLoad(this.f69904e ? m59276f() : null);
            return;
        }
        C20385u c20385uM59273c = m59273c(jNanoTime);
        String strM59182i = C20369e0.m59182i(c20385uM59273c);
        if (!EnumC20379o.m59216a(this.f69907h) || (bitmapM59244r = this.f69900a.m59244r(strM59182i)) == null) {
            interfaceC20361a0.onPrepareLoad(this.f69904e ? m59276f() : null);
            this.f69900a.m59234h(new C20363b0(this.f69900a, interfaceC20361a0, c20385uM59273c, this.f69907h, this.f69908i, this.f69910k, strM59182i, this.f69911l, this.f69906g));
        } else {
            this.f69900a.m59230d(interfaceC20361a0);
            interfaceC20361a0.onBitmapLoaded(bitmapM59244r, C20383s.e.MEMORY);
        }
    }

    /* renamed from: j */
    public C20386v m59280j(EnumC20379o enumC20379o, EnumC20379o... enumC20379oArr) {
        if (enumC20379o == null) {
            throw new IllegalArgumentException("Memory policy cannot be null.");
        }
        this.f69907h = enumC20379o.f69817d | this.f69907h;
        if (enumC20379oArr == null) {
            throw new IllegalArgumentException("Memory policy cannot be null.");
        }
        if (enumC20379oArr.length > 0) {
            for (EnumC20379o enumC20379o2 : enumC20379oArr) {
                if (enumC20379o2 == null) {
                    throw new IllegalArgumentException("Memory policy cannot be null.");
                }
                this.f69907h = enumC20379o2.f69817d | this.f69907h;
            }
        }
        return this;
    }

    /* renamed from: k */
    public C20386v m59281k() {
        this.f69902c = true;
        return this;
    }

    /* renamed from: l */
    public C20386v m59282l(int i14) {
        if (!this.f69904e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (i14 == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.f69909j != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f69905f = i14;
        return this;
    }

    /* renamed from: m */
    public C20386v m59283m(Drawable drawable) {
        if (!this.f69904e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (this.f69905f != 0) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f69909j = drawable;
        return this;
    }

    /* renamed from: n */
    public C20386v m59284n(int i14, int i15) {
        this.f69901b.m59269f(i14, i15);
        return this;
    }

    /* renamed from: o */
    public C20386v m59285o(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Tag invalid.");
        }
        if (this.f69911l != null) {
            throw new IllegalStateException("Tag already set.");
        }
        this.f69911l = obj;
        return this;
    }

    /* renamed from: p */
    public C20386v m59286p(InterfaceC20365c0 interfaceC20365c0) {
        this.f69901b.m59270g(interfaceC20365c0);
        return this;
    }

    /* renamed from: q */
    public C20386v m59287q() {
        this.f69903d = false;
        return this;
    }
}
