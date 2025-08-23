package ee0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: ResourceRecycler.java */
/* renamed from: ee0.x */
/* loaded from: classes17.dex */
public class C24633x {

    /* renamed from: a */
    public boolean f87946a;

    /* renamed from: b */
    public final Handler f87947b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: ResourceRecycler.java */
    /* renamed from: ee0.x$a */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC24630u) message.obj).mo72830a();
            return true;
        }
    }

    /* renamed from: a */
    public synchronized void m72849a(InterfaceC24630u<?> interfaceC24630u, boolean z14) {
        try {
            if (this.f87946a || z14) {
                this.f87947b.obtainMessage(1, interfaceC24630u).sendToTarget();
            } else {
                this.f87946a = true;
                interfaceC24630u.mo72830a();
                this.f87946a = false;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
