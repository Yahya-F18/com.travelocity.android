package p315ia;

import android.util.Log;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.InterfaceC8622i0;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LogcatLogger.java */
/* renamed from: ia.c */
/* loaded from: classes12.dex */
public class C33939c implements InterfaceC8622i0 {

    /* renamed from: a */
    public static final Set<String> f128734a = new HashSet();

    @Override // com.airbnb.lottie.InterfaceC8622i0
    /* renamed from: a */
    public void mo34870a(String str) {
        mo34871b(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC8622i0
    /* renamed from: b */
    public void mo34871b(String str, Throwable th4) {
        Set<String> set = f128734a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th4);
        set.add(str);
    }

    /* renamed from: c */
    public void m100963c(String str, Throwable th4) {
        if (C8608c.f43606a) {
            Log.d("LOTTIE", str, th4);
        }
    }

    @Override // com.airbnb.lottie.InterfaceC8622i0
    public void debug(String str) {
        m100963c(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC8622i0
    public void error(String str, Throwable th4) {
        if (C8608c.f43606a) {
            Log.d("LOTTIE", str, th4);
        }
    }
}
