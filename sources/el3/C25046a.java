package el3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.C19208p;
import dl3.C22394a;
import dl3.C22396b;
import dl3.C22398c;
import dl3.C22400d;
import dl3.C22402e;
import dl3.C22404f;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: el3.a */
/* loaded from: classes10.dex */
public class C25046a {

    /* renamed from: a */
    public final C22404f f90021a;

    public C25046a(@NonNull Context context) {
        this.f90021a = C22404f.m65547a(context);
    }

    @NonNull
    /* renamed from: a */
    public Task<Void> m74404a(@NonNull C22394a c22394a) {
        return this.f90021a.m65550b(c22394a).onSuccessTask(C19208p.m52277a(), new SuccessContinuation() { // from class: el3.b
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(null);
            }
        });
    }

    @NonNull
    /* renamed from: b */
    public Task<Void> m74405b() {
        C22394a.a aVar = new C22394a.a();
        aVar.m65529a(2);
        return m74404a(aVar.m65530b());
    }

    @NonNull
    /* renamed from: c */
    public Task<Void> m74406c() {
        C22394a.a aVar = new C22394a.a();
        aVar.m65529a(1);
        return m74404a(aVar.m65530b());
    }

    @NonNull
    /* renamed from: d */
    public Task<Void> m74407d() {
        C22394a.a aVar = new C22394a.a();
        aVar.m65529a(8);
        return m74404a(aVar.m65530b());
    }

    @NonNull
    /* renamed from: e */
    public Task<Boolean> m74408e() {
        return this.f90021a.m65551c().onSuccessTask(C19208p.m52277a(), new SuccessContinuation() { // from class: el3.e
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult((Boolean) obj);
            }
        });
    }

    @NonNull
    /* renamed from: f */
    public Task<Void> m74409f(@NonNull C22396b c22396b) {
        return this.f90021a.m65552d(c22396b.m65531a()).onSuccessTask(C19208p.m52277a(), new SuccessContinuation() { // from class: el3.c
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(null);
            }
        });
    }

    @NonNull
    /* renamed from: g */
    public Task<Void> m74410g(@NonNull C22398c c22398c) {
        return this.f90021a.m65552d(c22398c.m65535a()).onSuccessTask(C19208p.m52277a(), new SuccessContinuation() { // from class: el3.g
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(null);
            }
        });
    }

    @NonNull
    /* renamed from: h */
    public Task<Void> m74411h(@NonNull C22402e c22402e) {
        return this.f90021a.m65552d(c22402e.m65543a()).onSuccessTask(C19208p.m52277a(), new SuccessContinuation() { // from class: el3.d
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(null);
            }
        });
    }

    @NonNull
    /* renamed from: i */
    public Task<Void> m74412i(@NonNull C22400d c22400d) {
        return this.f90021a.m65553e(c22400d).onSuccessTask(C19208p.m52277a(), new SuccessContinuation() { // from class: el3.f
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(null);
            }
        });
    }
}
