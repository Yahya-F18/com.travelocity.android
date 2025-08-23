package vo3;

import androidx.annotation.NonNull;
import com.google.firebase.perf.metrics.Counter;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.PerfSession;
import cp3.C20438k;
import cp3.C20440m;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: TraceMetricBuilder.java */
/* renamed from: vo3.i */
/* loaded from: classes10.dex */
public class C78153i {

    /* renamed from: a */
    public final Trace f320152a;

    public C78153i(@NonNull Trace trace) {
        this.f320152a = trace;
    }

    /* renamed from: a */
    public C20440m m245526a() {
        C20440m.b bVarM59651q = C20440m.m59611L().m59652r(this.f320152a.m53672f()).m59650p(this.f320152a.m53674h().m53720e()).m59651q(this.f320152a.m53674h().m53719d(this.f320152a.m53671e()));
        for (Counter counter : this.f320152a.m53670d().values()) {
            bVarM59651q.m59648n(counter.m53662b(), counter.m53661a());
        }
        List<Trace> listM53675i = this.f320152a.m53675i();
        if (!listM53675i.isEmpty()) {
            Iterator<Trace> it = listM53675i.iterator();
            while (it.hasNext()) {
                bVarM59651q.m59645k(new C78153i(it.next()).m245526a());
            }
        }
        bVarM59651q.m59647m(this.f320152a.getAttributes());
        C20438k[] c20438kArrM53697b = PerfSession.m53697b(this.f320152a.m53673g());
        if (c20438kArrM53697b != null) {
            bVarM59651q.m59642h(Arrays.asList(c20438kArrM53697b));
        }
        return bVarM59651q.build();
    }
}
