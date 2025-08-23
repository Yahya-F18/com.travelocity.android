package eq2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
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
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import db3.C21573d;
import gq2.C30574b;
import kotlin.AbstractC7402n;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchPlaybackFragment;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.C42774w;
import p607t1.C71323b;
import p607t1.C71326e;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import re.EgdsTextGraphicFragment;
import re.IconFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import vp2.C78195b;
import yp2.C85872a;

/* compiled from: FocusedSearchCollapsedPlaybackTrigger.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aO\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aA\u0010\u0016\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0000¢\u0006\u0004\b!\u0010\"¨\u0006'²\u0006\f\u0010$\u001a\u00020#8\nX\u008a\u0084\u0002²\u0006\u000e\u0010%\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ll10/v0;", "searchPlayback", "", "useDarkIcon", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "", "onComponentPosition", "Lkotlin/Function0;", "onClick", "p", "(Landroidx/compose/ui/Modifier;Ll10/v0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "j", "(Ll10/v0;Landroidx/compose/runtime/a;I)V", "Lh1/c;", "iconPainter", "", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "iconCount", "iconAccessibility", "w", "(Lh1/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "eGDSSearchPlayback", "Ltz2/v;", "tracking", "F", "(Ll10/v0;Ltz2/v;)V", "", "textWidth", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "trailingContentWidth", "E", "(III)Z", "", "scale", "maxRowWidth", "isEllipsisRequired", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eq2.m */
/* loaded from: classes2.dex */
public final class C25464m {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq2.m$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f91802d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f91802d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f91802d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eq2.m$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f91803d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f91804e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f91805f;

        /* renamed from: g */
        public final /* synthetic */ EGDSSearchPlaybackFragment f91806g;

        /* renamed from: h */
        public final /* synthetic */ float f91807h;

        /* renamed from: i */
        public final /* synthetic */ float f91808i;

        /* renamed from: j */
        public final /* synthetic */ float f91809j;

        /* renamed from: k */
        public final /* synthetic */ float f91810k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, float f14, float f15, float f16, float f17) {
            super(2);
            this.f91804e = constraintLayoutScope;
            this.f91805f = function0;
            this.f91806g = eGDSSearchPlaybackFragment;
            this.f91807h = f14;
            this.f91808i = f15;
            this.f91809j = f16;
            this.f91810k = f17;
            this.f91803d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Object obj;
            Modifier.Companion companion;
            EgdsTextGraphicFragment.Graphic graphic;
            EgdsTextGraphicFragment.Graphic graphic2;
            EgdsTextGraphicFragment.Graphic graphic3;
            EgdsTextGraphicFragment.Graphic graphic4;
            EgdsTextGraphicFragment.OnEGDSPlainText onEGDSPlainText;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f91804e.getHelpersHashCode();
            this.f91804e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f91804e;
            interfaceC3048a.mo12271u(2086533469);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            String text = this.f91806g.getPrimary().getText();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1179622243);
            boolean zMo12277w = interfaceC3048a.mo12277w(this.f91807h) | interfaceC3048a.mo12277w(this.f91808i) | interfaceC3048a.mo12277w(this.f91809j);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(this.f91807h, this.f91808i, this.f91809j);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion2, c3662gM15583a, (Function1) objMo12199O);
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            long jM223039a = C71323b.m223039a(C18515R.color.search_playback__title__text_color, interfaceC3048a, 0);
            long jM134875e = C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__title__font_size, interfaceC3048a, 0));
            long jM134875e2 = C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__title__font_line_height, interfaceC3048a, 0));
            FontWeight fontWeight = new FontWeight(C71327f.m223052c(C18515R.integer.search_playback__title__font_weight, interfaceC3048a, 0));
            C33529t.Companion companion3 = C33529t.INSTANCE;
            C2711a4.m10603b(text, modifierM15580o, jM223039a, jM134875e, null, fontWeight, abstractC7402nM63398a, 0L, null, null, jM134875e2, companion3.m99604b(), false, 1, 0, null, null, interfaceC3048a, 0, 3120, 119696);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(-1179586988);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1179583424);
            boolean zMo12268t = interfaceC3048a2.mo12268t(c3662gM15583a) | interfaceC3048a2.mo12277w(this.f91808i) | interfaceC3048a2.mo12277w(this.f91810k) | interfaceC3048a2.mo12277w(this.f91809j) | interfaceC3048a2.mo12277w(this.f91807h);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new d(c3662gM15583a, this.f91808i, this.f91810k, this.f91809j, this.f91807h);
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion2, c3662gM15584b, (Function1) objMo12199O3);
            interfaceC3048a2.mo12271u(-1179567875);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (objMo12199O4 == companion4.m12453a()) {
                objMo12199O4 = new e(interfaceC53449i1);
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15580o2, (Function1) objMo12199O4);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM14150a);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsTextGraphicFragment egdsTextGraphicFragmentM91259a = C30574b.m91259a(this.f91806g, 0);
            String text2 = (egdsTextGraphicFragmentM91259a == null || (onEGDSPlainText = egdsTextGraphicFragmentM91259a.getOnEGDSPlainText()) == null) ? null : onEGDSPlainText.getText();
            EgdsTextGraphicFragment egdsTextGraphicFragmentM91259a2 = C30574b.m91259a(this.f91806g, 1);
            EgdsTextGraphicFragment.OnEGDSPlainText onEGDSPlainText2 = egdsTextGraphicFragmentM91259a2 != null ? egdsTextGraphicFragmentM91259a2.getOnEGDSPlainText() : null;
            EgdsTextGraphicFragment.OnEGDSGraphicText onEGDSGraphicText = egdsTextGraphicFragmentM91259a2 != null ? egdsTextGraphicFragmentM91259a2.getOnEGDSGraphicText() : null;
            EgdsTextGraphicFragment egdsTextGraphicFragmentM91259a3 = C30574b.m91259a(this.f91806g, 2);
            EgdsTextGraphicFragment.OnEGDSGraphicText onEGDSGraphicText2 = egdsTextGraphicFragmentM91259a3 != null ? egdsTextGraphicFragmentM91259a3.getOnEGDSGraphicText() : null;
            interfaceC3048a2.mo12271u(2005295255);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (objMo12199O5 == companion4.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(2005297871);
            if (text2 != null) {
                if (((onEGDSGraphicText == null || (graphic4 = onEGDSGraphicText.getGraphic()) == null) ? null : graphic4.getIconFragment()) != null) {
                    int iM134846g = C42769r.m134846g(C85872a.m269598f(text2, interfaceC3048a2, 0).getSize());
                    float fM134846g = C42769r.m134846g(C85872a.m269598f(onEGDSGraphicText.getText(), interfaceC3048a2, 0).getSize());
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    C25464m.m75478n(interfaceC53449i12, C25464m.m75463E(iM134846g, C25464m.m75475k(interfaceC53449i1), ((int) (fM134846g + C20502s.m59797d(c18518c.m48144E5(interfaceC3048a2, i15), null, interfaceC3048a2, 0, 1))) + (((onEGDSGraphicText2 == null || (graphic3 = onEGDSGraphicText2.getGraphic()) == null) ? null : graphic3.getIconFragment()) != null ? (int) (C42769r.m134846g(C85872a.m269598f(onEGDSGraphicText2.getText(), interfaceC3048a2, 0).getSize()) + C20502s.m59797d(c18518c.m48144E5(interfaceC3048a2, i15), null, interfaceC3048a2, 0, 1)) : 0)));
                }
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(2005336223);
            if (text2 == null) {
                obj = null;
                companion = companion2;
            } else {
                AbstractC7402n abstractC7402nM63398a2 = C21573d.m63398a();
                obj = null;
                companion = companion2;
                C2711a4.m10603b(text2, C25464m.m75477m(interfaceC53449i12) ? InterfaceC2035o1.m7538e(c2038p1, C1998d1.m7352o(companion2, 0.0f, 0.0f, this.f91808i, 0.0f, 11, null), 1.0f, false, 2, null) : C1998d1.m7352o(companion2, 0.0f, 0.0f, this.f91808i, 0.0f, 11, null), C71323b.m223039a(C18515R.color.search_playback__label__text_color, interfaceC3048a2, 0), C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_size, interfaceC3048a2, 0)), null, new FontWeight(C71327f.m223052c(C18515R.integer.search_playback__label__font_weight, interfaceC3048a2, 0)), abstractC7402nM63398a2, 0L, null, null, C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_line_height, interfaceC3048a2, 0)), companion3.m99604b(), false, 1, 0, null, null, interfaceC3048a, 0, 3120, 119696);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(2005373327);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (objMo12199O6 == companion4.m12453a()) {
                objMo12199O6 = f.f91820d;
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            interfaceC3048a2.mo12262r();
            Modifier.Companion companion6 = companion;
            C2711a4.m10603b("•", C77028m.m241498f(companion6, false, (Function1) objMo12199O6, 1, obj), C71323b.m223039a(C18515R.color.search_playback__label__text_color, interfaceC3048a2, 0), C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_size, interfaceC3048a2, 0)), null, new FontWeight(C71327f.m223052c(C18515R.integer.search_playback__label__font_weight, interfaceC3048a2, 0)), C21573d.m63398a(), 0L, null, null, C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_line_height, interfaceC3048a2, 0)), 0, false, 1, 0, null, null, interfaceC3048a, 6, 3072, 121744);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
            if (((onEGDSGraphicText == null || (graphic2 = onEGDSGraphicText.getGraphic()) == null) ? null : graphic2.getIconFragment()) != null) {
                interfaceC3048a3.mo12271u(2037911395);
                String text3 = onEGDSGraphicText.getText();
                IconFragment iconFragment = onEGDSGraphicText.getGraphic().getIconFragment();
                if (iconFragment != null) {
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C62963h.m195970k(iconFragment.getToken(), "icon__", C18515R.drawable.icon__person, interfaceC3048a3, 48, 0), interfaceC3048a3, 0);
                    String description = iconFragment.getDescription();
                    String accessibility = onEGDSGraphicText.getAccessibility();
                    if (accessibility == null) {
                        accessibility = "";
                    }
                    C25464m.m75487w(abstractC31158cM223049c, description, text3, accessibility, C1998d1.m7352o(companion6, C18518c.f60317a.m48112A5(interfaceC3048a3, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048a, 0, 0);
                    interfaceC3048a3 = interfaceC3048a;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a3.mo12262r();
            } else {
                interfaceC3048a3.mo12271u(2038820532);
                String text4 = onEGDSPlainText2 != null ? onEGDSPlainText2.getText() : null;
                if (text4 != null) {
                    C2711a4.m10603b(text4, C1998d1.m7352o(companion6, this.f91808i, 0.0f, 0.0f, 0.0f, 14, null), C71323b.m223039a(C18515R.color.search_playback__label__text_color, interfaceC3048a3, 0), C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_size, interfaceC3048a3, 0)), null, new FontWeight(C71327f.m223052c(C18515R.integer.search_playback__label__font_weight, interfaceC3048a3, 0)), C21573d.m63398a(), 0L, null, null, C42774w.m134875e(C71327f.m223050a(C18515R.dimen.search_playback__label__font_line_height, interfaceC3048a3, 0)), companion3.m99604b(), false, 1, 0, null, null, interfaceC3048a, 0, 3120, 119696);
                    interfaceC3048a3 = interfaceC3048a;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a3.mo12262r();
            }
            interfaceC3048a3.mo12271u(2005466829);
            if (((onEGDSGraphicText2 == null || (graphic = onEGDSGraphicText2.getGraphic()) == null) ? null : graphic.getIconFragment()) != null) {
                String text5 = onEGDSGraphicText2.getText();
                IconFragment iconFragment2 = onEGDSGraphicText2.getGraphic().getIconFragment();
                if (iconFragment2 != null) {
                    AbstractC31158c abstractC31158cM223049c2 = C71326e.m223049c(C62963h.m195970k(iconFragment2.getToken(), "icon__", C18515R.drawable.icon__room, interfaceC3048a3, 48, 0), interfaceC3048a3, 0);
                    String description2 = iconFragment2.getDescription();
                    String accessibility2 = onEGDSGraphicText2.getAccessibility();
                    C25464m.m75487w(abstractC31158cM223049c2, description2, text5, accessibility2 != null ? accessibility2 : "", C1998d1.m7352o(companion6, C18518c.f60317a.m48112A5(interfaceC3048a3, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048a3, 0, 0);
                    Unit unit4 = Unit.f159932a;
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f91804e.getHelpersHashCode() != helpersHashCode) {
                this.f91805f.invoke();
            }
        }
    }

    /* compiled from: FocusedSearchCollapsedPlaybackTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq2.m$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f91811d;

        /* renamed from: e */
        public final /* synthetic */ float f91812e;

        /* renamed from: f */
        public final /* synthetic */ float f91813f;

        public c(float f14, float f15, float f16) {
            this.f91811d = f14;
            this.f91812e = f15;
            this.f91813f = f16;
        }

        /* renamed from: a */
        public final void m75491a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), this.f91811d, 0.0f, 4, null);
            C3660f.m15637p(constrainAs, constrainAs.getParent().getStart(), constrainAs.getParent().getEnd(), this.f91812e, this.f91813f, 0.0f, 0.0f, 0.0f, 112, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m75491a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FocusedSearchCollapsedPlaybackTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq2.m$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f91814d;

        /* renamed from: e */
        public final /* synthetic */ float f91815e;

        /* renamed from: f */
        public final /* synthetic */ float f91816f;

        /* renamed from: g */
        public final /* synthetic */ float f91817g;

        /* renamed from: h */
        public final /* synthetic */ float f91818h;

        public d(C3662g c3662g, float f14, float f15, float f16, float f17) {
            this.f91814d = c3662g;
            this.f91815e = f14;
            this.f91816f = f15;
            this.f91817g = f16;
            this.f91818h = f17;
        }

        /* renamed from: a */
        public final void m75492a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            AbstractC3668j.HorizontalAnchor bottom = this.f91814d.getBottom();
            constrainAs.m15651q(constrainAs.getParent().getStart(), bottom, constrainAs.getParent().getEnd(), constrainAs.getParent().getBottom(), (16128 & 16) != 0 ? C42759h.m134762p(0) : this.f91815e, (16128 & 32) != 0 ? C42759h.m134762p(0) : this.f91816f, (16128 & 64) != 0 ? C42759h.m134762p(0) : this.f91817g, (16128 & 128) != 0 ? C42759h.m134762p(0) : this.f91818h, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m75492a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FocusedSearchCollapsedPlaybackTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq2.m$e */
    public static final class e implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f91819d;

        public e(InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f91819d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m75493a(InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            C25464m.m75476l(this.f91819d, C42769r.m134846g(layoutCoordinates.mo14052b()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m75493a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: FocusedSearchCollapsedPlaybackTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq2.m$f */
    public static final class f implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f91820d = new f();

        /* renamed from: a */
        public final void m75494a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m75494a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: FocusedSearchCollapsedPlaybackTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eq2.m$g */
    public static final class g implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSSearchPlaybackFragment f91821d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC31158c f91822e;

        /* renamed from: f */
        public final /* synthetic */ boolean f91823f;

        public g(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, AbstractC31158c abstractC31158c, boolean z14) {
            this.f91821d = eGDSSearchPlaybackFragment;
            this.f91822e = abstractC31158c;
            this.f91823f = z14;
        }

        /* renamed from: a */
        public final void m75495a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47011Kg;
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-905444068, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.focusedsearchentry.playback.FocusedSearchCollapsedPlaybackTriggerButton.<anonymous> (FocusedSearchCollapsedPlaybackTrigger.kt:122)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM12843a = C3080h.m12843a(companion, C2329e.m8723g());
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(modifierM12843a, c18518c.m48412m4(interfaceC3048a, i15));
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            Modifier modifierM6778d = C1882e.m6778d(modifierM7587v, c18516a.m47359Y0(interfaceC3048a, i16), null, 2, null);
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            AbstractC31158c abstractC31158c = this.f91822e;
            EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment = this.f91821d;
            boolean z14 = this.f91823f;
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
            interfaceC3048a.mo12271u(-736997211);
            if (abstractC31158c != null) {
                EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction onEGDSShowSearchFormAction = eGDSSearchPlaybackFragment.getShowAction().getOnEGDSShowSearchFormAction();
                String accessibility = onEGDSShowSearchFormAction != null ? onEGDSShowSearchFormAction.getAccessibility() : null;
                if (z14) {
                    interfaceC3048a.mo12271u(-1775191010);
                    jM47011Kg = c18516a.m46947I4(interfaceC3048a, i16);
                } else {
                    interfaceC3048a.mo12271u(-1775190017);
                    jM47011Kg = c18516a.m47011Kg(interfaceC3048a, i16);
                }
                interfaceC3048a.mo12262r();
                C2801r1.m11139a(abstractC31158c, accessibility, C2043r1.m7587v(companion, c18518c.m48247R4(interfaceC3048a, i15)), jM47011Kg, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C25464m.m75474j(this.f91821d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m75495a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: E */
    public static final boolean m75463E(int i14, int i15, int i16) {
        return (i15 - i16) - i14 < 0;
    }

    /* renamed from: F */
    public static final void m75464F(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, InterfaceC74590v interfaceC74590v) {
        EGDSSearchPlaybackFragment.Analytics analytics;
        EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction onEGDSShowSearchFormAction = eGDSSearchPlaybackFragment.getShowAction().getOnEGDSShowSearchFormAction();
        if (onEGDSShowSearchFormAction == null || (analytics = onEGDSShowSearchFormAction.getAnalytics()) == null || interfaceC74590v == null) {
            return;
        }
        C68042r.m213549l(interfaceC74590v, C78195b.m245606b(analytics));
    }

    /* renamed from: j */
    public static final void m75474j(@NotNull EGDSSearchPlaybackFragment searchPlayback, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment;
        Intrinsics.checkNotNullParameter(searchPlayback, "searchPlayback");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1940911856);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(searchPlayback) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            eGDSSearchPlaybackFragment = searchPlayback;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1940911856, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.focusedsearchentry.playback.FocusedSearchCollapsedPlayback (FocusedSearchCollapsedPlaybackTrigger.kt:149)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
            float fM48517z5 = c18518c.m48517z5(interfaceC3048aMo12172C, i16);
            float fM48112A5 = c18518c.m48112A5(interfaceC3048aMo12172C, i16);
            float fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i16);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), 0.0f, 1, null), "SearchPlaybackContentParent");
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
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, new a(c3673l0), 1, null);
            eGDSSearchPlaybackFragment = searchPlayback;
            C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 6, function0M122968b, searchPlayback, fM48461s5, fM48112A5, fM48128C5, fM48517z5)), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25464m.m75479o(eGDSSearchPlaybackFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final int m75475k(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: l */
    public static final void m75476l(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: m */
    public static final boolean m75477m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m75478n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final Unit m75479o(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75474j(eGDSSearchPlaybackFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b0  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75480p(androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final l10.EGDSSearchPlaybackFragment r31, boolean r32, kotlin.jvm.functions.Function1<? super androidx.compose.p019ui.layout.InterfaceC3348w, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eq2.C25464m.m75480p(androidx.compose.ui.Modifier, l10.v0, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m75481q(InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m75482r(Modifier modifier, EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, boolean z14, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75480p(modifier, eGDSSearchPlaybackFragment, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m75483s(InterfaceC53449i1 interfaceC53449i1, EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, InterfaceC74590v interfaceC74590v, Function0 function0, float f14) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue() && f14 == 1.0f) {
            m75464F(eGDSSearchPlaybackFragment, interfaceC74590v);
            function0.invoke();
        }
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final float m75484t(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: u */
    public static final Unit m75485u(Function1 function1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        function1.invoke(coordinates);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m75486v(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01cc  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75487w(final p275h1.AbstractC31158c r26, final java.lang.String r27, final java.lang.String r28, final java.lang.String r29, androidx.compose.p019ui.Modifier r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eq2.C25464m.m75487w(h1.c, java.lang.String, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m75488x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m75489y(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m75490z(AbstractC31158c abstractC31158c, String str, String str2, String str3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75487w(abstractC31158c, str, str2, str3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
