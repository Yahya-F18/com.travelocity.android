package p637ub;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import p668vb.C77523a;

/* renamed from: ub.c */
/* loaded from: classes12.dex */
public final class C75366c {

    /* renamed from: b */
    public final C75369f f305160b;

    /* renamed from: a */
    public int f305159a = 1;

    /* renamed from: c */
    public final ArrayList f305161c = new ArrayList();

    /* renamed from: d */
    public boolean f305162d = true;

    public C75366c(Context context) {
        C75369f c75369f = new C75369f(context);
        this.f305160b = c75369f;
        c75369f.m236387b(new InterfaceC75368e() { // from class: ub.b
            @Override // p637ub.InterfaceC75368e
            /* renamed from: a */
            public final void mo236383a(C75367d c75367d) {
                this.f305158a.m236385b(c75367d);
            }
        });
    }

    /* renamed from: a */
    public final String m236384a() {
        C77523a.f316094b.m243260b(4, "MotionManager", "GetSensorData..", new Throwable[0]);
        C75364a c75364a = new C75364a();
        ArrayList arrayList = this.f305161c;
        if (arrayList.size() <= 0) {
            return "";
        }
        long j14 = ((C75367d) arrayList.get(0)).f305172j;
        String strConcat = "1;" + j14 + ";";
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                strConcat = strConcat.concat((((C75367d) it.next()).f305172j - j14) + "," + c75364a.f305157a.format(r6.f305166d) + "," + c75364a.f305157a.format(r6.f305167e) + "," + c75364a.f305157a.format(r6.f305168f) + "," + c75364a.f305157a.format(r6.f305163a) + "," + c75364a.f305157a.format(r6.f305164b) + "," + c75364a.f305157a.format(r6.f305165c) + "," + c75364a.f305157a.format(r6.f305169g) + "," + c75364a.f305157a.format(r6.f305170h) + "," + c75364a.f305157a.format(r6.f305171i) + ";");
            }
            return strConcat;
        } catch (Exception e14) {
            e14.printStackTrace();
            return strConcat;
        }
    }

    /* renamed from: b */
    public final void m236385b(C75367d c75367d) {
        if (this.f305161c.size() <= 50) {
            this.f305161c.add(c75367d);
        }
        if (this.f305162d && this.f305161c.size() == 50) {
            C77523a c77523a = C77523a.f316094b;
            c77523a.m243260b(4, "MotionManager", "Collected maximum events, stopping capture", new Throwable[0]);
            c77523a.m243260b(4, "MotionManager", "Stop..", new Throwable[0]);
            if (this.f305159a == 1) {
                return;
            }
            this.f305160b.m236388c();
            this.f305159a = 1;
        }
    }
}
