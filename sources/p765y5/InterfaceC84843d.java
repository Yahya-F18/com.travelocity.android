package p765y5;

import android.os.Handler;
import androidx.media3.common.util.C4176a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p336j5.InterfaceC36146o;

/* compiled from: BandwidthMeter.java */
/* renamed from: y5.d */
/* loaded from: classes.dex */
public interface InterfaceC84843d {

    /* compiled from: BandwidthMeter.java */
    /* renamed from: y5.d$a */
    public interface a {

        /* compiled from: BandwidthMeter.java */
        /* renamed from: y5.d$a$a, reason: collision with other inner class name */
        public static final class C90324a {

            /* renamed from: a */
            public final CopyOnWriteArrayList<C90325a> f349399a = new CopyOnWriteArrayList<>();

            /* compiled from: BandwidthMeter.java */
            /* renamed from: y5.d$a$a$a, reason: collision with other inner class name */
            public static final class C90325a {

                /* renamed from: a */
                public final Handler f349400a;

                /* renamed from: b */
                public final a f349401b;

                /* renamed from: c */
                public boolean f349402c;

                public C90325a(Handler handler, a aVar) {
                    this.f349400a = handler;
                    this.f349401b = aVar;
                }

                /* renamed from: d */
                public void m267023d() {
                    this.f349402c = true;
                }
            }

            /* renamed from: b */
            public void m267017b(Handler handler, a aVar) {
                C4176a.m19074e(handler);
                C4176a.m19074e(aVar);
                m267019d(aVar);
                this.f349399a.add(new C90325a(handler, aVar));
            }

            /* renamed from: c */
            public void m267018c(int i14, long j14, long j15) {
                final int i15;
                final long j16;
                final long j17;
                Iterator<C90325a> it = this.f349399a.iterator();
                while (it.hasNext()) {
                    final C90325a next = it.next();
                    if (next.f349402c) {
                        i15 = i14;
                        j16 = j14;
                        j17 = j15;
                    } else {
                        i15 = i14;
                        j16 = j14;
                        j17 = j15;
                        next.f349400a.post(new Runnable() { // from class: y5.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                next.f349401b.mo145830i(i15, j16, j17);
                            }
                        });
                    }
                    i14 = i15;
                    j14 = j16;
                    j15 = j17;
                }
            }

            /* renamed from: d */
            public void m267019d(a aVar) {
                Iterator<C90325a> it = this.f349399a.iterator();
                while (it.hasNext()) {
                    C90325a next = it.next();
                    if (next.f349401b == aVar) {
                        next.m267023d();
                        this.f349399a.remove(next);
                    }
                }
            }
        }

        /* renamed from: i */
        void mo145830i(int i14, long j14, long j15);
    }

    /* renamed from: c */
    void mo267011c(a aVar);

    /* renamed from: e */
    long mo267012e();

    /* renamed from: f */
    default long m267013f() {
        return -9223372036854775807L;
    }

    /* renamed from: h */
    InterfaceC36146o mo267014h();

    /* renamed from: i */
    void mo267015i(Handler handler, a aVar);
}
