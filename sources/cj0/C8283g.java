package cj0;

import cj0.C8284h;
import com.expedia.cars.utils.Extensions;
import hs3.InterfaceC32971d;
import java.util.Map;
import zi0.C87435e;

/* compiled from: HaystackHttpCodec.java */
/* renamed from: cj0.g */
/* loaded from: classes17.dex */
public class C8283g implements C8284h.d {
    @Override // cj0.C8284h.d
    /* renamed from: a */
    public void mo33954a(C87435e c87435e, InterfaceC32971d interfaceC32971d) {
        interfaceC32971d.put(Extensions.KEY_TRACE_ID, c87435e.m274684r().toString());
        interfaceC32971d.put("Span-ID", c87435e.m274681o().toString());
        interfaceC32971d.put("Parent_ID", c87435e.m274677k().toString());
        for (Map.Entry<String, String> entry : c87435e.m274671e()) {
            interfaceC32971d.put("Baggage-" + entry.getKey(), C8284h.m33969d(entry.getValue()));
        }
    }
}
