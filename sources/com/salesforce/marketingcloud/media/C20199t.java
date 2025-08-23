package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.widget.ImageView;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.media.C20198s;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.t */
/* loaded from: classes11.dex */
public class C20199t {

    /* renamed from: a */
    private final C20194o f69014a;

    /* renamed from: b */
    private final C20198s.a f69015b;

    /* renamed from: c */
    private boolean f69016c;

    public C20199t(C20194o c20194o, Uri uri) {
        this.f69014a = c20194o;
        this.f69015b = new C20198s.a(uri);
    }

    /* renamed from: a */
    public C20199t m58328a() {
        this.f69015b.m58319b();
        return this;
    }

    /* renamed from: b */
    public C20199t m58336b() {
        this.f69015b.m58320c();
        return this;
    }

    /* renamed from: c */
    public void m58337c() {
        m58335a((InterfaceC20185f) null);
    }

    /* renamed from: d */
    public C20199t m58338d() {
        this.f69016c = true;
        return this;
    }

    /* renamed from: a */
    private C20198s m58327a(long j14) {
        C20198s c20198sM58318a = this.f69015b.m58318a();
        c20198sM58318a.f68998l = j14;
        return c20198sM58318a;
    }

    /* renamed from: a */
    public C20199t m58329a(float f14, float f15, int i14) {
        this.f69015b.m58314a(f14, f15, i14);
        return this;
    }

    /* renamed from: a */
    public void m58335a(InterfaceC20185f interfaceC20185f) {
        long jNanoTime = System.nanoTime();
        if (!this.f69015b.m58321d()) {
            this.f69015b.m58316a(C20194o.c.NORMAL);
        }
        C20198s c20198sM58327a = m58327a(jNanoTime);
        if (!C20198s.b.m58322a(c20198sM58327a.f68990d) || this.f69014a.m58289a(c20198sM58327a.f68988b) == null) {
            this.f69014a.m58293a((AbstractC20180a) new C20189j(this.f69014a, c20198sM58327a, interfaceC20185f));
        } else {
            C20144g.m57923a("IMAGE", "onSuccess - Loaded from: MEMORY", new Object[0]);
            if (interfaceC20185f != null) {
                interfaceC20185f.mo58233a();
            }
        }
    }

    /* renamed from: a */
    public void m58333a(ImageView imageView) {
        m58334a(imageView, (InterfaceC20185f) null);
    }

    /* renamed from: a */
    public void m58334a(ImageView imageView, InterfaceC20185f interfaceC20185f) {
        Bitmap bitmapM58289a;
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("TODO");
        }
        if (!this.f69015b.m58321d()) {
            this.f69015b.m58316a(C20194o.c.HIGH);
        }
        if (this.f69016c) {
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0) {
                this.f69014a.m58292a(imageView, new ViewTreeObserverOnPreDrawListenerC20186g(this, imageView, interfaceC20185f));
                return;
            }
            this.f69015b.m58315a(width, height);
        }
        C20198s c20198sM58327a = m58327a(System.nanoTime());
        if (!C20198s.b.m58322a(c20198sM58327a.f68990d) || (bitmapM58289a = this.f69014a.m58289a(c20198sM58327a.f68988b)) == null) {
            this.f69014a.m58293a((AbstractC20180a) new C20195p(this.f69014a, new C20201v(imageView), c20198sM58327a, interfaceC20185f));
            return;
        }
        AbstractC20200u.b bVar = new AbstractC20200u.b(bitmapM58289a, C20194o.b.MEMORY);
        C20191l.m58265a(imageView, this.f69014a.f68963a, bVar);
        C20144g.m57923a("IMAGE", "onSuccess - Loaded from: %s", bVar.m58346c());
        if (interfaceC20185f != null) {
            interfaceC20185f.mo58233a();
        }
    }

    /* renamed from: a */
    public C20199t m58331a(C20194o.c cVar) {
        this.f69015b.m58316a(cVar);
        return this;
    }

    /* renamed from: a */
    public C20199t m58330a(int i14, int i15) {
        this.f69015b.m58315a(i14, i15);
        return this;
    }

    /* renamed from: a */
    public C20199t m58332a(C20198s.b bVar, C20198s.b... bVarArr) {
        this.f69015b.m58317a(bVar, bVarArr);
        return this;
    }
}
