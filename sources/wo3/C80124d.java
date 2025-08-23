package wo3;

import androidx.annotation.NonNull;
import bp3.EnumC6839b;
import cp3.C20440m;
import java.util.Iterator;
import java.util.Map;
import uo3.C76121a;

/* compiled from: FirebasePerfTraceValidator.java */
/* renamed from: wo3.d */
/* loaded from: classes10.dex */
public final class C80124d extends AbstractC80125e {

    /* renamed from: b */
    public static final C76121a f330985b = C76121a.m238306e();

    /* renamed from: a */
    public final C20440m f330986a;

    public C80124d(@NonNull C20440m c20440m) {
        this.f330986a = c20440m;
    }

    @Override // wo3.AbstractC80125e
    /* renamed from: c */
    public boolean mo253110c() {
        if (!m253132o(this.f330986a, 0)) {
            f330985b.m238315j("Invalid Trace:" + this.f330986a.getName());
            return false;
        }
        if (!m253127j(this.f330986a) || m253125h(this.f330986a)) {
            return true;
        }
        f330985b.m238315j("Invalid Counters for Trace:" + this.f330986a.getName());
        return false;
    }

    /* renamed from: g */
    public final boolean m253124g(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                AbstractC80125e.m253137d(entry.getKey(), entry.getValue());
            } catch (IllegalArgumentException e14) {
                f330985b.m238315j(e14.getLocalizedMessage());
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m253125h(@NonNull C20440m c20440m) {
        return m253126i(c20440m, 0);
    }

    /* renamed from: i */
    public final boolean m253126i(C20440m c20440m, int i14) {
        if (c20440m == null) {
            return false;
        }
        if (i14 > 1) {
            f330985b.m238315j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry<String, Long> entry : c20440m.m59640y().entrySet()) {
            if (!m253129l(entry.getKey())) {
                f330985b.m238315j("invalid CounterId:" + entry.getKey());
                return false;
            }
            if (!m253130m(entry.getValue())) {
                f330985b.m238315j("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator<C20440m> it = c20440m.m59628F().iterator();
        while (it.hasNext()) {
            if (!m253126i(it.next(), i14 + 1)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public final boolean m253127j(@NonNull C20440m c20440m) {
        if (c20440m.m59639x() > 0) {
            return true;
        }
        Iterator<C20440m> it = c20440m.m59628F().iterator();
        while (it.hasNext()) {
            if (it.next().m59639x() > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m253128k(@NonNull C20440m c20440m) {
        return c20440m.getName().startsWith("_st_");
    }

    /* renamed from: l */
    public final boolean m253129l(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            f330985b.m238315j("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        f330985b.m238315j("counterId exceeded max length 100");
        return false;
    }

    /* renamed from: m */
    public final boolean m253130m(Long l14) {
        return l14 != null;
    }

    /* renamed from: n */
    public final boolean m253131n(@NonNull C20440m c20440m) {
        Long l14 = c20440m.m59640y().get(EnumC6839b.FRAMES_TOTAL.toString());
        return l14 != null && l14.compareTo((Long) 0L) > 0;
    }

    /* renamed from: o */
    public final boolean m253132o(C20440m c20440m, int i14) {
        if (c20440m == null) {
            f330985b.m238315j("TraceMetric is null");
            return false;
        }
        if (i14 > 1) {
            f330985b.m238315j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!m253134q(c20440m.getName())) {
            f330985b.m238315j("invalid TraceId:" + c20440m.getName());
            return false;
        }
        if (!m253133p(c20440m)) {
            f330985b.m238315j("invalid TraceDuration:" + c20440m.m59625B());
            return false;
        }
        if (!c20440m.m59629G()) {
            f330985b.m238315j("clientStartTimeUs is null.");
            return false;
        }
        if (!m253128k(c20440m) || m253131n(c20440m)) {
            Iterator<C20440m> it = c20440m.m59628F().iterator();
            while (it.hasNext()) {
                if (!m253132o(it.next(), i14 + 1)) {
                    return false;
                }
            }
            return m253124g(c20440m.m59641z());
        }
        f330985b.m238315j("non-positive totalFrames in screen trace " + c20440m.getName());
        return false;
    }

    /* renamed from: p */
    public final boolean m253133p(C20440m c20440m) {
        return c20440m != null && c20440m.m59625B() > 0;
    }

    /* renamed from: q */
    public final boolean m253134q(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }
}
