package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.util.InterfaceC4198l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SystemHandlerWrapper.java */
/* renamed from: androidx.media3.common.util.c0 */
/* loaded from: classes.dex */
public final class C4181c0 implements InterfaceC4198l {

    /* renamed from: b */
    public static final List<b> f22975b = new ArrayList(50);

    /* renamed from: a */
    public final Handler f22976a;

    /* compiled from: SystemHandlerWrapper.java */
    /* renamed from: androidx.media3.common.util.c0$b */
    public static final class b implements InterfaceC4198l.a {

        /* renamed from: a */
        public Message f22977a;

        /* renamed from: b */
        public C4181c0 f22978b;

        public b() {
        }

        @Override // androidx.media3.common.util.InterfaceC4198l.a
        /* renamed from: a */
        public void mo19107a() {
            ((Message) C4176a.m19074e(this.f22977a)).sendToTarget();
            m19108b();
        }

        /* renamed from: b */
        public final void m19108b() {
            this.f22977a = null;
            this.f22978b = null;
            C4181c0.m19094o(this);
        }

        /* renamed from: c */
        public boolean m19109c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) C4176a.m19074e(this.f22977a));
            m19108b();
            return zSendMessageAtFrontOfQueue;
        }

        /* renamed from: d */
        public b m19110d(Message message, C4181c0 c4181c0) {
            this.f22977a = message;
            this.f22978b = c4181c0;
            return this;
        }
    }

    public C4181c0(Handler handler) {
        this.f22976a = handler;
    }

    /* renamed from: n */
    public static b m19093n() {
        b bVar;
        List<b> list = f22975b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return bVar;
    }

    /* renamed from: o */
    public static void m19094o(b bVar) {
        List<b> list = f22975b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: a */
    public InterfaceC4198l.a mo19095a(int i14) {
        return m19093n().m19110d(this.f22976a.obtainMessage(i14), this);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: b */
    public boolean mo19096b(int i14) {
        return this.f22976a.hasMessages(i14);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: c */
    public InterfaceC4198l.a mo19097c(int i14, Object obj) {
        return m19093n().m19110d(this.f22976a.obtainMessage(i14, obj), this);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: d */
    public void mo19098d(Object obj) {
        this.f22976a.removeCallbacksAndMessages(obj);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: e */
    public InterfaceC4198l.a mo19099e(int i14, int i15, int i16) {
        return m19093n().m19110d(this.f22976a.obtainMessage(i14, i15, i16), this);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: f */
    public boolean mo19100f(InterfaceC4198l.a aVar) {
        return ((b) aVar).m19109c(this.f22976a);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: g */
    public InterfaceC4198l.a mo19101g(int i14, int i15, int i16, Object obj) {
        return m19093n().m19110d(this.f22976a.obtainMessage(i14, i15, i16, obj), this);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: h */
    public Looper mo19102h() {
        return this.f22976a.getLooper();
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: i */
    public boolean mo19103i(Runnable runnable) {
        return this.f22976a.post(runnable);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: j */
    public boolean mo19104j(int i14) {
        return this.f22976a.sendEmptyMessage(i14);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: k */
    public boolean mo19105k(int i14, long j14) {
        return this.f22976a.sendEmptyMessageAtTime(i14, j14);
    }

    @Override // androidx.media3.common.util.InterfaceC4198l
    /* renamed from: l */
    public void mo19106l(int i14) {
        this.f22976a.removeMessages(i14);
    }
}
