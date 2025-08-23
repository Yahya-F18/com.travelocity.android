package com.quantummetric.instrument.internal;

import com.expedia.cars.utils.Extensions;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.lang.Thread;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.m */
/* loaded from: classes11.dex */
public final class C20035m implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private final C19985cy f67922a;

    /* renamed from: b */
    private Thread.UncaughtExceptionHandler f67923b;

    /* renamed from: c */
    private a f67924c;

    /* renamed from: f */
    private boolean f67927f;

    /* renamed from: g */
    private boolean f67928g;

    /* renamed from: h */
    private List<String> f67929h;

    /* renamed from: q */
    private InterfaceC20018eb<String> f67938q;

    /* renamed from: r */
    private boolean f67939r;

    /* renamed from: s */
    private boolean f67940s;

    /* renamed from: d */
    private boolean f67925d = true;

    /* renamed from: e */
    private boolean f67926e = true;

    /* renamed from: i */
    private final String f67930i = "user_id";

    /* renamed from: j */
    private final String f67931j = "session_id";

    /* renamed from: k */
    private final String f67932k = "qm_version";

    /* renamed from: l */
    private final String f67933l = C20314k.a.f69545q;

    /* renamed from: m */
    private final String f67934m = "QM";

    /* renamed from: n */
    private final String f67935n = "offline";

    /* renamed from: o */
    private final String f67936o = Extensions.KEY_TRACE;

    /* renamed from: p */
    private final String f67937p = "desc";

    /* renamed from: com.quantummetric.instrument.internal.m$a */
    public static class a {

        /* renamed from: a */
        String f67941a;

        /* renamed from: b */
        String f67942b;

        /* renamed from: c */
        String f67943c;

        /* renamed from: d */
        String f67944d;

        /* renamed from: e */
        boolean f67945e;

        /* renamed from: f */
        boolean f67946f;
    }

    /* renamed from: com.quantummetric.instrument.internal.m$b */
    public class b<T> implements InterfaceC20018eb<T> {
        public b() {
        }

        @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
        /* renamed from: a */
        public final void mo56291a(T t14) {
            C20035m.m57369a(C20035m.this);
        }
    }

    public C20035m(C19985cy c19985cy) {
        this.f67922a = c19985cy;
    }

    /* renamed from: a */
    public final void m57370a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strM57253g = C20020ed.m57253g(C19994df.m56886b(this.f67922a.m56819e().m57148d()));
            if (!C20020ed.m57232b(strM57253g)) {
                jSONObject2 = new JSONObject(strM57253g);
            }
            a aVar = new a();
            aVar.f67941a = jSONObject2.optString("user_id");
            aVar.f67942b = jSONObject2.optString("session_id");
            aVar.f67943c = jSONObject2.optString("qm_version");
            aVar.f67944d = jSONObject2.optString(C20314k.a.f69545q);
            aVar.f67945e = jSONObject2.optBoolean("QM");
            aVar.f67946f = jSONObject2.optBoolean("offline");
            this.f67924c = aVar;
        } catch (Exception unused) {
        }
        if (jSONObject != null) {
            this.f67925d = jSONObject.optBoolean("set_handler", true);
            this.f67926e = jSONObject.optBoolean("use_start_criteria", true);
            this.f67927f = jSONObject.optBoolean("qm_version_criteria", false);
            this.f67928g = jSONObject.optBoolean("wait_flush", false);
            this.f67929h = C19973cm.m56649a(jSONObject, "not_contains");
        }
    }

    /* renamed from: b */
    public final void m57372b() {
        if (this.f67925d) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if ((defaultUncaughtExceptionHandler instanceof C20035m) || defaultUncaughtExceptionHandler == null || this.f67940s) {
                return;
            }
            this.f67940s = true;
            this.f67923b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    /* renamed from: c */
    public final InterfaceC20018eb<String> m57373c() {
        return this.f67938q;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071 A[Catch: all -> 0x010b, TryCatch #3 {all -> 0x010b, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x0012, B:9:0x0054, B:10:0x005a, B:12:0x0060, B:17:0x0071, B:18:0x0082, B:19:0x008c, B:21:0x00d8, B:22:0x00dd, B:23:0x00ea), top: B:44:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d8 A[Catch: Exception -> 0x00ea, all -> 0x010b, TryCatch #1 {Exception -> 0x00ea, blocks: (B:19:0x008c, B:21:0x00d8, B:22:0x00dd), top: B:41:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ee A[EXC_TOP_SPLITTER, LOOP:1: B:39:0x00ee->B:29:0x00f8, LOOP_START, PHI: r4
  0x00ee: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:24:0x00ec, B:29:0x00f8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uncaughtException(@androidx.annotation.NonNull java.lang.Thread r11, @androidx.annotation.NonNull java.lang.Throwable r12) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20035m.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
    }

    /* renamed from: a */
    public final boolean m57371a() {
        if (!this.f67926e || !this.f67924c.f67945e) {
            return true;
        }
        boolean zEquals = this.f67922a.m56827m().mo56568a().equals(this.f67924c.f67943c);
        return (!zEquals || this.f67927f) ? !zEquals : !r0.mo56575h().equals(this.f67924c.f67944d);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m57369a(C20035m c20035m) {
        c20035m.f67939r = true;
        return true;
    }
}
