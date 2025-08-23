package fp3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.internal.C19410b;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p594s3.ExecutorC67140i;

/* compiled from: ConfigCacheClient.java */
/* renamed from: fp3.e */
/* loaded from: classes10.dex */
public class C27816e {

    /* renamed from: d */
    public static final Map<String, C27816e> f102977d = new HashMap();

    /* renamed from: e */
    public static final Executor f102978e = new ExecutorC67140i();

    /* renamed from: a */
    public final Executor f102979a;

    /* renamed from: b */
    public final C27827p f102980b;

    /* renamed from: c */
    public Task<C19410b> f102981c = null;

    /* compiled from: ConfigCacheClient.java */
    /* renamed from: fp3.e$b */
    public static class b<TResult> implements OnSuccessListener<TResult>, OnFailureListener, OnCanceledListener {

        /* renamed from: a */
        public final CountDownLatch f102982a;

        public b() {
            this.f102982a = new CountDownLatch(1);
        }

        /* renamed from: a */
        public boolean m82922a(long j14, TimeUnit timeUnit) throws InterruptedException {
            return this.f102982a.await(j14, timeUnit);
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public void onCanceled() {
            this.f102982a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(@NonNull Exception exc) {
            this.f102982a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(TResult tresult) {
            this.f102982a.countDown();
        }
    }

    public C27816e(Executor executor, C27827p c27827p) {
        this.f102979a = executor;
        this.f102980b = c27827p;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m82911a(C27816e c27816e, boolean z14, C19410b c19410b, Void r34) {
        if (z14) {
            c27816e.m82921k(c19410b);
        } else {
            c27816e.getClass();
        }
        return Tasks.forResult(c19410b);
    }

    /* renamed from: c */
    public static <TResult> TResult m82913c(Task<TResult> task, long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        b bVar = new b();
        Executor executor = f102978e;
        task.addOnSuccessListener(executor, bVar);
        task.addOnFailureListener(executor, bVar);
        task.addOnCanceledListener(executor, bVar);
        if (!bVar.m82922a(j14, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    /* renamed from: h */
    public static synchronized C27816e m82914h(Executor executor, C27827p c27827p) {
        String strM82936b;
        Map<String, C27816e> map;
        try {
            strM82936b = c27827p.m82936b();
            map = f102977d;
            if (!map.containsKey(strM82936b)) {
                map.put(strM82936b, new C27816e(executor, c27827p));
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return map.get(strM82936b);
    }

    /* renamed from: d */
    public void m82915d() {
        synchronized (this) {
            this.f102981c = Tasks.forResult(null);
        }
        this.f102980b.m82935a();
    }

    /* renamed from: e */
    public synchronized Task<C19410b> m82916e() {
        try {
            Task<C19410b> task = this.f102981c;
            if (task == null || (task.isComplete() && !this.f102981c.isSuccessful())) {
                Executor executor = this.f102979a;
                final C27827p c27827p = this.f102980b;
                Objects.requireNonNull(c27827p);
                this.f102981c = Tasks.call(executor, new Callable() { // from class: fp3.b
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return c27827p.m82937d();
                    }
                });
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f102981c;
    }

    /* renamed from: f */
    public C19410b m82917f() {
        return m82918g(5L);
    }

    /* renamed from: g */
    public C19410b m82918g(long j14) {
        synchronized (this) {
            try {
                Task<C19410b> task = this.f102981c;
                if (task != null && task.isSuccessful()) {
                    return this.f102981c.getResult();
                }
                try {
                    return (C19410b) m82913c(m82916e(), j14, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e14) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e14);
                    return null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: i */
    public Task<C19410b> m82919i(C19410b c19410b) {
        return m82920j(c19410b, true);
    }

    /* renamed from: j */
    public Task<C19410b> m82920j(final C19410b c19410b, final boolean z14) {
        return Tasks.call(this.f102979a, new Callable() { // from class: fp3.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f102972d.f102980b.m82938e(c19410b);
            }
        }).onSuccessTask(this.f102979a, new SuccessContinuation() { // from class: fp3.d
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return C27816e.m82911a(this.f102974a, z14, c19410b, (Void) obj);
            }
        });
    }

    /* renamed from: k */
    public final synchronized void m82921k(C19410b c19410b) {
        this.f102981c = Tasks.forResult(c19410b);
    }
}
