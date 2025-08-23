package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* compiled from: Stats.java */
/* renamed from: com.squareup.picasso.y */
/* loaded from: classes11.dex */
public class C20389y {

    /* renamed from: a */
    public final HandlerThread f69917a;

    /* renamed from: b */
    public final InterfaceC20366d f69918b;

    /* renamed from: c */
    public final Handler f69919c;

    /* renamed from: d */
    public long f69920d;

    /* renamed from: e */
    public long f69921e;

    /* renamed from: f */
    public long f69922f;

    /* renamed from: g */
    public long f69923g;

    /* renamed from: h */
    public long f69924h;

    /* renamed from: i */
    public long f69925i;

    /* renamed from: j */
    public long f69926j;

    /* renamed from: k */
    public long f69927k;

    /* renamed from: l */
    public int f69928l;

    /* renamed from: m */
    public int f69929m;

    /* renamed from: n */
    public int f69930n;

    /* compiled from: Stats.java */
    /* renamed from: com.squareup.picasso.y$a */
    public static class a extends Handler {

        /* renamed from: a */
        public final C20389y f69931a;

        /* compiled from: Stats.java */
        /* renamed from: com.squareup.picasso.y$a$a, reason: collision with other inner class name */
        public class RunnableC89611a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Message f69932d;

            public RunnableC89611a(Message message) {
                this.f69932d = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unhandled stats message." + this.f69932d.what);
            }
        }

        public a(Looper looper, C20389y c20389y) {
            super(looper);
            this.f69931a = c20389y;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i14 = message.what;
            if (i14 == 0) {
                this.f69931a.m59306j();
                return;
            }
            if (i14 == 1) {
                this.f69931a.m59307k();
                return;
            }
            if (i14 == 2) {
                this.f69931a.m59304h(message.arg1);
                return;
            }
            if (i14 == 3) {
                this.f69931a.m59305i(message.arg1);
            } else if (i14 != 4) {
                C20383s.f69826n.post(new RunnableC89611a(message));
            } else {
                this.f69931a.m59308l((Long) message.obj);
            }
        }
    }

    public C20389y(InterfaceC20366d interfaceC20366d) {
        this.f69918b = interfaceC20366d;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.f69917a = handlerThread;
        handlerThread.start();
        C20369e0.m59184k(handlerThread.getLooper());
        this.f69919c = new a(handlerThread.getLooper(), this);
    }

    /* renamed from: g */
    public static long m59297g(int i14, long j14) {
        return j14 / i14;
    }

    /* renamed from: a */
    public C20390z m59298a() {
        return new C20390z(this.f69918b.mo59167a(), this.f69918b.size(), this.f69920d, this.f69921e, this.f69922f, this.f69923g, this.f69924h, this.f69925i, this.f69926j, this.f69927k, this.f69928l, this.f69929m, this.f69930n, System.currentTimeMillis());
    }

    /* renamed from: b */
    public void m59299b(Bitmap bitmap) {
        m59309m(bitmap, 2);
    }

    /* renamed from: c */
    public void m59300c(Bitmap bitmap) {
        m59309m(bitmap, 3);
    }

    /* renamed from: d */
    public void m59301d() {
        this.f69919c.sendEmptyMessage(0);
    }

    /* renamed from: e */
    public void m59302e() {
        this.f69919c.sendEmptyMessage(1);
    }

    /* renamed from: f */
    public void m59303f(long j14) {
        Handler handler = this.f69919c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j14)));
    }

    /* renamed from: h */
    public void m59304h(long j14) {
        int i14 = this.f69929m + 1;
        this.f69929m = i14;
        long j15 = this.f69923g + j14;
        this.f69923g = j15;
        this.f69926j = m59297g(i14, j15);
    }

    /* renamed from: i */
    public void m59305i(long j14) {
        this.f69930n++;
        long j15 = this.f69924h + j14;
        this.f69924h = j15;
        this.f69927k = m59297g(this.f69929m, j15);
    }

    /* renamed from: j */
    public void m59306j() {
        this.f69920d++;
    }

    /* renamed from: k */
    public void m59307k() {
        this.f69921e++;
    }

    /* renamed from: l */
    public void m59308l(Long l14) {
        this.f69928l++;
        long jLongValue = this.f69922f + l14.longValue();
        this.f69922f = jLongValue;
        this.f69925i = m59297g(this.f69928l, jLongValue);
    }

    /* renamed from: m */
    public final void m59309m(Bitmap bitmap, int i14) {
        int iM59185l = C20369e0.m59185l(bitmap);
        Handler handler = this.f69919c;
        handler.sendMessage(handler.obtainMessage(i14, iM59185l, 0));
    }
}
