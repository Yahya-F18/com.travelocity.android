package fg3;

import ah1.C0876s;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bh1.C6542b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import gg3.InterfaceC29957b;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sb3.EnumC68193r;
import tg3.AbstractC72555a;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: DiscoverTabFragment.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u0016*\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010!\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010\r\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)¨\u0006*"}, m122960d2 = {"Lfg3/d;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "h", "(Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "", "", "s", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/g1$c;", "d", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "viewModelFactory", "Ltg3/a;", "e", "Lkotlin/Lazy;", "r", "()Ltg3/a;", "viewModel", "Landroidx/compose/ui/platform/ComposeView;", "Landroidx/compose/ui/platform/ComposeView;", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fg3.d */
/* loaded from: classes6.dex */
public final class C27255d extends Fragment {

    /* renamed from: d, reason: from kotlin metadata */
    public C4095g1.c viewModelFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* renamed from: f, reason: from kotlin metadata */
    public ComposeView view;

    /* compiled from: DiscoverTabFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fg3.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* compiled from: DiscoverTabFragment.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fg3.d$a$a, reason: collision with other inner class name */
        public static final class C89692a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C27255d f99755d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3<List<InterfaceC29957b>> f99756e;

            /* renamed from: f */
            public final /* synthetic */ boolean f99757f;

            /* renamed from: g */
            public final /* synthetic */ C0876s f99758g;

            /* compiled from: DiscoverTabFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: fg3.d$a$a$a, reason: collision with other inner class name */
            public static final class C89693a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ C27255d f99759d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC53426d3<List<InterfaceC29957b>> f99760e;

                /* renamed from: f */
                public final /* synthetic */ boolean f99761f;

                /* renamed from: g */
                public final /* synthetic */ C0876s f99762g;

                /* compiled from: DiscoverTabFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: fg3.d$a$a$a$a, reason: collision with other inner class name */
                public static final class C89694a implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC29957b f99763d;

                    public C89694a(InterfaceC29957b interfaceC29957b) {
                        this.f99763d = interfaceC29957b;
                    }

                    /* renamed from: a */
                    public final void m80788a(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1423694503, i14, -1, "com.experiences.discover.fragment.DiscoverTabFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiscoverTabFragment.kt:90)");
                        }
                        this.f99763d.mo89374a(C27256e.m80791c(Modifier.INSTANCE), C27256e.m80792d(interfaceC3048a, 0), true, interfaceC3048a, 384);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        m80788a(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public C89693a(C27255d c27255d, InterfaceC53426d3<? extends List<? extends InterfaceC29957b>> interfaceC53426d3, boolean z14, C0876s c0876s) {
                    this.f99759d = c27255d;
                    this.f99760e = interfaceC53426d3;
                    this.f99761f = z14;
                    this.f99762g = c0876s;
                }

                /* renamed from: a */
                public final void m80787a(InterfaceC3048a interfaceC3048a, int i14) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                    if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-368689697, i14, -1, "com.experiences.discover.fragment.DiscoverTabFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (DiscoverTabFragment.kt:75)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                    InterfaceC53426d3<List<InterfaceC29957b>> interfaceC53426d3 = this.f99760e;
                    C27255d c27255d = this.f99759d;
                    boolean z14 = this.f99761f;
                    C0876s c0876s = this.f99762g;
                    InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.mo12169B()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                    if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    Modifier modifierM7347j = C1998d1.m7347j(C1882e.m6778d(ScrollKt.m6667f(C2043r1.m7571f(companion, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a2, 0, 1), false, null, false, 14, null), C18516a.f60310a.m46865F0(interfaceC3048a2, C18516a.f60311b), null, 2, null), C1998d1.m7342e(0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048a2, C18518c.f60318b), 7, null));
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7347j);
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.mo12169B()) {
                        interfaceC3048a2.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    interfaceC3048a2.mo12271u(-105221654);
                    for (InterfaceC29957b interfaceC29957b : interfaceC53426d3.getValue()) {
                        InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(interfaceC29957b.getFlow(), null, null, interfaceC3048a2, 48, 2);
                        interfaceC3048a2.mo12271u(-105217809);
                        if (c27255d.m80784s(interfaceC53426d3M167614a.getValue())) {
                            if (!z14 || c0876s == null) {
                                interfaceC3048a2.mo12271u(847700040);
                                interfaceC29957b.mo89374a(C27256e.m80791c(Modifier.INSTANCE), C27256e.m80792d(interfaceC3048a2, 0), false, interfaceC3048a, 384);
                                interfaceC3048a2 = interfaceC3048a;
                                interfaceC3048a2.mo12262r();
                            } else {
                                interfaceC3048a2.mo12271u(847053907);
                                C53482q.m167585a(C6542b.m28547c().m167645d(c0876s), C76975c.m241308e(1423694503, true, new C89694a(interfaceC29957b), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                                interfaceC3048a2.mo12262r();
                            }
                        }
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12244l();
                    this.f99759d.m80781f(interfaceC3048a2, 0);
                    this.f99759d.m80782h(interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m80787a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C89692a(C27255d c27255d, InterfaceC53426d3<? extends List<? extends InterfaceC29957b>> interfaceC53426d3, boolean z14, C0876s c0876s) {
                this.f99755d = c27255d;
                this.f99756e = interfaceC53426d3;
                this.f99757f = z14;
                this.f99758g = c0876s;
            }

            /* renamed from: a */
            public final void m80786a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-771962209, i14, -1, "com.experiences.discover.fragment.DiscoverTabFragment.onViewCreated.<anonymous>.<anonymous> (DiscoverTabFragment.kt:74)");
                }
                C53482q.m167585a(C66903q.m209722U().m167645d(this.f99755d.m80783r().getTrackingProvider()), C76975c.m241308e(-368689697, true, new C89693a(this.f99755d, this.f99756e, this.f99757f, this.f99758g), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m80786a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a() {
        }

        /* renamed from: a */
        public final void m80785a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1482726663, i14, -1, "com.experiences.discover.fragment.DiscoverTabFragment.onViewCreated.<anonymous> (DiscoverTabFragment.kt:67)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(C27255d.this.m80783r().mo228627o3(), null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12271u(628047740);
            C27255d c27255d = C27255d.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = Boolean.valueOf(c27255d.m80783r().mo228631s3());
                interfaceC3048a.mo12187I(objMo12199O);
            }
            boolean zBooleanValue = ((Boolean) objMo12199O).booleanValue();
            interfaceC3048a.mo12262r();
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            if (!zBooleanValue) {
                coroutineScope = null;
            }
            interfaceC3048a.mo12271u(628054105);
            boolean zMo12268t = interfaceC3048a.mo12268t(coroutineScope);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                Object c0876s = coroutineScope != null ? new C0876s(coroutineScope) : null;
                interfaceC3048a.mo12187I(c0876s);
                objMo12199O3 = c0876s;
            }
            interfaceC3048a.mo12262r();
            kotlin.Function0.m31516e(C76975c.m241308e(-771962209, true, new C89692a(C27255d.this, interfaceC53426d3M167615b, zBooleanValue, (C0876s) objMo12199O3), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m80785a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FragmentViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: fg3.d$b */
    public static final class b extends Lambda implements Function0<Fragment> {

        /* renamed from: d */
        public final /* synthetic */ Fragment f99764d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f99764d = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Fragment invoke() {
            return this.f99764d;
        }
    }

    /* compiled from: FragmentViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/i1;", "invoke", "()Landroidx/lifecycle/i1;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: fg3.d$c */
    public static final class c extends Lambda implements Function0<InterfaceC4101i1> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f99765d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f99765d = function0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InterfaceC4101i1 invoke() {
            return (InterfaceC4101i1) this.f99765d.invoke();
        }
    }

    /* compiled from: FragmentViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/h1;", "invoke", "()Landroidx/lifecycle/h1;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: fg3.d$d */
    public static final class d extends Lambda implements Function0<C4098h1> {

        /* renamed from: d */
        public final /* synthetic */ Lazy f99766d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Lazy lazy) {
            super(0);
            this.f99766d = lazy;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C4098h1 invoke() {
            C4098h1 viewModelStore = C4030r0.m18441c(this.f99766d).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    /* compiled from: FragmentViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lw4/a;", "invoke", "()Lw4/a;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: fg3.d$e */
    public static final class e extends Lambda implements Function0<AbstractC78835a> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f99767d;

        /* renamed from: e */
        public final /* synthetic */ Lazy f99768e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0, Lazy lazy) {
            super(0);
            this.f99767d = function0;
            this.f99768e = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AbstractC78835a invoke() {
            AbstractC78835a abstractC78835a;
            Function0 function0 = this.f99767d;
            if (function0 != null && (abstractC78835a = (AbstractC78835a) function0.invoke()) != null) {
                return abstractC78835a;
            }
            InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(this.f99768e);
            InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
            AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
        }
    }

    public C27255d() {
        Function0 function0 = new Function0() { // from class: fg3.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C27255d.m80780t(this.f99746d);
            }
        };
        Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new c(new b(this)));
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(AbstractC72555a.class), new d(lazyM122955a), new e(null, lazyM122955a), function0);
    }

    /* renamed from: g */
    public static final Unit m80774g(C27255d c27255d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c27255d.m80781f(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m80775m(C27255d c27255d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c27255d.m80782h(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final C4095g1.c m80780t(C27255d c27255d) {
        return c27255d.getViewModelFactory();
    }

    /* renamed from: f */
    public final void m80781f(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-123597768);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-123597768, i15, -1, "com.experiences.discover.fragment.DiscoverTabFragment.LoadingSpinner (DiscoverTabFragment.kt:123)");
            }
            if (((Boolean) C53493s2.m167615b(m80783r().mo228629q3(), null, interfaceC3048aMo12172C, 0, 1).getValue()).booleanValue()) {
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12799b(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.mo12169B()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18422e0.m45866b(AbstractC68185j.b.f272771i, null, null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 6);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fg3.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27255d.m80774g(this.f99747d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    /* renamed from: h */
    public final void m80782h(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(556229313);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(556229313, i15, -1, "com.experiences.discover.fragment.DiscoverTabFragment.SnackbarToast (DiscoverTabFragment.kt:115)");
            }
            C18467w0.m46480b(null, m80783r().getSnackbarState(), EnumC68193r.f272842d, interfaceC3048aMo12172C, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fg3.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27255d.m80775m(this.f99749d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        this.view = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        return this.view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m80783r().onResume();
        m80783r().getTrackingProvider().m33505c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComposeView composeView = this.view;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-1482726663, true, new a()));
        }
    }

    /* renamed from: r */
    public final AbstractC72555a m80783r() {
        return (AbstractC72555a) this.viewModel.getValue();
    }

    /* renamed from: s */
    public final boolean m80784s(Object obj) {
        return (obj == null || (obj instanceof AbstractC76863d.Error) || (obj instanceof EGResult.Error)) ? false : true;
    }
}
