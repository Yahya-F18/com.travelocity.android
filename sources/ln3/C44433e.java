package ln3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import en3.InterfaceC25292a;

/* compiled from: CrashlyticsOriginAnalyticsEventLogger.java */
/* renamed from: ln3.e */
/* loaded from: classes10.dex */
public class C44433e implements InterfaceC44429a {

    /* renamed from: a */
    @NonNull
    public final InterfaceC25292a f178343a;

    public C44433e(@NonNull InterfaceC25292a interfaceC25292a) {
        this.f178343a = interfaceC25292a;
    }

    @Override // ln3.InterfaceC44429a
    public void logEvent(@NonNull String str, Bundle bundle) {
        this.f178343a.mo75059a("clx", str, bundle);
    }
}
