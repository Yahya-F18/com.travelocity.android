package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p011a9.InterfaceC0345b;
import p803z8.C86922c;

/* compiled from: ListenableWorker.java */
/* renamed from: androidx.work.u */
/* loaded from: classes12.dex */
public abstract class AbstractC4956u {

    @NonNull
    private Context mAppContext;
    private volatile int mStopReason = -256;
    private boolean mUsed;

    @NonNull
    private WorkerParameters mWorkerParams;

    /* compiled from: ListenableWorker.java */
    /* renamed from: androidx.work.u$a */
    public static abstract class a {

        /* compiled from: ListenableWorker.java */
        /* renamed from: androidx.work.u$a$a, reason: collision with other inner class name */
        public static final class C89278a extends a {

            /* renamed from: a */
            public final C4902g f27052a;

            public C89278a() {
                this(C4902g.f26861c);
            }

            @NonNull
            /* renamed from: e */
            public C4902g m23596e() {
                return this.f27052a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C89278a.class != obj.getClass()) {
                    return false;
                }
                return this.f27052a.equals(((C89278a) obj).f27052a);
            }

            public int hashCode() {
                return (C89278a.class.getName().hashCode() * 31) + this.f27052a.hashCode();
            }

            @NonNull
            public String toString() {
                return "Failure {mOutputData=" + this.f27052a + '}';
            }

            public C89278a(@NonNull C4902g c4902g) {
                this.f27052a = c4902g;
            }
        }

        /* compiled from: ListenableWorker.java */
        /* renamed from: androidx.work.u$a$b */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            @NonNull
            public String toString() {
                return "Retry";
            }
        }

        /* compiled from: ListenableWorker.java */
        /* renamed from: androidx.work.u$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final C4902g f27053a;

            public c() {
                this(C4902g.f26861c);
            }

            @NonNull
            /* renamed from: e */
            public C4902g m23597e() {
                return this.f27053a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f27053a.equals(((c) obj).f27053a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f27053a.hashCode();
            }

            @NonNull
            public String toString() {
                return "Success {mOutputData=" + this.f27053a + '}';
            }

            public c(@NonNull C4902g c4902g) {
                this.f27053a = c4902g;
            }
        }

        @NonNull
        /* renamed from: a */
        public static a m23592a() {
            return new C89278a();
        }

        @NonNull
        /* renamed from: b */
        public static a m23593b() {
            return new b();
        }

        @NonNull
        /* renamed from: c */
        public static a m23594c() {
            return new c();
        }

        @NonNull
        /* renamed from: d */
        public static a m23595d(@NonNull C4902g c4902g) {
            return new c(c4902g);
        }
    }

    public AbstractC4956u(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.m23314a();
    }

    @NonNull
    public InterfaceFutureC19207o<C4945l> getForegroundInfoAsync() {
        C86922c c86922cM272766s = C86922c.m272766s();
        c86922cM272766s.mo272756p(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return c86922cM272766s;
    }

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.m23316c();
    }

    @NonNull
    public final C4902g getInputData() {
        return this.mWorkerParams.m23317d();
    }

    public final Network getNetwork() {
        return this.mWorkerParams.m23318e();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.m23320g();
    }

    public final int getStopReason() {
        return this.mStopReason;
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.m23321h();
    }

    @NonNull
    public InterfaceC0345b getTaskExecutor() {
        return this.mWorkerParams.m23322i();
    }

    @NonNull
    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.m23323j();
    }

    @NonNull
    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.m23324k();
    }

    @NonNull
    public AbstractC4942j0 getWorkerFactory() {
        return this.mWorkerParams.m23325l();
    }

    public final boolean isStopped() {
        return this.mStopReason != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    @NonNull
    public final InterfaceFutureC19207o<Void> setForegroundAsync(@NonNull C4945l c4945l) {
        return this.mWorkerParams.m23315b().mo23585a(getApplicationContext(), getId(), c4945l);
    }

    @NonNull
    public InterfaceFutureC19207o<Void> setProgressAsync(@NonNull C4902g c4902g) {
        return this.mWorkerParams.m23319f().mo23362a(getApplicationContext(), getId(), c4902g);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    @NonNull
    public abstract InterfaceFutureC19207o<a> startWork();

    public final void stop(int i14) {
        this.mStopReason = i14;
        onStopped();
    }

    public void onStopped() {
    }
}
