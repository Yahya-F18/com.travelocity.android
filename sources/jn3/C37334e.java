package jn3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.expedia.cars.utils.Navigation;
import en3.InterfaceC25292a;
import java.util.Locale;
import kn3.C40948g;
import ln3.InterfaceC44430b;

/* compiled from: CrashlyticsAnalyticsListener.java */
/* renamed from: jn3.e */
/* loaded from: classes10.dex */
public class C37334e implements InterfaceC25292a.b {

    /* renamed from: a */
    public InterfaceC44430b f143368a;

    /* renamed from: b */
    public InterfaceC44430b f143369b;

    /* renamed from: b */
    public static void m111585b(InterfaceC44430b interfaceC44430b, @NonNull String str, @NonNull Bundle bundle) {
        if (interfaceC44430b == null) {
            return;
        }
        interfaceC44430b.mo139882b(str, bundle);
    }

    @Override // en3.InterfaceC25292a.b
    /* renamed from: a */
    public void mo75066a(int i14, Bundle bundle) {
        String string;
        C40948g.m122788f().m122796i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i14), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle(Navigation.CAR_SEARCH_PARAMS);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        m111586c(string, bundle2);
    }

    /* renamed from: c */
    public final void m111586c(@NonNull String str, @NonNull Bundle bundle) {
        m111585b("clx".equals(bundle.getString("_o")) ? this.f143368a : this.f143369b, str, bundle);
    }

    /* renamed from: d */
    public void m111587d(InterfaceC44430b interfaceC44430b) {
        this.f143369b = interfaceC44430b;
    }

    /* renamed from: e */
    public void m111588e(InterfaceC44430b interfaceC44430b) {
        this.f143368a = interfaceC44430b;
    }
}
