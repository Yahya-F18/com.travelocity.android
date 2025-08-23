package wq2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p497oy.ShoppingProductCardSheetListBodySection;
import p658v0.C76975c;
import p699wb.ShoppingCompareTableQuery;
import wq2.C80252e;
import za3.C87004d;

/* compiled from: ExternalReviewsBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aI\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a?\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcq1/j;", "bottomSheetDialogHelper", "", "title", "", "Lwb/g1$c;", "body", "Lkotlin/Function0;", "", "onCloseClick", "d", "(Landroidx/compose/ui/Modifier;Lcq1/j;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "shopping-compare_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wq2.e */
/* loaded from: classes2.dex */
public final class C80252e {

    /* compiled from: ExternalReviewsBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wq2.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f331817d;

        /* renamed from: e */
        public final /* synthetic */ String f331818e;

        /* renamed from: f */
        public final /* synthetic */ List<ShoppingCompareTableQuery.Body> f331819f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f331820g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f331821h;

        public a(Modifier modifier, String str, List<ShoppingCompareTableQuery.Body> list, C20475j c20475j, Function0<Unit> function0) {
            this.f331817d = modifier;
            this.f331818e = str;
            this.f331819f = list;
            this.f331820g = c20475j;
            this.f331821h = function0;
        }

        /* renamed from: h */
        public static final Unit m253617h(C20475j c20475j, Function0 function0) {
            c20475j.m59708g();
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m253618g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1039911229, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.reviews.ExternalReviewsBottomSheet.<anonymous> (ExternalReviewsBottomSheet.kt:32)");
            }
            Modifier modifier = this.f331817d;
            String str = this.f331818e;
            List<ShoppingCompareTableQuery.Body> list = this.f331819f;
            interfaceC3048a.mo12271u(-1734072213);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f331820g) | interfaceC3048a.mo12268t(this.f331821h);
            final C20475j c20475j = this.f331820g;
            final Function0<Unit> function0 = this.f331821h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wq2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C80252e.a.m253617h(c20475j, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C80252e.m253612f(modifier, str, list, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m253618g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExternalReviewsBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wq2.e$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingCompareTableQuery.Body> f331822d;

        public b(List<ShoppingCompareTableQuery.Body> list) {
            this.f331822d = list;
        }

        /* renamed from: a */
        public final void m253619a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1105746802, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.reviews.ExternalReviewsBottomSheetContent.<anonymous> (ExternalReviewsBottomSheet.kt:71)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            List<ShoppingCompareTableQuery.Body> list = this.f331822d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(-367745676);
            for (ShoppingCompareTableQuery.Body body : list) {
                interfaceC3048a2.mo12271u(-367742695);
                for (ShoppingProductCardSheetListBodySection.ListItem listItem : body.getShoppingProductCardSheetListBodySection().getItems().m184014a()) {
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "External reviews bottom sheet message");
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    float fM48144E5 = c18518c.m48144E5(interfaceC3048a2, i15);
                    C18465v0.m46468a(listItem.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048a2, i15), 0.0f, c18518c.m48144E5(interfaceC3048a2, i15), fM48144E5, 2, null), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m253619a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253610d(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final kotlin.C20475j r18, final java.lang.String r19, final java.util.List<p699wb.ShoppingCompareTableQuery.Body> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wq2.C80252e.m253610d(androidx.compose.ui.Modifier, cq1.j, java.lang.String, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m253611e(Modifier modifier, C20475j c20475j, String str, List list, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m253610d(modifier, c20475j, str, list, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m253612f(final Modifier modifier, final String str, final List<ShoppingCompareTableQuery.Body> list, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2096235899);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2096235899, i15, -1, "com.eg.shareduicomponents.shoppingcompare.m1.reviews.ExternalReviewsBottomSheetContent (ExternalReviewsBottomSheet.kt:53)");
            }
            if (str == null || list == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wq2.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C80252e.m253613g(modifier, str, list, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                C87004d.m273024e(new AbstractC7990d.e(str, function0, null, null, null, null, false, C76975c.m241308e(1105746802, true, new b(list), interfaceC3048a2, 54), 60, null), C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "External reviews bottom sheet"), c2738f2M10779j, true, false, false, null, interfaceC3048a2, AbstractC7990d.e.f41035o | 27648 | (C2738f2.f14586e << 6), 96);
                interfaceC3048a2 = interfaceC3048a2;
            } else {
                function0.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: wq2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80252e.m253614h(modifier, str, list, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m253613g(Modifier modifier, String str, List list, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m253612f(modifier, str, list, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m253614h(Modifier modifier, String str, List list, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m253612f(modifier, str, list, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
