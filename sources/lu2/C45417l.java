package lu2;

import a03.C0083j;
import android.content.Context;
import android.content.res.Resources;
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
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import aw2.C5580y;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsBulletedList;
import ge.EgdsHeading;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import kb3.EnumC39133a;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C66040k;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import lw2.C45541i0;
import md0.ContextInput;
import md0.PropertyNaturalKeyInput;
import md0.um0;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p90.TripsUIGoToLodgingCheckoutAction;
import p90.TripsUIImportantInfoSheet;
import qq1.C62931l;
import re.EgdsPlainTextFragment;
import rz2.C66903q;
import sb3.AbstractC68185j;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import tv2.AbstractC74249l0;
import tv2.C74238g;
import tv2.C74244j;
import tv2.C74247k0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import wo0.Event;
import wo0.PurchaseButtonSelected;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: ImportantInfoComponent.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a1\u0010 \u001a\u00020\u000b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lp90/u0;", "tripsUIImportantInfoSheet", "Lmd0/u40;", "contextInput", "La03/j;", "viewModel", "Llw2/i0;", "enrichedPriceViewModel", "Lkotlin/Function0;", "", "onDismissRequest", "n", "(Landroidx/compose/ui/Modifier;Lp90/u0;Lmd0/u40;La03/j;Llw2/i0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "", "displayLoader", "l", "(Lp90/u0;La03/j;Lmd0/u40;Llw2/i0;Ln0/d3;Landroidx/compose/runtime/a;I)V", "u", "(Lp90/u0;Landroidx/compose/runtime/a;I)V", "", "btnLabel", "btnAction", "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "changeLoaderState", "dismissSheet", "D", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lk50/c;", "Lwo0/b;", "G", "(Lk50/c;)Lwo0/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lu2.l */
/* loaded from: classes2.dex */
public final class C45417l {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lu2.l$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f182452d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f182452d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f182452d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lu2.l$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f182453d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f182454e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f182455f;

        /* renamed from: g */
        public final /* synthetic */ TripsUIImportantInfoSheet f182456g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3 f182457h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f182458i;

        /* renamed from: j */
        public final /* synthetic */ C45541i0 f182459j;

        /* renamed from: k */
        public final /* synthetic */ C0083j f182460k;

        /* renamed from: l */
        public final /* synthetic */ ContextInput f182461l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC77835d f182462m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC74589u f182463n;

        /* renamed from: o */
        public final /* synthetic */ Resources f182464o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, TripsUIImportantInfoSheet tripsUIImportantInfoSheet, InterfaceC53426d3 interfaceC53426d3, InterfaceC74590v interfaceC74590v, C45541i0 c45541i0, C0083j c0083j, ContextInput contextInput, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, Resources resources) {
            super(2);
            this.f182454e = constraintLayoutScope;
            this.f182455f = function0;
            this.f182456g = tripsUIImportantInfoSheet;
            this.f182457h = interfaceC53426d3;
            this.f182458i = interfaceC74590v;
            this.f182459j = c45541i0;
            this.f182460k = c0083j;
            this.f182461l = contextInput;
            this.f182462m = interfaceC77835d;
            this.f182463n = interfaceC74589u;
            this.f182464o = resources;
            this.f182453d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            TripsUIButton tripsUIButton;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f182454e.getHelpersHashCode();
            this.f182454e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f182454e;
            interfaceC3048a.mo12271u(1033732358);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(33348399);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            String primary = null;
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C2043r1.m7573h(constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null), "ImportantInfoSheetDataTag");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C45417l.m143210u(this.f182456g, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(33368936);
            TripsUIGoToLodgingCheckoutAction tripsUIGoToLodgingCheckoutAction = this.f182456g.getAction().getTripsUIGoToLodgingCheckoutAction();
            interfaceC3048a.mo12271u(-727279465);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = d.f182466d;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O2), 0.0f, 1, null), C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            TripsUIPrimaryButton tripsUIPrimaryButton = tripsUIGoToLodgingCheckoutAction.getButton().getTripsUIPrimaryButton();
            if (tripsUIPrimaryButton != null && (tripsUIButton = tripsUIPrimaryButton.getTripsUIButton()) != null) {
                primary = tripsUIButton.getPrimary();
            }
            if (primary == null) {
                primary = "";
            }
            interfaceC3048a.mo12271u(-727266504);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(tripsUIGoToLodgingCheckoutAction) | interfaceC3048a.mo12203Q(this.f182458i) | interfaceC3048a.mo12268t(this.f182459j) | interfaceC3048a.mo12203Q(this.f182460k) | interfaceC3048a.mo12203Q(this.f182461l) | interfaceC3048a.mo12203Q(this.f182462m) | interfaceC3048a.mo12203Q(this.f182463n) | interfaceC3048a.mo12203Q(this.f182464o);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                Object eVar = new e(tripsUIGoToLodgingCheckoutAction, this.f182459j, this.f182460k, this.f182461l, this.f182462m, this.f182463n, this.f182464o, this.f182458i);
                interfaceC3048a.mo12187I(eVar);
                objMo12199O3 = eVar;
            }
            interfaceC3048a.mo12262r();
            C45417l.m143213x(modifierM7348k, primary, (Function0) objMo12199O3, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(33411894);
            InterfaceC53426d3 interfaceC53426d3 = this.f182457h;
            if (interfaceC53426d3 != null && ((Boolean) interfaceC53426d3.getValue()).booleanValue()) {
                C45417l.m143208s(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f182454e.getHelpersHashCode() != helpersHashCode) {
                this.f182455f.invoke();
            }
        }
    }

    /* compiled from: ImportantInfoComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lu2.l$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f182465d;

        public c(C3662g c3662g) {
            this.f182465d = c3662g;
        }

        /* renamed from: a */
        public final void m143216a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f182465d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m143216a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ImportantInfoComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lu2.l$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final d f182466d = new d();

        /* renamed from: a */
        public final void m143217a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m143217a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ImportantInfoComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lu2.l$e */
    public static final class e implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIGoToLodgingCheckoutAction f182467d;

        /* renamed from: e */
        public final /* synthetic */ C45541i0 f182468e;

        /* renamed from: f */
        public final /* synthetic */ C0083j f182469f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f182470g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f182471h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f182472i;

        /* renamed from: j */
        public final /* synthetic */ Resources f182473j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74590v f182474k;

        public e(TripsUIGoToLodgingCheckoutAction tripsUIGoToLodgingCheckoutAction, C45541i0 c45541i0, C0083j c0083j, ContextInput contextInput, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, Resources resources, InterfaceC74590v interfaceC74590v) {
            this.f182467d = tripsUIGoToLodgingCheckoutAction;
            this.f182468e = c45541i0;
            this.f182469f = c0083j;
            this.f182470g = contextInput;
            this.f182471h = interfaceC77835d;
            this.f182472i = interfaceC74589u;
            this.f182473j = resources;
            this.f182474k = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m143218a() {
            TripsUIButton tripsUIButton;
            TripsUIButton.ClickstreamAnalytics clickstreamAnalytics;
            TripsUIPrimaryButton tripsUIPrimaryButton = this.f182467d.getButton().getTripsUIPrimaryButton();
            if (tripsUIPrimaryButton != null && (tripsUIButton = tripsUIPrimaryButton.getTripsUIButton()) != null && (clickstreamAnalytics = tripsUIButton.getClickstreamAnalytics()) != null) {
                this.f182474k.track(C45417l.m143189G(clickstreamAnalytics.getTripsUIClickstreamAnalytics()), clickstreamAnalytics.getTripsUIClickstreamAnalytics().getPayload());
            }
            C45541i0 c45541i0 = this.f182468e;
            C0083j c0083j = this.f182469f;
            ContextInput contextInput = this.f182470g;
            PropertyNaturalKeyInput propertyNaturalKeyInputM25561d = C5580y.m25561d(this.f182467d.getNaturalKey().getPropertyNaturalKey());
            InterfaceC77835d interfaceC77835d = this.f182471h;
            InterfaceC74589u interfaceC74589u = this.f182472i;
            Resources resources = this.f182473j;
            Intrinsics.m123812g(resources);
            c45541i0.m143500s3(c0083j, contextInput, propertyNaturalKeyInputM25561d, interfaceC77835d, interfaceC74589u, resources);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m143218a();
            return Unit.f159932a;
        }
    }

    /* compiled from: ImportantInfoComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lu2.l$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIImportantInfoSheet f182475d;

        /* renamed from: e */
        public final /* synthetic */ C0083j f182476e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f182477f;

        /* renamed from: g */
        public final /* synthetic */ C45541i0 f182478g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f182479h;

        public f(TripsUIImportantInfoSheet tripsUIImportantInfoSheet, C0083j c0083j, ContextInput contextInput, C45541i0 c45541i0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f182475d = tripsUIImportantInfoSheet;
            this.f182476e = c0083j;
            this.f182477f = contextInput;
            this.f182478g = c45541i0;
            this.f182479h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m143219a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1021807316, i14, -1, "com.eg.shareduicomponents.trips.importantInfo.ImportantInfoSheet.<anonymous>.<anonymous>.<anonymous> (ImportantInfoComponent.kt:114)");
            }
            C18452r.m46347a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048a, 6);
            C45417l.m143201l(this.f182475d, this.f182476e, this.f182477f, this.f182478g, this.f182479h, interfaceC3048a, (C0083j.f360e << 3) | 24576);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m143219a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ImportantInfoComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.importantInfo.ImportantInfoComponentKt$ImportantInfoSheet$dismissWithDelay$1$1$1", m123675f = "ImportantInfoComponent.kt", m123676l = {85}, m123677m = "invokeSuspend")
    /* renamed from: lu2.l$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f182480d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f182481e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f182481e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f182481e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f182480d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f182480d = 1;
                if (C84143y0.m264760b(ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f182481e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: D */
    public static final void m143186D(final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1860962803);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1860962803, i15, -1, "com.eg.shareduicomponents.trips.importantInfo.handleSignals (ImportantInfoComponent.kt:280)");
            }
            KClass[] kClassArr = {Reflection.m123839c(C74273y.class), Reflection.m123839c(C74244j.class), Reflection.m123839c(C74247k0.class)};
            interfaceC3048aMo12172C.mo12271u(-1016302486);
            boolean z14 = ((i15 & 14) == 4) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lu2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45417l.m143187E(function1, function0, (AbstractC74249l0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lu2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45417l.m143188F(function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m143187E(Function1 function1, Function0 function0, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74273y) {
            function1.invoke(Boolean.valueOf(((C74273y) signal).getPayload() instanceof InterfaceC74271w0.c));
        } else {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m143188F(Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143186D(function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final PurchaseButtonSelected m143189G(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent();
        return new PurchaseButtonSelected(new Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: l */
    public static final void m143201l(@NotNull final TripsUIImportantInfoSheet tripsUIImportantInfoSheet, @NotNull final C0083j viewModel, @NotNull final ContextInput contextInput, @NotNull final C45541i0 enrichedPriceViewModel, final InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53426d3<Boolean> interfaceC53426d32;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(tripsUIImportantInfoSheet, "tripsUIImportantInfoSheet");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(enrichedPriceViewModel, "enrichedPriceViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-662437358);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIImportantInfoSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enrichedPriceViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            interfaceC53426d32 = interfaceC53426d3;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d32) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC53426d32 = interfaceC53426d3;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-662437358, i15, -1, "com.eg.shareduicomponents.trips.importantInfo.ImportantInfoComponent (ImportantInfoComponent.kt:138)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            Resources resources = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(modifierM7350m, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a2, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), tripsUIImportantInfoSheet, interfaceC53426d32, tracking, enrichedPriceViewModel, viewModel, contextInput, interfaceC77835d, interfaceC74589u, resources)), pairM15574j.m122967a(), interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lu2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45417l.m143202m(tripsUIImportantInfoSheet, viewModel, contextInput, enrichedPriceViewModel, interfaceC53426d3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m143202m(TripsUIImportantInfoSheet tripsUIImportantInfoSheet, C0083j c0083j, ContextInput contextInput, C45541i0 c45541i0, InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143201l(tripsUIImportantInfoSheet, c0083j, contextInput, c45541i0, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0151  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143203n(androidx.compose.p019ui.Modifier r33, final p90.TripsUIImportantInfoSheet r34, @org.jetbrains.annotations.NotNull final md0.ContextInput r35, a03.C0083j r36, lw2.C45541i0 r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lu2.C45417l.m143203n(androidx.compose.ui.Modifier, p90.u0, md0.u40, a03.j, lw2.i0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m143204o(Modifier modifier, TripsUIImportantInfoSheet tripsUIImportantInfoSheet, ContextInput contextInput, C0083j c0083j, C45541i0 c45541i0, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143203n(modifier, tripsUIImportantInfoSheet, contextInput, c0083j, c45541i0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m143205p(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        if (interfaceC53449i1 != null) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m143206q(InterfaceC84103o0 interfaceC84103o0, Function0 function0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new g(function0, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m143207r(TripsUIImportantInfoSheet tripsUIImportantInfoSheet, Function0 function0, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics = tripsUIImportantInfoSheet.getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics();
        InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null, null, 12, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m143208s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(800578338);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(800578338, i14, -1, "com.eg.shareduicomponents.trips.importantInfo.LoadingIndicator (ImportantInfoComponent.kt:262)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(C3519q2.m15206a(companion, "TripsImportantInfoLoadingIndicator"), 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48377i1(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C2024l.f10204a.mo7508d(companion, companion2.m12799b()), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lu2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45417l.m143209t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m143209t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143208s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m143210u(final TripsUIImportantInfoSheet tripsUIImportantInfoSheet, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1692989466);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUIImportantInfoSheet) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1692989466, i15, -1, "com.eg.shareduicomponents.trips.importantInfo.SectionContent (ImportantInfoComponent.kt:200)");
            }
            List<TripsUIImportantInfoSheet.Section> listM186833c = tripsUIImportantInfoSheet != null ? tripsUIImportantInfoSheet.m186833c() : null;
            if (listM186833c != null) {
                for (final TripsUIImportantInfoSheet.Section section : listM186833c) {
                    EgdsHeading egdsHeading = new EgdsHeading(section.getHeading(), um0.f202305l);
                    EnumC39133a enumC39133a = EnumC39133a.f151749g;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(companion, c18518c.m48461s5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48461s5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16)), "TripsImportantInfoSheetHeading");
                    interfaceC3048aMo12172C.mo12271u(-242240061);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(section);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: lu2.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C45417l.m143211v(section, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C62931l.m195906b(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
                    List<TripsUIImportantInfoSheet.Content> listM186842a = section.m186842a();
                    interfaceC3048aMo12172C.mo12271u(-1643270219);
                    if (listM186842a != null) {
                        for (TripsUIImportantInfoSheet.Content content : listM186842a) {
                            EgdsPlainTextFragment egdsPlainTextFragment = content.getEgdsPlainTextFragment();
                            interfaceC3048aMo12172C.mo12271u(-242230165);
                            if (egdsPlainTextFragment != null) {
                                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                                C18465v0.m46468a(egdsPlainTextFragment.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "ImportantInfoPlainText"), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                                interfaceC3048aMo12172C = interfaceC3048a2;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            EgdsBulletedList egdsBulletedList = content.getEgdsBulletedList();
                            interfaceC3048aMo12172C.mo12271u(-242217998);
                            if (egdsBulletedList != null) {
                                C58214b.m182112b(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "ImportantInfoBulletedList"), egdsBulletedList, interfaceC3048aMo12172C, 0, 0);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lu2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45417l.m143212w(tripsUIImportantInfoSheet, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m143211v(TripsUIImportantInfoSheet.Section section, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, C66040k.f265250a.m207186a(section.getHeading(), section.getHeading()));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m143212w(TripsUIImportantInfoSheet tripsUIImportantInfoSheet, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m143210u(tripsUIImportantInfoSheet, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m143213x(final Modifier modifier, String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1454662590);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1454662590, i16, -1, "com.eg.shareduicomponents.trips.importantInfo.StickyBarContent (ImportantInfoComponent.kt:249)");
            }
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, str, false, false, false, null, 122, null), function0, C2043r1.m7573h(modifier, 0.0f, 1, null), null, interfaceC3048a2, (i16 >> 3) & 112, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lu2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45417l.m143214y(modifier, str2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m143214y(Modifier modifier, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143213x(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
