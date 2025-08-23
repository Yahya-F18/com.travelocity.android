package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import com.salesforce.marketingcloud.media.C20198s;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.h */
/* loaded from: classes11.dex */
public class C20187h {

    /* renamed from: h */
    static final int f68919h = 1;

    /* renamed from: i */
    static final int f68920i = 2;

    /* renamed from: j */
    static final int f68921j = 3;

    /* renamed from: k */
    static final int f68922k = 4;

    /* renamed from: l */
    static final int f68923l = 5;

    /* renamed from: m */
    static final int f68924m = 6;

    /* renamed from: n */
    private static final String f68925n = C20144g.m57918a("Dispatcher");

    /* renamed from: a */
    final Map<String, RunnableC20193n> f68926a;

    /* renamed from: b */
    final b f68927b;

    /* renamed from: c */
    final Context f68928c;

    /* renamed from: d */
    final ExecutorService f68929d;

    /* renamed from: e */
    final Handler f68930e;

    /* renamed from: f */
    final Handler f68931f;

    /* renamed from: g */
    final C20182c f68932g;

    /* renamed from: com.salesforce.marketingcloud.media.h$a */
    public static class a extends Handler {

        /* renamed from: a */
        private final C20187h f68933a;

        public a(Looper looper, C20187h c20187h) {
            super(looper);
            this.f68933a = c20187h;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    this.f68933a.m58260d((AbstractC20180a) message.obj);
                    break;
                case 2:
                    this.f68933a.m58261d((RunnableC20193n) message.obj);
                    break;
                case 3:
                    this.f68933a.m58262e((RunnableC20193n) message.obj);
                    break;
                case 4:
                    this.f68933a.m58255b((C20183d) message.obj);
                    break;
                case 5:
                    this.f68933a.m58256b((RunnableC20184e) message.obj);
                    break;
                case 6:
                    this.f68933a.m58258c((AbstractC20180a) message.obj);
                    break;
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.h$b */
    public static class b extends HandlerThread {
        public b() {
            super("mcsdk_image_thread", 10);
        }
    }

    public C20187h(Context context, ExecutorService executorService, Handler handler, C20182c c20182c) {
        b bVar = new b();
        this.f68927b = bVar;
        bVar.start();
        this.f68928c = context;
        this.f68929d = executorService;
        this.f68926a = new LinkedHashMap();
        this.f68930e = new a(bVar.getLooper(), this);
        this.f68931f = handler;
        this.f68932g = c20182c;
    }

    /* renamed from: a */
    private void m58250a(RunnableC20193n runnableC20193n) {
        if (runnableC20193n.m58283j()) {
            return;
        }
        AbstractC20200u.b bVarM58282i = runnableC20193n.m58282i();
        if (bVarM58282i != null && bVarM58282i.m58347d()) {
            bVarM58282i.m58344a().prepareToDraw();
        }
        Handler handler = this.f68931f;
        handler.sendMessage(handler.obtainMessage(2, runnableC20193n));
    }

    /* renamed from: b */
    public void m58257b(RunnableC20193n runnableC20193n) {
        Handler handler = this.f68930e;
        handler.sendMessage(handler.obtainMessage(2, runnableC20193n));
    }

    /* renamed from: c */
    public void m58259c(RunnableC20193n runnableC20193n) {
        Handler handler = this.f68930e;
        handler.sendMessage(handler.obtainMessage(3, runnableC20193n));
    }

    /* renamed from: d */
    public void m58261d(RunnableC20193n runnableC20193n) {
        if (C20198s.b.m58324b(runnableC20193n.f68951f.f68990d)) {
            AbstractC20200u.b bVar = runnableC20193n.f68954i;
            if (bVar.m58347d()) {
                this.f68932g.m58241a(runnableC20193n.m58281h(), bVar.m58344a());
            }
        }
        this.f68926a.remove(runnableC20193n.m58281h());
        m58250a(runnableC20193n);
    }

    /* renamed from: e */
    public void m58262e(RunnableC20193n runnableC20193n) {
        this.f68926a.remove(runnableC20193n.m58281h());
        m58250a(runnableC20193n);
    }

    /* renamed from: a */
    public void m58252a(C20183d c20183d) {
        Handler handler = this.f68930e;
        handler.sendMessage(handler.obtainMessage(4, c20183d));
    }

    /* renamed from: b */
    public void m58254b(AbstractC20180a abstractC20180a) {
        Handler handler = this.f68930e;
        handler.sendMessage(handler.obtainMessage(1, abstractC20180a));
    }

    /* renamed from: c */
    public void m58258c(AbstractC20180a abstractC20180a) {
        String strM58227c = abstractC20180a.m58227c();
        RunnableC20193n runnableC20193n = this.f68926a.get(strM58227c);
        if (runnableC20193n != null) {
            runnableC20193n.m58275b(abstractC20180a);
            if (runnableC20193n.m58273a()) {
                this.f68926a.remove(strM58227c);
            }
        }
    }

    /* renamed from: d */
    public void m58260d(AbstractC20180a abstractC20180a) {
        RunnableC20193n runnableC20193n = this.f68926a.get(abstractC20180a.m58227c());
        if (runnableC20193n != null) {
            runnableC20193n.m58272a(abstractC20180a);
        } else {
            if (this.f68929d.isShutdown()) {
                C20144g.m57923a(f68925n, "ExecutorService is shutdown.  Ignoring request.", new Object[0]);
                return;
            }
            RunnableC20193n runnableC20193nM58269a = RunnableC20193n.m58269a(abstractC20180a.m58226b(), this, this.f68932g, abstractC20180a);
            runnableC20193nM58269a.f68955j = this.f68929d.submit(runnableC20193nM58269a);
            this.f68926a.put(abstractC20180a.m58227c(), runnableC20193nM58269a);
        }
    }

    /* renamed from: a */
    public void m58251a(AbstractC20180a abstractC20180a) {
        Handler handler = this.f68930e;
        handler.sendMessage(handler.obtainMessage(6, abstractC20180a));
    }

    /* renamed from: b */
    public void m58255b(C20183d c20183d) {
        if (this.f68929d.isShutdown()) {
            C20144g.m57923a(f68925n, "ExecutorService is shutdown.  Ignoring request.", new Object[0]);
        } else {
            this.f68929d.submit(new RunnableC20184e(this, c20183d));
        }
    }

    /* renamed from: a */
    public void m58253a(RunnableC20184e runnableC20184e) {
        Handler handler = this.f68930e;
        handler.sendMessage(handler.obtainMessage(5, runnableC20184e));
    }

    /* renamed from: b */
    public void m58256b(RunnableC20184e runnableC20184e) {
        Handler handler = this.f68931f;
        handler.sendMessage(handler.obtainMessage(5, runnableC20184e));
    }
}
