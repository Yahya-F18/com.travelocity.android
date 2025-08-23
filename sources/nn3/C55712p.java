package nn3;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kn3.C40948g;
import kn3.InterfaceC40942a;
import kn3.InterfaceC40949h;
import ln3.InterfaceC44429a;
import nn3.C55689d0;
import on3.C57973b;
import on3.C57977f;
import pn3.C60635f;
import pn3.C60645p;
import pn3.EventMetadata;
import qn3.AbstractC62696f0;
import qn3.AbstractC62698g0;
import tn3.C73795g;
import vn3.C78115d;
import vn3.InterfaceC78121j;

/* compiled from: CrashlyticsController.java */
/* renamed from: nn3.p */
/* loaded from: classes10.dex */
public class C55712p {

    /* renamed from: t */
    public static final FilenameFilter f220811t = new FilenameFilter() { // from class: nn3.o
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* renamed from: a */
    public final Context f220812a;

    /* renamed from: b */
    public final C55693f0 f220813b;

    /* renamed from: c */
    public final C55680a0 f220814c;

    /* renamed from: d */
    public final C60645p f220815d;

    /* renamed from: e */
    public final C57977f f220816e;

    /* renamed from: f */
    public final C55703k0 f220817f;

    /* renamed from: g */
    public final C73795g f220818g;

    /* renamed from: h */
    public final C55679a f220819h;

    /* renamed from: i */
    public final C60635f f220820i;

    /* renamed from: j */
    public final InterfaceC40942a f220821j;

    /* renamed from: k */
    public final InterfaceC44429a f220822k;

    /* renamed from: l */
    public final C55706m f220823l;

    /* renamed from: m */
    public final C55733z0 f220824m;

    /* renamed from: n */
    public C55689d0 f220825n;

    /* renamed from: o */
    public InterfaceC78121j f220826o = null;

    /* renamed from: p */
    public final TaskCompletionSource<Boolean> f220827p = new TaskCompletionSource<>();

    /* renamed from: q */
    public final TaskCompletionSource<Boolean> f220828q = new TaskCompletionSource<>();

    /* renamed from: r */
    public final TaskCompletionSource<Void> f220829r = new TaskCompletionSource<>();

    /* renamed from: s */
    public final AtomicBoolean f220830s = new AtomicBoolean(false);

    /* compiled from: CrashlyticsController.java */
    /* renamed from: nn3.p$a */
    public class a implements C55689d0.a {
        public a() {
        }

        @Override // nn3.C55689d0.a
        /* renamed from: a */
        public void mo173692a(@NonNull InterfaceC78121j interfaceC78121j, @NonNull Thread thread, @NonNull Throwable th4) throws Throwable {
            C55712p.this.m173819G(interfaceC78121j, thread, th4);
        }
    }

    /* compiled from: CrashlyticsController.java */
    /* renamed from: nn3.p$b */
    public class b implements Callable<Task<Void>> {

        /* renamed from: d */
        public final /* synthetic */ long f220832d;

        /* renamed from: e */
        public final /* synthetic */ Throwable f220833e;

        /* renamed from: f */
        public final /* synthetic */ Thread f220834f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC78121j f220835g;

        /* renamed from: h */
        public final /* synthetic */ boolean f220836h;

        /* compiled from: CrashlyticsController.java */
        /* renamed from: nn3.p$b$a */
        public class a implements SuccessContinuation<C78115d, Void> {

            /* renamed from: a */
            public final /* synthetic */ String f220838a;

            public a(String str) {
                this.f220838a = str;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            @NonNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task<Void> then(C78115d c78115d) throws Exception {
                if (c78115d != null) {
                    return Tasks.whenAll((Task<?>[]) new Task[]{C55712p.this.m173824L(), C55712p.this.f220824m.m173906z(C55712p.this.f220816e.common, b.this.f220836h ? this.f220838a : null)});
                }
                C40948g.m122788f().m122798k("Received null app settings, cannot send reports at crash time.");
                return Tasks.forResult(null);
            }
        }

        public b(long j14, Throwable th4, Thread thread, InterfaceC78121j interfaceC78121j, boolean z14) {
            this.f220832d = j14;
            this.f220833e = th4;
            this.f220834f = thread;
            this.f220835g = interfaceC78121j;
            this.f220836h = z14;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> call() throws Exception {
            long jM173794E = C55712p.m173794E(this.f220832d);
            String strM173816A = C55712p.this.m173816A();
            if (strM173816A == null) {
                C40948g.m122788f().m122792d("Tried to write a fatal exception while no session was open.");
                return Tasks.forResult(null);
            }
            C55712p.this.f220814c.m173647a();
            C55712p.this.f220824m.m173901u(this.f220833e, this.f220834f, strM173816A, jM173794E);
            C55712p.this.m173839v(this.f220832d);
            C55712p.this.m173836s(this.f220835g);
            C55712p.this.m173838u(new C55696h().m173722c(), Boolean.valueOf(this.f220836h));
            return !C55712p.this.f220813b.m173706d() ? Tasks.forResult(null) : this.f220835g.mo245429b().onSuccessTask(C55712p.this.f220816e.common, new a(strM173816A));
        }
    }

    /* compiled from: CrashlyticsController.java */
    /* renamed from: nn3.p$c */
    public class c implements SuccessContinuation<Void, Boolean> {
        public c() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Boolean> then(Void r14) throws Exception {
            return Tasks.forResult(Boolean.TRUE);
        }
    }

    /* compiled from: CrashlyticsController.java */
    /* renamed from: nn3.p$d */
    public class d implements SuccessContinuation<Boolean, Void> {

        /* renamed from: a */
        public final /* synthetic */ Task f220841a;

        /* compiled from: CrashlyticsController.java */
        /* renamed from: nn3.p$d$a */
        public class a implements SuccessContinuation<C78115d, Void> {
            public a() {
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            @NonNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task<Void> then(C78115d c78115d) throws Exception {
                if (c78115d == null) {
                    C40948g.m122788f().m122798k("Received null app settings at app startup. Cannot send cached reports");
                    return Tasks.forResult(null);
                }
                C55712p.this.m173824L();
                C55712p.this.f220824m.m173905y(C55712p.this.f220816e.common);
                C55712p.this.f220829r.trySetResult(null);
                return Tasks.forResult(null);
            }
        }

        public d(Task task) {
            this.f220841a = task;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> then(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                C40948g.m122788f().m122790b("Sending cached crash reports...");
                C55712p.this.f220813b.m173705c(bool.booleanValue());
                return this.f220841a.onSuccessTask(C55712p.this.f220816e.common, new a());
            }
            C40948g.m122788f().m122796i("Deleting cached crash reports...");
            C55712p.m173814q(C55712p.this.m173822J());
            C55712p.this.f220824m.m173904x();
            C55712p.this.f220829r.trySetResult(null);
            return Tasks.forResult(null);
        }
    }

    /* compiled from: CrashlyticsController.java */
    /* renamed from: nn3.p$e */
    public class e implements Callable<Void> {

        /* renamed from: d */
        public final /* synthetic */ long f220844d;

        public e(long j14) {
            this.f220844d = j14;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f220844d);
            C55712p.this.f220822k.logEvent("_ae", bundle);
            return null;
        }
    }

    public C55712p(Context context, C55703k0 c55703k0, C55693f0 c55693f0, C73795g c73795g, C55680a0 c55680a0, C55679a c55679a, C60645p c60645p, C60635f c60635f, C55733z0 c55733z0, InterfaceC40942a interfaceC40942a, InterfaceC44429a interfaceC44429a, C55706m c55706m, C57977f c57977f) {
        this.f220812a = context;
        this.f220817f = c55703k0;
        this.f220813b = c55693f0;
        this.f220818g = c73795g;
        this.f220814c = c55680a0;
        this.f220819h = c55679a;
        this.f220815d = c60645p;
        this.f220820i = c60635f;
        this.f220821j = interfaceC40942a;
        this.f220822k = interfaceC44429a;
        this.f220823l = c55706m;
        this.f220824m = c55733z0;
        this.f220816e = c57977f;
    }

    /* renamed from: B */
    public static long m173792B() {
        return m173794E(System.currentTimeMillis());
    }

    @NonNull
    /* renamed from: C */
    public static List<InterfaceC55709n0> m173793C(InterfaceC40949h interfaceC40949h, String str, C73795g c73795g, byte[] bArr) {
        File fileM232736q = c73795g.m232736q(str, "user-data");
        File fileM232736q2 = c73795g.m232736q(str, C20312i.a.f69511n);
        File fileM232736q3 = c73795g.m232736q(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C55694g("logs_file", "logs", bArr));
        arrayList.add(new C55699i0("crash_meta_file", Key.METADATA, interfaceC40949h.mo122779g()));
        arrayList.add(new C55699i0("session_meta_file", "session", interfaceC40949h.mo122778f()));
        arrayList.add(new C55699i0("app_meta_file", "app", interfaceC40949h.mo122776d()));
        arrayList.add(new C55699i0("device_meta_file", "device", interfaceC40949h.mo122773a()));
        arrayList.add(new C55699i0("os_meta_file", "os", interfaceC40949h.mo122777e()));
        arrayList.add(m173796N(interfaceC40949h));
        arrayList.add(new C55699i0("user_meta_file", RewardsTrackingProviderFactoryKt.USER, fileM232736q));
        arrayList.add(new C55699i0("keys_file", C20312i.a.f69511n, fileM232736q2));
        arrayList.add(new C55699i0("rollouts_file", "rollouts", fileM232736q3));
        return arrayList;
    }

    /* renamed from: E */
    public static long m173794E(long j14) {
        return j14 / 1000;
    }

    /* renamed from: M */
    public static boolean m173795M(String str, File file, AbstractC62696f0.a aVar) {
        if (file == null || !file.exists()) {
            C40948g.m122788f().m122798k("No minidump data found for session " + str);
        }
        if (aVar == null) {
            C40948g.m122788f().m122794g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && aVar == null;
    }

    /* renamed from: N */
    public static InterfaceC55709n0 m173796N(InterfaceC40949h interfaceC40949h) {
        File fileMo122775c = interfaceC40949h.mo122775c();
        return (fileMo122775c == null || !fileMo122775c.exists()) ? new C55694g("minidump_file", "minidump", new byte[]{0}) : new C55699i0("minidump_file", "minidump", fileMo122775c);
    }

    /* renamed from: P */
    public static byte[] m173797P(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i14 = inputStream.read(bArr);
            if (i14 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i14);
        }
    }

    /* renamed from: n */
    public static AbstractC62698g0.a m173811n(C55703k0 c55703k0, C55679a c55679a) {
        return AbstractC62698g0.a.m195410b(c55703k0.m173769f(), c55679a.f220716f, c55679a.f220717g, c55703k0.mo173766a().mo173682c(), EnumC55695g0.m173718b(c55679a.f220714d).m173719i(), c55679a.f220718h);
    }

    /* renamed from: o */
    public static AbstractC62698g0.b m173812o(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return AbstractC62698g0.b.m195411c(C55698i.m173742k(), Build.MODEL, Runtime.getRuntime().availableProcessors(), C55698i.m173733b(context), statFs.getBlockCount() * statFs.getBlockSize(), C55698i.m173754w(), C55698i.m173743l(), Build.MANUFACTURER, Build.PRODUCT);
    }

    /* renamed from: p */
    public static AbstractC62698g0.c m173813p() {
        return AbstractC62698g0.c.m195412a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, C55698i.m173755x());
    }

    /* renamed from: q */
    public static void m173814q(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* renamed from: z */
    public static boolean m173815z() throws ClassNotFoundException {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: A */
    public final String m173816A() {
        SortedSet<String> sortedSetM173897q = this.f220824m.m173897q();
        if (sortedSetM173897q.isEmpty()) {
            return null;
        }
        return sortedSetM173897q.first();
    }

    /* renamed from: D */
    public final InputStream m173817D(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            C40948g.m122788f().m122798k("Couldn't get Class Loader");
            return null;
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        C40948g.m122788f().m122794g("No version control information found");
        return null;
    }

    /* renamed from: F */
    public String m173818F() throws IOException {
        InputStream inputStreamM173817D = m173817D("META-INF/version-control-info.textproto");
        if (inputStreamM173817D == null) {
            return null;
        }
        C40948g.m122788f().m122790b("Read version control info");
        return Base64.encodeToString(m173797P(inputStreamM173817D), 0);
    }

    /* renamed from: G */
    public void m173819G(@NonNull InterfaceC78121j interfaceC78121j, @NonNull Thread thread, @NonNull Throwable th4) throws Throwable {
        m173820H(interfaceC78121j, thread, th4, false);
    }

    /* renamed from: H */
    public synchronized void m173820H(@NonNull InterfaceC78121j interfaceC78121j, @NonNull Thread thread, @NonNull Throwable th4, boolean z14) throws Throwable {
        C55712p c55712p;
        try {
            try {
                C40948g.m122788f().m122790b("Handling uncaught exception \"" + th4 + "\" from thread " + thread.getName());
                c55712p = this;
                Task taskM181326e = this.f220816e.common.m181326e(c55712p.new b(System.currentTimeMillis(), th4, thread, interfaceC78121j, z14));
                if (!z14) {
                    try {
                        try {
                            C55687c1.m173687b(taskM181326e);
                        } catch (TimeoutException unused) {
                            C40948g.m122788f().m122792d("Cannot send reports. Timed out while fetching settings.");
                        }
                    } catch (Exception e14) {
                        C40948g.m122788f().m122793e("Error handling uncaught exception", e14);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                Throwable th6 = th;
                throw th6;
            }
        } catch (Throwable th7) {
            th = th7;
            c55712p = this;
            Throwable th62 = th;
            throw th62;
        }
    }

    /* renamed from: I */
    public boolean m173821I() {
        C55689d0 c55689d0 = this.f220825n;
        return c55689d0 != null && c55689d0.m173690a();
    }

    /* renamed from: J */
    public List<File> m173822J() {
        return this.f220818g.m232727h(f220811t);
    }

    /* renamed from: K */
    public final Task<Void> m173823K(long j14) {
        if (m173815z()) {
            C40948g.m122788f().m122798k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        C40948g.m122788f().m122790b("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new e(j14));
    }

    /* renamed from: L */
    public final Task<Void> m173824L() {
        ArrayList arrayList = new ArrayList();
        for (File file : m173822J()) {
            try {
                arrayList.add(m173823K(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                C40948g.m122788f().m122798k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* renamed from: O */
    public void m173825O(final String str) {
        this.f220816e.common.m181325d(new Runnable() { // from class: nn3.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f220809d.m173838u(str, Boolean.FALSE);
            }
        });
    }

    /* renamed from: Q */
    public void m173826Q() {
        try {
            String strM173818F = m173818F();
            if (strM173818F != null) {
                m173828S("com.crashlytics.version-control-info", strM173818F);
                C40948g.m122788f().m122794g("Saved version control info");
            }
        } catch (IOException e14) {
            C40948g.m122788f().m122799l("Unable to save version control info", e14);
        }
    }

    /* renamed from: R */
    public void m173827R(String str, String str2) {
        try {
            this.f220815d.m189412n(str, str2);
        } catch (IllegalArgumentException e14) {
            Context context = this.f220812a;
            if (context != null && C55698i.m173752u(context)) {
                throw e14;
            }
            C40948g.m122788f().m122792d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* renamed from: S */
    public void m173828S(String str, String str2) {
        try {
            this.f220815d.m189413o(str, str2);
        } catch (IllegalArgumentException e14) {
            Context context = this.f220812a;
            if (context != null && C55698i.m173752u(context)) {
                throw e14;
            }
            C40948g.m122788f().m122792d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* renamed from: T */
    public void m173829T(String str) {
        this.f220815d.m189415q(str);
    }

    /* renamed from: U */
    public void m173830U(Task<C78115d> task) {
        if (this.f220824m.m173896p()) {
            C40948g.m122788f().m122796i("Crash reports are available to be sent.");
            m173831V().onSuccessTask(this.f220816e.common, new d(task));
        } else {
            C40948g.m122788f().m122796i("No crash reports are available to be sent.");
            this.f220827p.trySetResult(Boolean.FALSE);
        }
    }

    /* renamed from: V */
    public final Task<Boolean> m173831V() {
        if (this.f220813b.m173706d()) {
            C40948g.m122788f().m122790b("Automatic data collection is enabled. Allowing upload.");
            this.f220827p.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        C40948g.m122788f().m122790b("Automatic data collection is disabled.");
        C40948g.m122788f().m122796i("Notifying that unsent reports are available.");
        this.f220827p.trySetResult(Boolean.TRUE);
        Task<TContinuationResult> taskOnSuccessTask = this.f220813b.m173710j().onSuccessTask(new c());
        C40948g.m122788f().m122790b("Waiting for send/deleteUnsentReports to be called.");
        return C57973b.m181321b(taskOnSuccessTask, this.f220828q.getTask());
    }

    /* renamed from: W */
    public final void m173832W(String str) {
        int i14 = Build.VERSION.SDK_INT;
        if (i14 < 30) {
            C40948g.m122788f().m122796i("ANR feature enabled, but device is API " + i14);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f220812a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f220824m.m173903w(str, historicalProcessExitReasons, new C60635f(this.f220818g, str), C60645p.m189405k(str, this.f220818g, this.f220816e));
        } else {
            C40948g.m122788f().m122796i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    /* renamed from: X */
    public void m173833X(@NonNull Thread thread, @NonNull Throwable th4, @NonNull Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (m173821I()) {
            return;
        }
        long jM173794E = m173794E(jCurrentTimeMillis);
        String strM173816A = m173816A();
        if (strM173816A == null) {
            C40948g.m122788f().m122798k("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.f220824m.m173902v(th4, thread, new EventMetadata(strM173816A, jM173794E, map));
        }
    }

    /* renamed from: Y */
    public void m173834Y(long j14, String str) {
        if (m173821I()) {
            return;
        }
        this.f220820i.m189342g(j14, str);
    }

    /* renamed from: r */
    public boolean m173835r() {
        C57977f.m181329c();
        if (!this.f220814c.m173649c()) {
            String strM173816A = m173816A();
            return strM173816A != null && this.f220821j.mo122769c(strM173816A);
        }
        C40948g.m122788f().m122796i("Found previous crash marker.");
        this.f220814c.m173650d();
        return true;
    }

    /* renamed from: s */
    public void m173836s(InterfaceC78121j interfaceC78121j) throws IOException {
        m173837t(false, interfaceC78121j, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final void m173837t(boolean z14, InterfaceC78121j interfaceC78121j, boolean z15) throws IOException {
        String str;
        C57977f.m181329c();
        ArrayList arrayList = new ArrayList(this.f220824m.m173897q());
        if (arrayList.size() <= z14) {
            C40948g.m122788f().m122796i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z14 ? 1 : 0);
        if (z15 && interfaceC78121j.mo245428a().f320006b.f320014b) {
            m173832W(str2);
        } else {
            C40948g.m122788f().m122796i("ANR feature disabled.");
        }
        if (z15 && this.f220821j.mo122769c(str2)) {
            m173841x(str2);
        }
        if (z14 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f220823l.m173787e(null);
            str = null;
        }
        this.f220824m.m173894m(m173792B(), str);
    }

    /* renamed from: u */
    public final void m173838u(String str, Boolean bool) {
        long jM173792B = m173792B();
        C40948g.m122788f().m122790b("Opening a new session with ID " + str);
        this.f220821j.mo122770d(str, String.format(Locale.US, "Crashlytics Android SDK/%s", C55732z.m173866n()), jM173792B, AbstractC62698g0.m195409b(m173811n(this.f220817f, this.f220819h), m173813p(), m173812o(this.f220812a)));
        if (bool.booleanValue() && str != null) {
            this.f220815d.m189414p(str);
        }
        this.f220820i.m189340e(str);
        this.f220823l.m173787e(str);
        this.f220824m.m173898r(str, jM173792B);
    }

    /* renamed from: v */
    public final void m173839v(long j14) throws IOException {
        try {
            if (this.f220818g.m232726g(".ae" + j14).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e14) {
            C40948g.m122788f().m122799l("Could not create app exception marker file.", e14);
        }
    }

    /* renamed from: w */
    public void m173840w(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC78121j interfaceC78121j) {
        this.f220826o = interfaceC78121j;
        m173825O(str);
        C55689d0 c55689d0 = new C55689d0(new a(), interfaceC78121j, uncaughtExceptionHandler, this.f220821j);
        this.f220825n = c55689d0;
        Thread.setDefaultUncaughtExceptionHandler(c55689d0);
    }

    /* renamed from: x */
    public final void m173841x(String str) throws IOException {
        C40948g.m122788f().m122796i("Finalizing native report for session " + str);
        InterfaceC40949h interfaceC40949hMo122767a = this.f220821j.mo122767a(str);
        File fileMo122775c = interfaceC40949hMo122767a.mo122775c();
        AbstractC62696f0.a aVarMo122774b = interfaceC40949hMo122767a.mo122774b();
        if (m173795M(str, fileMo122775c, aVarMo122774b)) {
            C40948g.m122788f().m122798k("No native core present");
            return;
        }
        long jLastModified = fileMo122775c.lastModified();
        C60635f c60635f = new C60635f(this.f220818g, str);
        File fileM232730k = this.f220818g.m232730k(str);
        if (!fileM232730k.isDirectory()) {
            C40948g.m122788f().m122798k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        m173839v(jLastModified);
        List<InterfaceC55709n0> listM173793C = m173793C(interfaceC40949hMo122767a, str, this.f220818g, c60635f.m189337b());
        C55711o0.m173791b(fileM232730k, listM173793C);
        C40948g.m122788f().m122790b("CrashlyticsController#finalizePreviousNativeSession");
        this.f220824m.m173893l(str, listM173793C, aVarMo122774b);
        c60635f.m189336a();
    }

    /* renamed from: y */
    public boolean m173842y(InterfaceC78121j interfaceC78121j) {
        C57977f.m181329c();
        if (m173821I()) {
            C40948g.m122788f().m122798k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        C40948g.m122788f().m122796i("Finalizing previously open sessions.");
        try {
            m173837t(true, interfaceC78121j, true);
            C40948g.m122788f().m122796i("Closed all previously open sessions.");
            return true;
        } catch (Exception e14) {
            C40948g.m122788f().m122793e("Unable to finalize previously open sessions.", e14);
            return false;
        }
    }
}
