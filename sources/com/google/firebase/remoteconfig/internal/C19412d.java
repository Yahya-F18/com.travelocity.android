package com.google.firebase.remoteconfig.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.C19412d;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import ep3.AbstractC25400b;
import ep3.InterfaceC25401c;
import fp3.C27816e;
import ho3.AbstractC32562k;
import ho3.InterfaceC32558g;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: ConfigRealtimeHttpClient.java */
/* renamed from: com.google.firebase.remoteconfig.internal.d */
/* loaded from: classes10.dex */
public class C19412d {

    /* renamed from: q */
    public static final int[] f64172q = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: r */
    public static final Pattern f64173r = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a */
    public final Set<InterfaceC25401c> f64174a;

    /* renamed from: c */
    public int f64176c;

    /* renamed from: g */
    public final ScheduledExecutorService f64180g;

    /* renamed from: h */
    public final C19411c f64181h;

    /* renamed from: i */
    public final FirebaseApp f64182i;

    /* renamed from: j */
    public final InterfaceC32558g f64183j;

    /* renamed from: k */
    public C27816e f64184k;

    /* renamed from: l */
    public final Context f64185l;

    /* renamed from: m */
    public final String f64186m;

    /* renamed from: p */
    public final C19413e f64189p;

    /* renamed from: f */
    public final int f64179f = 8;

    /* renamed from: b */
    public boolean f64175b = false;

    /* renamed from: n */
    public final Random f64187n = new Random();

    /* renamed from: o */
    public final Clock f64188o = DefaultClock.getInstance();

    /* renamed from: d */
    public boolean f64177d = false;

    /* renamed from: e */
    public boolean f64178e = false;

    /* compiled from: ConfigRealtimeHttpClient.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C19412d.this.m53808e();
        }
    }

    public C19412d(FirebaseApp firebaseApp, InterfaceC32558g interfaceC32558g, C19411c c19411c, C27816e c27816e, Context context, String str, Set<InterfaceC25401c> set, C19413e c19413e, ScheduledExecutorService scheduledExecutorService) {
        this.f64174a = set;
        this.f64180g = scheduledExecutorService;
        this.f64176c = Math.max(8 - c19413e.m53839i().m53852b(), 1);
        this.f64182i = firebaseApp;
        this.f64181h = c19411c;
        this.f64183j = interfaceC32558g;
        this.f64184k = c27816e;
        this.f64185l = context;
        this.f64186m = str;
        this.f64189p = c19413e;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0144  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ com.google.android.gms.tasks.Task m53801a(com.google.firebase.remoteconfig.internal.C19412d r9, com.google.android.gms.tasks.Task r10, com.google.android.gms.tasks.Task r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.C19412d.m53801a(com.google.firebase.remoteconfig.internal.d, com.google.android.gms.tasks.Task, com.google.android.gms.tasks.Task):com.google.android.gms.tasks.Task");
    }

    /* renamed from: b */
    public static /* synthetic */ Task m53802b(C19412d c19412d, Task task, Task task2, Task task3) {
        c19412d.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", task.getException()));
        }
        if (!task2.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", task2.getException()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) c19412d.m53817o().openConnection();
            c19412d.m53827y(httpURLConnection, (String) task2.getResult(), ((AbstractC32562k) task.getResult()).mo96400b());
            return Tasks.forResult(httpURLConnection);
        } catch (IOException e14) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", e14));
        }
    }

    /* renamed from: k */
    public static String m53805k(String str) {
        Matcher matcher = f64173r.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: A */
    public void m53806A() {
        m53819q(0L);
    }

    /* renamed from: B */
    public final void m53807B(Date date) {
        int iM53852b = this.f64189p.m53839i().m53852b() + 1;
        this.f64189p.m53845o(iM53852b, new Date(date.getTime() + m53815m(iM53852b)));
    }

    @SuppressLint({"VisibleForTests", "DefaultLocale"})
    /* renamed from: e */
    public void m53808e() {
        if (m53809f()) {
            if (new Date(this.f64188o.currentTimeMillis()).before(this.f64189p.m53839i().m53851a())) {
                m53823u();
            } else {
                final Task<HttpURLConnection> taskM53811h = m53811h();
                Tasks.whenAllComplete((Task<?>[]) new Task[]{taskM53811h}).continueWith(this.f64180g, new Continuation() { // from class: fp3.n
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return C19412d.m53801a(this.f103016a, taskM53811h, task);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean m53809f() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Set<ep3.c> r0 = r1.f64174a     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f64175b     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f64177d     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f64178e     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            r0 = 1
            goto L1a
        L17:
            r0 = move-exception
            goto L1c
        L19:
            r0 = 0
        L1a:
            monitor-exit(r1)
            return r0
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.C19412d.m53809f():boolean");
    }

    /* renamed from: g */
    public void m53810g(HttpURLConnection httpURLConnection) throws IOException {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            } catch (IOException unused) {
            }
        }
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: h */
    public Task<HttpURLConnection> m53811h() {
        final Task<AbstractC32562k> taskMo53324a = this.f64183j.mo53324a(false);
        final Task<String> id4 = this.f64183j.getId();
        return Tasks.whenAllComplete((Task<?>[]) new Task[]{taskMo53324a, id4}).continueWithTask(this.f64180g, new Continuation() { // from class: fp3.o
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return C19412d.m53802b(this.f103018a, taskMo53324a, id4, task);
            }
        });
    }

    /* renamed from: i */
    public final JSONObject m53812i(String str) {
        HashMap map = new HashMap();
        map.put("project", m53805k(this.f64182i.m53258o().m53351c()));
        map.put("namespace", this.f64186m);
        map.put("lastKnownVersionNumber", Long.toString(this.f64181h.m53786r()));
        map.put("appId", this.f64182i.m53258o().m53351c());
        map.put("sdkVersion", "22.1.0");
        map.put("appInstanceId", str);
        return new JSONObject(map);
    }

    /* renamed from: j */
    public final synchronized void m53813j() {
        this.f64177d = true;
    }

    /* renamed from: l */
    public final String m53814l() {
        try {
            Context context = this.f64185l;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f64185l.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + this.f64185l.getPackageName());
            return null;
        }
    }

    /* renamed from: m */
    public final long m53815m(int i14) {
        int length = f64172q.length;
        if (i14 >= length) {
            i14 = length;
        }
        return (TimeUnit.MINUTES.toMillis(r0[i14 - 1]) / 2) + this.f64187n.nextInt((int) r0);
    }

    /* renamed from: n */
    public final String m53816n(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", m53805k(this.f64182i.m53258o().m53351c()), str);
    }

    /* renamed from: o */
    public final URL m53817o() {
        try {
            return new URL(m53816n(this.f64186m));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    /* renamed from: p */
    public final boolean m53818p(int i14) {
        return i14 == 408 || i14 == 429 || i14 == 502 || i14 == 503 || i14 == 504;
    }

    /* renamed from: q */
    public final synchronized void m53819q(long j14) {
        try {
            if (m53809f()) {
                int i14 = this.f64176c;
                if (i14 > 0) {
                    this.f64176c = i14 - 1;
                    this.f64180g.schedule(new a(), j14, TimeUnit.MILLISECONDS);
                } else if (!this.f64178e) {
                    m53821s(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.EnumC19407a.CONFIG_UPDATE_STREAM_ERROR));
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: r */
    public final String m53820r(InputStream inputStream) throws IOException {
        StringBuilder sb4 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb4.append(line);
            }
        } catch (IOException unused) {
            if (sb4.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb4.toString();
    }

    /* renamed from: s */
    public final synchronized void m53821s(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator<InterfaceC25401c> it = this.f64174a.iterator();
        while (it.hasNext()) {
            it.next().mo53829a(firebaseRemoteConfigException);
        }
    }

    /* renamed from: t */
    public final synchronized void m53822t() {
        this.f64176c = 8;
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: u */
    public synchronized void m53823u() {
        m53819q(Math.max(0L, this.f64189p.m53839i().m53851a().getTime() - new Date(this.f64188o.currentTimeMillis()).getTime()));
    }

    /* renamed from: v */
    public final void m53824v(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f64182i.m53258o().m53350b());
        httpURLConnection.setRequestProperty("X-Android-Package", this.f64185l.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m53814l());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", InterfaceC20301b.a.f69438p);
        httpURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON);
        httpURLConnection.setRequestProperty(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
    }

    /* renamed from: w */
    public final synchronized void m53825w(boolean z14) {
        this.f64175b = z14;
    }

    /* renamed from: x */
    public void m53826x(boolean z14) {
        this.f64178e = z14;
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: y */
    public void m53827y(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        httpURLConnection.setRequestMethod("POST");
        m53824v(httpURLConnection, str2);
        byte[] bytes = m53812i(str).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: z */
    public synchronized C19409a m53828z(HttpURLConnection httpURLConnection) {
        return new C19409a(httpURLConnection, this.f64181h, this.f64184k, this.f64174a, new b(), this.f64180g);
    }

    /* compiled from: ConfigRealtimeHttpClient.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.d$b */
    public class b implements InterfaceC25401c {
        public b() {
        }

        @Override // ep3.InterfaceC25401c
        /* renamed from: a */
        public void mo53829a(@NonNull FirebaseRemoteConfigException firebaseRemoteConfigException) {
            C19412d.this.m53813j();
            C19412d.this.m53821s(firebaseRemoteConfigException);
        }

        @Override // ep3.InterfaceC25401c
        /* renamed from: b */
        public void mo53830b(@NonNull AbstractC25400b abstractC25400b) {
        }
    }
}
