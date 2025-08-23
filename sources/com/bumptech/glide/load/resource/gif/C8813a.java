package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import be0.InterfaceC6428a;
import ce0.InterfaceC8013e;
import ce0.InterfaceC8019k;
import com.bumptech.glide.C8788i;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import ee0.AbstractC24619j;
import fe0.InterfaceC27041d;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import te0.C72488g;
import ue0.AbstractC75546c;
import ve0.InterfaceC77716b;
import we0.C79352d;
import xe0.C82587k;
import xe0.C82588l;

/* compiled from: GifFrameLoader.java */
/* renamed from: com.bumptech.glide.load.resource.gif.a */
/* loaded from: classes17.dex */
public class C8813a {

    /* renamed from: a */
    public final InterfaceC6428a f44135a;

    /* renamed from: b */
    public final Handler f44136b;

    /* renamed from: c */
    public final List<b> f44137c;

    /* renamed from: d */
    public final ComponentCallbacks2C8789j f44138d;

    /* renamed from: e */
    public final InterfaceC27041d f44139e;

    /* renamed from: f */
    public boolean f44140f;

    /* renamed from: g */
    public boolean f44141g;

    /* renamed from: h */
    public boolean f44142h;

    /* renamed from: i */
    public C8788i<Bitmap> f44143i;

    /* renamed from: j */
    public a f44144j;

    /* renamed from: k */
    public boolean f44145k;

    /* renamed from: l */
    public a f44146l;

    /* renamed from: m */
    public Bitmap f44147m;

    /* renamed from: n */
    public InterfaceC8019k<Bitmap> f44148n;

    /* renamed from: o */
    public a f44149o;

    /* renamed from: p */
    public int f44150p;

    /* renamed from: q */
    public int f44151q;

    /* renamed from: r */
    public int f44152r;

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$a */
    public static class a extends AbstractC75546c<Bitmap> {

        /* renamed from: g */
        public final Handler f44153g;

        /* renamed from: h */
        public final int f44154h;

        /* renamed from: i */
        public final long f44155i;

        /* renamed from: j */
        public Bitmap f44156j;

        public a(Handler handler, int i14, long j14) {
            this.f44153g = handler;
            this.f44154h = i14;
            this.f44155i = j14;
        }

        @Override // ue0.InterfaceC75551h
        /* renamed from: c */
        public void mo35363c(Drawable drawable) {
            this.f44156j = null;
        }

        /* renamed from: i */
        public Bitmap m35365i() {
            return this.f44156j;
        }

        @Override // ue0.InterfaceC75551h
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo35364d(@NonNull Bitmap bitmap, InterfaceC77716b<? super Bitmap> interfaceC77716b) {
            this.f44156j = bitmap;
            this.f44153g.sendMessageAtTime(this.f44153g.obtainMessage(1, this), this.f44155i);
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$b */
    public interface b {
        /* renamed from: a */
        void mo35329a();
    }

    /* compiled from: GifFrameLoader.java */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$c */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i14 = message.what;
            if (i14 == 1) {
                C8813a.this.m35356m((a) message.obj);
                return true;
            }
            if (i14 != 2) {
                return false;
            }
            C8813a.this.f44138d.m35221l((a) message.obj);
            return false;
        }
    }

    public C8813a(ComponentCallbacks2C8780b componentCallbacks2C8780b, InterfaceC6428a interfaceC6428a, int i14, int i15, InterfaceC8019k<Bitmap> interfaceC8019k, Bitmap bitmap) {
        this(componentCallbacks2C8780b.m35166f(), ComponentCallbacks2C8780b.m35162t(componentCallbacks2C8780b.m35168h()), interfaceC6428a, null, m35345i(ComponentCallbacks2C8780b.m35162t(componentCallbacks2C8780b.m35168h()), i14, i15), interfaceC8019k, bitmap);
    }

    /* renamed from: g */
    public static InterfaceC8013e m35344g() {
        return new C79352d(Double.valueOf(Math.random()));
    }

    /* renamed from: i */
    public static C8788i<Bitmap> m35345i(ComponentCallbacks2C8789j componentCallbacks2C8789j, int i14, int i15) {
        return componentCallbacks2C8789j.m35219j().mo35203a(C72488g.m226604o0(AbstractC24619j.f87837b).m226578m0(true).m226564f0(true).m226550U(i14, i15));
    }

    /* renamed from: a */
    public void m35346a() {
        this.f44137c.clear();
        m35357n();
        m35360q();
        a aVar = this.f44144j;
        if (aVar != null) {
            this.f44138d.m35221l(aVar);
            this.f44144j = null;
        }
        a aVar2 = this.f44146l;
        if (aVar2 != null) {
            this.f44138d.m35221l(aVar2);
            this.f44146l = null;
        }
        a aVar3 = this.f44149o;
        if (aVar3 != null) {
            this.f44138d.m35221l(aVar3);
            this.f44149o = null;
        }
        this.f44135a.clear();
        this.f44145k = true;
    }

    /* renamed from: b */
    public ByteBuffer m35347b() {
        return this.f44135a.getData().asReadOnlyBuffer();
    }

    /* renamed from: c */
    public Bitmap m35348c() {
        a aVar = this.f44144j;
        return aVar != null ? aVar.m35365i() : this.f44147m;
    }

    /* renamed from: d */
    public int m35349d() {
        a aVar = this.f44144j;
        if (aVar != null) {
            return aVar.f44154h;
        }
        return -1;
    }

    /* renamed from: e */
    public Bitmap m35350e() {
        return this.f44147m;
    }

    /* renamed from: f */
    public int m35351f() {
        return this.f44135a.mo27954g();
    }

    /* renamed from: h */
    public int m35352h() {
        return this.f44152r;
    }

    /* renamed from: j */
    public int m35353j() {
        return this.f44135a.mo27951d() + this.f44150p;
    }

    /* renamed from: k */
    public int m35354k() {
        return this.f44151q;
    }

    /* renamed from: l */
    public final void m35355l() {
        if (!this.f44140f || this.f44141g) {
            return;
        }
        if (this.f44142h) {
            C82587k.m260873a(this.f44149o == null, "Pending target must be null when starting from the first frame");
            this.f44135a.mo27949b();
            this.f44142h = false;
        }
        a aVar = this.f44149o;
        if (aVar != null) {
            this.f44149o = null;
            m35356m(aVar);
            return;
        }
        this.f44141g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.f44135a.mo27955h();
        this.f44135a.mo27953f();
        this.f44146l = new a(this.f44136b, this.f44135a.mo27950c(), jUptimeMillis);
        this.f44143i.mo35203a(C72488g.m226605p0(m35344g())).m35199E0(this.f44135a).m35214w0(this.f44146l);
    }

    /* renamed from: m */
    public void m35356m(a aVar) {
        this.f44141g = false;
        if (this.f44145k) {
            this.f44136b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f44140f) {
            if (this.f44142h) {
                this.f44136b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f44149o = aVar;
                return;
            }
        }
        if (aVar.m35365i() != null) {
            m35357n();
            a aVar2 = this.f44144j;
            this.f44144j = aVar;
            for (int size = this.f44137c.size() - 1; size >= 0; size--) {
                this.f44137c.get(size).mo35329a();
            }
            if (aVar2 != null) {
                this.f44136b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m35355l();
    }

    /* renamed from: n */
    public final void m35357n() {
        Bitmap bitmap = this.f44147m;
        if (bitmap != null) {
            this.f44139e.mo80243c(bitmap);
            this.f44147m = null;
        }
    }

    /* renamed from: o */
    public void m35358o(InterfaceC8019k<Bitmap> interfaceC8019k, Bitmap bitmap) {
        this.f44148n = (InterfaceC8019k) C82587k.m260876d(interfaceC8019k);
        this.f44147m = (Bitmap) C82587k.m260876d(bitmap);
        this.f44143i = this.f44143i.mo35203a(new C72488g().m226570i0(interfaceC8019k));
        this.f44150p = C82588l.m260884g(bitmap);
        this.f44151q = bitmap.getWidth();
        this.f44152r = bitmap.getHeight();
    }

    /* renamed from: p */
    public final void m35359p() {
        if (this.f44140f) {
            return;
        }
        this.f44140f = true;
        this.f44145k = false;
        m35355l();
    }

    /* renamed from: q */
    public final void m35360q() {
        this.f44140f = false;
    }

    /* renamed from: r */
    public void m35361r(b bVar) {
        if (this.f44145k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f44137c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f44137c.isEmpty();
        this.f44137c.add(bVar);
        if (zIsEmpty) {
            m35359p();
        }
    }

    /* renamed from: s */
    public void m35362s(b bVar) {
        this.f44137c.remove(bVar);
        if (this.f44137c.isEmpty()) {
            m35360q();
        }
    }

    public C8813a(InterfaceC27041d interfaceC27041d, ComponentCallbacks2C8789j componentCallbacks2C8789j, InterfaceC6428a interfaceC6428a, Handler handler, C8788i<Bitmap> c8788i, InterfaceC8019k<Bitmap> interfaceC8019k, Bitmap bitmap) {
        this.f44137c = new ArrayList();
        this.f44138d = componentCallbacks2C8789j;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f44139e = interfaceC27041d;
        this.f44136b = handler;
        this.f44143i = c8788i;
        this.f44135a = interfaceC6428a;
        m35358o(interfaceC8019k, bitmap);
    }
}
