package ht2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import db3.C21570a;
import db3.C21575f;
import db3.C21585p;
import db3.EGDSColorTheme;
import eb3.C24469a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kn0.BundleItemSelected;
import kn0.Event;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ot2.C58349o;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p40.TripsAttachSavingsSheetQuery;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qq1.C62919e0;
import qq1.C62942w;
import qr1.C62963h;
import r40.TripsUIAttachSavingsMessages;
import r40.TripsUIAttachSavingsScalableSheetContent;
import r40.TripsUIAttachSavingsSheetContentHeader;
import r40.TripsUIAttachSavingsSheetContentSection;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;

/* compiled from: TripSavingsScalableBottomSheetComponent.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\r\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0016\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010$\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lp40/b$c;", "data", "Landroidx/compose/material/f2;", "modalBottomSheetState", "Lkotlin/Function1;", "", "", "closeSheet", "Landroidx/compose/ui/focus/y;", "focusRequester", "Lkotlin/Function0;", "flexibleContent", "onGloballyPositioned", "x", "(Lp40/b$c;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/y;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lr40/k;", "header", "k", "(Lr40/k;Landroidx/compose/ui/focus/y;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lr40/v;", "sections", "s", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "section", "o", "(Lr40/v;Landroidx/compose/runtime/a;I)V", "Llq/fi;", "u", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "Lk50/c;", "clickstreamAnalytics", "Lke/l;", "sectionAnalytics", "Ltz2/v;", "tracking", "B", "(Lk50/c;Lke/l;Ltz2/v;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ht2.l0 */
/* loaded from: classes2.dex */
public final class C33003l0 {

    /* compiled from: TripSavingsScalableBottomSheetComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ht2.l0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f124440d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f124441e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIAttachSavingsSheetContentHeader f124442f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f124443g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f124444h;

        /* renamed from: i */
        public final /* synthetic */ List<TripsUIAttachSavingsSheetContentSection> f124445i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f124446j;

        /* compiled from: TripSavingsScalableBottomSheetComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ht2.l0$a$a, reason: collision with other inner class name */
        public static final class C89768a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<TripsUIAttachSavingsSheetContentSection> f124447d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f124448e;

            /* JADX WARN: Multi-variable type inference failed */
            public C89768a(List<TripsUIAttachSavingsSheetContentSection> list, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f124447d = list;
                this.f124448e = function2;
            }

            /* renamed from: a */
            public final void m97879a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-727889322, i14, -1, "com.eg.shareduicomponents.trips.bottomsheet.TripsAttachSavingsScalableContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripSavingsScalableBottomSheetComponent.kt:100)");
                }
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                List<TripsUIAttachSavingsSheetContentSection> list = this.f124447d;
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f124448e;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a.mo12271u(-1999642021);
                if (list != null) {
                    C33003l0.m97870s(list, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                function2.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m97879a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C2738f2 c2738f2, Function1<? super Boolean, Unit> function1, TripsUIAttachSavingsSheetContentHeader tripsUIAttachSavingsSheetContentHeader, C3143y c3143y, Function0<Unit> function0, List<TripsUIAttachSavingsSheetContentSection> list, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f124440d = c2738f2;
            this.f124441e = function1;
            this.f124442f = tripsUIAttachSavingsSheetContentHeader;
            this.f124443g = c3143y;
            this.f124444h = function0;
            this.f124445i = list;
            this.f124446j = function2;
        }

        /* renamed from: a */
        public final void m97878a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1089359409, i14, -1, "com.eg.shareduicomponents.trips.bottomsheet.TripsAttachSavingsScalableContent.<anonymous>.<anonymous> (TripSavingsScalableBottomSheetComponent.kt:80)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7573h(companion, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            C2738f2 c2738f2 = this.f124440d;
            Function1<Boolean, Unit> function1 = this.f124441e;
            TripsUIAttachSavingsSheetContentHeader tripsUIAttachSavingsSheetContentHeader = this.f124442f;
            C3143y c3143y = this.f124443g;
            Function0<Unit> function0 = this.f124444h;
            List<TripsUIAttachSavingsSheetContentSection> list = this.f124445i;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f124446j;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            C33015x.m97882C(((C53498u) objMo12199O).getCoroutineScope(), c2738f2, function1, interfaceC3048a, C2738f2.f14586e << 3);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12804g(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            interfaceC3048a.mo12271u(-2072879246);
            if (tripsUIAttachSavingsSheetContentHeader == null) {
                i15 = 0;
            } else {
                i15 = 0;
                C33003l0.m97862k(tripsUIAttachSavingsSheetContentHeader, c3143y, function0, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C24469a.m72288b(C21575f.m63406e(interfaceC3048a, i15), null, false, C76975c.m241308e(-727889322, true, new C89768a(list, function2), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m97878a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final void m97851B(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent;
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent;
        if (tripsUIClickstreamAnalytics != null && (clickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent()) != null && (tripsUIEGClickstreamEvent = clickstreamEvent.getTripsUIEGClickstreamEvent()) != null) {
            interfaceC74590v.track(new BundleItemSelected(new Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null)), tripsUIClickstreamAnalytics.getPayload());
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
    }

    /* renamed from: k */
    public static final void m97862k(final TripsUIAttachSavingsSheetContentHeader tripsUIAttachSavingsSheetContentHeader, final C3143y c3143y, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1690160649);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIAttachSavingsSheetContentHeader) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1690160649, i16, -1, "com.eg.shareduicomponents.trips.bottomsheet.ScalableSheetHeading (TripSavingsScalableBottomSheetComponent.kt:118)");
            }
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            List<TripsUIAttachSavingsSheetContentHeader.Secondary> listM198154d = tripsUIAttachSavingsSheetContentHeader.m198154d();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM198154d, 10));
            Iterator<T> it = listM198154d.iterator();
            while (it.hasNext()) {
                arrayList.add(((TripsUIAttachSavingsSheetContentHeader.Secondary) it.next()).getTripsUIAttachSavingsMessages());
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(companion, eGDSColorTheme.getSurface(), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM6778d, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C58349o.m182600k(C2043r1.m7587v(companion, c18518c.m48151F4(interfaceC3048aMo12172C, i17)), false, tripsUIAttachSavingsSheetContentHeader.getGraphic().getUIGraphicFragment(), interfaceC3048aMo12172C, 0, 2);
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i17), 7, null);
            interfaceC3048aMo12172C.mo12271u(1096854750);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: ht2.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33003l0.m97863l((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM13102a = C3144z.m13102a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), c3143y);
            interfaceC3048aMo12172C.mo12271u(1096857963);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ht2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33003l0.m97864m(function0, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(tripsUIAttachSavingsSheetContentHeader.getPrimary(), AbstractC52077e.a.f208155b, C3519q2.m15206a(FocusableKt.m6657c(C3343t0.m14150a(modifierM13102a, (Function1) objMo12199O2), false, null, 3, null), "TripSavingBundleAndSaveHeading"), null, false, null, null, C33519j.INSTANCE.m99525a(), interfaceC3048aMo12172C, AbstractC52077e.a.f208164k << 3, Constants.SWIPE_MIN_DISTANCE);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C33015x.m97880A(arrayList, eGDSColorTheme.getOnSurface(), interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33003l0.m97865n(tripsUIAttachSavingsSheetContentHeader, c3143y, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m97863l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m97864m(Function0 function0, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m97865n(TripsUIAttachSavingsSheetContentHeader tripsUIAttachSavingsSheetContentHeader, C3143y c3143y, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97862k(tripsUIAttachSavingsSheetContentHeader, c3143y, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m97866o(final TripsUIAttachSavingsSheetContentSection tripsUIAttachSavingsSheetContentSection, InterfaceC3048a interfaceC3048a, final int i14) {
        Icon icon;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        UiLinkAction uiLinkAction2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(820229694);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUIAttachSavingsSheetContentSection) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(820229694, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.ScalableSheetSection (TripSavingsScalableBottomSheetComponent.kt:168)");
            }
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            TripsUIAttachSavingsSheetContentSection.Action action = tripsUIAttachSavingsSheetContentSection.getAction();
            final InterfaceC80868c interfaceC80868cM255877h = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null) ? null : C80871f.m255877h(uiLinkAction2);
            TripsUIAttachSavingsSheetContentSection.Action action2 = tripsUIAttachSavingsSheetContentSection.getAction();
            final ClientSideAnalytics clientSideAnalytics = (action2 == null || (uiLinkAction = action2.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
            TripsUIAttachSavingsSheetContentSection.ClickAnalytics clickAnalytics = tripsUIAttachSavingsSheetContentSection.getClickAnalytics();
            final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = clickAnalytics != null ? clickAnalytics.getTripsUIClickstreamAnalytics() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C3519q2.m15206a(companion, "BundleAndSaveSheetSection"), eGDSColorTheme.getOnPrimary(), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM6778d, c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(781823044);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tripsUIClickstreamAnalytics) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(interfaceC80868cM255877h) | interfaceC3048aMo12172C.mo12203Q(interfaceC80867b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ht2.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33003l0.m97867p(tripsUIClickstreamAnalytics, clientSideAnalytics, interfaceC74590vM234673a, interfaceC80868cM255877h, interfaceC80867b);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7348k, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            TripsUIAttachSavingsSheetContentSection.Graphic graphic = tripsUIAttachSavingsSheetContentSection.getGraphic();
            interfaceC3048aMo12172C.mo12271u(116976486);
            if (graphic != null) {
                m97872u(tripsUIAttachSavingsSheetContentSection.getGraphic().getUIGraphicFragment(), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C1998d1.m7348k(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 7, null);
            String primary = tripsUIAttachSavingsSheetContentSection.getPrimary();
            if (primary == null) {
                primary = "";
            }
            C18465v0.m46468a(primary, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-360609714);
            List<TripsUIAttachSavingsSheetContentSection.Secondary> listM198186f = tripsUIAttachSavingsSheetContentSection.m198186f();
            ArrayList<TripsUIAttachSavingsMessages> arrayList = new ArrayList(C41064g.m123540y(listM198186f, 10));
            Iterator<T> it = listM198186f.iterator();
            while (it.hasNext()) {
                arrayList.add(((TripsUIAttachSavingsSheetContentSection.Secondary) it.next()).getTripsUIAttachSavingsMessages());
            }
            for (TripsUIAttachSavingsMessages tripsUIAttachSavingsMessages : arrayList) {
                if (tripsUIAttachSavingsMessages.getEgdsPlainText() != null) {
                    interfaceC3048aMo12172C.mo12271u(1668457474);
                    C62942w.m195928b(tripsUIAttachSavingsMessages.getEgdsPlainText(), null, 0, 0, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 12, 14);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (tripsUIAttachSavingsMessages.getEgdsStylizedText() != null) {
                    interfaceC3048aMo12172C.mo12271u(1668604848);
                    C62919e0.m195855b(null, tripsUIAttachSavingsMessages.getEgdsStylizedText(), 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1668697104);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            TripsUIAttachSavingsSheetContentSection.RightIcon rightIcon = tripsUIAttachSavingsSheetContentSection.getRightIcon();
            String id4 = (rightIcon == null || (icon = rightIcon.getIcon()) == null) ? null : icon.getId();
            interfaceC3048aMo12172C.mo12271u(117007405);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(117008832);
            AbstractC31158c abstractC31158cM223049c = numM195972m == null ? null : C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(117006615);
            if (abstractC31158cM223049c == null) {
                abstractC31158cM223049c = C18522g.f60324a.m48567o(interfaceC3048aMo12172C, C18522g.f60325b);
            }
            AbstractC31158c abstractC31158c = abstractC31158cM223049c;
            interfaceC3048aMo12172C.mo12262r();
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BundleAndSaveSectionRightIcon");
            interfaceC3048aMo12172C.mo12271u(117017078);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ht2.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33003l0.m97868q((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46501b(abstractC31158c, enumC59867a, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2), null, null, interfaceC3048aMo12172C, 48, 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33003l0.m97869r(tripsUIAttachSavingsSheetContentSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m97867p(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, InterfaceC80868c interfaceC80868c, InterfaceC80867b interfaceC80867b) {
        m97851B(tripsUIClickstreamAnalytics, clientSideAnalytics, interfaceC74590v);
        if (interfaceC80868c != null) {
            interfaceC80867b.navigate(interfaceC80868c);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m97868q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m97869r(TripsUIAttachSavingsSheetContentSection tripsUIAttachSavingsSheetContentSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97866o(tripsUIAttachSavingsSheetContentSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m97870s(final List<TripsUIAttachSavingsSheetContentSection> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1583209436);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1583209436, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.ScalableSheetSections (TripSavingsScalableBottomSheetComponent.kt:148)");
            }
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1138755231);
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                m97866o((TripsUIAttachSavingsSheetContentSection) obj, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(1138760770);
                if (i16 != C41063f.m123529p(list)) {
                    C18452r.m46347a(C1882e.m6778d(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), eGDSColorTheme.getOutlineVariant(), null, 2, null), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C33003l0.m97871t(list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m97871t(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97870s(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m97872u(final UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1217088760);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1217088760, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.SheetSectionGraphic (TripSavingsScalableBottomSheetComponent.kt:226)");
            }
            interfaceC3048aMo12172C.mo12271u(-1662926424);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7587v(companion, c18518c.m48444q4(interfaceC3048aMo12172C, i16)), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1662925876);
            if (C32981a0.m97837g(uIGraphicFragment) != null) {
                modifierM7573h = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1662921525);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ht2.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33003l0.m97873v((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7573h, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (uIGraphicFragment.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(410753859);
                C33015x.m97885F(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uIGraphicFragment.getOnIllustration() != null) {
                interfaceC3048aMo12172C.mo12271u(410856283);
                C33015x.m97887H(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uIGraphicFragment.getOnMark() != null) {
                interfaceC3048aMo12172C.mo12271u(410958211);
                C33015x.m97889J(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(411033913);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33003l0.m97874w(uIGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m97873v(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m97874w(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97872u(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m97875x(final TripsAttachSavingsSheetQuery.Data data, @NotNull final C2738f2 modalBottomSheetState, @NotNull final Function1<? super Boolean, Unit> closeSheet, @NotNull final C3143y focusRequester, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> flexibleContent, @NotNull final Function0<Unit> onGloballyPositioned, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        List<TripsUIAttachSavingsScalableSheetContent.Section> listM198109b;
        TripsUIAttachSavingsScalableSheetContent.HeaderSection headerSection;
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings;
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.SheetContent sheetContent;
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        Intrinsics.checkNotNullParameter(closeSheet, "closeSheet");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        Intrinsics.checkNotNullParameter(flexibleContent, "flexibleContent");
        Intrinsics.checkNotNullParameter(onGloballyPositioned, "onGloballyPositioned");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1785972502);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(focusRequester) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flexibleContent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onGloballyPositioned) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1785972502, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.TripsAttachSavingsScalableContent (TripSavingsScalableBottomSheetComponent.kt:72)");
            }
            ArrayList arrayList = null;
            TripsUIAttachSavingsScalableSheetContent tripsUIAttachSavingsScalableSheetContent = (data == null || (tripsAttachSavings = data.getTripsAttachSavings()) == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (sheetContent = onTripsUIAttachSavingsSheet.getSheetContent()) == null) ? null : sheetContent.getTripsUIAttachSavingsScalableSheetContent();
            TripsUIAttachSavingsSheetContentHeader tripsUIAttachSavingsSheetContentHeader = (tripsUIAttachSavingsScalableSheetContent == null || (headerSection = tripsUIAttachSavingsScalableSheetContent.getHeaderSection()) == null) ? null : headerSection.getTripsUIAttachSavingsSheetContentHeader();
            if (tripsUIAttachSavingsScalableSheetContent != null && (listM198109b = tripsUIAttachSavingsScalableSheetContent.m198109b()) != null) {
                List<TripsUIAttachSavingsScalableSheetContent.Section> list = listM198109b;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((TripsUIAttachSavingsScalableSheetContent.Section) it.next()).getTripsUIAttachSavingsSheetContentSection());
                }
            }
            if (tripsUIAttachSavingsScalableSheetContent == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C24469a.m72288b(C21570a.m63343a(interfaceC3048aMo12172C, 0), null, false, C76975c.m241308e(1089359409, true, new a(modalBottomSheetState, closeSheet, tripsUIAttachSavingsSheetContentHeader, focusRequester, onGloballyPositioned, arrayList, flexibleContent), interfaceC3048aMo12172C, 54), interfaceC3048a2, 3072, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33003l0.m97876y(data, modalBottomSheetState, closeSheet, focusRequester, flexibleContent, onGloballyPositioned, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m97876y(TripsAttachSavingsSheetQuery.Data data, C2738f2 c2738f2, Function1 function1, C3143y c3143y, Function2 function2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97875x(data, c2738f2, function1, c3143y, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
