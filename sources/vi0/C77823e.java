package vi0;

import com.expedia.p125lx.common.MapConstants;
import java.util.Collections;
import java.util.Map;
import zi0.C87432b;

/* compiled from: RateByServiceSampler.java */
/* renamed from: vi0.e */
/* loaded from: classes17.dex */
public class C77823e implements InterfaceC77825g, InterfaceC77822d {

    /* renamed from: a */
    public volatile Map<String, InterfaceC77824f> f318822a;

    public C77823e() {
        this(Double.valueOf(1.0d));
    }

    /* renamed from: e */
    public static String m244703e(C87432b c87432b) {
        return c87432b.m274666x().get("env") == null ? "" : String.valueOf(c87432b.m274666x().get("env"));
    }

    @Override // vi0.InterfaceC77822d
    /* renamed from: b */
    public void mo244702b(C87432b c87432b) {
        String str = "service:" + c87432b.m274663u() + ",env:" + m244703e(c87432b);
        Map<String, InterfaceC77824f> map = this.f318822a;
        InterfaceC77824f interfaceC77824f = this.f318822a.get(str);
        if (interfaceC77824f == null) {
            interfaceC77824f = map.get("service:,env:");
        }
        if (interfaceC77824f.mo244700c(c87432b) ? c87432b.mo83370e().m274690x(1) : c87432b.mo83370e().m274690x(0)) {
            c87432b.mo83370e().m274688v("_dd.agent_psr", Double.valueOf(interfaceC77824f.mo244701a()));
        }
    }

    @Override // vi0.InterfaceC77825g
    /* renamed from: c */
    public boolean mo244700c(C87432b c87432b) {
        return true;
    }

    /* renamed from: d */
    public final InterfaceC77824f m244704d(double d14) {
        if (d14 < MapConstants.DEFAULT_COORDINATE || d14 > 1.0d) {
            d14 = 1.0d;
        }
        return new C77821c(d14);
    }

    public C77823e(Double d14) {
        this.f318822a = Collections.singletonMap("service:,env:", m244704d(d14.doubleValue()));
    }
}
