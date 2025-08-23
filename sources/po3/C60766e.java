package po3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import ap3.C5067k;
import bp3.C6843f;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Timer;
import ep3.C25413o;
import go3.InterfaceC30523b;
import ho3.InterfaceC32558g;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mk3.InterfaceC52417j;
import ro3.C65782a;
import uo3.C76121a;
import uo3.C76122b;
import vo3.C78151g;

/* compiled from: FirebasePerformance.java */
/* renamed from: po3.e */
/* loaded from: classes10.dex */
public class C60766e {

    /* renamed from: i */
    public static final C76121a f241735i = C76121a.m238306e();

    /* renamed from: a */
    public final Map<String, String> f241736a = new ConcurrentHashMap();

    /* renamed from: b */
    public final C65782a f241737b;

    /* renamed from: c */
    public final C6843f f241738c;

    /* renamed from: d */
    public Boolean f241739d;

    /* renamed from: e */
    public final FirebaseApp f241740e;

    /* renamed from: f */
    public final InterfaceC30523b<C25413o> f241741f;

    /* renamed from: g */
    public final InterfaceC32558g f241742g;

    /* renamed from: h */
    public final InterfaceC30523b<InterfaceC52417j> f241743h;

    public C60766e(FirebaseApp firebaseApp, InterfaceC30523b<C25413o> interfaceC30523b, InterfaceC32558g interfaceC32558g, InterfaceC30523b<InterfaceC52417j> interfaceC30523b2, RemoteConfigManager remoteConfigManager, C65782a c65782a, SessionManager sessionManager) {
        this.f241739d = null;
        this.f241740e = firebaseApp;
        this.f241741f = interfaceC30523b;
        this.f241742g = interfaceC32558g;
        this.f241743h = interfaceC30523b2;
        if (firebaseApp == null) {
            this.f241739d = Boolean.FALSE;
            this.f241737b = c65782a;
            this.f241738c = new C6843f(new Bundle());
            return;
        }
        C5067k.m23968k().m23982r(firebaseApp, interfaceC32558g, interfaceC30523b2);
        Context contextM53256k = firebaseApp.m53256k();
        C6843f c6843fM189710a = m189710a(contextM53256k);
        this.f241738c = c6843fM189710a;
        remoteConfigManager.setFirebaseRemoteConfigProvider(interfaceC30523b);
        this.f241737b = c65782a;
        c65782a.m206481P(c6843fM189710a);
        c65782a.m206480O(contextM53256k);
        sessionManager.setApplicationContext(contextM53256k);
        this.f241739d = c65782a.m206490j();
        C76121a c76121a = f241735i;
        if (c76121a.m238313h() && m189714d()) {
            c76121a.m238311f(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", C76122b.m238318b(firebaseApp.m53258o().m53353e(), contextM53256k.getPackageName())));
        }
    }

    /* renamed from: a */
    public static C6843f m189710a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e14) {
            Log.d("isEnabled", "No perf enable meta data found " + e14.getMessage());
            bundle = null;
        }
        return bundle != null ? new C6843f(bundle) : new C6843f();
    }

    @NonNull
    /* renamed from: c */
    public static C60766e m189711c() {
        return (C60766e) FirebaseApp.m53247m().m53255j(C60766e.class);
    }

    @NonNull
    /* renamed from: g */
    public static Trace m189712g(@NonNull String str) {
        Trace traceM53667c = Trace.m53667c(str);
        traceM53667c.start();
        return traceM53667c;
    }

    @NonNull
    /* renamed from: b */
    public Map<String, String> m189713b() {
        return new HashMap(this.f241736a);
    }

    /* renamed from: d */
    public boolean m189714d() {
        Boolean bool = this.f241739d;
        return bool != null ? bool.booleanValue() : FirebaseApp.m53247m().m53261u();
    }

    @NonNull
    /* renamed from: e */
    public C78151g m189715e(@NonNull String str, @NonNull String str2) {
        return new C78151g(str, str2, C5067k.m23968k(), new Timer());
    }

    @NonNull
    /* renamed from: f */
    public Trace m189716f(@NonNull String str) {
        return Trace.m53667c(str);
    }
}
