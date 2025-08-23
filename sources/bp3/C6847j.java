package bp3;

import com.google.firebase.perf.metrics.Trace;
import uo3.C76121a;
import vo3.C78150f;

/* compiled from: ScreenTraceUtil.java */
/* renamed from: bp3.j */
/* loaded from: classes10.dex */
public class C6847j {

    /* renamed from: a */
    public static final C76121a f35762a = C76121a.m238306e();

    /* renamed from: a */
    public static Trace m29489a(Trace trace, C78150f.a aVar) {
        if (aVar.m245495d() > 0) {
            trace.putMetric(EnumC6839b.FRAMES_TOTAL.toString(), aVar.m245495d());
        }
        if (aVar.m245494c() > 0) {
            trace.putMetric(EnumC6839b.FRAMES_SLOW.toString(), aVar.m245494c());
        }
        if (aVar.m245493b() > 0) {
            trace.putMetric(EnumC6839b.FRAMES_FROZEN.toString(), aVar.m245493b());
        }
        f35762a.m238307a("Screen trace: " + trace.m53672f() + " _fr_tot:" + aVar.m245495d() + " _fr_slo:" + aVar.m245494c() + " _fr_fzn:" + aVar.m245493b());
        return trace;
    }
}
