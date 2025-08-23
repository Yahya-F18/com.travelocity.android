package lb;

import android.content.Context;
import android.view.WindowManager;
import java.util.ArrayList;
import p668vb.C77523a;

/* renamed from: lb.j */
/* loaded from: classes12.dex */
public final class C43358j extends AbstractC43350f implements InterfaceC43353g0 {

    /* renamed from: b */
    public final Context f173393b;

    public C43358j(Context context) {
        this.f173393b = context;
    }

    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        ArrayList arrayList = new ArrayList();
        C77523a.f316094b.m243260b(4, "DeviceState", "Collecting signals", new Throwable[0]);
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__device_orientation", new InterfaceC43348e() { // from class: lb.i
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173391a.m136762c();
            }
        });
        return arrayList;
    }

    /* renamed from: c */
    public final String m136762c() {
        int rotation = ((WindowManager) this.f173393b.getSystemService("window")).getDefaultDisplay().getRotation();
        return rotation != 0 ? rotation != 1 ? rotation != 2 ? rotation != 3 ? "Un" : "LR" : "PU" : "LL" : "P";
    }
}
