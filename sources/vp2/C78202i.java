package vp2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchPlaybackFragment;
import md0.uh1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;
import re.EgdsTextGraphicFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: SearchPlayback.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ll10/v0;", "eGDSSearchPlayback", "Ltz2/v;", "tracking", "", "playbackSecondary", "Lkotlin/Function0;", "", "onEditClick", "Landroidx/compose/ui/focus/y;", "focusRequester", "", "isSupportMultiLinesText", "i", "(Ll10/v0;Ltz2/v;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/y;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "p", "(Ll10/v0;Ltz2/v;)V", "Lge/m1;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "onClick", "n", "(Landroidx/compose/ui/Modifier;Lge/m1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vp2.i */
/* loaded from: classes2.dex */
public final class C78202i {

    /* compiled from: SearchPlayback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vp2.i$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSSearchPlaybackFragment f320290d;

        /* renamed from: e */
        public final /* synthetic */ float f320291e;

        /* renamed from: f */
        public final /* synthetic */ float f320292f;

        /* renamed from: g */
        public final /* synthetic */ float f320293g;

        /* renamed from: h */
        public final /* synthetic */ boolean f320294h;

        /* renamed from: i */
        public final /* synthetic */ String f320295i;

        /* renamed from: j */
        public final /* synthetic */ float f320296j;

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vp2.i$a$a, reason: collision with other inner class name */
        public static final class C90255a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f320297d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f320298e;

            /* renamed from: f */
            public final /* synthetic */ float f320299f;

            /* renamed from: g */
            public final /* synthetic */ float f320300g;

            public C90255a(float f14, C3662g c3662g, float f15, float f16) {
                this.f320297d = f14;
                this.f320298e = c3662g;
                this.f320299f = f15;
                this.f320300g = f16;
            }

            /* renamed from: a */
            public final void m245624a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), this.f320297d, 0.0f, 4, null);
                C3660f.m15637p(constrainAs, constrainAs.getParent().getStart(), this.f320298e.getStart(), this.f320299f, this.f320300g, 0.0f, 0.0f, 0.0f, 112, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m245624a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vp2.i$a$b */
        public static final class b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f320301d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f320302e;

            /* renamed from: f */
            public final /* synthetic */ float f320303f;

            /* renamed from: g */
            public final /* synthetic */ float f320304g;

            /* renamed from: h */
            public final /* synthetic */ float f320305h;

            public b(C3662g c3662g, C3662g c3662g2, float f14, float f15, float f16) {
                this.f320301d = c3662g;
                this.f320302e = c3662g2;
                this.f320303f = f14;
                this.f320304g = f15;
                this.f320305h = f16;
            }

            /* renamed from: a */
            public final void m245625a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                AbstractC3668j.HorizontalAnchor bottom = this.f320301d.getBottom();
                AbstractC3668j.VerticalAnchor start = constrainAs.getParent().getStart();
                AbstractC3668j.HorizontalAnchor bottom2 = constrainAs.getParent().getBottom();
                AbstractC3668j.VerticalAnchor start2 = this.f320302e.getStart();
                float f14 = this.f320303f;
                float f15 = this.f320304g;
                constrainAs.m15651q(start, bottom, start2, bottom2, (16128 & 16) != 0 ? C42759h.m134762p(0) : f14, (16128 & 32) != 0 ? C42759h.m134762p(0) : f15, (16128 & 64) != 0 ? C42759h.m134762p(0) : f15, (16128 & 128) != 0 ? C42759h.m134762p(0) : this.f320305h, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m245625a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vp2.i$a$c */
        public static final class c implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final c f320306d = new c();

            /* renamed from: a */
            public final void m245626a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m245626a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vp2.i$a$d */
        public static final class d implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f320307d;

            public d(float f14) {
                this.f320307d = f14;
            }

            /* renamed from: a */
            public final void m245627a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), this.f320307d, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m245627a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vp2.i$a$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f320308d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3673l0 c3673l0) {
                super(1);
                this.f320308d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f320308d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vp2.i$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f320309d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f320310e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f320311f;

            /* renamed from: g */
            public final /* synthetic */ EGDSSearchPlaybackFragment f320312g;

            /* renamed from: h */
            public final /* synthetic */ float f320313h;

            /* renamed from: i */
            public final /* synthetic */ float f320314i;

            /* renamed from: j */
            public final /* synthetic */ float f320315j;

            /* renamed from: k */
            public final /* synthetic */ boolean f320316k;

            /* renamed from: l */
            public final /* synthetic */ String f320317l;

            /* renamed from: m */
            public final /* synthetic */ float f320318m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, float f14, float f15, float f16, boolean z14, String str, float f17) {
                super(2);
                this.f320310e = constraintLayoutScope;
                this.f320311f = function0;
                this.f320312g = eGDSSearchPlaybackFragment;
                this.f320313h = f14;
                this.f320314i = f15;
                this.f320315j = f16;
                this.f320316k = z14;
                this.f320317l = str;
                this.f320318m = f17;
                this.f320309d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                C3662g c3662g;
                C3662g c3662g2;
                ConstraintLayoutScope constraintLayoutScope;
                Modifier.Companion companion;
                f fVar;
                InterfaceC3048a interfaceC3048a2;
                int i15;
                String text;
                EgdsTextGraphicFragment egdsTextGraphicFragment;
                EgdsTextGraphicFragment.OnEGDSPlainText onEGDSPlainText;
                Modifier.Companion companion2;
                EGDSSearchPlaybackFragment.Icon icon;
                EgdsTextGraphicFragment egdsTextGraphicFragment2;
                EgdsTextGraphicFragment.OnEGDSPlainText onEGDSPlainText2;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f320310e.getHelpersHashCode();
                this.f320310e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope2 = this.f320310e;
                interfaceC3048a.mo12271u(1096722824);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope2.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                String text2 = this.f320312g.getPrimary().getText();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-518810817);
                boolean zMo12277w = interfaceC3048a.mo12277w(this.f320313h) | interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12277w(this.f320314i) | interfaceC3048a.mo12277w(this.f320315j);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90255a(this.f320313h, c3662gM15585c, this.f320314i, this.f320315j);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope2.m15580o(companion3, c3662gM15583a, (Function1) objMo12199O);
                AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
                long jM223039a = C71323b.m223039a(C18515R.color.search_playback__title__text_color, interfaceC3048a, 0);
                long jM134875e = C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__title__font_size, interfaceC3048a, 0));
                long jM134875e2 = C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__title__font_line_height, interfaceC3048a, 0));
                FontWeight fontWeight = new FontWeight(C71327f.m223052c(C18515R.integer.search_playback__title__font_weight, interfaceC3048a, 0));
                C33529t.Companion companion4 = C33529t.INSTANCE;
                C2711a4.m10603b(text2, modifierM15580o, jM223039a, jM134875e, null, fontWeight, abstractC7402nM63398a, 0L, null, null, jM134875e2, companion4.m99604b(), false, this.f320316k ? Integer.MAX_VALUE : 1, 0, null, null, interfaceC3048a, 0, 48, 119696);
                interfaceC3048a.mo12271u(-518767742);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12277w(this.f320314i) | interfaceC3048a.mo12277w(this.f320315j) | interfaceC3048a.mo12277w(this.f320313h);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(c3662gM15583a, c3662gM15585c, this.f320314i, this.f320315j, this.f320313h);
                    c3662g = c3662gM15585c;
                    interfaceC3048a.mo12187I(objMo12199O2);
                } else {
                    c3662g = c3662gM15585c;
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope2.m15580o(companion3, c3662gM15584b, (Function1) objMo12199O2);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                EGDSSearchPlaybackFragment.Secondary secondary = (EGDSSearchPlaybackFragment.Secondary) CollectionsKt.m123365x0(this.f320312g.m134585f(), 0);
                String text3 = (secondary == null || (egdsTextGraphicFragment2 = secondary.getEgdsTextGraphicFragment()) == null || (onEGDSPlainText2 = egdsTextGraphicFragment2.getOnEGDSPlainText()) == null) ? null : onEGDSPlainText2.getText();
                interfaceC3048a.mo12271u(-315308037);
                if (text3 == null) {
                    c3662g2 = c3662g;
                    constraintLayoutScope = constraintLayoutScope2;
                    fVar = this;
                    companion = companion3;
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    AbstractC7402n abstractC7402nM63398a2 = C21573d.m63398a();
                    c3662g2 = c3662g;
                    constraintLayoutScope = constraintLayoutScope2;
                    companion = companion3;
                    fVar = this;
                    C2711a4.m10603b(text3, C1998d1.m7352o(companion3, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), C71323b.m223039a(C18515R.color.search_playback__label__text_color, interfaceC3048a, 0), C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_size, interfaceC3048a, 0)), null, new FontWeight(C71327f.m223052c(C18515R.integer.search_playback__label__font_weight, interfaceC3048a, 0)), abstractC7402nM63398a2, 0L, null, null, C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_line_height, interfaceC3048a, 0)), companion4.m99604b(), false, this.f320316k ? Integer.MAX_VALUE : 1, 0, null, null, interfaceC3048a, 0, 48, 119696);
                    interfaceC3048a2 = interfaceC3048a;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                String str = fVar.f320317l;
                if (str != null) {
                    text = str;
                    i15 = 1;
                } else {
                    i15 = 1;
                    EGDSSearchPlaybackFragment.Secondary secondary2 = (EGDSSearchPlaybackFragment.Secondary) CollectionsKt.m123365x0(fVar.f320312g.m134585f(), 1);
                    text = (secondary2 == null || (egdsTextGraphicFragment = secondary2.getEgdsTextGraphicFragment()) == null || (onEGDSPlainText = egdsTextGraphicFragment.getOnEGDSPlainText()) == null) ? null : onEGDSPlainText.getText();
                }
                interfaceC3048a2.mo12271u(-315264224);
                if (text == null) {
                    companion2 = companion;
                } else {
                    Modifier.Companion companion6 = companion;
                    Modifier modifierM15206a = C3519q2.m15206a(companion6, "SearchPlaybackNumOfTravelersText");
                    AbstractC7402n abstractC7402nM63398a3 = C21573d.m63398a();
                    companion2 = companion6;
                    C2711a4.m10603b(text, modifierM15206a, C71323b.m223039a(C18515R.color.search_playback__label__text_color, interfaceC3048a2, 0), C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_size, interfaceC3048a2, 0)), null, new FontWeight(C71327f.m223052c(C18515R.integer.search_playback__label__font_weight, interfaceC3048a2, 0)), abstractC7402nM63398a3, 0L, null, null, C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_line_height, interfaceC3048a2, 0)), companion4.m99604b(), false, fVar.f320316k ? Integer.MAX_VALUE : i15, 0, null, null, interfaceC3048a, 48, 48, 119696);
                    interfaceC3048a2 = interfaceC3048a;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction onEGDSShowSearchFormAction = fVar.f320312g.getShowAction().getOnEGDSShowSearchFormAction();
                String token = (onEGDSShowSearchFormAction == null || (icon = onEGDSShowSearchFormAction.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048a2.mo12271u(-518660048);
                if (token != null) {
                    C62959d c62959d = new C62959d(token, "edit", uh1.SMALL, null, null, null, 56, null);
                    interfaceC3048a2.mo12271u(-315216666);
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    InterfaceC3048a.Companion companion7 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O3 == companion7.m12453a()) {
                        objMo12199O3 = c.f320306d;
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(companion2, false, (Function1) objMo12199O3, 1, null);
                    interfaceC3048a2.mo12271u(-315212545);
                    boolean zMo12277w2 = interfaceC3048a2.mo12277w(fVar.f320318m);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (zMo12277w2 || objMo12199O4 == companion7.m12453a()) {
                        objMo12199O4 = new d(fVar.f320318m);
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    C62963h.m195963d(constraintLayoutScope.m15580o(modifierM241498f, c3662g2, (Function1) objMo12199O4), c62959d, Integer.valueOf(C18515R.color.search_playback__icon__fill_color), null, "SearchPlaybackEditIcon", null, interfaceC3048a2, (C62959d.f251130g << 3) | 24576, 40);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
                if (fVar.f320310e.getHelpersHashCode() != helpersHashCode) {
                    fVar.f320311f.invoke();
                }
            }
        }

        public a(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, float f14, float f15, float f16, boolean z14, String str, float f17) {
            this.f320290d = eGDSSearchPlaybackFragment;
            this.f320291e = f14;
            this.f320292f = f15;
            this.f320293g = f16;
            this.f320294h = z14;
            this.f320295i = str;
            this.f320296j = f17;
        }

        /* renamed from: a */
        public final void m245623a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-997804116, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.playback.SearchPlayback.<anonymous> (SearchPlayback.kt:83)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SearchPlaybackContentParent");
            EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment = this.f320290d;
            float f14 = this.f320291e;
            float f15 = this.f320292f;
            float f16 = this.f320293g;
            boolean z14 = this.f320294h;
            String str = this.f320295i;
            float f17 = this.f320296j;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM15206a, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new f(constraintLayoutScope, 6, pairM15574j.m122968b(), eGDSSearchPlaybackFragment, f14, f15, f16, z14, str, f17)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m245623a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m245613g(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(226105964);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(226105964, i16, -1, "com.eg.shareduicomponents.searchtools.forms.internal.playback.SearchFormPlaybackLoadingComponent (SearchPlayback.kt:223)");
            }
            modifier3 = modifier4;
            C18436j.m46020j(true, C3519q2.m15206a(C2043r1.m7573h(modifier4, 0.0f, 1, null), "SearchFormPlaybackLoading"), null, null, null, false, false, false, null, null, C78194a.f320269a.m245603a(), interfaceC3048aMo12172C, 6, 6, 1020);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vp2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78202i.m245614h(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m245614h(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245613g(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245615i(@org.jetbrains.annotations.NotNull final l10.EGDSSearchPlaybackFragment r25, tz2.InterfaceC74590v r26, java.lang.String r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.p019ui.focus.C3143y r29, boolean r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vp2.C78202i.m245615i(l10.v0, tz2.v, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.focus.y, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m245616j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m245617k(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m245618l(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
        m245622p(eGDSSearchPlaybackFragment, interfaceC74590v);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m245619m(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, InterfaceC74590v interfaceC74590v, String str, Function0 function0, C3143y c3143y, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245615i(eGDSSearchPlaybackFragment, interfaceC74590v, str, function0, c3143y, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m245620n(@NotNull final Modifier modifier, @NotNull final EgdsButton closeButton, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(891419343);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(891419343, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.playback.SearchPlaybackCollapseButton (SearchPlayback.kt:266)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            EGDSButtonKt.m45618g(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), onClick, modifier, AbstractC82436f.d.f340245d, closeButton.getPrimary(), null, false, false, false, null, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | 3078 | ((i15 << 6) & 896), 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vp2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78202i.m245621o(modifier, closeButton, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m245621o(Modifier modifier, EgdsButton egdsButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245620n(modifier, egdsButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m245622p(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, InterfaceC74590v interfaceC74590v) {
        EGDSSearchPlaybackFragment.Analytics analytics;
        EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction onEGDSShowSearchFormAction = eGDSSearchPlaybackFragment.getShowAction().getOnEGDSShowSearchFormAction();
        if (onEGDSShowSearchFormAction == null || (analytics = onEGDSShowSearchFormAction.getAnalytics()) == null) {
            return;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), null));
    }
}
