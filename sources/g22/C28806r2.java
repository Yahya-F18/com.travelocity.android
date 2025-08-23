package g22;

import androidx.compose.foundation.C2258n;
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
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.AndroidPopup_androidKt;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import c22.C7433c;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import f22.InterfaceC26297a;
import g22.C28806r2;
import i22.C33536c;
import java.util.List;
import kotlin.C31267r;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90409h;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vm0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import qq1.C62919e0;
import tc3.AbstractC72106j;
import vq1.C78226i;
import y12.AbstractC84659x0;
import y12.Action;
import y12.ClientSideAnalytics;
import y12.PopUpMessage;
import y12.TemplateComponent;
import y12.TooltipConfig;

/* compiled from: TextIconTooltip.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a^\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00040\u000eH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aj\u0010\u001b\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00182\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00040\u000eH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aD\u0010\u001d\u001a\u00020\u00042\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00182!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00040\u000eH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006$²\u0006\u000e\u0010#\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "", "s", "(Ly12/u0;Lf22/a;Landroidx/compose/runtime/a;I)V", "Ll2/v;", "topPadding", "Ly12/l0;", "content", "Lkotlin/Function0;", "onDismiss", "onPresented", "Lkotlin/Function1;", "Ly12/b;", "Lkotlin/ParameterName;", "name", "action", "onLinkClick", "q", "(JLy12/l0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "title", "", "Ly12/x0;", "tooltipContents", "E", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "n", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ly12/w0;", "", "I", "(Ly12/w0;)Z", "disclaimerVisible", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.r2 */
/* loaded from: classes19.dex */
public final class C28806r2 {

    /* compiled from: TextIconTooltip.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g22.r2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PopUpMessage f106879d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f106880e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f106881f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Action, Unit> f106882g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PopUpMessage popUpMessage, Function0<Unit> function0, Function0<Unit> function02, Function1<? super Action, Unit> function1) {
            this.f106879d = popUpMessage;
            this.f106880e = function0;
            this.f106881f = function02;
            this.f106882g = function1;
        }

        /* renamed from: a */
        public final void m85837a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(458477856, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Popup.<anonymous> (TextIconTooltip.kt:118)");
            }
            C28806r2.m85806E(this.f106879d.getTitle(), this.f106879d.m266366c(), this.f106880e, this.f106881f, this.f106882g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85837a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextIconTooltip.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g22.r2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f106883d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f106884e;

        /* renamed from: f */
        public final /* synthetic */ String f106885f;

        /* renamed from: g */
        public final /* synthetic */ List<AbstractC84659x0> f106886g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Action, Unit> f106887h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<Unit> function0, Function0<Unit> function02, String str, List<? extends AbstractC84659x0> list, Function1<? super Action, Unit> function1) {
            this.f106883d = function0;
            this.f106884e = function02;
            this.f106885f = str;
            this.f106886g = list;
            this.f106887h = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m85839h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m85840g(InterfaceC3048a interfaceC3048a, int i14) {
            Function1<Action, Unit> function1;
            int i15;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(231863212, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.TooltipPopupCard.<anonymous> (TextIconTooltip.kt:144)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-1471182968);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f106883d);
            final Function0<Unit> function0 = this.f106883d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: g22.s2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28806r2.b.m85839h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM7573h, "POPUP_CARD", false, false, (Function0) objMo12199O, 4, null);
            Function0<Unit> function02 = this.f106884e;
            String str = this.f106885f;
            List<AbstractC84659x0> list = this.f106886g;
            Function1<Action, Unit> function12 = this.f106887h;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245677h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i16), c18518c.m48120B5(interfaceC3048a, i16), 0.0f, c18518c.m48120B5(interfaceC3048a, i16), 4, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (str == null || StringsKt.m130339n0(str)) {
                str = null;
            }
            interfaceC3048a.mo12271u(346854263);
            if (str == null) {
                function1 = function12;
                i15 = 0;
            } else {
                function1 = function12;
                i15 = 0;
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(C3519q2.m15206a(companion, "POPUP_TITLE"), 0.0f, 0.0f, 0.0f, c18518c.m48516z4(interfaceC3048a, i16), 7, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048a.mo12262r();
            C28806r2.m85824n(list, function1, interfaceC3048a, i15);
            interfaceC3048a.mo12244l();
            C90409h.m93165c(function02, interfaceC3048a, i15);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85840g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m85802A(TooltipConfig tooltipConfig, InterfaceC26297a interfaceC26297a) {
        ClientSideAnalytics impressionAnalytics = tooltipConfig.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            interfaceC26297a.mo78035q0(impressionAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m85803B(TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85829s(templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final boolean m85804C(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: D */
    public static final void m85805D(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: E */
    public static final void m85806E(final String str, final List<? extends AbstractC84659x0> list, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super Action, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(125429743);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(125429743, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.TooltipPopupCard (TextIconTooltip.kt:135)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2813t.m11183a(C3519q2.m15206a(C2043r1.m7572g(Modifier.INSTANCE, 0.75f), "POPUP_CARD"), C2329e.m8720d(C18518c.f60317a.m48115B0(interfaceC3048aMo12172C, C18518c.f60318b)), C18516a.f60310a.m47206S3(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, C18526k.f60332a.m48612e(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), C76975c.m241308e(231863212, true, new b(function02, function0, str, list, function1), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572870, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.h2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28806r2.m85807F(str, list, function0, function02, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m85807F(String str, List list, Function0 function0, Function0 function02, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85806E(str, list, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final boolean m85810I(TooltipConfig tooltipConfig) {
        List<AbstractC84659x0> listM266366c;
        String title = tooltipConfig.getMessage().getTitle();
        return (title != null && (StringsKt.m130339n0(title) ^ true)) || ((listM266366c = tooltipConfig.getMessage().m266366c()) != null && (listM266366c.isEmpty() ^ true));
    }

    /* renamed from: n */
    public static final void m85824n(final List<? extends AbstractC84659x0> list, final Function1<? super Action, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1530853461);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1530853461, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.PopUpMessageContent (TextIconTooltip.kt:180)");
            }
            if (list != null) {
                int i17 = 0;
                for (Object obj : list) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        C41063f.m123537x();
                    }
                    final AbstractC84659x0 abstractC84659x0 = (AbstractC84659x0) obj;
                    if (abstractC84659x0 instanceof AbstractC84659x0.InlineLink) {
                        interfaceC3048aMo12172C.mo12271u(995713412);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM99622g = C33536c.m99622g(C3519q2.m15206a(companion, "POPUP_CONTENT_INLINE_LINK"), i17 > 0, C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, 4, null);
                        AbstractC84659x0.InlineLink inlineLink = (AbstractC84659x0.InlineLink) abstractC84659x0;
                        AbstractC72106j.c cVar = new AbstractC72106j.c(inlineLink.getText(), inlineLink.getTextSize(), false, false, 0.0f, 0, null, 124, null);
                        interfaceC3048aMo12172C.mo12271u(-1491886111);
                        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(abstractC84659x0) | ((i16 & 112) == 32);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: g22.e2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C28806r2.m85825o(function1, abstractC84659x0);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18409b0.m45711a(cVar, modifierM99622g, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (abstractC84659x0 instanceof AbstractC84659x0.PlainText) {
                        interfaceC3048aMo12172C.mo12271u(996285796);
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        C18465v0.m46468a(((AbstractC84659x0.PlainText) abstractC84659x0).getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "POPUP_CONTENT_PLAIN_TEXT"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(996580606);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    i17 = i18;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.i2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C28806r2.m85826p(list, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m85825o(Function1 function1, AbstractC84659x0 abstractC84659x0) {
        function1.invoke(((AbstractC84659x0.InlineLink) abstractC84659x0).getAction());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m85826p(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85824n(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m85827q(final long j14, final PopUpMessage popUpMessage, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super Action, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(873130147);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12286z(j14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(popUpMessage) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(873130147, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Popup (TextIconTooltip.kt:105)");
            }
            C3640n c3640n = new C3640n(true, false, false, false, 14, (DefaultConstructorMarker) null);
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            AndroidPopup_androidKt.m15493c(null, C42766o.m134819a(0, (int) interfaceC42755d.mo6765w1(interfaceC42755d.mo6761o(j14))), function0, c3640n, C76975c.m241308e(458477856, true, new a(popUpMessage, function0, function02, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 896) | 27648, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28806r2.m85828r(j14, popUpMessage, function0, function02, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m85828r(long j14, PopUpMessage popUpMessage, Function0 function0, Function0 function02, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85827q(j14, popUpMessage, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m85829s(@NotNull final TemplateComponent element, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1886012103);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(element) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1886012103, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.TextIconTooltip (TextIconTooltip.kt:50)");
            }
            final TooltipConfig tooltip = element.getElement().getConfig().getTooltip();
            if (tooltip == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.j2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28806r2.m85830t(element, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (tooltip.getTitle() == null || StringsKt.m130339n0(tooltip.getTitle().getText())) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.k2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28806r2.m85831u(element, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-226093820);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            long jMo163778c = C62919e0.m195864k(tooltip.getTitle(), null, 0, 3, null).mo163778c(interfaceC3048aMo12172C, AbstractC52073a.f208120e);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(1655516321);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: g22.l2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28806r2.m85836z(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM31224c = C7433c.m31224c(C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O2, 7, null), element.getElement().getMetadata().getAccessibilityNode());
            String str = "POPUP" + element.getId();
            interfaceC3048aMo12172C.mo12271u(1655522720);
            int i17 = i16 & 112;
            boolean z14 = true;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tooltip) | (i17 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel)));
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: g22.m2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28806r2.m85802A(tooltip, viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C31267r.m93182c(C78226i.m245677h(modifierM31224c, str, false, false, (Function0) objMo12199O3, 6, null), tooltip.getTitle(), tooltip.getIcon(), vm0.f204870h, interfaceC3048aMo12172C, 3072, 0);
            interfaceC3048aMo12172C.mo12271u(1655530975);
            if (m85804C(interfaceC53449i1) && m85810I(tooltip)) {
                interfaceC3048aMo12172C.mo12271u(1655532926);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: g22.n2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28806r2.m85832v(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                final Function0 function0 = (Function0) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1655534981);
                boolean z15 = i17 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel));
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: g22.o2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C28806r2.m85833w(viewModel, (Action) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function1 function1 = (Function1) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1655541418);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: g22.p2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28806r2.m85834x(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C21020d.m61607a(true, (Function0) objMo12199O6, interfaceC3048aMo12172C, 54, 0);
                PopUpMessage message = tooltip.getMessage();
                interfaceC3048aMo12172C.mo12271u(1655549768);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tooltip);
                if (i17 != 32 && ((i16 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                    z14 = false;
                }
                boolean z16 = zMo12203Q2 | z14;
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: g22.q2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28806r2.m85835y(tooltip, viewModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                m85827q(jMo163778c, message, function0, (Function0) objMo12199O7, function1, interfaceC3048aMo12172C, 384);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: g22.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28806r2.m85803B(element, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m85830t(TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85829s(templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m85831u(TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85829s(templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m85832v(InterfaceC53449i1 interfaceC53449i1) {
        m85805D(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m85833w(InterfaceC26297a interfaceC26297a, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        interfaceC26297a.mo78035q0(action.getAnalytics());
        interfaceC26297a.onAction(new AbstractC5880b.OnPopupLinkClick(action.getUrl()));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m85834x(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m85835y(TooltipConfig tooltipConfig, InterfaceC26297a interfaceC26297a) {
        ClientSideAnalytics impressionAnalytics = tooltipConfig.getMessage().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            interfaceC26297a.mo78035q0(impressionAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m85836z(InterfaceC53449i1 interfaceC53449i1) {
        m85805D(interfaceC53449i1, true);
        return Unit.f159932a;
    }
}
