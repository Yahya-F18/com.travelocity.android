package lb;

import android.os.Build;
import java.util.ArrayList;
import p668vb.C77523a;

/* renamed from: lb.m0 */
/* loaded from: classes12.dex */
public final class C43365m0 implements InterfaceC43353g0 {
    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        ArrayList arrayList = new ArrayList();
        C77523a.f316094b.m243260b(4, "VendorInformation", "Collecting signals", new Throwable[0]);
        arrayList.add(new C43351f0("mobile_sdk__manufacturer", Build.MANUFACTURER));
        arrayList.add(new C43351f0("mobile_sdk__model", Build.MODEL));
        arrayList.add(new C43351f0("mobile_sdk__brand", Build.BRAND));
        arrayList.add(new C43351f0("mobile_sdk__product", Build.PRODUCT));
        arrayList.add(new C43351f0("mobile_sdk__device", Build.DEVICE));
        if (Build.VERSION.SDK_INT >= 31) {
            arrayList.add(new C43351f0("mobile_sdk__sku", Build.SKU));
        }
        return arrayList;
    }
}
