package po3;

import android.content.Context;
import com.google.firebase.AbstractC19333m;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import java.util.concurrent.Executor;
import qo3.C62835a;
import ro3.C65782a;

/* compiled from: FirebasePerfEarly.java */
/* renamed from: po3.b */
/* loaded from: classes10.dex */
public class C60763b {
    public C60763b(FirebaseApp firebaseApp, AbstractC19333m abstractC19333m, Executor executor) {
        Context contextM53256k = firebaseApp.m53256k();
        C65782a.m206465g().m206480O(contextM53256k);
        C62835a c62835aM195689b = C62835a.m195689b();
        c62835aM195689b.m195697i(contextM53256k);
        c62835aM195689b.m195698j(new C60767f());
        if (abstractC19333m != null) {
            AppStartTrace appStartTraceM53649j = AppStartTrace.m53649j();
            appStartTraceM53649j.m53659t(contextM53256k);
            executor.execute(new AppStartTrace.RunnableC19400c(appStartTraceM53649j));
        }
        SessionManager.getInstance().initializeGaugeCollection();
    }
}
