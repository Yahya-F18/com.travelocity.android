package p282h8;

import androidx.annotation.NonNull;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: WebSettingsAdapter.java */
/* renamed from: h8.k */
/* loaded from: classes12.dex */
public class C31508k {

    /* renamed from: a */
    public final WebSettingsBoundaryInterface f118096a;

    public C31508k(@NonNull WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f118096a = webSettingsBoundaryInterface;
    }

    /* renamed from: a */
    public void m93699a(boolean z14) {
        this.f118096a.setAlgorithmicDarkeningAllowed(z14);
    }

    /* renamed from: b */
    public void m93700b(int i14) {
        this.f118096a.setForceDark(i14);
    }
}
