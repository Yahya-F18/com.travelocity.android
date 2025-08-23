package pq3;

import android.app.ActivityManager;
import android.content.Context;
import android.os.UserManager;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;

/* renamed from: pq3.u */
/* loaded from: classes11.dex */
public class C60897u implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "65dcaa";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        if (((UserManager) context.getSystemService(RewardsTrackingProviderFactoryKt.USER)).isUserAGoat()) {
            c60886j.f242406a.put("AGOAT", "1");
        }
        if (ActivityManager.isUserAMonkey()) {
            c60886j.f242406a.put("AMONK", "1");
        }
    }
}
