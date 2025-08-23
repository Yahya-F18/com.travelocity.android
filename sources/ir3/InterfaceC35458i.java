package ir3;

import android.os.Looper;

/* compiled from: ThreadEnforcer.java */
/* renamed from: ir3.i */
/* loaded from: classes11.dex */
public interface InterfaceC35458i {

    /* renamed from: a */
    public static final InterfaceC35458i f135474a = new a();

    /* renamed from: b */
    public static final InterfaceC35458i f135475b = new b();

    /* compiled from: ThreadEnforcer.java */
    /* renamed from: ir3.i$b */
    public static class b implements InterfaceC35458i {
        @Override // ir3.InterfaceC35458i
        /* renamed from: a */
        public void mo105890a(C35451b c35451b) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return;
            }
            throw new IllegalStateException("Event bus " + c35451b + " accessed from non-main thread " + Looper.myLooper());
        }
    }

    /* renamed from: a */
    void mo105890a(C35451b c35451b);

    /* compiled from: ThreadEnforcer.java */
    /* renamed from: ir3.i$a */
    public static class a implements InterfaceC35458i {
        @Override // ir3.InterfaceC35458i
        /* renamed from: a */
        public void mo105890a(C35451b c35451b) {
        }
    }
}
