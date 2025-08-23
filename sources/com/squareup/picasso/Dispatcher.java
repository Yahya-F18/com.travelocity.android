package com.squareup.picasso;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.squareup.picasso.C20381q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes11.dex */
public class Dispatcher {

    /* renamed from: a */
    public final HandlerThreadC20358b f69707a;

    /* renamed from: b */
    public final Context f69708b;

    /* renamed from: c */
    public final ExecutorService f69709c;

    /* renamed from: d */
    public final Downloader f69710d;

    /* renamed from: e */
    public final Map<String, RunnableC20364c> f69711e;

    /* renamed from: f */
    public final Map<Object, AbstractC20360a> f69712f;

    /* renamed from: g */
    public final Map<Object, AbstractC20360a> f69713g;

    /* renamed from: h */
    public final Set<Object> f69714h;

    /* renamed from: i */
    public final Handler f69715i;

    /* renamed from: j */
    public final Handler f69716j;

    /* renamed from: k */
    public final InterfaceC20366d f69717k;

    /* renamed from: l */
    public final C20389y f69718l;

    /* renamed from: m */
    public final List<RunnableC20364c> f69719m;

    /* renamed from: n */
    public final NetworkBroadcastReceiver f69720n;

    /* renamed from: o */
    public final boolean f69721o;

    /* renamed from: p */
    public boolean f69722p;

    public static class NetworkBroadcastReceiver extends BroadcastReceiver {
        static final String EXTRA_AIRPLANE_STATE = "state";
        private final Dispatcher dispatcher;

        public NetworkBroadcastReceiver(Dispatcher dispatcher) {
            this.dispatcher = dispatcher;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                if (intent.hasExtra("state")) {
                    this.dispatcher.m59094b(intent.getBooleanExtra("state", false));
                }
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                this.dispatcher.m59098f(((ConnectivityManager) C20369e0.m59190q(context, "connectivity")).getActiveNetworkInfo());
            }
        }

        public void register() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.dispatcher.f69721o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.dispatcher.f69708b.registerReceiver(this, intentFilter);
        }

        public void unregister() {
            this.dispatcher.f69708b.unregisterReceiver(this);
        }
    }

    /* renamed from: com.squareup.picasso.Dispatcher$a */
    public static class HandlerC20357a extends Handler {

        /* renamed from: a */
        public final Dispatcher f69723a;

        /* renamed from: com.squareup.picasso.Dispatcher$a$a */
        public class a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Message f69724d;

            public a(Message message) {
                this.f69724d = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unknown handler message received: " + this.f69724d.what);
            }
        }

        public HandlerC20357a(Looper looper, Dispatcher dispatcher) {
            super(looper);
            this.f69723a = dispatcher;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    this.f69723a.m59116x((AbstractC20360a) message.obj);
                    break;
                case 2:
                    this.f69723a.m59109q((AbstractC20360a) message.obj);
                    break;
                case 3:
                case 8:
                default:
                    C20383s.f69826n.post(new a(message));
                    break;
                case 4:
                    this.f69723a.m59110r((RunnableC20364c) message.obj);
                    break;
                case 5:
                    this.f69723a.m59115w((RunnableC20364c) message.obj);
                    break;
                case 6:
                    this.f69723a.m59111s((RunnableC20364c) message.obj, false);
                    break;
                case 7:
                    this.f69723a.m59108p();
                    break;
                case 9:
                    this.f69723a.m59112t((NetworkInfo) message.obj);
                    break;
                case 10:
                    this.f69723a.m59107o(message.arg1 == 1);
                    break;
                case 11:
                    this.f69723a.m59113u(message.obj);
                    break;
                case 12:
                    this.f69723a.m59114v(message.obj);
                    break;
            }
        }
    }

    /* renamed from: com.squareup.picasso.Dispatcher$b */
    public static class HandlerThreadC20358b extends HandlerThread {
        public HandlerThreadC20358b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    public Dispatcher(Context context, ExecutorService executorService, Handler handler, Downloader downloader, InterfaceC20366d interfaceC20366d, C20389y c20389y) {
        HandlerThreadC20358b handlerThreadC20358b = new HandlerThreadC20358b();
        this.f69707a = handlerThreadC20358b;
        handlerThreadC20358b.start();
        C20369e0.m59184k(handlerThreadC20358b.getLooper());
        this.f69708b = context;
        this.f69709c = executorService;
        this.f69711e = new LinkedHashMap();
        this.f69712f = new WeakHashMap();
        this.f69713g = new WeakHashMap();
        this.f69714h = new HashSet();
        this.f69715i = new HandlerC20357a(handlerThreadC20358b.getLooper(), this);
        this.f69710d = downloader;
        this.f69716j = handler;
        this.f69717k = interfaceC20366d;
        this.f69718l = c20389y;
        this.f69719m = new ArrayList(4);
        this.f69722p = C20369e0.m59192s(context);
        this.f69721o = C20369e0.m59191r(context, "android.permission.ACCESS_NETWORK_STATE");
        NetworkBroadcastReceiver networkBroadcastReceiver = new NetworkBroadcastReceiver(this);
        this.f69720n = networkBroadcastReceiver;
        networkBroadcastReceiver.register();
    }

    /* renamed from: a */
    public final void m59093a(RunnableC20364c runnableC20364c) {
        if (runnableC20364c.m59163s()) {
            return;
        }
        this.f69719m.add(runnableC20364c);
        if (this.f69715i.hasMessages(7)) {
            return;
        }
        this.f69715i.sendEmptyMessageDelayed(7, 200L);
    }

    /* renamed from: b */
    public void m59094b(boolean z14) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(10, z14 ? 1 : 0, 0));
    }

    /* renamed from: c */
    public void m59095c(AbstractC20360a abstractC20360a) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(2, abstractC20360a));
    }

    /* renamed from: d */
    public void m59096d(RunnableC20364c runnableC20364c) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(4, runnableC20364c));
    }

    /* renamed from: e */
    public void m59097e(RunnableC20364c runnableC20364c) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(6, runnableC20364c));
    }

    /* renamed from: f */
    public void m59098f(NetworkInfo networkInfo) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    /* renamed from: g */
    public void m59099g(Object obj) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(11, obj));
    }

    /* renamed from: h */
    public void m59100h(Object obj) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(12, obj));
    }

    /* renamed from: i */
    public void m59101i(RunnableC20364c runnableC20364c) {
        Handler handler = this.f69715i;
        handler.sendMessageDelayed(handler.obtainMessage(5, runnableC20364c), 500L);
    }

    /* renamed from: j */
    public void m59102j(AbstractC20360a abstractC20360a) {
        Handler handler = this.f69715i;
        handler.sendMessage(handler.obtainMessage(1, abstractC20360a));
    }

    /* renamed from: k */
    public final void m59103k() {
        if (this.f69712f.isEmpty()) {
            return;
        }
        Iterator<AbstractC20360a> it = this.f69712f.values().iterator();
        while (it.hasNext()) {
            AbstractC20360a next = it.next();
            it.remove();
            if (next.m59132g().f69839l) {
                C20369e0.m59195v("Dispatcher", "replaying", next.m59134i().m59260d());
            }
            m59117y(next, false);
        }
    }

    /* renamed from: l */
    public final void m59104l(List<RunnableC20364c> list) {
        if (list == null || list.isEmpty() || !list.get(0).m59159o().f69839l) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        for (RunnableC20364c runnableC20364c : list) {
            if (sb4.length() > 0) {
                sb4.append(", ");
            }
            sb4.append(C20369e0.m59186m(runnableC20364c));
        }
        C20369e0.m59195v("Dispatcher", "delivered", sb4.toString());
    }

    /* renamed from: m */
    public final void m59105m(AbstractC20360a abstractC20360a) {
        Object objM59136k = abstractC20360a.m59136k();
        if (objM59136k != null) {
            abstractC20360a.f69750k = true;
            this.f69712f.put(objM59136k, abstractC20360a);
        }
    }

    /* renamed from: n */
    public final void m59106n(RunnableC20364c runnableC20364c) {
        AbstractC20360a abstractC20360aM59152h = runnableC20364c.m59152h();
        if (abstractC20360aM59152h != null) {
            m59105m(abstractC20360aM59152h);
        }
        List<AbstractC20360a> listM59153i = runnableC20364c.m59153i();
        if (listM59153i != null) {
            int size = listM59153i.size();
            for (int i14 = 0; i14 < size; i14++) {
                m59105m(listM59153i.get(i14));
            }
        }
    }

    /* renamed from: o */
    public void m59107o(boolean z14) {
        this.f69722p = z14;
    }

    /* renamed from: p */
    public void m59108p() {
        ArrayList arrayList = new ArrayList(this.f69719m);
        this.f69719m.clear();
        Handler handler = this.f69716j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        m59104l(arrayList);
    }

    /* renamed from: q */
    public void m59109q(AbstractC20360a abstractC20360a) {
        String strM59129d = abstractC20360a.m59129d();
        RunnableC20364c runnableC20364c = this.f69711e.get(strM59129d);
        if (runnableC20364c != null) {
            runnableC20364c.m59151f(abstractC20360a);
            if (runnableC20364c.m59149c()) {
                this.f69711e.remove(strM59129d);
                if (abstractC20360a.m59132g().f69839l) {
                    C20369e0.m59195v("Dispatcher", "canceled", abstractC20360a.m59134i().m59260d());
                }
            }
        }
        if (this.f69714h.contains(abstractC20360a.m59135j())) {
            this.f69713g.remove(abstractC20360a.m59136k());
            if (abstractC20360a.m59132g().f69839l) {
                C20369e0.m59196w("Dispatcher", "canceled", abstractC20360a.m59134i().m59260d(), "because paused request got canceled");
            }
        }
        AbstractC20360a abstractC20360aRemove = this.f69712f.remove(abstractC20360a.m59136k());
        if (abstractC20360aRemove == null || !abstractC20360aRemove.m59132g().f69839l) {
            return;
        }
        C20369e0.m59196w("Dispatcher", "canceled", abstractC20360aRemove.m59134i().m59260d(), "from replaying");
    }

    /* renamed from: r */
    public void m59110r(RunnableC20364c runnableC20364c) {
        if (EnumC20379o.m59217b(runnableC20364c.m59158n())) {
            this.f69717k.mo59168b(runnableC20364c.m59156l(), runnableC20364c.m59161q());
        }
        this.f69711e.remove(runnableC20364c.m59156l());
        m59093a(runnableC20364c);
        if (runnableC20364c.m59159o().f69839l) {
            C20369e0.m59196w("Dispatcher", "batched", C20369e0.m59186m(runnableC20364c), "for completion");
        }
    }

    /* renamed from: s */
    public void m59111s(RunnableC20364c runnableC20364c, boolean z14) {
        if (runnableC20364c.m59159o().f69839l) {
            String strM59186m = C20369e0.m59186m(runnableC20364c);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("for error");
            sb4.append(z14 ? " (will replay)" : "");
            C20369e0.m59196w("Dispatcher", "batched", strM59186m, sb4.toString());
        }
        this.f69711e.remove(runnableC20364c.m59156l());
        m59093a(runnableC20364c);
    }

    /* renamed from: t */
    public void m59112t(NetworkInfo networkInfo) {
        ExecutorService executorService = this.f69709c;
        if (executorService instanceof C20384t) {
            ((C20384t) executorService).m59254a(networkInfo);
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return;
        }
        m59103k();
    }

    /* renamed from: u */
    public void m59113u(Object obj) {
        if (this.f69714h.add(obj)) {
            Iterator<RunnableC20364c> it = this.f69711e.values().iterator();
            while (it.hasNext()) {
                RunnableC20364c next = it.next();
                boolean z14 = next.m59159o().f69839l;
                AbstractC20360a abstractC20360aM59152h = next.m59152h();
                List<AbstractC20360a> listM59153i = next.m59153i();
                boolean z15 = (listM59153i == null || listM59153i.isEmpty()) ? false : true;
                if (abstractC20360aM59152h != null || z15) {
                    if (abstractC20360aM59152h != null && abstractC20360aM59152h.m59135j().equals(obj)) {
                        next.m59151f(abstractC20360aM59152h);
                        this.f69713g.put(abstractC20360aM59152h.m59136k(), abstractC20360aM59152h);
                        if (z14) {
                            C20369e0.m59196w("Dispatcher", "paused", abstractC20360aM59152h.f69741b.m59260d(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z15) {
                        for (int size = listM59153i.size() - 1; size >= 0; size--) {
                            AbstractC20360a abstractC20360a = listM59153i.get(size);
                            if (abstractC20360a.m59135j().equals(obj)) {
                                next.m59151f(abstractC20360a);
                                this.f69713g.put(abstractC20360a.m59136k(), abstractC20360a);
                                if (z14) {
                                    C20369e0.m59196w("Dispatcher", "paused", abstractC20360a.f69741b.m59260d(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (next.m59149c()) {
                        it.remove();
                        if (z14) {
                            C20369e0.m59196w("Dispatcher", "canceled", C20369e0.m59186m(next), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    /* renamed from: v */
    public void m59114v(Object obj) {
        if (this.f69714h.remove(obj)) {
            Iterator<AbstractC20360a> it = this.f69713g.values().iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                AbstractC20360a next = it.next();
                if (next.m59135j().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                    it.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.f69716j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    /* renamed from: w */
    public void m59115w(RunnableC20364c runnableC20364c) {
        if (runnableC20364c.m59163s()) {
            return;
        }
        boolean z14 = false;
        if (this.f69709c.isShutdown()) {
            m59111s(runnableC20364c, false);
            return;
        }
        NetworkInfo activeNetworkInfo = this.f69721o ? ((ConnectivityManager) C20369e0.m59190q(this.f69708b, "connectivity")).getActiveNetworkInfo() : null;
        boolean z15 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zM59164u = runnableC20364c.m59164u(this.f69722p, activeNetworkInfo);
        boolean zM59165v = runnableC20364c.m59165v();
        if (!zM59164u) {
            if (this.f69721o && zM59165v) {
                z14 = true;
            }
            m59111s(runnableC20364c, z14);
            if (z14) {
                m59106n(runnableC20364c);
                return;
            }
            return;
        }
        if (this.f69721o && !z15) {
            m59111s(runnableC20364c, zM59165v);
            if (zM59165v) {
                m59106n(runnableC20364c);
                return;
            }
            return;
        }
        if (runnableC20364c.m59159o().f69839l) {
            C20369e0.m59195v("Dispatcher", "retrying", C20369e0.m59186m(runnableC20364c));
        }
        if (runnableC20364c.m59155k() instanceof C20381q.a) {
            runnableC20364c.f69767l |= EnumC20380p.NO_CACHE.f69822d;
        }
        runnableC20364c.f69772q = this.f69709c.submit(runnableC20364c);
    }

    /* renamed from: x */
    public void m59116x(AbstractC20360a abstractC20360a) {
        m59117y(abstractC20360a, true);
    }

    /* renamed from: y */
    public void m59117y(AbstractC20360a abstractC20360a, boolean z14) {
        if (this.f69714h.contains(abstractC20360a.m59135j())) {
            this.f69713g.put(abstractC20360a.m59136k(), abstractC20360a);
            if (abstractC20360a.m59132g().f69839l) {
                C20369e0.m59196w("Dispatcher", "paused", abstractC20360a.f69741b.m59260d(), "because tag '" + abstractC20360a.m59135j() + "' is paused");
                return;
            }
            return;
        }
        RunnableC20364c runnableC20364c = this.f69711e.get(abstractC20360a.m59129d());
        if (runnableC20364c != null) {
            runnableC20364c.m59148b(abstractC20360a);
            return;
        }
        if (this.f69709c.isShutdown()) {
            if (abstractC20360a.m59132g().f69839l) {
                C20369e0.m59196w("Dispatcher", "ignored", abstractC20360a.f69741b.m59260d(), "because shut down");
                return;
            }
            return;
        }
        RunnableC20364c runnableC20364cM59144g = RunnableC20364c.m59144g(abstractC20360a.m59132g(), this, this.f69717k, this.f69718l, abstractC20360a);
        runnableC20364cM59144g.f69772q = this.f69709c.submit(runnableC20364cM59144g);
        this.f69711e.put(abstractC20360a.m59129d(), runnableC20364cM59144g);
        if (z14) {
            this.f69712f.remove(abstractC20360a.m59136k());
        }
        if (abstractC20360a.m59132g().f69839l) {
            C20369e0.m59195v("Dispatcher", "enqueued", abstractC20360a.f69741b.m59260d());
        }
    }
}
