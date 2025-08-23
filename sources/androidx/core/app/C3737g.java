package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: FrameMetricsAggregator.java */
/* renamed from: androidx.core.app.g */
/* loaded from: classes.dex */
public class C3737g {

    /* renamed from: a */
    public final b f21028a;

    /* compiled from: FrameMetricsAggregator.java */
    /* renamed from: androidx.core.app.g$a */
    public static class a extends b {

        /* renamed from: e */
        public static HandlerThread f21029e;

        /* renamed from: f */
        public static Handler f21030f;

        /* renamed from: a */
        public int f21031a;

        /* renamed from: b */
        public SparseIntArray[] f21032b = new SparseIntArray[9];

        /* renamed from: c */
        public final ArrayList<WeakReference<Activity>> f21033c = new ArrayList<>();

        /* renamed from: d */
        public Window.OnFrameMetricsAvailableListener f21034d = new WindowOnFrameMetricsAvailableListenerC89242a();

        /* compiled from: FrameMetricsAggregator.java */
        /* renamed from: androidx.core.app.g$a$a, reason: collision with other inner class name */
        public class WindowOnFrameMetricsAvailableListenerC89242a implements Window.OnFrameMetricsAvailableListener {
            public WindowOnFrameMetricsAvailableListenerC89242a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i14) {
                a aVar = a.this;
                if ((aVar.f21031a & 1) != 0) {
                    aVar.m16255e(aVar.f21032b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f21031a & 2) != 0) {
                    aVar2.m16255e(aVar2.f21032b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f21031a & 4) != 0) {
                    aVar3.m16255e(aVar3.f21032b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f21031a & 8) != 0) {
                    aVar4.m16255e(aVar4.f21032b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f21031a & 16) != 0) {
                    aVar5.m16255e(aVar5.f21032b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f21031a & 64) != 0) {
                    aVar6.m16255e(aVar6.f21032b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f21031a & 32) != 0) {
                    aVar7.m16255e(aVar7.f21032b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f21031a & 128) != 0) {
                    aVar8.m16255e(aVar8.f21032b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f21031a & 256) != 0) {
                    aVar9.m16255e(aVar9.f21032b[8], frameMetrics.getMetric(2));
                }
            }
        }

        public a(int i14) {
            this.f21031a = i14;
        }

        @Override // androidx.core.app.C3737g.b
        /* renamed from: a */
        public void mo16251a(Activity activity) {
            if (f21029e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f21029e = handlerThread;
                handlerThread.start();
                f21030f = new Handler(f21029e.getLooper());
            }
            for (int i14 = 0; i14 <= 8; i14++) {
                SparseIntArray[] sparseIntArrayArr = this.f21032b;
                if (sparseIntArrayArr[i14] == null && (this.f21031a & (1 << i14)) != 0) {
                    sparseIntArrayArr[i14] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f21034d, f21030f);
            this.f21033c.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.C3737g.b
        /* renamed from: b */
        public SparseIntArray[] mo16252b() {
            return this.f21032b;
        }

        @Override // androidx.core.app.C3737g.b
        /* renamed from: c */
        public SparseIntArray[] mo16253c(Activity activity) {
            Iterator<WeakReference<Activity>> it = this.f21033c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<Activity> next = it.next();
                if (next.get() == activity) {
                    this.f21033c.remove(next);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f21034d);
            return this.f21032b;
        }

        @Override // androidx.core.app.C3737g.b
        /* renamed from: d */
        public SparseIntArray[] mo16254d() {
            SparseIntArray[] sparseIntArrayArr = this.f21032b;
            this.f21032b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        /* renamed from: e */
        public void m16255e(SparseIntArray sparseIntArray, long j14) {
            if (sparseIntArray != null) {
                int i14 = (int) ((500000 + j14) / 1000000);
                if (j14 >= 0) {
                    sparseIntArray.put(i14, sparseIntArray.get(i14) + 1);
                }
            }
        }
    }

    /* compiled from: FrameMetricsAggregator.java */
    /* renamed from: androidx.core.app.g$b */
    public static class b {
        /* renamed from: a */
        public void mo16251a(Activity activity) {
            throw null;
        }

        /* renamed from: b */
        public SparseIntArray[] mo16252b() {
            throw null;
        }

        /* renamed from: c */
        public SparseIntArray[] mo16253c(Activity activity) {
            throw null;
        }

        /* renamed from: d */
        public SparseIntArray[] mo16254d() {
            throw null;
        }
    }

    public C3737g() {
        this(1);
    }

    /* renamed from: a */
    public void m16247a(@NonNull Activity activity) {
        this.f21028a.mo16251a(activity);
    }

    /* renamed from: b */
    public SparseIntArray[] m16248b() {
        return this.f21028a.mo16252b();
    }

    /* renamed from: c */
    public SparseIntArray[] m16249c(@NonNull Activity activity) {
        return this.f21028a.mo16253c(activity);
    }

    /* renamed from: d */
    public SparseIntArray[] m16250d() {
        return this.f21028a.mo16254d();
    }

    public C3737g(int i14) {
        this.f21028a = new a(i14);
    }
}
