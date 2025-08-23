package p637ub;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import p668vb.C77523a;

/* renamed from: ub.i */
/* loaded from: classes12.dex */
public final class C75372i {

    /* renamed from: b */
    public final C75375l f305188b;

    /* renamed from: a */
    public int f305187a = 1;

    /* renamed from: c */
    public final ArrayList f305189c = new ArrayList();

    /* renamed from: d */
    public boolean f305190d = true;

    public C75372i(Context context) {
        C75375l c75375l = new C75375l(context);
        this.f305188b = c75375l;
        c75375l.m236393b(new InterfaceC75374k() { // from class: ub.h
            @Override // p637ub.InterfaceC75374k
            /* renamed from: a */
            public final void mo236389a(C75373j c75373j) {
                this.f305186a.m236391b(c75373j);
            }
        });
    }

    /* renamed from: a */
    public final String m236390a() {
        C77523a.f316094b.m243260b(4, "OrientationManager", "GetSensorData..", new Throwable[0]);
        C75370g c75370g = new C75370g();
        ArrayList arrayList = this.f305189c;
        if (arrayList.size() <= 0) {
            return "";
        }
        long j14 = ((C75373j) arrayList.get(0)).f305194d;
        String strConcat = "1;" + j14 + ";";
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                strConcat = strConcat.concat((((C75373j) it.next()).f305194d - j14) + "," + c75370g.f305185a.format(r6.f305191a) + "," + c75370g.f305185a.format(r6.f305192b) + "," + c75370g.f305185a.format(r6.f305193c) + ";");
            }
            return strConcat;
        } catch (Exception e14) {
            e14.printStackTrace();
            return strConcat;
        }
    }

    /* renamed from: b */
    public final void m236391b(C75373j c75373j) {
        if (this.f305189c.size() <= 50) {
            this.f305189c.add(c75373j);
        }
        if (this.f305190d && this.f305189c.size() == 50) {
            C77523a c77523a = C77523a.f316094b;
            c77523a.m243260b(4, "OrientationManager", "Collected maximum events, stopping capture", new Throwable[0]);
            c77523a.m243260b(4, "OrientationManager", "Stop..", new Throwable[0]);
            if (this.f305187a == 1) {
                return;
            }
            this.f305188b.m236394c();
            this.f305187a = 1;
        }
    }
}
