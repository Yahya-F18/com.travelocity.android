package jn3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.measurement.AppMeasurement;
import en3.InterfaceC25292a;
import go3.InterfaceC30522a;
import go3.InterfaceC30523b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kn3.C40948g;
import ln3.C44431c;
import ln3.C44432d;
import ln3.C44433e;
import ln3.C44434f;
import ln3.InterfaceC44429a;
import mn3.C52641c;
import mn3.InterfaceC52639a;
import mn3.InterfaceC52640b;

/* compiled from: AnalyticsDeferredProxy.java */
/* renamed from: jn3.d */
/* loaded from: classes10.dex */
public class C37333d {

    /* renamed from: a */
    public final InterfaceC30522a<InterfaceC25292a> f143364a;

    /* renamed from: b */
    public volatile InterfaceC44429a f143365b;

    /* renamed from: c */
    public volatile InterfaceC52640b f143366c;

    /* renamed from: d */
    public final List<InterfaceC52639a> f143367d;

    public C37333d(InterfaceC30522a<InterfaceC25292a> interfaceC30522a) {
        this(interfaceC30522a, new C52641c(), new C44434f());
    }

    /* renamed from: a */
    public static /* synthetic */ void m111578a(C37333d c37333d, InterfaceC30523b interfaceC30523b) {
        c37333d.getClass();
        C40948g.m122788f().m122790b("AnalyticsConnector now available.");
        InterfaceC25292a interfaceC25292a = (InterfaceC25292a) interfaceC30523b.get();
        C44433e c44433e = new C44433e(interfaceC25292a);
        C37334e c37334e = new C37334e();
        if (m111581g(interfaceC25292a, c37334e) == null) {
            C40948g.m122788f().m122798k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        C40948g.m122788f().m122790b("Registered Firebase Analytics listener.");
        C44432d c44432d = new C44432d();
        C44431c c44431c = new C44431c(c44433e, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, TimeUnit.MILLISECONDS);
        synchronized (c37333d) {
            try {
                Iterator<InterfaceC52639a> it = c37333d.f143367d.iterator();
                while (it.hasNext()) {
                    c44432d.mo111577a(it.next());
                }
                c37334e.m111587d(c44432d);
                c37334e.m111588e(c44431c);
                c37333d.f143366c = c44432d;
                c37333d.f143365b = c44431c;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m111580c(C37333d c37333d, InterfaceC52639a interfaceC52639a) {
        synchronized (c37333d) {
            try {
                if (c37333d.f143366c instanceof C52641c) {
                    c37333d.f143367d.add(interfaceC52639a);
                }
                c37333d.f143366c.mo111577a(interfaceC52639a);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public static InterfaceC25292a.a m111581g(@NonNull InterfaceC25292a interfaceC25292a, @NonNull C37334e c37334e) {
        InterfaceC25292a.a aVarMo75064f = interfaceC25292a.mo75064f("clx", c37334e);
        if (aVarMo75064f != null) {
            return aVarMo75064f;
        }
        C40948g.m122788f().m122790b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        InterfaceC25292a.a aVarMo75064f2 = interfaceC25292a.mo75064f(AppMeasurement.CRASH_ORIGIN, c37334e);
        if (aVarMo75064f2 != null) {
            C40948g.m122788f().m122798k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return aVarMo75064f2;
    }

    /* renamed from: d */
    public InterfaceC44429a m111582d() {
        return new InterfaceC44429a() { // from class: jn3.b
            @Override // ln3.InterfaceC44429a
            public final void logEvent(String str, Bundle bundle) {
                this.f143362a.f143365b.logEvent(str, bundle);
            }
        };
    }

    /* renamed from: e */
    public InterfaceC52640b m111583e() {
        return new InterfaceC52640b() { // from class: jn3.a
            @Override // mn3.InterfaceC52640b
            /* renamed from: a */
            public final void mo111577a(InterfaceC52639a interfaceC52639a) {
                C37333d.m111580c(this.f143361a, interfaceC52639a);
            }
        };
    }

    /* renamed from: f */
    public final void m111584f() {
        this.f143364a.mo91078a(new InterfaceC30522a.a() { // from class: jn3.c
            @Override // go3.InterfaceC30522a.a
            /* renamed from: a */
            public final void mo91079a(InterfaceC30523b interfaceC30523b) {
                C37333d.m111578a(this.f143363a, interfaceC30523b);
            }
        });
    }

    public C37333d(InterfaceC30522a<InterfaceC25292a> interfaceC30522a, @NonNull InterfaceC52640b interfaceC52640b, @NonNull InterfaceC44429a interfaceC44429a) {
        this.f143364a = interfaceC30522a;
        this.f143366c = interfaceC52640b;
        this.f143367d = new ArrayList();
        this.f143365b = interfaceC44429a;
        m111584f();
    }
}
