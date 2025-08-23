package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.C19409a;
import com.google.firebase.remoteconfig.internal.C19411c;
import ep3.AbstractC25400b;
import ep3.InterfaceC25401c;
import fp3.C27816e;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* compiled from: ConfigAutoFetch.java */
/* renamed from: com.google.firebase.remoteconfig.internal.a */
/* loaded from: classes10.dex */
public class C19409a {

    /* renamed from: a */
    public final Set<InterfaceC25401c> f64129a;

    /* renamed from: b */
    public final HttpURLConnection f64130b;

    /* renamed from: c */
    public final C19411c f64131c;

    /* renamed from: d */
    public final C27816e f64132d;

    /* renamed from: e */
    public final InterfaceC25401c f64133e;

    /* renamed from: f */
    public final ScheduledExecutorService f64134f;

    /* renamed from: g */
    public final Random f64135g = new Random();

    /* compiled from: ConfigAutoFetch.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.a$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f64136d;

        /* renamed from: e */
        public final /* synthetic */ long f64137e;

        public a(int i14, long j14) {
            this.f64136d = i14;
            this.f64137e = j14;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C19409a.this.m53744d(this.f64136d, this.f64137e);
        }
    }

    public C19409a(HttpURLConnection httpURLConnection, C19411c c19411c, C27816e c27816e, Set<InterfaceC25401c> set, InterfaceC25401c interfaceC25401c, ScheduledExecutorService scheduledExecutorService) {
        this.f64130b = httpURLConnection;
        this.f64131c = c19411c;
        this.f64132d = c27816e;
        this.f64129a = set;
        this.f64133e = interfaceC25401c;
        this.f64134f = scheduledExecutorService;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m53740a(C19409a c19409a, Task task, Task task2, long j14, int i14, Task task3) throws JSONException {
        c19409a.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", task.getException()));
        }
        if (!task2.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", task2.getException()));
        }
        C19411c.a aVar = (C19411c.a) task.getResult();
        C19410b c19410bM53762a = (C19410b) task2.getResult();
        if (!m53741e(aVar, j14).booleanValue()) {
            Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
            c19409a.m53742b(i14, j14);
            return Tasks.forResult(null);
        }
        if (aVar.m53796d() == null) {
            Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
            return Tasks.forResult(null);
        }
        if (c19410bM53762a == null) {
            c19410bM53762a = C19410b.m53753l().m53762a();
        }
        Set<String> setM53756f = c19410bM53762a.m53756f(aVar.m53796d());
        if (setM53756f.isEmpty()) {
            Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
            return Tasks.forResult(null);
        }
        c19409a.m53743c(AbstractC25400b.m75326a(setM53756f));
        return Tasks.forResult(null);
    }

    /* renamed from: e */
    public static Boolean m53741e(C19411c.a aVar, long j14) {
        if (aVar.m53796d() != null) {
            return Boolean.valueOf(aVar.m53796d().m53761k() >= j14);
        }
        return Boolean.valueOf(aVar.m53798f() == 1);
    }

    /* renamed from: b */
    public final void m53742b(int i14, long j14) {
        if (i14 == 0) {
            m53749j(new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.", FirebaseRemoteConfigException.EnumC19407a.CONFIG_UPDATE_NOT_FETCHED));
        } else {
            this.f64134f.schedule(new a(i14, j14), this.f64135g.nextInt(4), TimeUnit.SECONDS);
        }
    }

    /* renamed from: c */
    public final synchronized void m53743c(AbstractC25400b abstractC25400b) {
        Iterator<InterfaceC25401c> it = this.f64129a.iterator();
        while (it.hasNext()) {
            it.next().mo53830b(abstractC25400b);
        }
    }

    /* renamed from: d */
    public synchronized Task<Void> m53744d(int i14, final long j14) throws Throwable {
        final int i15 = i14 - 1;
        try {
            try {
                final Task<C19411c.a> taskM53782n = this.f64131c.m53782n(C19411c.b.REALTIME, 3 - i15);
                final Task<C19410b> taskM82916e = this.f64132d.m82916e();
                return Tasks.whenAllComplete((Task<?>[]) new Task[]{taskM53782n, taskM82916e}).continueWithTask(this.f64134f, new Continuation() { // from class: fp3.a
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return C19409a.m53740a(this.f102966a, taskM53782n, taskM82916e, j14, i15, task);
                    }
                });
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        r5 = new org.json.JSONObject(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        if (r5.has("featureDisabled") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r5.getBoolean("featureDisabled") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        r9.f64133e.mo53829a(new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes.", com.google.firebase.remoteconfig.FirebaseRemoteConfigException.EnumC19407a.CONFIG_UPDATE_UNAVAILABLE));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (m53746g() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (r5.has("latestTemplateVersionNumber") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        r6 = r9.f64131c.m53786r();
        r4 = r5.getLong("latestTemplateVersionNumber");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (r4 <= r6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        m53742b(3, r4);
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m53745f(java.io.InputStream r10) throws org.json.JSONException, java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = "latestTemplateVersionNumber"
            java.lang.String r1 = "featureDisabled"
            java.io.BufferedReader r2 = new java.io.BufferedReader
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            java.lang.String r4 = "utf-8"
            r3.<init>(r10, r4)
            r2.<init>(r3)
            java.lang.String r3 = ""
        L12:
            r4 = r3
        L13:
            java.lang.String r5 = r2.readLine()
            if (r5 == 0) goto L96
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.lang.String r6 = "}"
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L13
            java.lang.String r4 = r9.m53748i(r4)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L3b
            goto L13
        L3b:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5b
            r5.<init>(r4)     // Catch: org.json.JSONException -> L5b
            boolean r4 = r5.has(r1)     // Catch: org.json.JSONException -> L5b
            if (r4 == 0) goto L5d
            boolean r4 = r5.getBoolean(r1)     // Catch: org.json.JSONException -> L5b
            if (r4 == 0) goto L5d
            ep3.c r4 = r9.f64133e     // Catch: org.json.JSONException -> L5b
            com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException r5 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException     // Catch: org.json.JSONException -> L5b
            java.lang.String r6 = "The server is temporarily unavailable. Try again in a few minutes."
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$a r7 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.EnumC19407a.CONFIG_UPDATE_UNAVAILABLE     // Catch: org.json.JSONException -> L5b
            r5.<init>(r6, r7)     // Catch: org.json.JSONException -> L5b
            r4.mo53829a(r5)     // Catch: org.json.JSONException -> L5b
            goto L96
        L5b:
            r4 = move-exception
            goto L7d
        L5d:
            boolean r4 = r9.m53746g()     // Catch: org.json.JSONException -> L5b
            if (r4 == 0) goto L64
            goto L96
        L64:
            boolean r4 = r5.has(r0)     // Catch: org.json.JSONException -> L5b
            if (r4 == 0) goto L12
            com.google.firebase.remoteconfig.internal.c r4 = r9.f64131c     // Catch: org.json.JSONException -> L5b
            long r6 = r4.m53786r()     // Catch: org.json.JSONException -> L5b
            long r4 = r5.getLong(r0)     // Catch: org.json.JSONException -> L5b
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L12
            r6 = 3
            r9.m53742b(r6, r4)     // Catch: org.json.JSONException -> L5b
            goto L12
        L7d:
            com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException r5 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException
            java.lang.Throwable r6 = r4.getCause()
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$a r7 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.EnumC19407a.CONFIG_UPDATE_MESSAGE_INVALID
            java.lang.String r8 = "Unable to parse config update message."
            r5.<init>(r8, r6, r7)
            r9.m53749j(r5)
            java.lang.String r5 = "FirebaseRemoteConfig"
            java.lang.String r6 = "Unable to parse latest config update message."
            android.util.Log.e(r5, r6, r4)
            goto L12
        L96:
            r2.close()
            r10.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.C19409a.m53745f(java.io.InputStream):void");
    }

    /* renamed from: g */
    public final synchronized boolean m53746g() {
        return this.f64129a.isEmpty();
    }

    /* renamed from: h */
    public void m53747h() {
        HttpURLConnection httpURLConnection = this.f64130b;
        if (httpURLConnection == null) {
            return;
        }
        try {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                m53745f(inputStream);
                inputStream.close();
            } catch (IOException e14) {
                Log.d("FirebaseRemoteConfig", "Stream was cancelled due to an exception. Retrying the connection...", e14);
            }
        } finally {
            this.f64130b.disconnect();
        }
    }

    /* renamed from: i */
    public final String m53748i(String str) {
        int iIndexOf = str.indexOf(123);
        int iLastIndexOf = str.lastIndexOf(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);
        return (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : str.substring(iIndexOf, iLastIndexOf + 1);
    }

    /* renamed from: j */
    public final synchronized void m53749j(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator<InterfaceC25401c> it = this.f64129a.iterator();
        while (it.hasNext()) {
            it.next().mo53829a(firebaseRemoteConfigException);
        }
    }
}
