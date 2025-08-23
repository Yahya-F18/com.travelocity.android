package ep3;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import bn3.C6755b;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.AbtException;
import com.google.firebase.remoteconfig.internal.C19410b;
import com.google.firebase.remoteconfig.internal.C19411c;
import com.google.firebase.remoteconfig.internal.C19413e;
import fp3.C27816e;
import fp3.C27823l;
import fp3.C27824m;
import gp3.C30552e;
import ho3.InterfaceC32558g;
import in3.C35060y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FirebaseRemoteConfig.java */
/* renamed from: ep3.h */
/* loaded from: classes10.dex */
public class C25406h {

    /* renamed from: n */
    public static final byte[] f91579n = new byte[0];

    /* renamed from: a */
    public final Context f91580a;

    /* renamed from: b */
    public final FirebaseApp f91581b;

    /* renamed from: c */
    public final C6755b f91582c;

    /* renamed from: d */
    public final Executor f91583d;

    /* renamed from: e */
    public final C27816e f91584e;

    /* renamed from: f */
    public final C27816e f91585f;

    /* renamed from: g */
    public final C27816e f91586g;

    /* renamed from: h */
    public final C19411c f91587h;

    /* renamed from: i */
    public final C27823l f91588i;

    /* renamed from: j */
    public final C19413e f91589j;

    /* renamed from: k */
    public final InterfaceC32558g f91590k;

    /* renamed from: l */
    public final C27824m f91591l;

    /* renamed from: m */
    public final C30552e f91592m;

    public C25406h(Context context, FirebaseApp firebaseApp, InterfaceC32558g interfaceC32558g, C6755b c6755b, Executor executor, C27816e c27816e, C27816e c27816e2, C27816e c27816e3, C19411c c19411c, C27823l c27823l, C19413e c19413e, C27824m c27824m, C30552e c30552e) {
        this.f91580a = context;
        this.f91581b = firebaseApp;
        this.f91590k = interfaceC32558g;
        this.f91582c = c6755b;
        this.f91583d = executor;
        this.f91584e = c27816e;
        this.f91585f = c27816e2;
        this.f91586g = c27816e3;
        this.f91587h = c19411c;
        this.f91588i = c27823l;
        this.f91589j = c19413e;
        this.f91591l = c27824m;
        this.f91592m = c30552e;
    }

    /* renamed from: d */
    public static /* synthetic */ Task m75330d(final C25406h c25406h, Task task, Task task2, Task task3) {
        c25406h.getClass();
        if (!task.isSuccessful() || task.getResult() == null) {
            return Tasks.forResult(Boolean.FALSE);
        }
        C19410b c19410b = (C19410b) task.getResult();
        return (!task2.isSuccessful() || m75331k(c19410b, (C19410b) task2.getResult())) ? c25406h.f91585f.m82919i(c19410b).continueWith(c25406h.f91583d, new Continuation() { // from class: ep3.g
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task4) {
                return Boolean.valueOf(this.f91578a.m75339l(task4));
            }
        }) : Tasks.forResult(Boolean.FALSE);
    }

    /* renamed from: k */
    public static boolean m75331k(C19410b c19410b, C19410b c19410b2) {
        return c19410b2 == null || !c19410b.m53758h().equals(c19410b2.m53758h());
    }

    /* renamed from: o */
    public static List<Map<String, String>> m75332o(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i14);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: e */
    public Task<Boolean> m75333e() {
        final Task<C19410b> taskM82916e = this.f91584e.m82916e();
        final Task<C19410b> taskM82916e2 = this.f91585f.m82916e();
        return Tasks.whenAllComplete((Task<?>[]) new Task[]{taskM82916e, taskM82916e2}).continueWithTask(this.f91583d, new Continuation() { // from class: ep3.e
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return C25406h.m75330d(this.f91575a, taskM82916e, taskM82916e2, task);
            }
        });
    }

    @NonNull
    /* renamed from: f */
    public Task<Void> m75334f() {
        return this.f91587h.m53777i().onSuccessTask(C35060y.m104727a(), new SuccessContinuation() { // from class: ep3.f
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(null);
            }
        });
    }

    @NonNull
    /* renamed from: g */
    public Task<Boolean> m75335g() {
        return m75334f().onSuccessTask(this.f91583d, new SuccessContinuation() { // from class: ep3.d
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f91574a.m75333e();
            }
        });
    }

    @NonNull
    /* renamed from: h */
    public Map<String, InterfaceC25409k> m75336h() {
        return this.f91588i.m82930d();
    }

    @NonNull
    /* renamed from: i */
    public InterfaceC25407i m75337i() {
        return this.f91589j.m53834d();
    }

    /* renamed from: j */
    public C30552e m75338j() {
        return this.f91592m;
    }

    /* renamed from: l */
    public final boolean m75339l(Task<C19410b> task) {
        if (!task.isSuccessful()) {
            return false;
        }
        this.f91584e.m82915d();
        C19410b result = task.getResult();
        if (result == null) {
            Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            return true;
        }
        m75342p(result.m53755e());
        this.f91592m.m91185d(result);
        return true;
    }

    /* renamed from: m */
    public void m75340m(boolean z14) {
        this.f91591l.m82933b(z14);
    }

    /* renamed from: n */
    public void m75341n() {
        this.f91585f.m82916e();
        this.f91586g.m82916e();
        this.f91584e.m82916e();
    }

    /* renamed from: p */
    public void m75342p(@NonNull JSONArray jSONArray) {
        if (this.f91582c == null) {
            return;
        }
        try {
            this.f91582c.m29173m(m75332o(jSONArray));
        } catch (AbtException e14) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e14);
        } catch (JSONException e15) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e15);
        }
    }
}
