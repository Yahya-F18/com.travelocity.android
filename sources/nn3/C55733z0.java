package nn3;

import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import kn3.C40948g;
import okio.Segment;
import on3.C57977f;
import p768y8.C84958g;
import pn3.C60635f;
import pn3.C60645p;
import pn3.EventMetadata;
import qn3.AbstractC62696f0;
import tn3.C73793e;
import tn3.C73795g;
import un3.C76101b;
import vn3.InterfaceC78121j;
import wn3.InterfaceC80096d;

/* compiled from: SessionReportingCoordinator.java */
/* renamed from: nn3.z0 */
/* loaded from: classes10.dex */
public class C55733z0 {

    /* renamed from: a */
    public final C55683b0 f220890a;

    /* renamed from: b */
    public final C73793e f220891b;

    /* renamed from: c */
    public final C76101b f220892c;

    /* renamed from: d */
    public final C60635f f220893d;

    /* renamed from: e */
    public final C60645p f220894e;

    /* renamed from: f */
    public final C55703k0 f220895f;

    /* renamed from: g */
    public final C57977f f220896g;

    public C55733z0(C55683b0 c55683b0, C73793e c73793e, C76101b c76101b, C60635f c60635f, C60645p c60645p, C55703k0 c55703k0, C57977f c57977f) {
        this.f220890a = c55683b0;
        this.f220891b = c73793e;
        this.f220892c = c76101b;
        this.f220893d = c60635f;
        this.f220894e = c60645p;
        this.f220895f = c55703k0;
        this.f220896g = c57977f;
    }

    /* renamed from: a */
    public static /* synthetic */ void m173881a(C55733z0 c55733z0, AbstractC62696f0.e.d dVar, EventMetadata eventMetadata, boolean z14) {
        c55733z0.getClass();
        C40948g.m122788f().m122790b("disk worker: log non-fatal event to persistence");
        c55733z0.f220891b.m232712w(dVar, eventMetadata.getSessionId(), z14);
    }

    /* renamed from: h */
    public static AbstractC62696f0.a m173884h(ApplicationExitInfo applicationExitInfo) throws IOException {
        String strM173885i = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strM173885i = m173885i(traceInputStream);
            }
        } catch (IOException e14) {
            C40948g.m122788f().m122798k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e14);
        }
        return AbstractC62696f0.a.m195176a().mo195124c(applicationExitInfo.getImportance()).mo195126e(applicationExitInfo.getProcessName()).mo195128g(applicationExitInfo.getReason()).mo195130i(applicationExitInfo.getTimestamp()).mo195125d(applicationExitInfo.getPid()).mo195127f(applicationExitInfo.getPss()).mo195129h(applicationExitInfo.getRss()).mo195131j(strM173885i).mo195122a();
    }

    /* renamed from: i */
    public static String m173885i(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Segment.SIZE];
        while (true) {
            int i14 = inputStream.read(bArr);
            if (i14 == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i14);
        }
    }

    /* renamed from: j */
    public static C55733z0 m173886j(Context context, C55703k0 c55703k0, C73795g c73795g, C55679a c55679a, C60635f c60635f, C60645p c60645p, InterfaceC80096d interfaceC80096d, InterfaceC78121j interfaceC78121j, C55713p0 c55713p0, C55706m c55706m, C57977f c57977f) {
        return new C55733z0(new C55683b0(context, c55703k0, c55679a, interfaceC80096d, interfaceC78121j), new C73793e(c73795g, interfaceC78121j, c55706m), C76101b.m238237b(context, interfaceC78121j, c55713p0), c60635f, c60645p, c55703k0, c57977f);
    }

    @NonNull
    /* renamed from: o */
    public static List<AbstractC62696f0.c> m173887o(@NonNull Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(AbstractC62696f0.c.m195178a().mo195157b(entry.getKey()).mo195158c(entry.getValue()).mo195156a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: nn3.y0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((AbstractC62696f0.c) obj).mo195154b().compareTo(((AbstractC62696f0.c) obj2).mo195154b());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: d */
    public final AbstractC62696f0.e.d m173888d(AbstractC62696f0.e.d dVar, C60635f c60635f, C60645p c60645p) {
        return m173889e(dVar, c60635f, c60645p, Collections.EMPTY_MAP);
    }

    /* renamed from: e */
    public final AbstractC62696f0.e.d m173889e(AbstractC62696f0.e.d dVar, C60635f c60635f, C60645p c60645p, Map<String, String> map) {
        AbstractC62696f0.e.d.b bVarMo195261h = dVar.mo195261h();
        String strM189338c = c60635f.m189338c();
        if (strM189338c != null) {
            bVarMo195261h.mo195356d(AbstractC62696f0.e.d.AbstractC90082d.m195374a().mo195377b(strM189338c).mo195376a());
        } else {
            C40948g.m122788f().m122796i("No log data to include with this event.");
        }
        List<AbstractC62696f0.c> listM173887o = m173887o(c60645p.m189407g(map));
        List<AbstractC62696f0.c> listM173887o2 = m173887o(c60645p.m189408h());
        if (!listM173887o.isEmpty() || !listM173887o2.isEmpty()) {
            bVarMo195261h.mo195354b(dVar.mo195255b().mo195270i().mo195275e(listM173887o).mo195277g(listM173887o2).mo195271a());
        }
        return bVarMo195261h.mo195353a();
    }

    /* renamed from: f */
    public final AbstractC62696f0.e.d m173890f(AbstractC62696f0.e.d dVar, Map<String, String> map) {
        return m173891g(m173889e(dVar, this.f220893d, this.f220894e, map), this.f220894e);
    }

    /* renamed from: g */
    public final AbstractC62696f0.e.d m173891g(AbstractC62696f0.e.d dVar, C60645p c60645p) {
        List<AbstractC62696f0.e.d.AbstractC90083e> listM189409i = c60645p.m189409i();
        if (listM189409i.isEmpty()) {
            return dVar;
        }
        AbstractC62696f0.e.d.b bVarMo195261h = dVar.mo195261h();
        bVarMo195261h.mo195357e(AbstractC62696f0.e.d.f.m195394a().mo195397b(listM189409i).mo195396a());
        return bVarMo195261h.mo195353a();
    }

    /* renamed from: k */
    public final AbstractC55686c0 m173892k(AbstractC55686c0 abstractC55686c0) {
        if (abstractC55686c0.mo173652b().mo195089h() != null && abstractC55686c0.mo173652b().mo195088g() != null) {
            return abstractC55686c0;
        }
        FirebaseInstallationId firebaseInstallationIdM173768d = this.f220895f.m173768d(true);
        return AbstractC55686c0.m173685a(abstractC55686c0.mo173652b().m195173t(firebaseInstallationIdM173768d.getFid()).m195172s(firebaseInstallationIdM173768d.getAuthToken()), abstractC55686c0.mo173654d(), abstractC55686c0.mo173653c());
    }

    /* renamed from: l */
    public void m173893l(@NonNull String str, @NonNull List<InterfaceC55709n0> list, AbstractC62696f0.a aVar) {
        C40948g.m122788f().m122790b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC55709n0> it = list.iterator();
        while (it.hasNext()) {
            AbstractC62696f0.d.b bVarMo173713b = it.next().mo173713b();
            if (bVarMo173713b != null) {
                arrayList.add(bVarMo173713b);
            }
        }
        this.f220891b.m232706l(str, AbstractC62696f0.d.m195179a().mo195165b(Collections.unmodifiableList(arrayList)).mo195164a(), aVar);
    }

    /* renamed from: m */
    public void m173894m(long j14, String str) {
        this.f220891b.m232705k(str, j14);
    }

    /* renamed from: n */
    public final ApplicationExitInfo m173895n(String str, List<ApplicationExitInfo> list) {
        long jM232709q = this.f220891b.m232709q(str);
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM267214a = C84958g.m267214a(it.next());
            if (applicationExitInfoM267214a.getTimestamp() < jM232709q) {
                return null;
            }
            if (applicationExitInfoM267214a.getReason() == 6) {
                return applicationExitInfoM267214a;
            }
        }
        return null;
    }

    /* renamed from: p */
    public boolean m173896p() {
        return this.f220891b.m232710r();
    }

    /* renamed from: q */
    public SortedSet<String> m173897q() {
        return this.f220891b.m232708p();
    }

    /* renamed from: r */
    public void m173898r(@NonNull String str, long j14) {
        this.f220891b.m232713x(this.f220890a.m173662e(str, j14));
    }

    /* renamed from: s */
    public final boolean m173899s(@NonNull Task<AbstractC55686c0> task) {
        if (!task.isSuccessful()) {
            C40948g.m122788f().m122799l("Crashlytics report could not be enqueued to DataTransport", task.getException());
            return false;
        }
        AbstractC55686c0 result = task.getResult();
        C40948g.m122788f().m122790b("Crashlytics report successfully enqueued to DataTransport: " + result.mo173654d());
        File fileMo173653c = result.mo173653c();
        if (fileMo173653c.delete()) {
            C40948g.m122788f().m122790b("Deleted report file: " + fileMo173653c.getPath());
            return true;
        }
        C40948g.m122788f().m122798k("Crashlytics could not delete report file: " + fileMo173653c.getPath());
        return true;
    }

    /* renamed from: t */
    public final void m173900t(@NonNull Throwable th4, @NonNull Thread thread, @NonNull String str, @NonNull final EventMetadata eventMetadata, boolean z14) {
        final boolean zEquals = str.equals(AppMeasurement.CRASH_ORIGIN);
        final AbstractC62696f0.e.d dVarM173890f = m173890f(this.f220890a.m173661d(th4, thread, str, eventMetadata.getTimestamp(), 4, 8, z14), eventMetadata.m189323a());
        if (z14) {
            this.f220891b.m232712w(dVarM173890f, eventMetadata.getSessionId(), zEquals);
        } else {
            this.f220896g.diskWrite.m181325d(new Runnable() { // from class: nn3.w0
                @Override // java.lang.Runnable
                public final void run() {
                    C55733z0.m173881a(this.f220864d, dVarM173890f, eventMetadata, zEquals);
                }
            });
        }
    }

    /* renamed from: u */
    public void m173901u(@NonNull Throwable th4, @NonNull Thread thread, @NonNull String str, long j14) {
        C40948g.m122788f().m122796i("Persisting fatal event for session " + str);
        m173900t(th4, thread, AppMeasurement.CRASH_ORIGIN, new EventMetadata(str, j14), true);
    }

    /* renamed from: v */
    public void m173902v(@NonNull Throwable th4, @NonNull Thread thread, @NonNull EventMetadata eventMetadata) {
        C40948g.m122788f().m122796i("Persisting non-fatal event for session " + eventMetadata.getSessionId());
        m173900t(th4, thread, "error", eventMetadata, false);
    }

    /* renamed from: w */
    public void m173903w(String str, List<ApplicationExitInfo> list, C60635f c60635f, C60645p c60645p) {
        ApplicationExitInfo applicationExitInfoM173895n = m173895n(str, list);
        if (applicationExitInfoM173895n == null) {
            C40948g.m122788f().m122796i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        AbstractC62696f0.e.d dVarM173660c = this.f220890a.m173660c(m173884h(applicationExitInfoM173895n));
        C40948g.m122788f().m122790b("Persisting anr for session " + str);
        this.f220891b.m232712w(m173891g(m173888d(dVarM173660c, c60635f, c60645p), c60645p), str, true);
    }

    /* renamed from: x */
    public void m173904x() {
        this.f220891b.m232703i();
    }

    /* renamed from: y */
    public Task<Void> m173905y(@NonNull Executor executor) {
        return m173906z(executor, null);
    }

    /* renamed from: z */
    public Task<Void> m173906z(@NonNull Executor executor, String str) {
        List<AbstractC55686c0> listM232711u = this.f220891b.m232711u();
        ArrayList arrayList = new ArrayList();
        for (AbstractC55686c0 abstractC55686c0 : listM232711u) {
            if (str == null || str.equals(abstractC55686c0.mo173654d())) {
                arrayList.add(this.f220892c.m238239c(m173892k(abstractC55686c0), str != null).continueWith(executor, new Continuation() { // from class: nn3.x0
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return Boolean.valueOf(this.f220869a.m173899s(task));
                    }
                }));
            }
        }
        return Tasks.whenAll(arrayList);
    }
}
