package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20381q;
import com.squareup.picasso.C20383s;
import com.squareup.picasso.Downloader;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BitmapHunter.java */
/* renamed from: com.squareup.picasso.c */
/* loaded from: classes11.dex */
public class RunnableC20364c implements Runnable {

    /* renamed from: w */
    public static final Object f69755w = new Object();

    /* renamed from: x */
    public static final ThreadLocal<StringBuilder> f69756x = new a();

    /* renamed from: y */
    public static final AtomicInteger f69757y = new AtomicInteger();

    /* renamed from: z */
    public static final AbstractC20387w f69758z = new b();

    /* renamed from: d */
    public final int f69759d = f69757y.incrementAndGet();

    /* renamed from: e */
    public final C20383s f69760e;

    /* renamed from: f */
    public final Dispatcher f69761f;

    /* renamed from: g */
    public final InterfaceC20366d f69762g;

    /* renamed from: h */
    public final C20389y f69763h;

    /* renamed from: i */
    public final String f69764i;

    /* renamed from: j */
    public final C20385u f69765j;

    /* renamed from: k */
    public final int f69766k;

    /* renamed from: l */
    public int f69767l;

    /* renamed from: m */
    public final AbstractC20387w f69768m;

    /* renamed from: n */
    public AbstractC20360a f69769n;

    /* renamed from: o */
    public List<AbstractC20360a> f69770o;

    /* renamed from: p */
    public Bitmap f69771p;

    /* renamed from: q */
    public Future<?> f69772q;

    /* renamed from: r */
    public C20383s.e f69773r;

    /* renamed from: s */
    public Exception f69774s;

    /* renamed from: t */
    public int f69775t;

    /* renamed from: u */
    public int f69776u;

    /* renamed from: v */
    public C20383s.f f69777v;

    /* compiled from: BitmapHunter.java */
    /* renamed from: com.squareup.picasso.c$a */
    public static class a extends ThreadLocal<StringBuilder> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    /* compiled from: BitmapHunter.java */
    /* renamed from: com.squareup.picasso.c$b */
    public static class b extends AbstractC20387w {
        @Override // com.squareup.picasso.AbstractC20387w
        /* renamed from: c */
        public boolean mo59140c(C20385u c20385u) {
            return true;
        }

        @Override // com.squareup.picasso.AbstractC20387w
        /* renamed from: f */
        public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + c20385u);
        }
    }

    /* compiled from: BitmapHunter.java */
    /* renamed from: com.squareup.picasso.c$c */
    public static class c implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC20365c0 f69778d;

        /* renamed from: e */
        public final /* synthetic */ RuntimeException f69779e;

        public c(InterfaceC20365c0 interfaceC20365c0, RuntimeException runtimeException) {
            this.f69778d = interfaceC20365c0;
            this.f69779e = runtimeException;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new RuntimeException("Transformation " + this.f69778d.key() + " crashed with exception.", this.f69779e);
        }
    }

    /* compiled from: BitmapHunter.java */
    /* renamed from: com.squareup.picasso.c$d */
    public static class d implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ StringBuilder f69780d;

        public d(StringBuilder sb4) {
            this.f69780d = sb4;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new NullPointerException(this.f69780d.toString());
        }
    }

    /* compiled from: BitmapHunter.java */
    /* renamed from: com.squareup.picasso.c$e */
    public static class e implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC20365c0 f69781d;

        public e(InterfaceC20365c0 interfaceC20365c0) {
            this.f69781d = interfaceC20365c0;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.f69781d.key() + " returned input Bitmap but recycled it.");
        }
    }

    /* compiled from: BitmapHunter.java */
    /* renamed from: com.squareup.picasso.c$f */
    public static class f implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC20365c0 f69782d;

        public f(InterfaceC20365c0 interfaceC20365c0) {
            this.f69782d = interfaceC20365c0;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.f69782d.key() + " mutated input Bitmap but failed to recycle the original.");
        }
    }

    public RunnableC20364c(C20383s c20383s, Dispatcher dispatcher, InterfaceC20366d interfaceC20366d, C20389y c20389y, AbstractC20360a abstractC20360a, AbstractC20387w abstractC20387w) {
        this.f69760e = c20383s;
        this.f69761f = dispatcher;
        this.f69762g = interfaceC20366d;
        this.f69763h = c20389y;
        this.f69769n = abstractC20360a;
        this.f69764i = abstractC20360a.m59129d();
        this.f69765j = abstractC20360a.m59134i();
        this.f69777v = abstractC20360a.m59133h();
        this.f69766k = abstractC20360a.m59130e();
        this.f69767l = abstractC20360a.m59131f();
        this.f69768m = abstractC20387w;
        this.f69776u = abstractC20387w.mo59221e();
    }

    /* renamed from: a */
    public static Bitmap m59142a(List<InterfaceC20365c0> list, Bitmap bitmap) {
        int size = list.size();
        int i14 = 0;
        while (i14 < size) {
            InterfaceC20365c0 interfaceC20365c0 = list.get(i14);
            try {
                Bitmap bitmapTransform = interfaceC20365c0.transform(bitmap);
                if (bitmapTransform == null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Transformation ");
                    sb4.append(interfaceC20365c0.key());
                    sb4.append(" returned null after ");
                    sb4.append(i14);
                    sb4.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<InterfaceC20365c0> it = list.iterator();
                    while (it.hasNext()) {
                        sb4.append(it.next().key());
                        sb4.append('\n');
                    }
                    C20383s.f69826n.post(new d(sb4));
                    return null;
                }
                if (bitmapTransform == bitmap && bitmap.isRecycled()) {
                    C20383s.f69826n.post(new e(interfaceC20365c0));
                    return null;
                }
                if (bitmapTransform != bitmap && !bitmap.isRecycled()) {
                    C20383s.f69826n.post(new f(interfaceC20365c0));
                    return null;
                }
                i14++;
                bitmap = bitmapTransform;
            } catch (RuntimeException e14) {
                C20383s.f69826n.post(new c(interfaceC20365c0, e14));
                return null;
            }
        }
        return bitmap;
    }

    /* renamed from: e */
    public static Bitmap m59143e(InputStream inputStream, C20385u c20385u) throws IOException {
        C20377m c20377m = new C20377m(inputStream);
        long jM59211b = c20377m.m59211b(65536);
        BitmapFactory.Options optionsM59290d = AbstractC20387w.m59290d(c20385u);
        boolean zM59291g = AbstractC20387w.m59291g(optionsM59290d);
        boolean zM59194u = C20369e0.m59194u(c20377m);
        c20377m.m59210a(jM59211b);
        if (zM59194u) {
            byte[] bArrM59198y = C20369e0.m59198y(c20377m);
            if (zM59291g) {
                BitmapFactory.decodeByteArray(bArrM59198y, 0, bArrM59198y.length, optionsM59290d);
                AbstractC20387w.m59289b(c20385u.f69873h, c20385u.f69874i, optionsM59290d, c20385u);
            }
            return BitmapFactory.decodeByteArray(bArrM59198y, 0, bArrM59198y.length, optionsM59290d);
        }
        if (zM59291g) {
            BitmapFactory.decodeStream(c20377m, null, optionsM59290d);
            AbstractC20387w.m59289b(c20385u.f69873h, c20385u.f69874i, optionsM59290d, c20385u);
            c20377m.m59210a(jM59211b);
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(c20377m, null, optionsM59290d);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    /* renamed from: g */
    public static RunnableC20364c m59144g(C20383s c20383s, Dispatcher dispatcher, InterfaceC20366d interfaceC20366d, C20389y c20389y, AbstractC20360a abstractC20360a) {
        C20385u c20385uM59134i = abstractC20360a.m59134i();
        List<AbstractC20387w> listM59235i = c20383s.m59235i();
        int size = listM59235i.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC20387w abstractC20387w = listM59235i.get(i14);
            if (abstractC20387w.mo59140c(c20385uM59134i)) {
                return new RunnableC20364c(c20383s, dispatcher, interfaceC20366d, c20389y, abstractC20360a, abstractC20387w);
            }
        }
        return new RunnableC20364c(c20383s, dispatcher, interfaceC20366d, c20389y, abstractC20360a, f69758z);
    }

    /* renamed from: t */
    public static boolean m59145t(boolean z14, int i14, int i15, int i16, int i17) {
        return !z14 || i14 > i16 || i15 > i17;
    }

    /* renamed from: w */
    public static Bitmap m59146w(C20385u c20385u, Bitmap bitmap, int i14) {
        int i15;
        int i16;
        int i17;
        float f14;
        float f15;
        float f16;
        float f17;
        int i18;
        int i19;
        float f18;
        int iCeil;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z14 = c20385u.f69877l;
        Matrix matrix = new Matrix();
        int i24 = 0;
        if (c20385u.m59261e()) {
            int i25 = c20385u.f69873h;
            int i26 = c20385u.f69874i;
            float f19 = c20385u.f69878m;
            if (f19 != 0.0f) {
                if (c20385u.f69881p) {
                    matrix.setRotate(f19, c20385u.f69879n, c20385u.f69880o);
                } else {
                    matrix.setRotate(f19);
                }
            }
            if (c20385u.f69875j) {
                float f24 = i25;
                float f25 = f24 / width;
                float f26 = i26;
                float f27 = f26 / height;
                if (f25 > f27) {
                    iCeil = (int) Math.ceil(r10 * (f27 / f25));
                    i18 = (height - iCeil) / 2;
                    f27 = f26 / iCeil;
                    f18 = f25;
                    i19 = width;
                } else {
                    int iCeil2 = (int) Math.ceil(r6 * (f25 / f27));
                    int i27 = (width - iCeil2) / 2;
                    float f28 = f24 / iCeil2;
                    i18 = 0;
                    i24 = i27;
                    i19 = iCeil2;
                    f18 = f28;
                    iCeil = height;
                }
                if (m59145t(z14, width, height, i25, i26)) {
                    matrix.preScale(f18, f27);
                }
                i17 = i18;
                i15 = i19;
                i16 = iCeil;
            } else {
                if (c20385u.f69876k) {
                    float f29 = i25 / width;
                    float f34 = i26 / height;
                    if (f29 >= f34) {
                        f29 = f34;
                    }
                    if (m59145t(z14, width, height, i25, i26)) {
                        matrix.preScale(f29, f29);
                    }
                } else if ((i25 != 0 || i26 != 0) && (i25 != width || i26 != height)) {
                    if (i25 != 0) {
                        f14 = i25;
                        f15 = width;
                    } else {
                        f14 = i26;
                        f15 = height;
                    }
                    float f35 = f14 / f15;
                    if (i26 != 0) {
                        f16 = i26;
                        f17 = height;
                    } else {
                        f16 = i25;
                        f17 = width;
                    }
                    float f36 = f16 / f17;
                    if (m59145t(z14, width, height, i25, i26)) {
                        matrix.preScale(f35, f36);
                    }
                }
                i15 = width;
                i16 = height;
                i17 = 0;
            }
        } else {
            i15 = width;
            i16 = height;
            i17 = 0;
        }
        if (i14 != 0) {
            matrix.preRotate(i14);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i24, i17, i15, i16, matrix, true);
        if (bitmapCreateBitmap == bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: x */
    public static void m59147x(C20385u c20385u) {
        String strM59257a = c20385u.m59257a();
        StringBuilder sb4 = f69756x.get();
        sb4.ensureCapacity(strM59257a.length() + 8);
        sb4.replace(8, sb4.length(), strM59257a);
        Thread.currentThread().setName(sb4.toString());
    }

    /* renamed from: b */
    public void m59148b(AbstractC20360a abstractC20360a) {
        boolean z14 = this.f69760e.f69839l;
        C20385u c20385u = abstractC20360a.f69741b;
        if (this.f69769n == null) {
            this.f69769n = abstractC20360a;
            if (z14) {
                List<AbstractC20360a> list = this.f69770o;
                if (list == null || list.isEmpty()) {
                    C20369e0.m59196w("Hunter", "joined", c20385u.m59260d(), "to empty hunter");
                    return;
                } else {
                    C20369e0.m59196w("Hunter", "joined", c20385u.m59260d(), C20369e0.m59187n(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.f69770o == null) {
            this.f69770o = new ArrayList(3);
        }
        this.f69770o.add(abstractC20360a);
        if (z14) {
            C20369e0.m59196w("Hunter", "joined", c20385u.m59260d(), C20369e0.m59187n(this, "to "));
        }
        C20383s.f fVarM59133h = abstractC20360a.m59133h();
        if (fVarM59133h.ordinal() > this.f69777v.ordinal()) {
            this.f69777v = fVarM59133h;
        }
    }

    /* renamed from: c */
    public boolean m59149c() {
        List<AbstractC20360a> list;
        Future<?> future;
        return this.f69769n == null && ((list = this.f69770o) == null || list.isEmpty()) && (future = this.f69772q) != null && future.cancel(false);
    }

    /* renamed from: d */
    public final C20383s.f m59150d() {
        C20383s.f fVarM59133h = C20383s.f.LOW;
        List<AbstractC20360a> list = this.f69770o;
        boolean z14 = (list == null || list.isEmpty()) ? false : true;
        AbstractC20360a abstractC20360a = this.f69769n;
        if (abstractC20360a == null && !z14) {
            return fVarM59133h;
        }
        if (abstractC20360a != null) {
            fVarM59133h = abstractC20360a.m59133h();
        }
        if (z14) {
            int size = this.f69770o.size();
            for (int i14 = 0; i14 < size; i14++) {
                C20383s.f fVarM59133h2 = this.f69770o.get(i14).m59133h();
                if (fVarM59133h2.ordinal() > fVarM59133h.ordinal()) {
                    fVarM59133h = fVarM59133h2;
                }
            }
        }
        return fVarM59133h;
    }

    /* renamed from: f */
    public void m59151f(AbstractC20360a abstractC20360a) {
        boolean zRemove;
        if (this.f69769n == abstractC20360a) {
            this.f69769n = null;
            zRemove = true;
        } else {
            List<AbstractC20360a> list = this.f69770o;
            zRemove = list != null ? list.remove(abstractC20360a) : false;
        }
        if (zRemove && abstractC20360a.m59133h() == this.f69777v) {
            this.f69777v = m59150d();
        }
        if (this.f69760e.f69839l) {
            C20369e0.m59196w("Hunter", "removed", abstractC20360a.f69741b.m59260d(), C20369e0.m59187n(this, "from "));
        }
    }

    /* renamed from: h */
    public AbstractC20360a m59152h() {
        return this.f69769n;
    }

    /* renamed from: i */
    public List<AbstractC20360a> m59153i() {
        return this.f69770o;
    }

    /* renamed from: j */
    public C20385u m59154j() {
        return this.f69765j;
    }

    /* renamed from: k */
    public Exception m59155k() {
        return this.f69774s;
    }

    /* renamed from: l */
    public String m59156l() {
        return this.f69764i;
    }

    /* renamed from: m */
    public C20383s.e m59157m() {
        return this.f69773r;
    }

    /* renamed from: n */
    public int m59158n() {
        return this.f69766k;
    }

    /* renamed from: o */
    public C20383s m59159o() {
        return this.f69760e;
    }

    /* renamed from: p */
    public C20383s.f m59160p() {
        return this.f69777v;
    }

    /* renamed from: q */
    public Bitmap m59161q() {
        return this.f69771p;
    }

    /* renamed from: r */
    public Bitmap m59162r() throws IOException {
        Bitmap bitmapM59146w;
        if (EnumC20379o.m59216a(this.f69766k)) {
            bitmapM59146w = this.f69762g.get(this.f69764i);
            if (bitmapM59146w != null) {
                this.f69763h.m59301d();
                this.f69773r = C20383s.e.MEMORY;
                if (this.f69760e.f69839l) {
                    C20369e0.m59196w("Hunter", "decoded", this.f69765j.m59260d(), "from cache");
                }
                return bitmapM59146w;
            }
        } else {
            bitmapM59146w = null;
        }
        C20385u c20385u = this.f69765j;
        c20385u.f69868c = this.f69776u == 0 ? EnumC20380p.OFFLINE.f69822d : this.f69767l;
        AbstractC20387w.a aVarMo59141f = this.f69768m.mo59141f(c20385u, this.f69767l);
        if (aVarMo59141f != null) {
            this.f69773r = aVarMo59141f.m59294c();
            this.f69775t = aVarMo59141f.m59293b();
            bitmapM59146w = aVarMo59141f.m59292a();
            if (bitmapM59146w == null) {
                InputStream inputStreamM59295d = aVarMo59141f.m59295d();
                try {
                    Bitmap bitmapM59143e = m59143e(inputStreamM59295d, this.f69765j);
                    C20369e0.m59179f(inputStreamM59295d);
                    bitmapM59146w = bitmapM59143e;
                } catch (Throwable th4) {
                    C20369e0.m59179f(inputStreamM59295d);
                    throw th4;
                }
            }
        }
        if (bitmapM59146w != null) {
            if (this.f69760e.f69839l) {
                C20369e0.m59195v("Hunter", "decoded", this.f69765j.m59260d());
            }
            this.f69763h.m59299b(bitmapM59146w);
            if (this.f69765j.m59262f() || this.f69775t != 0) {
                synchronized (f69755w) {
                    try {
                        if (this.f69765j.m59261e() || this.f69775t != 0) {
                            bitmapM59146w = m59146w(this.f69765j, bitmapM59146w, this.f69775t);
                            if (this.f69760e.f69839l) {
                                C20369e0.m59195v("Hunter", "transformed", this.f69765j.m59260d());
                            }
                        }
                        if (this.f69765j.m59258b()) {
                            bitmapM59146w = m59142a(this.f69765j.f69872g, bitmapM59146w);
                            if (this.f69760e.f69839l) {
                                C20369e0.m59196w("Hunter", "transformed", this.f69765j.m59260d(), "from custom transformations");
                            }
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                if (bitmapM59146w != null) {
                    this.f69763h.m59300c(bitmapM59146w);
                }
                return bitmapM59146w;
            }
        }
        return bitmapM59146w;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    try {
                        m59147x(this.f69765j);
                        if (this.f69760e.f69839l) {
                            C20369e0.m59195v("Hunter", "executing", C20369e0.m59186m(this));
                        }
                        Bitmap bitmapM59162r = m59162r();
                        this.f69771p = bitmapM59162r;
                        if (bitmapM59162r == null) {
                            this.f69761f.m59097e(this);
                        } else {
                            this.f69761f.m59096d(this);
                        }
                        Thread.currentThread().setName("Picasso-Idle");
                    } catch (IOException e14) {
                        this.f69774s = e14;
                        this.f69761f.m59101i(this);
                        Thread.currentThread().setName("Picasso-Idle");
                    }
                } catch (Downloader.ResponseException e15) {
                    if (!e15.f69726d || e15.f69727e != 504) {
                        this.f69774s = e15;
                    }
                    this.f69761f.m59097e(this);
                    Thread.currentThread().setName("Picasso-Idle");
                } catch (Exception e16) {
                    this.f69774s = e16;
                    this.f69761f.m59097e(this);
                    Thread.currentThread().setName("Picasso-Idle");
                }
            } catch (C20381q.a e17) {
                this.f69774s = e17;
                this.f69761f.m59101i(this);
                Thread.currentThread().setName("Picasso-Idle");
            } catch (OutOfMemoryError e18) {
                StringWriter stringWriter = new StringWriter();
                this.f69763h.m59298a().m59311b(new PrintWriter(stringWriter));
                this.f69774s = new RuntimeException(stringWriter.toString(), e18);
                this.f69761f.m59097e(this);
                Thread.currentThread().setName("Picasso-Idle");
            }
        } catch (Throwable th4) {
            Thread.currentThread().setName("Picasso-Idle");
            throw th4;
        }
    }

    /* renamed from: s */
    public boolean m59163s() {
        Future<?> future = this.f69772q;
        return future != null && future.isCancelled();
    }

    /* renamed from: u */
    public boolean m59164u(boolean z14, NetworkInfo networkInfo) {
        int i14 = this.f69776u;
        if (i14 <= 0) {
            return false;
        }
        this.f69776u = i14 - 1;
        return this.f69768m.mo59222h(z14, networkInfo);
    }

    /* renamed from: v */
    public boolean m59165v() {
        return this.f69768m.mo59223i();
    }
}
