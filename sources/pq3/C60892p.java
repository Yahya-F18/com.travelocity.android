package pq3;

import android.content.Context;
import android.hardware.SensorManager;

/* renamed from: pq3.p */
/* loaded from: classes11.dex */
public class C60892p implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "31faab";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        c60886j.f242406a.put("PROX", Integer.valueOf(((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null ? 1 : 0).toString());
    }
}
