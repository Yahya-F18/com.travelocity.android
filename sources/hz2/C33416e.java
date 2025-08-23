package hz2;

import android.content.Context;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import oz2.C59118b;
import oz2.InterfaceC59117a;
import oz2.InterfaceC59120d;
import pj0.InterfaceC60322c;
import pz2.C61716c;
import pz2.C61721h;
import qj0.C62470c;
import rj0.InterfaceC65490a;
import rz2.C66903q;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.C74572d;
import tz2.C74573e;
import tz2.C74576h;
import tz2.C74578j;
import tz2.C74579k;
import tz2.C74580l;
import tz2.C74581m;
import tz2.C74585q;
import tz2.InterfaceC74570b;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74582n;
import tz2.InterfaceC74584p;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import vj0.C77833b;
import vj0.InterfaceC77835d;
import xz2.C84420b;
import xz2.InterfaceC84421c;

/* compiled from: SharedUI.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J£\u0001\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0%H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0010H\u0007¢\u0006\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010,R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0011\u0010\u0019\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u0010\u001d\u001a\u00020\u001c8FX\u0087\u0004¢\u0006\f\u0012\u0004\b6\u0010\u0003\u001a\u0004\b4\u00105R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010>\u001a\u00020;8F¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, m122960d2 = {"Lhz2/e;", "", "<init>", "()V", "Ltz2/c;", "clientInfoProvider", "Lxz2/c;", "signalProvider", "Lvj0/d;", "egSignalProvider", "Lrj0/a;", "egExperimentProvider", "Ltz2/o;", "experimentProvider", "Ltz2/g;", "contextInputProvider", "Ltz2/p;", "httpClientProvider", "Ltz2/n;", "experienceApiProvider", "Ltz2/w;", "trackingProvider", "Lpj0/c;", "analyticsProvider", "Ltz2/u;", "telemetryProvider", "Ltz2/b;", "apolloInterceptorsProvider", "Ltj0/a0;", "performanceTrackerProvider", "Ltj0/c0;", "performanceTrackableProvider", "Landroid/content/Context;", "applicationContext", "", "k", "(Ltz2/c;Lxz2/c;Lvj0/d;Lrj0/a;Ltz2/o;Ltz2/g;Ltz2/p;Ltz2/n;Ltz2/w;Lpj0/c;Ltz2/u;Ltz2/b;Ltj0/a0;Ltj0/c0;Landroid/content/Context;)V", "Lkotlin/Function0;", "content", "b", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "g", "()Ltz2/p;", "Loz2/d;", "Loz2/d;", "sharedUIComponent", PhoneLaunchActivity.TAG, "()Lvj0/d;", "i", "()Ltz2/u;", "j", "()Ltz2/w;", "h", "()Ltj0/a0;", "getPerformanceTrackerProvider$annotations", "Lla/c;", "d", "()Lla/c;", "apolloClient", "Loz2/a$a;", "e", "()Loz2/a$a;", "commonVMComponent", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hz2.e */
/* loaded from: classes2.dex */
public final class C33416e {

    /* renamed from: b, reason: from kotlin metadata */
    public static InterfaceC59120d sharedUIComponent;

    /* renamed from: a */
    @NotNull
    public static final C33416e f126056a = new C33416e();

    /* renamed from: c */
    public static final int f126058c = 8;

    /* renamed from: c */
    public static final Unit m99018c(C33416e c33416e, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c33416e.m99020b(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static /* synthetic */ void m99019l(C33416e c33416e, InterfaceC74571c interfaceC74571c, InterfaceC84421c interfaceC84421c, InterfaceC77835d interfaceC77835d, InterfaceC65490a interfaceC65490a, AbstractC74583o abstractC74583o, InterfaceC74575g interfaceC74575g, InterfaceC74584p interfaceC74584p, InterfaceC74582n interfaceC74582n, InterfaceC74591w interfaceC74591w, InterfaceC60322c interfaceC60322c, InterfaceC74589u interfaceC74589u, InterfaceC74570b interfaceC74570b, InterfaceC72636a0 interfaceC72636a0, InterfaceC72640c0 interfaceC72640c0, Context context, int i14, Object obj) {
        int i15 = 1;
        c33416e.m99028k((i14 & 1) != 0 ? new C74576h(null, null, 3, null) : interfaceC74571c, (i14 & 2) != 0 ? new C84420b(null, i15, 0 == true ? 1 : 0) : interfaceC84421c, (i14 & 4) != 0 ? new C77833b(0 == true ? 1 : 0, i15, 0 == true ? 1 : 0) : interfaceC77835d, (i14 & 8) != 0 ? C61721h.f245434a : interfaceC65490a, (i14 & 16) != 0 ? new C61716c(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : abstractC74583o, interfaceC74575g, (i14 & 64) != 0 ? null : interfaceC74584p, interfaceC74582n, (i14 & 256) != 0 ? null : interfaceC74591w, (i14 & 512) != 0 ? null : interfaceC60322c, (i14 & 1024) != 0 ? new C74572d() : interfaceC74589u, (i14 & 2048) != 0 ? new C74579k() : interfaceC74570b, (i14 & 4096) != 0 ? new C74581m() : interfaceC72636a0, (i14 & Segment.SIZE) != 0 ? new C74580l() : interfaceC72640c0, context);
    }

    /* renamed from: b */
    public final void m99020b(@NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-97051991);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-97051991, i15, -1, "com.eg.shareduicore.SharedUI.SharedUICompositionLocalProvider (SharedUI.kt:261)");
            }
            AbstractC53500u1<InterfaceC74571c> abstractC53500u1M209710I = C66903q.m209710I();
            InterfaceC59120d interfaceC59120d = sharedUIComponent;
            InterfaceC59120d interfaceC59120d2 = null;
            if (interfaceC59120d == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d = null;
            }
            C53504v1<InterfaceC74571c> c53504v1M167645d = abstractC53500u1M209710I.m167645d(interfaceC59120d.mo184996f());
            AbstractC53500u1<InterfaceC84421c> abstractC53500u1M209720S = C66903q.m209720S();
            InterfaceC59120d interfaceC59120d3 = sharedUIComponent;
            if (interfaceC59120d3 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d3 = null;
            }
            C53504v1<InterfaceC84421c> c53504v1M167645d2 = abstractC53500u1M209720S.m167645d(interfaceC59120d3.mo184995e());
            AbstractC53500u1<InterfaceC77835d> abstractC53500u1M209713L = C66903q.m209713L();
            InterfaceC59120d interfaceC59120d4 = sharedUIComponent;
            if (interfaceC59120d4 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d4 = null;
            }
            C53504v1<InterfaceC77835d> c53504v1M167645d3 = abstractC53500u1M209713L.m167645d(interfaceC59120d4.mo184994d());
            AbstractC53500u1<InterfaceC65490a> abstractC53500u1M194593c = C62470c.m194593c();
            InterfaceC59120d interfaceC59120d5 = sharedUIComponent;
            if (interfaceC59120d5 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d5 = null;
            }
            C53504v1<InterfaceC65490a> c53504v1M167645d4 = abstractC53500u1M194593c.m167645d(interfaceC59120d5.mo184992b());
            AbstractC53500u1<AbstractC74583o> abstractC53500u1M209714M = C66903q.m209714M();
            InterfaceC59120d interfaceC59120d6 = sharedUIComponent;
            if (interfaceC59120d6 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d6 = null;
            }
            C53504v1<AbstractC74583o> c53504v1M167645d5 = abstractC53500u1M209714M.m167645d(interfaceC59120d6.mo185001k());
            AbstractC53500u1<InterfaceC74575g> abstractC53500u1M209712K = C66903q.m209712K();
            InterfaceC59120d interfaceC59120d7 = sharedUIComponent;
            if (interfaceC59120d7 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d7 = null;
            }
            C53504v1<InterfaceC74575g> c53504v1M167645d6 = abstractC53500u1M209712K.m167645d(interfaceC59120d7.contextInputProvider());
            AbstractC53500u1<InterfaceC59117a.a> abstractC53500u1M209711J = C66903q.m209711J();
            InterfaceC59120d interfaceC59120d8 = sharedUIComponent;
            if (interfaceC59120d8 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d8 = null;
            }
            C53504v1<InterfaceC59117a.a> c53504v1M167645d7 = abstractC53500u1M209711J.m167645d(interfaceC59120d8.mo185002l());
            AbstractC53500u1<InterfaceC74591w> abstractC53500u1M209722U = C66903q.m209722U();
            InterfaceC59120d interfaceC59120d9 = sharedUIComponent;
            if (interfaceC59120d9 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d9 = null;
            }
            C53504v1<InterfaceC74591w> c53504v1M167645d8 = abstractC53500u1M209722U.m167645d(interfaceC59120d9.mo184998h());
            AbstractC53500u1<InterfaceC74589u> abstractC53500u1M209721T = C66903q.m209721T();
            InterfaceC59120d interfaceC59120d10 = sharedUIComponent;
            if (interfaceC59120d10 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d10 = null;
            }
            C53504v1<InterfaceC74589u> c53504v1M167645d9 = abstractC53500u1M209721T.m167645d(interfaceC59120d10.mo184999i());
            AbstractC53500u1<InterfaceC74584p> abstractC53500u1M209715N = C66903q.m209715N();
            InterfaceC59120d interfaceC59120d11 = sharedUIComponent;
            if (interfaceC59120d11 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d11 = null;
            }
            C53504v1<InterfaceC74584p> c53504v1M167645d10 = abstractC53500u1M209715N.m167645d(interfaceC59120d11.mo185000j());
            AbstractC53500u1<C43325c> abstractC53500u1M209709H = C66903q.m209709H();
            InterfaceC59120d interfaceC59120d12 = sharedUIComponent;
            if (interfaceC59120d12 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d12 = null;
            }
            C53504v1<C43325c> c53504v1M167645d11 = abstractC53500u1M209709H.m167645d(interfaceC59120d12.mo184997g());
            AbstractC53500u1<InterfaceC72636a0> abstractC53500u1M209719R = C66903q.m209719R();
            InterfaceC59120d interfaceC59120d13 = sharedUIComponent;
            if (interfaceC59120d13 == null) {
                Intrinsics.m123828w("sharedUIComponent");
                interfaceC59120d13 = null;
            }
            C53504v1<InterfaceC72636a0> c53504v1M167645d12 = abstractC53500u1M209719R.m167645d(interfaceC59120d13.mo184993c());
            AbstractC53500u1<InterfaceC72640c0> abstractC53500u1M209718Q = C66903q.m209718Q();
            InterfaceC59120d interfaceC59120d14 = sharedUIComponent;
            if (interfaceC59120d14 == null) {
                Intrinsics.m123828w("sharedUIComponent");
            } else {
                interfaceC59120d2 = interfaceC59120d14;
            }
            C53482q.m167586b(new C53504v1[]{c53504v1M167645d, c53504v1M167645d2, c53504v1M167645d3, c53504v1M167645d4, c53504v1M167645d5, c53504v1M167645d6, c53504v1M167645d7, c53504v1M167645d8, c53504v1M167645d9, c53504v1M167645d10, c53504v1M167645d11, c53504v1M167645d12, abstractC53500u1M209718Q.m167645d(interfaceC59120d2.mo184991a())}, content, interfaceC3048aMo12172C, ((i15 << 3) & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hz2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33416e.m99018c(this.f126053d, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    /* renamed from: d */
    public final C43325c m99021d() {
        InterfaceC59120d interfaceC59120d = sharedUIComponent;
        if (interfaceC59120d == null) {
            Intrinsics.m123828w("sharedUIComponent");
            interfaceC59120d = null;
        }
        return interfaceC59120d.mo184997g();
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC59117a.a m99022e() {
        InterfaceC59120d interfaceC59120d = sharedUIComponent;
        if (interfaceC59120d == null) {
            Intrinsics.m123828w("sharedUIComponent");
            interfaceC59120d = null;
        }
        return interfaceC59120d.mo185002l();
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC77835d m99023f() {
        InterfaceC59120d interfaceC59120d = sharedUIComponent;
        if (interfaceC59120d == null) {
            Intrinsics.m123828w("sharedUIComponent");
            interfaceC59120d = null;
        }
        return interfaceC59120d.mo184994d();
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC74584p m99024g() {
        InterfaceC59120d interfaceC59120d = sharedUIComponent;
        if (interfaceC59120d == null) {
            Intrinsics.m123828w("sharedUIComponent");
            interfaceC59120d = null;
        }
        return interfaceC59120d.mo185000j();
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC72636a0 m99025h() {
        InterfaceC59120d interfaceC59120d = sharedUIComponent;
        if (interfaceC59120d == null) {
            Intrinsics.m123828w("sharedUIComponent");
            interfaceC59120d = null;
        }
        return interfaceC59120d.mo184993c();
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC74589u m99026i() {
        InterfaceC59120d interfaceC59120d = sharedUIComponent;
        if (interfaceC59120d == null) {
            Intrinsics.m123828w("sharedUIComponent");
            interfaceC59120d = null;
        }
        return interfaceC59120d.mo184999i();
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC74591w m99027j() {
        InterfaceC59120d interfaceC59120d = sharedUIComponent;
        if (interfaceC59120d == null) {
            Intrinsics.m123828w("sharedUIComponent");
            interfaceC59120d = null;
        }
        return interfaceC59120d.mo184998h();
    }

    /* renamed from: k */
    public final void m99028k(@NotNull InterfaceC74571c clientInfoProvider, @NotNull InterfaceC84421c signalProvider, @NotNull InterfaceC77835d egSignalProvider, @NotNull InterfaceC65490a egExperimentProvider, @NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC74575g contextInputProvider, InterfaceC74584p httpClientProvider, @NotNull InterfaceC74582n experienceApiProvider, InterfaceC74591w trackingProvider, InterfaceC60322c analyticsProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull InterfaceC74570b apolloInterceptorsProvider, @NotNull InterfaceC72636a0 performanceTrackerProvider, @NotNull InterfaceC72640c0 performanceTrackableProvider, @NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(egExperimentProvider, "egExperimentProvider");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(apolloInterceptorsProvider, "apolloInterceptorsProvider");
        Intrinsics.checkNotNullParameter(performanceTrackerProvider, "performanceTrackerProvider");
        Intrinsics.checkNotNullParameter(performanceTrackableProvider, "performanceTrackableProvider");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        sharedUIComponent = C59118b.m184984a().mo184986a(clientInfoProvider, signalProvider, egSignalProvider, experimentProvider, egExperimentProvider, contextInputProvider, httpClientProvider == null ? new C74578j(contextInputProvider.contextInput().m158959c(), contextInputProvider.contextInput().m158964h()) : httpClientProvider, experienceApiProvider, trackingProvider == null ? new C74573e() : trackingProvider, analyticsProvider == null ? new C74585q() : analyticsProvider, telemetryProvider, apolloInterceptorsProvider, performanceTrackerProvider, performanceTrackableProvider, applicationContext);
    }
}
