package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: TopicsSubscriber.java */
/* renamed from: com.google.firebase.messaging.a1 */
/* loaded from: classes10.dex */
public class C19340a1 {

    /* renamed from: i */
    public static final long f63933i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: a */
    public final Context f63934a;

    /* renamed from: b */
    public final C19365j0 f63935b;

    /* renamed from: c */
    public final C19351e0 f63936c;

    /* renamed from: d */
    public final FirebaseMessaging f63937d;

    /* renamed from: f */
    public final ScheduledExecutorService f63939f;

    /* renamed from: h */
    public final C19394y0 f63941h;

    /* renamed from: e */
    public final Map<String, ArrayDeque<TaskCompletionSource<Void>>> f63938e = new C1737a();

    /* renamed from: g */
    public boolean f63940g = false;

    public C19340a1(FirebaseMessaging firebaseMessaging, C19365j0 c19365j0, C19394y0 c19394y0, C19351e0 c19351e0, Context context, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f63937d = firebaseMessaging;
        this.f63935b = c19365j0;
        this.f63941h = c19394y0;
        this.f63936c = c19351e0;
        this.f63934a = context;
        this.f63939f = scheduledExecutorService;
    }

    /* renamed from: a */
    public static /* synthetic */ C19340a1 m53414a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, C19365j0 c19365j0, C19351e0 c19351e0) {
        return new C19340a1(firebaseMessaging, c19365j0, C19394y0.m53633a(context, scheduledExecutorService), c19351e0, context, scheduledExecutorService);
    }

    /* renamed from: b */
    public static <T> void m53415b(Task<T> task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e14) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e14);
        } catch (ExecutionException e15) {
            Throwable cause = e15.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e15);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* renamed from: e */
    public static Task<C19340a1> m53416e(final FirebaseMessaging firebaseMessaging, final C19365j0 c19365j0, final C19351e0 c19351e0, final Context context, @NonNull final ScheduledExecutorService scheduledExecutorService) {
        return Tasks.call(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.z0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C19340a1.m53414a(context, scheduledExecutorService, firebaseMessaging, c19365j0, c19351e0);
            }
        });
    }

    /* renamed from: g */
    public static boolean m53417g() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* renamed from: c */
    public final void m53418c(String str) throws IOException {
        m53415b(this.f63936c.m53478m(this.f63937d.m53378m(), str));
    }

    /* renamed from: d */
    public final void m53419d(String str) throws IOException {
        m53415b(this.f63936c.m53479n(this.f63937d.m53378m(), str));
    }

    /* renamed from: f */
    public boolean m53420f() {
        return this.f63941h.m53634b() != null;
    }

    /* renamed from: h */
    public synchronized boolean m53421h() {
        return this.f63940g;
    }

    /* renamed from: i */
    public final void m53422i(C19392x0 c19392x0) {
        synchronized (this.f63938e) {
            try {
                String strM53632e = c19392x0.m53632e();
                if (this.f63938e.containsKey(strM53632e)) {
                    ArrayDeque<TaskCompletionSource<Void>> arrayDeque = this.f63938e.get(strM53632e);
                    TaskCompletionSource<Void> taskCompletionSourcePoll = arrayDeque.poll();
                    if (taskCompletionSourcePoll != null) {
                        taskCompletionSourcePoll.setResult(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f63938e.remove(strM53632e);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m53423j(com.google.firebase.messaging.C19392x0 r7) throws java.io.IOException {
        /*
            r6 = this;
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 0
            java.lang.String r2 = r7.m53630b()     // Catch: java.io.IOException -> L1f
            int r3 = r2.hashCode()     // Catch: java.io.IOException -> L1f
            r4 = 83
            r5 = 1
            if (r3 == r4) goto L22
            r4 = 85
            if (r3 == r4) goto L15
            goto L2c
        L15:
            java.lang.String r3 = "U"
            boolean r2 = r2.equals(r3)     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto L2c
            r2 = r5
            goto L2d
        L1f:
            r6 = move-exception
            goto La5
        L22:
            java.lang.String r3 = "S"
            boolean r2 = r2.equals(r3)     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto L2c
            r2 = r1
            goto L2d
        L2c:
            r2 = -1
        L2d:
            java.lang.String r3 = " succeeded."
            if (r2 == 0) goto L7c
            if (r2 == r5) goto L53
            boolean r6 = m53417g()     // Catch: java.io.IOException -> L1f
            if (r6 == 0) goto La4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1f
            r6.<init>()     // Catch: java.io.IOException -> L1f
            java.lang.String r2 = "Unknown topic operation"
            r6.append(r2)     // Catch: java.io.IOException -> L1f
            r6.append(r7)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = "."
            r6.append(r7)     // Catch: java.io.IOException -> L1f
            java.lang.String r6 = r6.toString()     // Catch: java.io.IOException -> L1f
            android.util.Log.d(r0, r6)     // Catch: java.io.IOException -> L1f
            goto La4
        L53:
            java.lang.String r2 = r7.m53631c()     // Catch: java.io.IOException -> L1f
            r6.m53419d(r2)     // Catch: java.io.IOException -> L1f
            boolean r6 = m53417g()     // Catch: java.io.IOException -> L1f
            if (r6 == 0) goto La4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1f
            r6.<init>()     // Catch: java.io.IOException -> L1f
            java.lang.String r2 = "Unsubscribe from topic: "
            r6.append(r2)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = r7.m53631c()     // Catch: java.io.IOException -> L1f
            r6.append(r7)     // Catch: java.io.IOException -> L1f
            r6.append(r3)     // Catch: java.io.IOException -> L1f
            java.lang.String r6 = r6.toString()     // Catch: java.io.IOException -> L1f
            android.util.Log.d(r0, r6)     // Catch: java.io.IOException -> L1f
            goto La4
        L7c:
            java.lang.String r2 = r7.m53631c()     // Catch: java.io.IOException -> L1f
            r6.m53418c(r2)     // Catch: java.io.IOException -> L1f
            boolean r6 = m53417g()     // Catch: java.io.IOException -> L1f
            if (r6 == 0) goto La4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1f
            r6.<init>()     // Catch: java.io.IOException -> L1f
            java.lang.String r2 = "Subscribe to topic: "
            r6.append(r2)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = r7.m53631c()     // Catch: java.io.IOException -> L1f
            r6.append(r7)     // Catch: java.io.IOException -> L1f
            r6.append(r3)     // Catch: java.io.IOException -> L1f
            java.lang.String r6 = r6.toString()     // Catch: java.io.IOException -> L1f
            android.util.Log.d(r0, r6)     // Catch: java.io.IOException -> L1f
        La4:
            return r5
        La5:
            java.lang.String r7 = "SERVICE_NOT_AVAILABLE"
            java.lang.String r2 = r6.getMessage()
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto Ld7
            java.lang.String r7 = "INTERNAL_SERVER_ERROR"
            java.lang.String r2 = r6.getMessage()
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto Ld7
            java.lang.String r7 = "TOO_MANY_SUBSCRIBERS"
            java.lang.String r2 = r6.getMessage()
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto Lca
            goto Ld7
        Lca:
            java.lang.String r7 = r6.getMessage()
            if (r7 != 0) goto Ld6
            java.lang.String r6 = "Topic operation failed without exception message. Will retry Topic operation."
            android.util.Log.e(r0, r6)
            return r1
        Ld6:
            throw r6
        Ld7:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r2 = "Topic operation failed: "
            r7.append(r2)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = ". Will retry Topic operation."
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            android.util.Log.e(r0, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.C19340a1.m53423j(com.google.firebase.messaging.x0):boolean");
    }

    /* renamed from: k */
    public void m53424k(Runnable runnable, long j14) {
        this.f63939f.schedule(runnable, j14, TimeUnit.SECONDS);
    }

    /* renamed from: l */
    public synchronized void m53425l(boolean z14) {
        this.f63940g = z14;
    }

    /* renamed from: m */
    public final void m53426m() {
        if (m53421h()) {
            return;
        }
        m53429p(0L);
    }

    /* renamed from: n */
    public void m53427n() {
        if (m53420f()) {
            m53426m();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (m53417g() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m53428o() throws java.io.IOException {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.y0 r0 = r2.f63941h     // Catch: java.lang.Throwable -> L17
            com.google.firebase.messaging.x0 r0 = r0.m53634b()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1c
            boolean r0 = m53417g()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L19
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "topic sync succeeded"
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L2e
        L19:
            r0 = 1
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            boolean r1 = r2.m53423j(r0)
            if (r1 != 0) goto L25
            r2 = 0
            return r2
        L25:
            com.google.firebase.messaging.y0 r1 = r2.f63941h
            r1.m53636d(r0)
            r2.m53422i(r0)
            goto L0
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.C19340a1.m53428o():boolean");
    }

    /* renamed from: p */
    public void m53429p(long j14) {
        m53424k(new TopicsSyncTask(this, this.f63934a, this.f63935b, Math.min(Math.max(30L, 2 * j14), f63933i)), j14);
        m53425l(true);
    }
}
