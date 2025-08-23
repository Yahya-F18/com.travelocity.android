package kotlin;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.C7994h;
import cd3.EnumC7989c;
import cd3.SheetPadding;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C32800g0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: ModifiedCenteredSheet.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0097\u0001\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u001f\u0010 \u001aÈ\u0001\u0010+\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020#2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0019\b\u0002\u0010)\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\t0&¢\u0006\u0002\b(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b+\u0010,\u001a'\u0010-\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b-\u0010.\u001a'\u0010/\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b/\u0010.\u001a!\u00100\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b0\u00101\u001a\u0017\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0000H\u0003¢\u0006\u0004\b3\u00104\"\u0014\u00108\u001a\u0002058CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lcd3/d;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "", "dismissOnGesture", "Lcd3/c;", "sheetSize", "Lkotlin/Function0;", "", "onDismissRequest", "Ll2/h;", "marginWidth", "m", "(Lcd3/d;Landroidx/compose/ui/Modifier;ZLcd3/c;Lkotlin/jvm/functions/Function0;FLandroidx/compose/runtime/a;II)V", "Lcd3/g;", "contentPadding", "onCloseClick", "", "toolbarTitle", "toolbarSubtitle", "", "toolbarRating", "navigationTitle", "navigationItemEnabled", "navigationOnClickLabel", "toolbarButtonContentDescription", "", "Lnd3/e;", "actions", "content", "t", "(Landroidx/compose/ui/Modifier;Lcd3/g;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Lnd3/t;", "navigationIcon", "Landroidx/compose/foundation/layout/f1;", "contentModifier", "navigationButtonContentDescription", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "flexibleContent", "sheetContent", "p", "(Ljava/lang/String;Lnd3/t;Landroidx/compose/foundation/layout/f1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "i", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "k", "A", "(Lcd3/c;FLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "sheetStyle", "C", "(Lcd3/d;Landroidx/compose/runtime/a;I)Lcd3/g;", "Landroidx/compose/ui/graphics/Color;", "B", "(Landroidx/compose/runtime/a;I)J", "centeredSheetBackgroundColor", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.g0 */
/* loaded from: classes2.dex */
public final class C32800g0 {

    /* compiled from: ModifiedCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.g0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f123497d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f123497d = function2;
        }

        /* renamed from: a */
        public final void m97290a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(705193622, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.EmptyCenteredSheet.<anonymous> (ModifiedCenteredSheet.kt:215)");
            }
            this.f123497d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97290a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ModifiedCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.g0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f123498d;

        /* renamed from: e */
        public final /* synthetic */ EnumC7989c f123499e;

        /* renamed from: f */
        public final /* synthetic */ float f123500f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f123501g;

        /* compiled from: ModifiedCenteredSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hr2.g0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f123502d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7990d f123503e;

            public a(Modifier modifier, AbstractC7990d abstractC7990d) {
                this.f123502d = modifier;
                this.f123503e = abstractC7990d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m97293h(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241666u0(semantics, "EGDSCenteredSheet");
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m97294g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1419471458, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.ModifiedCenteredSheet.<anonymous>.<anonymous> (ModifiedCenteredSheet.kt:84)");
                }
                Modifier modifier = this.f123502d;
                interfaceC3048a.mo12271u(-2143444269);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hr2.h0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32800g0.b.a.m97293h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
                SheetPadding sheetPaddingM97263C = C32800g0.m97263C(this.f123503e, interfaceC3048a, AbstractC7990d.e.f41035o);
                Function2<InterfaceC3048a, Integer, Unit> function2M32925b = this.f123503e.m32925b();
                C32800g0.m97283t(modifierM241498f, sheetPaddingM97263C, ((AbstractC7990d.e) this.f123503e).m32937j(), ((AbstractC7990d.e) this.f123503e).getToolbarTitle(), ((AbstractC7990d.e) this.f123503e).getToolbarSubtitle(), ((AbstractC7990d.e) this.f123503e).getToolbarRating(), ((AbstractC7990d.e) this.f123503e).getNavigationTitle(), ((AbstractC7990d.e) this.f123503e).getNavigationItemEnabled(), ((AbstractC7990d.e) this.f123503e).getNavigationOnClickLabel(), ((AbstractC7990d.e) this.f123503e).getNavigationButtonContentDescription(), ((AbstractC7990d.e) this.f123503e).m32930c(), function2M32925b, interfaceC3048a, SheetPadding.f41215e << 3, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m97294g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: ModifiedCenteredSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hr2.g0$b$b, reason: collision with other inner class name */
        public static final class C89763b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f123504d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7990d f123505e;

            public C89763b(Modifier modifier, AbstractC7990d abstractC7990d) {
                this.f123504d = modifier;
                this.f123505e = abstractC7990d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m97296h(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241666u0(semantics, "EGDSCenteredSheet");
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m97297g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(538340935, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.ModifiedCenteredSheet.<anonymous>.<anonymous> (ModifiedCenteredSheet.kt:111)");
                }
                Modifier modifierM7347j = C1998d1.m7347j(this.f123504d, C7994h.m32981a(C32800g0.m97263C(this.f123505e, interfaceC3048a, AbstractC7990d.c.f41033d)));
                interfaceC3048a.mo12271u(-2143396749);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hr2.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32800g0.b.C89763b.m97296h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C32800g0.m97272i(C77028m.m241498f(modifierM7347j, false, (Function1) objMo12199O, 1, null), this.f123505e.m32925b(), interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m97297g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(AbstractC7990d abstractC7990d, EnumC7989c enumC7989c, float f14, Modifier modifier) {
            this.f123498d = abstractC7990d;
            this.f123499e = enumC7989c;
            this.f123500f = f14;
            this.f123501g = modifier;
        }

        /* renamed from: a */
        public final void m97291a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(170750698, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.ModifiedCenteredSheet.<anonymous> (ModifiedCenteredSheet.kt:77)");
            }
            AbstractC7990d abstractC7990d = this.f123498d;
            if (abstractC7990d instanceof AbstractC7990d.e) {
                interfaceC3048a.mo12271u(-169178355);
                C2774l3.m10993a(C32800g0.m97261A(this.f123499e, 0.0f, interfaceC3048a, 0, 2), C2329e.m8720d(C18518c.f60317a.m48294X3(interfaceC3048a, C18518c.f60318b)), C32800g0.m97262B(interfaceC3048a, 0), 0L, null, 0.0f, C76975c.m241308e(-1419471458, true, new a(this.f123501g, this.f123498d), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
                interfaceC3048a.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.c) {
                interfaceC3048a.mo12271u(-167870775);
                C2774l3.m10993a(C32800g0.m97261A(this.f123499e, this.f123500f, interfaceC3048a, 0, 0), C2329e.m8720d(C18518c.f60317a.m48294X3(interfaceC3048a, C18518c.f60318b)), C32800g0.m97262B(interfaceC3048a, 0), 0L, null, 0.0f, C76975c.m241308e(538340935, true, new C89763b(this.f123501g, this.f123498d), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-167122218);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97291a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Modifier m97261A(EnumC7989c enumC7989c, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(2000364317);
        if ((i15 & 2) != 0) {
            f14 = C18518c.f60317a.m48364g4(interfaceC3048a, C18518c.f60318b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2000364317, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.centeredSheetSurfaceModifier (ModifiedCenteredSheet.kt:240)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        interfaceC3048a.mo12271u(1281180243);
        InterfaceC2064y1.Companion companion = InterfaceC2064y1.INSTANCE;
        float fMo6764w = interfaceC42755d.mo6764w(C2007f2.m7417e(companion, interfaceC3048a, 6).mo7244d(interfaceC42755d));
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1281183546);
        float fMo6764w2 = interfaceC42755d.mo6764w(C2007f2.m7415c(companion, interfaceC3048a, 6).mo7242b(interfaceC42755d));
        interfaceC3048a.mo12262r();
        float f15 = 2;
        Modifier modifierM7591z = C2043r1.m7591z(Modifier.INSTANCE, enumC7989c.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH java.lang.String(), 0.0f, ((C42759h) C41123b.m123976n(C42759h.m134760k(enumC7989c.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()), C42759h.m134760k(C42759h.m134762p(C42759h.m134762p(configuration.screenWidthDp) - C42759h.m134762p(f14 * f15))))).m134769v(), C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(configuration.screenHeightDp) - C42759h.m134762p(C18518c.f60317a.m48364g4(interfaceC3048a, C18518c.f60318b) * f15)) - fMo6764w) - fMo6764w2), 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7591z;
    }

    @JvmName
    /* renamed from: B */
    public static final long m97262B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(482864708);
        if (C3049b.m12463J()) {
            C3049b.m12472S(482864708, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.<get-centeredSheetBackgroundColor> (ModifiedCenteredSheet.kt:260)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceHighElevation()) : null;
        long jM47148Pn = colorM13116j == null ? C18516a.f60310a.m47148Pn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47148Pn;
    }

    /* renamed from: C */
    public static final SheetPadding m97263C(AbstractC7990d abstractC7990d, InterfaceC3048a interfaceC3048a, int i14) {
        SheetPadding sheetPadding;
        float fM48348e4;
        float fM48356f4;
        interfaceC3048a.mo12271u(1386772587);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1386772587, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.sheetPadding (ModifiedCenteredSheet.kt:265)");
        }
        if (abstractC7990d.getPadded()) {
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48340d4 = c18518c.m48340d4(interfaceC3048a, i15);
            if (abstractC7990d instanceof AbstractC7990d.b) {
                interfaceC3048a.mo12271u(1429154773);
                fM48348e4 = c18518c.m48308Z3(interfaceC3048a, i15);
            } else {
                interfaceC3048a.mo12271u(1429156608);
                fM48348e4 = c18518c.m48348e4(interfaceC3048a, i15);
            }
            interfaceC3048a.mo12262r();
            if (abstractC7990d instanceof AbstractC7990d.a) {
                interfaceC3048a.mo12271u(1429160123);
                fM48356f4 = c18518c.m48301Y3(interfaceC3048a, i15);
            } else {
                interfaceC3048a.mo12271u(1429162149);
                fM48356f4 = c18518c.m48356f4(interfaceC3048a, i15);
            }
            interfaceC3048a.mo12262r();
            sheetPadding = new SheetPadding(fM48340d4, fM48348e4, fM48356f4, c18518c.m48332c4(interfaceC3048a, i15), null);
        } else {
            float f14 = 0;
            sheetPadding = new SheetPadding(C42759h.m134762p(f14), C42759h.m134762p(f14), C42759h.m134762p(f14), C42759h.m134762p(f14), null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sheetPadding;
    }

    /* renamed from: i */
    public static final void m97272i(final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1877144266);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1877144266, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.EmptyCenteredSheet (ModifiedCenteredSheet.kt:211)");
            }
            m97274k(C3519q2.m15206a(modifier, "centeredSheetContent"), C76975c.m241308e(705193622, true, new a(function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32800g0.m97273j(modifier, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m97273j(Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97272i(modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m97274k(final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(60959114);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(60959114, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.EmptySheet (ModifiedCenteredSheet.kt:223)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32800g0.m97275l(modifier, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m97275l(Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97274k(modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0102  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97276m(@org.jetbrains.annotations.NotNull final cd3.AbstractC7990d r16, androidx.compose.p019ui.Modifier r17, boolean r18, cd3.EnumC7989c r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, float r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32800g0.m97276m(cd3.d, androidx.compose.ui.Modifier, boolean, cd3.c, kotlin.jvm.functions.Function0, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m97277n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m97278o(AbstractC7990d abstractC7990d, Modifier modifier, boolean z14, EnumC7989c enumC7989c, Function0 function0, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97276m(abstractC7990d, modifier, z14, enumC7989c, function0, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97279p(final java.lang.String r36, final nd3.EnumC54971t r37, final androidx.compose.foundation.layout.InterfaceC2006f1 r38, androidx.compose.p019ui.Modifier r39, androidx.compose.p019ui.Modifier r40, java.lang.String r41, java.lang.String r42, java.lang.Float r43, java.lang.String r44, boolean r45, java.lang.String r46, java.util.List<nd3.EGDSToolBarActionItem> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r49, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r50, androidx.compose.runtime.InterfaceC3048a r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32800g0.m97279p(java.lang.String, nd3.t, androidx.compose.foundation.layout.f1, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m97280q(List list, EGDSToolBarActionItem action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EGDSToolBarActionItem eGDSToolBarActionItem = (EGDSToolBarActionItem) it.next();
            if (Intrinsics.m123810e(eGDSToolBarActionItem, action)) {
                eGDSToolBarActionItem.m171038a().invoke();
                return Unit.f159932a;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: r */
    public static final Unit m97281r(String str, EnumC54971t enumC54971t, InterfaceC2006f1 interfaceC2006f1, Modifier modifier, Modifier modifier2, String str2, String str3, Float f14, String str4, boolean z14, String str5, List list, Function0 function0, Function3 function3, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m97279p(str, enumC54971t, interfaceC2006f1, modifier, modifier2, str2, str3, f14, str4, z14, str5, list, function0, function3, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m97282s() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97283t(androidx.compose.p019ui.Modifier r36, final cd3.SheetPadding r37, final kotlin.jvm.functions.Function0<kotlin.Unit> r38, final java.lang.String r39, java.lang.String r40, java.lang.Float r41, java.lang.String r42, boolean r43, java.lang.String r44, final java.lang.String r45, java.util.List<nd3.EGDSToolBarActionItem> r46, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32800g0.m97283t(androidx.compose.ui.Modifier, cd3.g, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m97284u(Modifier modifier, SheetPadding sheetPadding, Function0 function0, String str, String str2, Float f14, String str3, boolean z14, String str4, String str5, List list, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m97283t(modifier, sheetPadding, function0, str, str2, f14, str3, z14, str4, str5, list, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
