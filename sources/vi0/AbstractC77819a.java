package vi0;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import zi0.C87432b;

/* compiled from: AbstractSampler.java */
@Deprecated
/* renamed from: vi0.a */
/* loaded from: classes17.dex */
public abstract class AbstractC77819a implements InterfaceC77825g {

    /* renamed from: a */
    public Map<String, Pattern> f318816a = new HashMap();

    /* renamed from: b */
    public abstract boolean mo244699b(C87432b c87432b);

    @Override // vi0.InterfaceC77825g
    /* renamed from: c */
    public boolean mo244700c(C87432b c87432b) {
        for (Map.Entry<String, Pattern> entry : this.f318816a.entrySet()) {
            Object obj = c87432b.m274666x().get(entry.getKey());
            if (obj != null) {
                if (entry.getValue().matcher(String.valueOf(obj)).matches()) {
                    return false;
                }
            }
        }
        return mo244699b(c87432b);
    }
}
