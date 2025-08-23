package y82;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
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
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechDialog;
import p390ku.InsurtechDialogBasicHeading;
import p390ku.InsurtechDialogHeading;
import p390ku.InsurtechEGDSDialogFooter;
import p390ku.InsurtechEgdsActionDialog;
import p390ku.InsurtechTextDialog;
import p658v0.C76975c;
import s72.C68027c;
import y82.C85030k1;
import za3.C87005e;

/* compiled from: InsurtechShoppingActionDialog.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b²\u0006\u000e\u0010\n\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/h1;", "data", "Lkotlin/Function1;", "", "", "onButtonClicked", "Lkotlin/Function0;", "onDismiss", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lku/h1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "showDialog", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.k1 */
/* loaded from: classes19.dex */
public final class C85030k1 {

    /* compiled from: InsurtechShoppingActionDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y82.k1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechDialog f350098d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f350099e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f350100f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f350101g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InsurtechDialog insurtechDialog, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f350098d = insurtechDialog;
            this.f350099e = function1;
            this.f350100f = function0;
            this.f350101g = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m267414h(Function1 function1, Function0 function0, InterfaceC53449i1 interfaceC53449i1, Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    function1.invoke(bool);
                } else {
                    C85030k1.m267409e(interfaceC53449i1, false);
                    function0.invoke();
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m267415g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Function0<Unit> function0;
            InsurtechDialog insurtechDialog;
            int i15;
            InterfaceC53449i1<Boolean> interfaceC53449i1;
            InsurtechEgdsActionDialog.Footer footer;
            InsurtechDialogHeading insurtechDialogHeading;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1244494143, i14, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechShoppingActionDialog.<anonymous> (InsurtechShoppingActionDialog.kt:36)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48128C5(interfaceC3048a, i16));
            InsurtechDialog insurtechDialog2 = this.f350098d;
            final Function1<Boolean, Unit> function1 = this.f350099e;
            Function0<Unit> function02 = this.f350100f;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f350101g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            InsurtechDialog.DialogHeading dialogHeading = insurtechDialog2.getDialogHeading();
            InsurtechEGDSDialogFooter insurtechEGDSDialogFooter = null;
            InsurtechDialogBasicHeading insurtechDialogBasicHeading = (dialogHeading == null || (insurtechDialogHeading = dialogHeading.getInsurtechDialogHeading()) == null) ? null : insurtechDialogHeading.getInsurtechDialogBasicHeading();
            interfaceC3048a.mo12271u(-881732752);
            if (insurtechDialogBasicHeading != null) {
                C85076w.m267531b(insurtechDialogBasicHeading, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48132D1(interfaceC3048a, i16)), interfaceC3048a, 0);
            InsurtechTextDialog insurtechTextDialog = insurtechDialog2.getDialogContent().getInsurtechTextDialog();
            String text = insurtechTextDialog != null ? insurtechTextDialog.getText() : null;
            interfaceC3048a.mo12271u(-881721881);
            if (text == null) {
                interfaceC53449i1 = interfaceC53449i12;
                function0 = function02;
                insurtechDialog = insurtechDialog2;
                i15 = 0;
            } else {
                function0 = function02;
                insurtechDialog = insurtechDialog2;
                i15 = 0;
                interfaceC53449i1 = interfaceC53449i12;
                C18400a1.m45686b(text, C68027c.m213496a(io0.f193082h), C1998d1.m7352o(C3519q2.m15206a(companion, "InsurtechShoppingActionDialogParagraph"), c18518c.m48517z5(interfaceC3048a, i16), 0.0f, c18518c.m48128C5(interfaceC3048a, i16), 0.0f, 10, null), null, false, null, null, 0, interfaceC3048a, AbstractC52077e.f208154a << 3, 248);
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48108A1(interfaceC3048a, i16)), interfaceC3048a, i15);
            InsurtechEgdsActionDialog insurtechEgdsActionDialog = insurtechDialog.getDialog().getInsurtechEgdsActionDialog();
            if (insurtechEgdsActionDialog != null && (footer = insurtechEgdsActionDialog.getFooter()) != null) {
                insurtechEGDSDialogFooter = footer.getInsurtechEGDSDialogFooter();
            }
            InsurtechEGDSDialogFooter insurtechEGDSDialogFooter2 = insurtechEGDSDialogFooter;
            interfaceC3048a.mo12271u(-881701304);
            if (insurtechEGDSDialogFooter2 != null) {
                interfaceC3048a.mo12271u(-1851335084);
                final Function0<Unit> function03 = function0;
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(function03);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final InterfaceC53449i1<Boolean> interfaceC53449i13 = interfaceC53449i1;
                    objMo12199O = new Function1() { // from class: y82.j1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85030k1.a.m267414h(function1, function03, interfaceC53449i13, (Boolean) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C84992c0.m267283c(insurtechEGDSDialogFooter2, (Function1) objMo12199O, interfaceC3048a, i15);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m267415g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m267407c(@NotNull final InsurtechDialog data, @NotNull final Function1<? super Boolean, Unit> onButtonClicked, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onButtonClicked, "onButtonClicked");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(789940410);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onButtonClicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(789940410, i15, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechShoppingActionDialog (InsurtechShoppingActionDialog.kt:29)");
            }
            interfaceC3048aMo12172C.mo12271u(-763080788);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (m267408d(interfaceC53449i1)) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InsurtechShoppingActionDialog");
                EnumC7989c enumC7989c = EnumC7989c.f41017g;
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1244494143, true, new a(data, onButtonClicked, onDismiss, interfaceC53449i1), interfaceC3048aMo12172C, 54));
                interfaceC3048aMo12172C.mo12271u(-763013286);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: y82.h1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85030k1.m267410f(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87005e.m273033a(cVar, modifierM15206a, false, enumC7989c, (Function0) objMo12199O2, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3120, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85030k1.m267411g(data, onButtonClicked, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final boolean m267408d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m267409e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f */
    public static final Unit m267410f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m267411g(InsurtechDialog insurtechDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267407c(insurtechDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
