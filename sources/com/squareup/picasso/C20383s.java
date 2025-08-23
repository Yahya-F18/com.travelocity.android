package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import com.squareup.picasso.AbstractC20360a;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: Picasso.java */
/* renamed from: com.squareup.picasso.s */
/* loaded from: classes11.dex */
public class C20383s {

    /* renamed from: n */
    public static final Handler f69826n = new a(Looper.getMainLooper());

    /* renamed from: o */
    public static volatile C20383s f69827o = null;

    /* renamed from: a */
    public final g f69828a;

    /* renamed from: b */
    public final c f69829b;

    /* renamed from: c */
    public final List<AbstractC20387w> f69830c;
    final InterfaceC20366d cache;

    /* renamed from: d */
    public final Context f69831d;

    /* renamed from: e */
    public final Dispatcher f69832e;

    /* renamed from: f */
    public final C20389y f69833f;

    /* renamed from: g */
    public final Map<Object, AbstractC20360a> f69834g;

    /* renamed from: h */
    public final Map<ImageView, ViewTreeObserverOnPreDrawListenerC20372h> f69835h;

    /* renamed from: i */
    public final ReferenceQueue<Object> f69836i;

    /* renamed from: j */
    public final Bitmap.Config f69837j;

    /* renamed from: k */
    public boolean f69838k;

    /* renamed from: l */
    public volatile boolean f69839l;

    /* renamed from: m */
    public boolean f69840m;

    /* compiled from: Picasso.java */
    /* renamed from: com.squareup.picasso.s$a */
    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i14 = message.what;
            if (i14 == 3) {
                AbstractC20360a abstractC20360a = (AbstractC20360a) message.obj;
                if (abstractC20360a.m59132g().f69839l) {
                    C20369e0.m59196w("Main", "canceled", abstractC20360a.f69741b.m59260d(), "target got garbage collected");
                }
                abstractC20360a.f69740a.m59228b(abstractC20360a.m59136k());
                return;
            }
            int i15 = 0;
            if (i14 == 8) {
                List list = (List) message.obj;
                int size = list.size();
                while (i15 < size) {
                    RunnableC20364c runnableC20364c = (RunnableC20364c) list.get(i15);
                    runnableC20364c.f69760e.m59231e(runnableC20364c);
                    i15++;
                }
                return;
            }
            if (i14 != 13) {
                throw new AssertionError("Unknown handler message received: " + message.what);
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            while (i15 < size2) {
                AbstractC20360a abstractC20360a2 = (AbstractC20360a) list2.get(i15);
                abstractC20360a2.f69740a.m59245s(abstractC20360a2);
                i15++;
            }
        }
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.squareup.picasso.s$b */
    public static class b {

        /* renamed from: a */
        public final Context f69841a;

        /* renamed from: b */
        public Downloader f69842b;

        /* renamed from: c */
        public ExecutorService f69843c;

        /* renamed from: d */
        public InterfaceC20366d f69844d;

        /* renamed from: e */
        public g f69845e;

        /* renamed from: f */
        public List<AbstractC20387w> f69846f;

        /* renamed from: g */
        public Bitmap.Config f69847g;

        /* renamed from: h */
        public boolean f69848h;

        /* renamed from: i */
        public boolean f69849i;

        public b(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.f69841a = context.getApplicationContext();
        }

        /* renamed from: a */
        public C20383s m59250a() {
            Context context = this.f69841a;
            if (this.f69842b == null) {
                this.f69842b = C20369e0.m59181h(context);
            }
            if (this.f69844d == null) {
                this.f69844d = new C20376l(context);
            }
            if (this.f69843c == null) {
                this.f69843c = new C20384t();
            }
            if (this.f69845e == null) {
                this.f69845e = g.f69863a;
            }
            C20389y c20389y = new C20389y(this.f69844d);
            return new C20383s(context, new Dispatcher(context, this.f69843c, C20383s.f69826n, this.f69842b, this.f69844d, c20389y), this.f69844d, null, this.f69845e, this.f69846f, c20389y, this.f69847g, this.f69848h, this.f69849i);
        }

        /* renamed from: b */
        public b m59251b(Downloader downloader) {
            if (downloader == null) {
                throw new IllegalArgumentException("Downloader must not be null.");
            }
            if (this.f69842b != null) {
                throw new IllegalStateException("Downloader already set.");
            }
            this.f69842b = downloader;
            return this;
        }

        /* renamed from: c */
        public b m59252c(InterfaceC20366d interfaceC20366d) {
            if (interfaceC20366d == null) {
                throw new IllegalArgumentException("Memory cache must not be null.");
            }
            if (this.f69844d != null) {
                throw new IllegalStateException("Memory cache already set.");
            }
            this.f69844d = interfaceC20366d;
            return this;
        }
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.squareup.picasso.s$c */
    public static class c extends Thread {

        /* renamed from: d */
        public final ReferenceQueue<Object> f69850d;

        /* renamed from: e */
        public final Handler f69851e;

        /* compiled from: Picasso.java */
        /* renamed from: com.squareup.picasso.s$c$a */
        public class a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Exception f69852d;

            public a(Exception exc) {
                this.f69852d = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(this.f69852d);
            }
        }

        public c(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.f69850d = referenceQueue;
            this.f69851e = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    AbstractC20360a.a aVar = (AbstractC20360a.a) this.f69850d.remove(1000L);
                    Message messageObtainMessage = this.f69851e.obtainMessage();
                    if (aVar != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = aVar.f69752a;
                        this.f69851e.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e14) {
                    this.f69851e.post(new a(e14));
                    return;
                }
            }
        }
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.squareup.picasso.s$d */
    public interface d {
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.squareup.picasso.s$e */
    public enum e {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);


        /* renamed from: d */
        public final int f69858d;

        e(int i14) {
            this.f69858d = i14;
        }
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.squareup.picasso.s$f */
    public enum f {
        LOW,
        NORMAL,
        HIGH
    }

    public C20383s(Context context, Dispatcher dispatcher, InterfaceC20366d interfaceC20366d, d dVar, g gVar, List<AbstractC20387w> list, C20389y c20389y, Bitmap.Config config, boolean z14, boolean z15) {
        this.f69831d = context;
        this.f69832e = dispatcher;
        this.cache = interfaceC20366d;
        this.f69828a = gVar;
        this.f69837j = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new C20388x(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new C20370f(context));
        arrayList.add(new C20378n(context));
        arrayList.add(new C20371g(context));
        arrayList.add(new C20362b(context));
        arrayList.add(new C20373i(context));
        arrayList.add(new C20381q(dispatcher.f69710d, c20389y));
        this.f69830c = Collections.unmodifiableList(arrayList);
        this.f69833f = c20389y;
        this.f69834g = new WeakHashMap();
        this.f69835h = new WeakHashMap();
        this.f69838k = z14;
        this.f69839l = z15;
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.f69836i = referenceQueue;
        c cVar = new c(referenceQueue, f69826n);
        this.f69829b = cVar;
        cVar.start();
    }

    /* renamed from: v */
    public static void m59226v(C20383s c20383s) {
        synchronized (C20383s.class) {
            try {
                if (f69827o != null) {
                    throw new IllegalStateException("Singleton instance already exists.");
                }
                f69827o = c20383s;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: y */
    public static C20383s m59227y(Context context) {
        if (f69827o == null) {
            synchronized (C20383s.class) {
                try {
                    if (f69827o == null) {
                        f69827o = new b(context).m59250a();
                    }
                } finally {
                }
            }
        }
        return f69827o;
    }

    /* renamed from: b */
    public final void m59228b(Object obj) {
        C20369e0.m59176c();
        AbstractC20360a abstractC20360aRemove = this.f69834g.remove(obj);
        if (abstractC20360aRemove != null) {
            abstractC20360aRemove.mo59126a();
            this.f69832e.m59095c(abstractC20360aRemove);
        }
        if (obj instanceof ImageView) {
            ViewTreeObserverOnPreDrawListenerC20372h viewTreeObserverOnPreDrawListenerC20372hRemove = this.f69835h.remove((ImageView) obj);
            if (viewTreeObserverOnPreDrawListenerC20372hRemove != null) {
                viewTreeObserverOnPreDrawListenerC20372hRemove.m59205a();
            }
        }
    }

    /* renamed from: c */
    public void m59229c(ImageView imageView) {
        m59228b(imageView);
    }

    /* renamed from: d */
    public void m59230d(InterfaceC20361a0 interfaceC20361a0) {
        m59228b(interfaceC20361a0);
    }

    /* renamed from: e */
    public void m59231e(RunnableC20364c runnableC20364c) {
        AbstractC20360a abstractC20360aM59152h = runnableC20364c.m59152h();
        List<AbstractC20360a> listM59153i = runnableC20364c.m59153i();
        boolean z14 = (listM59153i == null || listM59153i.isEmpty()) ? false : true;
        if (abstractC20360aM59152h != null || z14) {
            Uri uri = runnableC20364c.m59154j().f69869d;
            runnableC20364c.m59155k();
            Bitmap bitmapM59161q = runnableC20364c.m59161q();
            e eVarM59157m = runnableC20364c.m59157m();
            if (abstractC20360aM59152h != null) {
                m59233g(bitmapM59161q, eVarM59157m, abstractC20360aM59152h);
            }
            if (z14) {
                int size = listM59153i.size();
                for (int i14 = 0; i14 < size; i14++) {
                    m59233g(bitmapM59161q, eVarM59157m, listM59153i.get(i14));
                }
            }
        }
    }

    /* renamed from: f */
    public void m59232f(ImageView imageView, ViewTreeObserverOnPreDrawListenerC20372h viewTreeObserverOnPreDrawListenerC20372h) {
        this.f69835h.put(imageView, viewTreeObserverOnPreDrawListenerC20372h);
    }

    /* renamed from: g */
    public final void m59233g(Bitmap bitmap, e eVar, AbstractC20360a abstractC20360a) {
        if (abstractC20360a.m59137l()) {
            return;
        }
        if (!abstractC20360a.m59138m()) {
            this.f69834g.remove(abstractC20360a.m59136k());
        }
        if (bitmap == null) {
            abstractC20360a.mo59128c();
            if (this.f69839l) {
                C20369e0.m59195v("Main", "errored", abstractC20360a.f69741b.m59260d());
                return;
            }
            return;
        }
        if (eVar == null) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        abstractC20360a.mo59127b(bitmap, eVar);
        if (this.f69839l) {
            C20369e0.m59196w("Main", "completed", abstractC20360a.f69741b.m59260d(), "from " + eVar);
        }
    }

    /* renamed from: h */
    public void m59234h(AbstractC20360a abstractC20360a) {
        Object objM59136k = abstractC20360a.m59136k();
        if (objM59136k != null && this.f69834g.get(objM59136k) != abstractC20360a) {
            m59228b(objM59136k);
            this.f69834g.put(objM59136k, abstractC20360a);
        }
        m59248w(abstractC20360a);
    }

    /* renamed from: i */
    public List<AbstractC20387w> m59235i() {
        return this.f69830c;
    }

    /* renamed from: j */
    public C20390z m59236j() {
        return this.f69833f.m59298a();
    }

    /* renamed from: k */
    public void m59237k(Uri uri) {
        if (uri == null) {
            throw new IllegalArgumentException("uri == null");
        }
        this.cache.mo59169c(uri.toString());
    }

    /* renamed from: l */
    public void m59238l(String str) {
        if (str == null) {
            throw new IllegalArgumentException("path == null");
        }
        m59237k(Uri.parse(str));
    }

    /* renamed from: m */
    public boolean m59239m() {
        return this.f69839l;
    }

    /* renamed from: n */
    public C20386v m59240n(int i14) {
        if (i14 != 0) {
            return new C20386v(this, null, i14);
        }
        throw new IllegalArgumentException("Resource ID must not be zero.");
    }

    /* renamed from: o */
    public C20386v m59241o(Uri uri) {
        return new C20386v(this, uri, 0);
    }

    /* renamed from: p */
    public C20386v m59242p(String str) {
        if (str == null) {
            return new C20386v(this, null, 0);
        }
        if (str.trim().length() != 0) {
            return m59241o(Uri.parse(str));
        }
        throw new IllegalArgumentException("Path must not be empty.");
    }

    /* renamed from: q */
    public void m59243q(Object obj) {
        this.f69832e.m59099g(obj);
    }

    /* renamed from: r */
    public Bitmap m59244r(String str) {
        Bitmap bitmap = this.cache.get(str);
        if (bitmap != null) {
            this.f69833f.m59301d();
            return bitmap;
        }
        this.f69833f.m59302e();
        return bitmap;
    }

    /* renamed from: s */
    public void m59245s(AbstractC20360a abstractC20360a) {
        Bitmap bitmapM59244r = EnumC20379o.m59216a(abstractC20360a.f69744e) ? m59244r(abstractC20360a.m59129d()) : null;
        if (bitmapM59244r == null) {
            m59234h(abstractC20360a);
            if (this.f69839l) {
                C20369e0.m59195v("Main", "resumed", abstractC20360a.f69741b.m59260d());
                return;
            }
            return;
        }
        e eVar = e.MEMORY;
        m59233g(bitmapM59244r, eVar, abstractC20360a);
        if (this.f69839l) {
            C20369e0.m59196w("Main", "completed", abstractC20360a.f69741b.m59260d(), "from " + eVar);
        }
    }

    /* renamed from: t */
    public void m59246t(Object obj) {
        this.f69832e.m59100h(obj);
    }

    /* renamed from: u */
    public void m59247u(boolean z14) {
        this.f69839l = z14;
    }

    /* renamed from: w */
    public void m59248w(AbstractC20360a abstractC20360a) {
        this.f69832e.m59102j(abstractC20360a);
    }

    /* renamed from: x */
    public C20385u m59249x(C20385u c20385u) {
        C20385u c20385uMo59253a = this.f69828a.mo59253a(c20385u);
        if (c20385uMo59253a != null) {
            return c20385uMo59253a;
        }
        throw new IllegalStateException("Request transformer " + this.f69828a.getClass().getCanonicalName() + " returned null for " + c20385u);
    }

    /* compiled from: Picasso.java */
    /* renamed from: com.squareup.picasso.s$g */
    public interface g {

        /* renamed from: a */
        public static final g f69863a = new a();

        /* renamed from: a */
        C20385u mo59253a(C20385u c20385u);

        /* compiled from: Picasso.java */
        /* renamed from: com.squareup.picasso.s$g$a */
        public static class a implements g {
            @Override // com.squareup.picasso.C20383s.g
            /* renamed from: a */
            public C20385u mo59253a(C20385u c20385u) {
                return c20385u;
            }
        }
    }
}
