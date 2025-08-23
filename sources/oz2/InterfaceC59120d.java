package oz2;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import pj0.InterfaceC60322c;
import rj0.InterfaceC65490a;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74570b;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74582n;
import tz2.InterfaceC74584p;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xz2.InterfaceC84421c;

/* compiled from: SharedUIComponent.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001:\u0001\u0015J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H&¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Loz2/d;", "", "Ltz2/c;", PhoneLaunchActivity.TAG, "()Ltz2/c;", "Lxz2/c;", "e", "()Lxz2/c;", "Lvj0/d;", "d", "()Lvj0/d;", "Ltj0/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltj0/a0;", "Ltz2/o;", "k", "()Ltz2/o;", "Lrj0/a;", "b", "()Lrj0/a;", "Ltj0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltj0/c0;", "Ltz2/g;", "contextInputProvider", "()Ltz2/g;", "Loz2/a$a;", "l", "()Loz2/a$a;", "Ltz2/p;", "j", "()Ltz2/p;", "Lla/c;", "g", "()Lla/c;", "Ltz2/w;", "h", "()Ltz2/w;", "Ltz2/u;", "i", "()Ltz2/u;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oz2.d */
/* loaded from: classes2.dex */
public interface InterfaceC59120d {

    /* compiled from: SharedUIComponent.kt */
    @Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J¥\u0001\u0010!\u001a\u00020 2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\b\b\u0001\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Loz2/d$a;", "", "Ltz2/c;", "clientInfoProvider", "Lxz2/c;", "signalProvider", "Lvj0/d;", "egSignalProvider", "Ltz2/o;", "experimentProvider", "Lrj0/a;", "egExperimentProvider", "Ltz2/g;", "contextInputProvider", "Ltz2/p;", "httpClientProvider", "Ltz2/n;", "experienceApiProvider", "Ltz2/w;", "trackingProvider", "Lpj0/c;", "analyticsProvider", "Ltz2/u;", "telemetryProvider", "Ltz2/b;", "apolloInterceptorsProvider", "Ltj0/a0;", "performanceTrackerProvider", "Ltj0/c0;", "performanceTrackableProvider", "Landroid/content/Context;", "applicationContext", "Loz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/c;Lxz2/c;Lvj0/d;Ltz2/o;Lrj0/a;Ltz2/g;Ltz2/p;Ltz2/n;Ltz2/w;Lpj0/c;Ltz2/u;Ltz2/b;Ltj0/a0;Ltj0/c0;Landroid/content/Context;)Loz2/d;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oz2.d$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        InterfaceC59120d mo184986a(@NotNull InterfaceC74571c clientInfoProvider, @NotNull InterfaceC84421c signalProvider, @NotNull InterfaceC77835d egSignalProvider, @NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC65490a egExperimentProvider, @NotNull InterfaceC74575g contextInputProvider, @NotNull InterfaceC74584p httpClientProvider, @NotNull InterfaceC74582n experienceApiProvider, @NotNull InterfaceC74591w trackingProvider, @NotNull InterfaceC60322c analyticsProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull InterfaceC74570b apolloInterceptorsProvider, @NotNull InterfaceC72636a0 performanceTrackerProvider, @NotNull InterfaceC72640c0 performanceTrackableProvider, @NotNull Context applicationContext);
    }

    @NotNull
    /* renamed from: a */
    InterfaceC72640c0 mo184991a();

    @NotNull
    /* renamed from: b */
    InterfaceC65490a mo184992b();

    @Deprecated
    @NotNull
    /* renamed from: c */
    InterfaceC72636a0 mo184993c();

    @NotNull
    InterfaceC74575g contextInputProvider();

    @NotNull
    /* renamed from: d */
    InterfaceC77835d mo184994d();

    @NotNull
    /* renamed from: e */
    InterfaceC84421c mo184995e();

    @NotNull
    /* renamed from: f */
    InterfaceC74571c mo184996f();

    @NotNull
    /* renamed from: g */
    C43325c mo184997g();

    @NotNull
    /* renamed from: h */
    InterfaceC74591w mo184998h();

    @NotNull
    /* renamed from: i */
    InterfaceC74589u mo184999i();

    @NotNull
    /* renamed from: j */
    InterfaceC74584p mo185000j();

    @NotNull
    /* renamed from: k */
    AbstractC74583o mo185001k();

    @NotNull
    /* renamed from: l */
    InterfaceC59117a.a mo185002l();
}
