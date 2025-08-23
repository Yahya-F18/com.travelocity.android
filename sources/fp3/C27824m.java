package fp3;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.internal.C19411c;
import com.google.firebase.remoteconfig.internal.C19412d;
import com.google.firebase.remoteconfig.internal.C19413e;
import ep3.InterfaceC25401c;
import ho3.InterfaceC32558g;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: ConfigRealtimeHandler.java */
/* renamed from: fp3.m */
/* loaded from: classes10.dex */
public class C27824m {

    /* renamed from: a */
    public final Set<InterfaceC25401c> f103006a;

    /* renamed from: b */
    public final C19412d f103007b;

    /* renamed from: c */
    public final C19411c f103008c;

    /* renamed from: d */
    public final FirebaseApp f103009d;

    /* renamed from: e */
    public final InterfaceC32558g f103010e;

    /* renamed from: f */
    public final C27816e f103011f;

    /* renamed from: g */
    public final Context f103012g;

    /* renamed from: h */
    public final String f103013h;

    /* renamed from: i */
    public final C19413e f103014i;

    /* renamed from: j */
    public final ScheduledExecutorService f103015j;

    public C27824m(FirebaseApp firebaseApp, InterfaceC32558g interfaceC32558g, C19411c c19411c, C27816e c27816e, Context context, String str, C19413e c19413e, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f103006a = linkedHashSet;
        this.f103007b = new C19412d(firebaseApp, interfaceC32558g, c19411c, c27816e, context, str, linkedHashSet, c19413e, scheduledExecutorService);
        this.f103009d = firebaseApp;
        this.f103008c = c19411c;
        this.f103010e = interfaceC32558g;
        this.f103011f = c27816e;
        this.f103012g = context;
        this.f103013h = str;
        this.f103014i = c19413e;
        this.f103015j = scheduledExecutorService;
    }

    /* renamed from: a */
    public final synchronized void m82932a() {
        if (!this.f103006a.isEmpty()) {
            this.f103007b.m53806A();
        }
    }

    /* renamed from: b */
    public synchronized void m82933b(boolean z14) {
        this.f103007b.m53826x(z14);
        if (!z14) {
            m82932a();
        }
    }
}
