package dq2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p307i2.C33519j;
import p607t1.C71326e;
import pc3.EnumC59868b;
import qr1.C62963h;
import sb3.EnumC68178c;

/* compiled from: ProductSelectorCard.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001ae\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lsb3/c;", "border", "", "iconToken", PillElement.JSON_PROPERTY_LABEL, "Lmd0/s73;", "type", "Landroidx/compose/ui/Modifier;", "modifier", "Lpc3/b;", "theme", "", "useImageInsteadOfIcon", "Lkotlin/Function1;", "", "onProductSelected", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsb3/c;Ljava/lang/String;Ljava/lang/String;Lmd0/s73;Landroidx/compose/ui/Modifier;Lpc3/b;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dq2.d */
/* loaded from: classes2.dex */
public final class C22970d {

    /* compiled from: ProductSelectorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dq2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f79560d;

        /* renamed from: e */
        public final /* synthetic */ String f79561e;

        /* renamed from: f */
        public final /* synthetic */ String f79562f;

        /* renamed from: g */
        public final /* synthetic */ boolean f79563g;

        /* renamed from: h */
        public final /* synthetic */ EnumC59868b f79564h;

        public a(Modifier modifier, String str, String str2, boolean z14, EnumC59868b enumC59868b) {
            this.f79560d = modifier;
            this.f79561e = str;
            this.f79562f = str2;
            this.f79563g = z14;
            this.f79564h = enumC59868b;
        }

        /* renamed from: a */
        public final void m67302a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-44525305, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.productselector.ProductSelectorCard.<anonymous> (ProductSelectorCard.kt:50)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier modifier = this.f79560d;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(modifier, c18518c.m48120B5(interfaceC3048a2, i15)), 0.0f, 1, null);
            String str = this.f79561e;
            String str2 = this.f79562f;
            boolean z14 = this.f79563g;
            EnumC59868b enumC59868b = this.f79564h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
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
            Integer numM195972m = C62963h.m195972m(str, null, interfaceC3048a2, 0, 1);
            interfaceC3048a2.mo12271u(-2145946156);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                if (z14) {
                    interfaceC3048a2.mo12271u(1505154237);
                    ImageKt.m6659a(C71326e.m223049c(iIntValue, interfaceC3048a2, 0), "", C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 2, null), "Image"), null, null, 0.0f, null, interfaceC3048a, 432, Constants.SWIPE_MIN_DISTANCE);
                    interfaceC3048a2 = interfaceC3048a;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(1505872631);
                    if (enumC59868b == null) {
                        enumC59868b = EnumC59868b.f237987i;
                    }
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, null, enumC59868b, 4, null), FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "IconSpotlight"), false, null, 2, null), interfaceC3048a2, 48, 0);
                    interfaceC3048a2.mo12262r();
                }
            }
            interfaceC3048a2.mo12262r();
            C18465v0.m46468a(str2, new AbstractC52073a.b(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, c18518c.m48469t5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null), "Text"), 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m67302a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67299c(sb3.EnumC68178c r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, @org.jetbrains.annotations.NotNull final md0.s73 r35, androidx.compose.p019ui.Modifier r36, pc3.EnumC59868b r37, boolean r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.s73, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dq2.C22970d.m67299c(sb3.c, java.lang.String, java.lang.String, md0.s73, androidx.compose.ui.Modifier, pc3.b, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m67300d(Function1 function1, s73 s73Var) {
        function1.invoke(s73Var);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m67301e(EnumC68178c enumC68178c, String str, String str2, s73 s73Var, Modifier modifier, EnumC59868b enumC59868b, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67299c(enumC68178c, str, str2, s73Var, modifier, enumC59868b, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
