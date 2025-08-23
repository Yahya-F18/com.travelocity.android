package gp3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.C19410b;
import fp3.C27816e;
import ip3.AbstractC35306e;
import ip3.InterfaceC35307f;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* compiled from: RolloutsStateSubscriptionsHandler.java */
/* renamed from: gp3.e */
/* loaded from: classes10.dex */
public class C30552e {

    /* renamed from: a */
    public C27816e f114078a;

    /* renamed from: b */
    public C30548a f114079b;

    /* renamed from: c */
    public Executor f114080c;

    /* renamed from: d */
    public Set<InterfaceC35307f> f114081d = Collections.newSetFromMap(new ConcurrentHashMap());

    public C30552e(@NonNull C27816e c27816e, @NonNull C30548a c30548a, @NonNull Executor executor) {
        this.f114078a = c27816e;
        this.f114079b = c30548a;
        this.f114080c = executor;
    }

    /* renamed from: a */
    public static /* synthetic */ void m91182a(C30552e c30552e, Task task, final InterfaceC35307f interfaceC35307f, C19410b c19410b) throws JSONException {
        c30552e.getClass();
        try {
            C19410b c19410b2 = (C19410b) task.getResult();
            if (c19410b2 != null) {
                final AbstractC35306e abstractC35306eM91180b = c30552e.f114079b.m91180b(c19410b2);
                c30552e.f114080c.execute(new Runnable() { // from class: gp3.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC35307f.mo105558a(abstractC35306eM91180b);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e14) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e14);
        }
    }

    /* renamed from: d */
    public void m91185d(@NonNull C19410b c19410b) {
        try {
            final AbstractC35306e abstractC35306eM91180b = this.f114079b.m91180b(c19410b);
            for (final InterfaceC35307f interfaceC35307f : this.f114081d) {
                this.f114080c.execute(new Runnable() { // from class: gp3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC35307f.mo105558a(abstractC35306eM91180b);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e14) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e14);
        }
    }

    /* renamed from: e */
    public void m91186e(@NonNull final InterfaceC35307f interfaceC35307f) {
        this.f114081d.add(interfaceC35307f);
        final Task<C19410b> taskM82916e = this.f114078a.m82916e();
        taskM82916e.addOnSuccessListener(this.f114080c, new OnSuccessListener() { // from class: gp3.c
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) throws JSONException {
                C30552e.m91182a(this.f114073a, taskM82916e, interfaceC35307f, (C19410b) obj);
            }
        });
    }
}
