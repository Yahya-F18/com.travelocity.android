package tp2;

import android.view.View;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchFormButtonFragment;
import p165d1.C21063i;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p396l2.C42769r;
import p724x1.TextStyle;
import s72.C68042r;
import tp2.C73914p;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;
import yp2.C85872a;
import yp2.C85876e;

/* compiled from: LodgingFocusedSearchEntryInternalMain.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\r\u001aK\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001ag\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001ak\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, m122960d2 = {"Ll10/c0;", "buttonData", "", "isLodgingSearchEntryFallbackSupported", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "", "onComponentPosition", "Lkotlin/Function0;", "onClick", "p", "(Ll10/c0;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ld1/i;", "startPositionRect", "extendOverNavigationBar", "extendOverStatusBar", "onBackPressed", "", "animationProgress", "showOverlay", "fakeContent", "content", "m", "(Ld1/i;ZZLkotlin/jvm/functions/Function0;FZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "isVisible", "onVisibilityChange", "onAnimationFinished", "w", "(ZZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ll10/c0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "scale", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tp2.p */
/* loaded from: classes2.dex */
public final class C73914p {

    /* compiled from: LodgingFocusedSearchEntryInternalMain.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.lodgingFocusedSearchEntry.LodgingFocusedSearchEntryInternalMainKt$AnimatedSearchModalSheet$2$1", m123675f = "LodgingFocusedSearchEntryInternalMain.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tp2.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f298599d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f298600e;

        /* renamed from: f */
        public final /* synthetic */ float f298601f;

        /* renamed from: g */
        public final /* synthetic */ float f298602g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, float f14, float f15, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f298600e = interfaceC53449i1;
            this.f298601f = f14;
            this.f298602g = f15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f298600e, this.f298601f, this.f298602g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f298599d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f298600e.setValue(Boxing.m123669a(this.f298601f >= this.f298602g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingFocusedSearchEntryInternalMain.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp2.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ View f298603d;

        /* renamed from: e */
        public final /* synthetic */ float f298604e;

        /* renamed from: f */
        public final /* synthetic */ C21063i f298605f;

        /* renamed from: g */
        public final /* synthetic */ float f298606g;

        /* renamed from: h */
        public final /* synthetic */ float f298607h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f298608i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f298609j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(View view, float f14, C21063i c21063i, float f15, float f16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22) {
            this.f298603d = view;
            this.f298604e = f14;
            this.f298605f = c21063i;
            this.f298606g = f15;
            this.f298607h = f16;
            this.f298608i = function2;
            this.f298609j = function22;
        }

        /* renamed from: h */
        public static final Unit m233117h(InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
            if (((Number) interfaceC53449i1.getValue()).intValue() == 0) {
                interfaceC53449i1.setValue(Integer.valueOf(C42769r.m134845f(c42769r.getPackedValue())));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m233118g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1241132224, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.lodgingFocusedSearchEntry.AnimatedSearchModalSheet.<anonymous> (LodgingFocusedSearchEntryInternalMain.kt:197)");
            }
            Modifier modifierM7574i = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(modifierM7574i, 0.0f, 1, null);
            View view = this.f298603d;
            float f14 = this.f298604e;
            C21063i c21063i = this.f298605f;
            float f15 = this.f298606g;
            float f16 = this.f298607h;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f298608i;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f298609j;
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7589x = C2043r1.m7589x(modifierM7574i, C42759h.m134762p(C42759h.m134762p(c21063i.m61937v()) + C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(view.getWidth() / f14) - C42759h.m134762p(c21063i.m61937v())) * f15)), C42759h.m134762p(C42759h.m134762p(c21063i.m61929n()) + C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(view.getHeight() / f14) - C42759h.m134762p(c21063i.m61929n())) * f15)));
            float fM134762p = C42759h.m134762p(C42759h.m134762p(c21063i.m61930o()) - C42759h.m134762p(c21063i.m61930o() * f15));
            C42759h c42759hM134760k = C42759h.m134760k(C42759h.m134762p(C42759h.m134762p(c21063i.m61933r()) - C42759h.m134762p(c21063i.m61933r() * f15)));
            float f17 = 0;
            if (C42759h.m134761m(c42759hM134760k.m134769v(), C42759h.m134762p(f17)) <= 0) {
                c42759hM134760k = null;
            }
            Modifier modifierM12843a = C3080h.m12843a(C2066z0.m7643d(modifierM7589x, fM134762p, c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(f17)), C2329e.m8720d(C42759h.m134762p(f16 - C42759h.m134762p(f16 * f15))));
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM12843a);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            interfaceC3048a.mo12271u(838444141);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(838448130);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: tp2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73914p.b.m233117h(interfaceC53449i1, (C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM7574i, (Function1) objMo12199O2);
            float f18 = 1 - f15;
            Modifier modifierM12816a = C3073a.m12816a(modifierM14163a, f18);
            if (((Number) interfaceC53449i1.getValue()).intValue() > 0) {
                modifierM7574i = C2043r1.m7574i(modifierM7574i, C42759h.m134762p(C42759h.m134762p(((Number) interfaceC53449i1.getValue()).intValue()) * f18));
            }
            Modifier modifierThen = modifierM12816a.then(modifierM7574i);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierThen);
            Function0<InterfaceC3377c> function0M14357a4 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion2.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion2.m14362f());
            function22.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233118g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingFocusedSearchEntryInternalMain.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp2.p$c */
    public static final class c implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f298610d;

        /* renamed from: e */
        public final /* synthetic */ String f298611e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC31158c f298612f;

        /* renamed from: g */
        public final /* synthetic */ boolean f298613g;

        public c(String str, String str2, AbstractC31158c abstractC31158c, boolean z14) {
            this.f298610d = str;
            this.f298611e = str2;
            this.f298612f = abstractC31158c;
            this.f298613g = z14;
        }

        /* renamed from: a */
        public final void m233119a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            C18516a c18516a;
            int i15;
            long jM47172Ql;
            TextStyle textStyleM228458J;
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(976138860, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.lodgingFocusedSearchEntry.LodgingSearchTriggerButton.<anonymous> (LodgingFocusedSearchEntryInternalMain.kt:134)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM12843a = C3080h.m12843a(companion, C2329e.m8723g());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(modifierM12843a, c18518c.m48412m4(interfaceC3048a, i16));
            C18516a c18516a2 = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            Modifier modifierM6778d = C1882e.m6778d(modifierM7587v, c18516a2.m47359Y0(interfaceC3048a, i17), null, 2, null);
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            AbstractC31158c abstractC31158c = this.f298612f;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(191971810);
            if (abstractC31158c == null) {
                c18516a = c18516a2;
                i15 = i17;
            } else {
                c18516a = c18516a2;
                i15 = i17;
                C2801r1.m11139a(abstractC31158c, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, C2043r1.m7587v(companion, c18518c.m48239Q4(interfaceC3048a, i16)), c18516a2.m47051M4(interfaceC3048a, i17), interfaceC3048a, 48, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            String str = this.f298610d;
            if (str == null) {
                str = this.f298611e;
            }
            if (str != null) {
                boolean z14 = this.f298613g;
                if (C2654u.m10476a(interfaceC3048a, 0)) {
                    interfaceC3048a.mo12271u(1656583051);
                    jM47172Ql = c18516a.m47051M4(interfaceC3048a, i15);
                } else {
                    interfaceC3048a.mo12271u(1656617678);
                    jM47172Ql = c18516a.m47172Ql(interfaceC3048a, i15);
                }
                interfaceC3048a.mo12262r();
                if (z14) {
                    interfaceC3048a.mo12271u(1656712104);
                    textStyleM228458J = C72522f.f292892a.m228468O(interfaceC3048a, C72522f.f292893b);
                } else {
                    interfaceC3048a.mo12271u(1656750916);
                    textStyleM228458J = C72522f.f292892a.m228458J(interfaceC3048a, C72522f.f292893b);
                }
                interfaceC3048a.mo12262r();
                C2711a4.m10603b(str, C2043r1.m7573h(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048a, i16), 0.0f, 2, null), 0.0f, 1, null), jM47172Ql, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM228458J, interfaceC3048a, 0, 0, 65528);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m233119a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingFocusedSearchEntryInternalMain.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.lodgingFocusedSearchEntry.LodgingFocusedSearchEntryInternalMainKt$LodgingSearchTriggerButtonWithAnimation$3$1", m123675f = "LodgingFocusedSearchEntryInternalMain.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tp2.p$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f298614d;

        /* renamed from: e */
        public final /* synthetic */ boolean f298615e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f298616f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f298617g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f298615e = z14;
            this.f298616f = interfaceC53449i1;
            this.f298617g = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f298615e, this.f298616f, this.f298617g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f298614d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f298615e) {
                this.f298616f.setValue(Boxing.m123669a(true));
            }
            this.f298617g.setValue(Boxing.m123669a(this.f298615e));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingFocusedSearchEntryInternalMain.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp2.p$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSSearchFormButtonFragment f298618d;

        /* renamed from: e */
        public final /* synthetic */ boolean f298619e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Float> f298620f;

        public e(EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, boolean z14, InterfaceC53426d3<Float> interfaceC53426d3) {
            this.f298618d = eGDSSearchFormButtonFragment;
            this.f298619e = z14;
            this.f298620f = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m233121h() {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m233122g(InterfaceC3048a interfaceC3048a, int i14) {
            long jM47711l5;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(355897586, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.lodgingFocusedSearchEntry.LodgingSearchTriggerButtonWithAnimation.<anonymous> (LodgingFocusedSearchEntryInternalMain.kt:311)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-452550690);
                jM47711l5 = C18516a.f60310a.m47711l5(interfaceC3048a, C18516a.f60311b);
            } else {
                interfaceC3048a.mo12271u(-452584666);
                jM47711l5 = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM12816a = C3073a.m12816a(C2043r1.m7573h(C1882e.m6778d(companion, jM47711l5, null, 2, null), 0.0f, 1, null), 1 - (C73914p.m233114y(this.f298620f) * 2));
            EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.f298618d;
            boolean z14 = this.f298619e;
            interfaceC3048a.mo12271u(1509432483);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tp2.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73914p.e.m233121h();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C73914p.m233105p(eGDSSearchFormButtonFragment, z14, modifierM12816a, null, (Function0) objMo12199O, interfaceC3048a, 24576, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233122g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m233086A(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m233087B(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m233088C(boolean z14, boolean z15, boolean z16, boolean z17, Function1 function1, Function0 function0, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233112w(z14, z15, z16, z17, function1, function0, eGDSSearchFormButtonFragment, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233102m(final p165d1.C21063i r20, boolean r21, boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, final float r24, final boolean r25, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tp2.C73914p.m233102m(d1.i, boolean, boolean, kotlin.jvm.functions.Function0, float, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m233103n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m233104o(C21063i c21063i, boolean z14, boolean z15, Function0 function0, float f14, boolean z16, Function2 function2, Function2 function22, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233102m(c21063i, z14, z15, function0, f14, z16, function2, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01be  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233105p(@org.jetbrains.annotations.NotNull final l10.EGDSSearchFormButtonFragment r31, final boolean r32, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r33, kotlin.jvm.functions.Function1<? super androidx.compose.p019ui.layout.InterfaceC3348w, kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tp2.C73914p.m233105p(l10.c0, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m233106q(InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m233107r(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC74590v interfaceC74590v, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            Boolean bool = Boolean.TRUE;
            interfaceC53449i12.setValue(bool);
            interfaceC53449i1.setValue(bool);
            C68042r.m213549l(interfaceC74590v, C85876e.m269611a(eGDSSearchFormButtonFragment));
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m233108s(EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, boolean z14, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233105p(eGDSSearchFormButtonFragment, z14, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m233109t(InterfaceC53449i1 interfaceC53449i1, Function0 function0, InterfaceC53449i1 interfaceC53449i12, float f14) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue() && f14 == 1.0f) {
            function0.invoke();
            interfaceC53449i12.setValue(Boolean.FALSE);
        }
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final float m233110u(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: v */
    public static final Unit m233111v(Function1 function1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        function1.invoke(coordinates);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0120  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233112w(boolean r29, boolean r30, final boolean r31, final boolean r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final l10.EGDSSearchFormButtonFragment r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tp2.C73914p.m233112w(boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, l10.c0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m233113x(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function0 function0, float f14) {
        interfaceC53449i1.setValue(interfaceC53449i12.getValue());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final float m233114y(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: z */
    public static final Unit m233115z(float f14, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(C85872a.m269600h(C3350x.m14157b(it), f14));
        return Unit.f159932a;
    }
}
