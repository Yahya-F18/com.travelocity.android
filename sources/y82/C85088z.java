package y82;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.List;
import k92.C38978a;
import kotlin.C20513v1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import md0.ResidencyDetailsInput;
import md0.m53;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p390ku.InsurtechBenefitDialogHeading;
import p390ku.InsurtechDialogHeading;
import p390ku.InsurtechUIGraphic;
import p390ku.UpfunnelInsurtechSpannableText;
import qq1.C62931l;
import rz2.C66903q;
import t92.C71932b;
import tz2.AbstractC74583o;

/* compiled from: InsurtechDialogHeading.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aA\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/n1;", "insurtechDialogHeading", "Lkotlin/Function0;", "", "onLinkClicked", "Lkotlin/Function2;", "Lmd0/l53;", "Lmd0/m53;", "onResidencyChange", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lku/n1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.z */
/* loaded from: classes19.dex */
public final class C85088z {

    /* compiled from: InsurtechDialogHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.z$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f350302d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "InsurtechDialogHeading$lambda$14$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f350302d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C85088z.m267540h(this.f350302d, p04);
        }
    }

    /* compiled from: InsurtechDialogHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.z$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f350303d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechDialogHeading$lambda$14$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f350303d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C85088z.m267536d(this.f350303d);
        }
    }

    /* renamed from: c */
    public static final void m267535c(@NotNull final InsurtechDialogHeading insurtechDialogHeading, @NotNull final Function0<Unit> onLinkClicked, @NotNull final Function2<? super ResidencyDetailsInput, ? super m53, Unit> onResidencyChange, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        int i17;
        InterfaceC53449i1 interfaceC53449i1;
        Intrinsics.checkNotNullParameter(insurtechDialogHeading, "insurtechDialogHeading");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        Intrinsics.checkNotNullParameter(onResidencyChange, "onResidencyChange");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-675812813);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechDialogHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResidencyChange) ? 256 : 128;
        }
        int i18 = i15;
        if ((i18 & 131) == 130 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-675812813, i18, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechDialogHeading (InsurtechDialogHeading.kt:38)");
            }
            boolean zM116450f = C38978a.m116450f((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(-1227536800);
            Modifier modifierM7352o = zM116450f ? C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null) : Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            Modifier modifierM15206a = C3519q2.m15206a(modifierM7352o, "InsurtechDialogHeading");
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(1707464277);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InsurtechBenefitDialogHeading insurtechBenefitDialogHeading = insurtechDialogHeading.getInsurtechBenefitDialogHeading();
            interfaceC3048aMo12172C.mo12271u(1707473699);
            if (insurtechBenefitDialogHeading == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC53449i1 = interfaceC53449i12;
            } else {
                InsurtechBenefitDialogHeading.Graphic graphic = insurtechBenefitDialogHeading.getGraphic();
                interfaceC3048aMo12172C.mo12271u(1707475330);
                if (graphic == null) {
                    z14 = zM116450f;
                    i16 = 0;
                } else {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierM7573h = C2043r1.m7573h(companion4, 0.0f, 1, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i19 = C18518c.f60318b;
                    Modifier modifierM7352o2 = C1998d1.m7352o(modifierM7573h, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i19), 7, null);
                    z14 = zM116450f;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
                    Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    InsurtechUIGraphic insurtechUIGraphic = graphic.getInsurtechUIGraphic();
                    Modifier modifierMo7508d = c2024l.mo7508d(C2043r1.m7587v(companion4, c18518c.m48509y5(interfaceC3048aMo12172C, i19)), companion.m12802e());
                    i16 = 0;
                    C71932b.m224511b(insurtechUIGraphic, modifierMo7508d, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String header = insurtechBenefitDialogHeading.getHeader();
                if (header == null || StringsKt.m130339n0(header)) {
                    header = null;
                }
                interfaceC3048aMo12172C.mo12271u(1707490628);
                if (header == null) {
                    i17 = i16;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    Modifier modifierM7573h2 = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "InsurtechModulesubheadingtext"), 0.0f, 1, null);
                    int i24 = i16;
                    um0 um0Var = um0.f202304k;
                    EgdsHeading egdsHeading = new EgdsHeading(header, um0Var);
                    C33519j.Companion companion5 = C33519j.INSTANCE;
                    int iM99530f = z14 ? companion5.m99530f() : companion5.m99525a();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i17 = i24;
                    C62931l.m195906b(modifierM7573h2, egdsHeading, null, um0Var, iM99530f, interfaceC3048a2, 3078, 4);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                Modifier.Companion companion6 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i25 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion6, c18518c2.m48517z5(interfaceC3048a2, i25)), interfaceC3048a2, i17);
                InsurtechBenefitDialogHeading.SubHeader subHeader = insurtechBenefitDialogHeading.getSubHeader();
                interfaceC3048a2.mo12271u(1707508471);
                if (subHeader == null) {
                    interfaceC53449i1 = interfaceC53449i12;
                } else {
                    UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText = subHeader.getUpfunnelInsurtechSpannableText();
                    C2008g.f fVarM7421b = c2008g.m7421b();
                    interfaceC3048a2.mo12271u(858840223);
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (objMo12199O2 == companion3.m12453a()) {
                        objMo12199O2 = new a(interfaceC53449i12);
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    Function1 function1 = (Function1) ((KFunction) objMo12199O2);
                    interfaceC3048a2.mo12271u(858842118);
                    if ((i18 & 896) == 256) {
                        i17 = 1;
                    }
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (i17 != 0 || objMo12199O3 == companion3.m12453a()) {
                        objMo12199O3 = new Function3() { // from class: y82.x
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C85088z.m267538f(onResidencyChange, (ResidencyDetailsInput) obj, (m53) obj2, (List) obj3);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    interfaceC53449i1 = interfaceC53449i12;
                    C84985a3.m267263f(upfunnelInsurtechSpannableText, fVarM7421b, function1, (Function3) objMo12199O3, C1998d1.m7348k(companion6, c18518c2.m48112A5(interfaceC3048a2, i25)), false, interfaceC3048a3, 432, 32);
                    interfaceC3048a2 = interfaceC3048a3;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            String strM267537e = m267537e(interfaceC53449i1);
            interfaceC3048a2.mo12271u(1707525589);
            if (strM267537e != null) {
                interfaceC3048a2.mo12271u(-1066895199);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (objMo12199O4 == companion3.m12453a()) {
                    objMo12199O4 = new b(interfaceC53449i1);
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                C20513v1.m59823i(true, strM267537e, (Function0) ((KFunction) objMo12199O4), interfaceC3048a2, 390);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85088z.m267541i(insurtechDialogHeading, onLinkClicked, onResidencyChange, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final void m267536d(InterfaceC53449i1<String> interfaceC53449i1) {
        m267539g(interfaceC53449i1, null);
    }

    /* renamed from: e */
    public static final String m267537e(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: f */
    public static final Unit m267538f(Function2 function2, ResidencyDetailsInput residencyDetailsInput, m53 m53Var, List list) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "residencyDetailsInput");
        function2.invoke(residencyDetailsInput, m53Var);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m267539g(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: h */
    public static final void m267540h(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m267539g(interfaceC53449i1, str);
    }

    /* renamed from: i */
    public static final Unit m267541i(InsurtechDialogHeading insurtechDialogHeading, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267535c(insurtechDialogHeading, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
