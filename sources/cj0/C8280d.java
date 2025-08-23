package cj0;

import cj0.C8284h;
import gi0.C30145b;
import hs3.InterfaceC32971d;
import java.math.BigInteger;
import java.util.Map;
import zi0.C87435e;

/* compiled from: DatadogHttpCodec.java */
/* renamed from: cj0.d */
/* loaded from: classes17.dex */
public class C8280d implements C8284h.d {

    /* renamed from: a */
    public final C30145b f42499a;

    public C8280d(C30145b c30145b) {
        this.f42499a = c30145b;
    }

    @Override // cj0.C8284h.d
    /* renamed from: a */
    public void mo33954a(C87435e c87435e, InterfaceC32971d interfaceC32971d) {
        BigInteger bigIntegerM274684r = c87435e.m274684r();
        String strM89942a = this.f42499a.m89942a(bigIntegerM274684r);
        String strM89944c = this.f42499a.m89944c(bigIntegerM274684r);
        String str = (String) c87435e.m274682p().get("session_id");
        interfaceC32971d.put("x-datadog-trace-id", strM89942a);
        interfaceC32971d.put("x-datadog-parent-id", c87435e.m274681o().toString());
        String strM274676j = c87435e.m274676j();
        if (strM274676j != null) {
            interfaceC32971d.put("x-datadog-origin", strM274676j);
        }
        for (Map.Entry<String, String> entry : c87435e.m274671e()) {
            interfaceC32971d.put("ot-baggage-" + entry.getKey(), C8284h.m33969d(entry.getValue()));
        }
        interfaceC32971d.put("x-datadog-tags", "_dd.p.tid=" + strM89944c);
        if (str != null) {
            interfaceC32971d.put("baggage", "session.id=" + str);
        }
        if (c87435e.m274686t()) {
            interfaceC32971d.put("x-datadog-sampling-priority", String.valueOf(c87435e.m274679m()));
        }
    }

    public C8280d() {
        this(C30145b.f112613a);
    }
}
