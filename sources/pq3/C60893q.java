package pq3;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;

/* renamed from: pq3.q */
/* loaded from: classes11.dex */
public class C60893q implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "993686";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        String string;
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
            string = null;
        }
        c60886j.f242406a.put("AMID", string);
        c60886j.f242406a.put("SIM", Build.PRODUCT.contains("sdk") ? "1" : "0");
    }
}
