package kotlin;

import ab3.C0437h;
import ab3.C0438i;
import android.content.Context;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsLoyaltyBadge;
import iq1.C35322c;
import jd3.C36537t;
import jd3.CellBorder;
import jd3.EGDSTableDataItem;
import jd3.EGDSTableHeaderItem;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C90408s;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import p307i2.C33519j;
import p479oj.EGDSLoyaltyBadgeFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;

/* compiled from: TierProgressionTableMapper.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a0\u0010\u0007\u001a#\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\t\u001a#\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0000H\u0002¢\u0006\u0004\b\t\u0010\b\u001ah\u0010\u0011\u001a[\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u000e\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a0\u0010\u0013\u001a#\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lkotlin/Function1;", "Ljd3/j;", "Lkotlin/ParameterName;", "name", "dataItem", "Lkotlin/Function0;", "", "m", "()Lkotlin/jvm/functions/Function1;", "o", "Lkotlin/Function3;", "Ljd3/l;", "headerItem", "Ljd3/t;", "stateHolder", "Lw1/a;", "selectionCallBack", "k", "()Lkotlin/jvm/functions/Function3;", "i", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go2.s, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90408s {

    /* compiled from: TierProgressionTableMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: go2.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTableHeaderItem f113988d;

        public a(EGDSTableHeaderItem eGDSTableHeaderItem) {
            this.f113988d = eGDSTableHeaderItem;
        }

        /* renamed from: h */
        public static final Unit m91072h(Context context, EGDSTableHeaderItem eGDSTableHeaderItem, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, C0437h.m1300c(context, eGDSTableHeaderItem.getTitle(), eGDSTableHeaderItem.m109173a()));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m91073g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-447400674, i14, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.headerCell.<anonymous>.<anonymous> (TierProgressionTableMapper.kt:168)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C0438i.m1314n(C1998d1.m7352o(modifierM7571f, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a, i15), 7, null), null, null, null, new CellBorder(c18518c.m48422n6(interfaceC3048a, i15), C18516a.f60310a.m47809oo(interfaceC3048a, C18516a.f60311b), null), 7, null), "tierProgressionTableHeaderCell");
            InterfaceC3070c interfaceC3070cM12805h = InterfaceC3070c.INSTANCE.m12805h();
            final EGDSTableHeaderItem eGDSTableHeaderItem = this.f113988d;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12805h, false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            String title = eGDSTableHeaderItem.getTitle();
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208149f, EnumC52075c.f208142m, C33519j.INSTANCE.m99530f(), null, 8, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 1, null), false, null, 3, null);
            interfaceC3048a.mo12271u(-765341013);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(eGDSTableHeaderItem);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: go2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90408s.a.m91072h(context, eGDSTableHeaderItem, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(title, bVar, C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91073g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TierProgressionTableMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: go2.s$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTableDataItem f113989d;

        public b(EGDSTableDataItem eGDSTableDataItem) {
            this.f113989d = eGDSTableDataItem;
        }

        /* renamed from: a */
        public final void m91074a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1453718703, i14, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.loyaltyBadge.<anonymous>.<anonymous> (TierProgressionTableMapper.kt:111)");
            }
            Object value = this.f113989d.getValue();
            if (value instanceof EGDSLoyaltyBadgeFragment) {
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b)), false, null, 3, null), "tierProgressionTableBadgeCell");
                EGDSLoyaltyBadgeFragment eGDSLoyaltyBadgeFragment = (EGDSLoyaltyBadgeFragment) value;
                String badgeSize = eGDSLoyaltyBadgeFragment.getBadgeSize();
                String badgeTheme = eGDSLoyaltyBadgeFragment.getBadgeTheme();
                C35322c.m105599c(modifierM15206a, new EgdsLoyaltyBadge(eGDSLoyaltyBadgeFragment.getAccessibility(), null, eGDSLoyaltyBadgeFragment.getBadgeText(), badgeTheme, badgeSize, null), interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91074a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TierProgressionTableMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: go2.s$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTableDataItem f113990d;

        public c(EGDSTableDataItem eGDSTableDataItem) {
            this.f113990d = eGDSTableDataItem;
        }

        /* renamed from: h */
        public static final Unit m91076h(String str, EGDSTableDataItem eGDSTableDataItem, Context context, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, C0437h.m1298a(str, eGDSTableDataItem.getTitle(), C0437h.m1299b(context, eGDSTableDataItem.m109173a())));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m91077g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1633919009, i14, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.text.<anonymous>.<anonymous> (TierProgressionTableMapper.kt:135)");
            }
            Object value = this.f113990d.getValue();
            Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.String");
            final String str = (String) value;
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99530f(), null, 10, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 1, null), false, null, 3, null);
            interfaceC3048a.mo12271u(-328218456);
            boolean zMo12268t = interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(this.f113990d) | interfaceC3048a.mo12203Q(context);
            final EGDSTableDataItem eGDSTableDataItem = this.f113990d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: go2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90408s.c.m91076h(str, eGDSTableDataItem, context, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(str, cVar, C3519q2.m15206a(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), "tierProgressionTableTextCell"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91077g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final Function1<EGDSTableDataItem, Function2<InterfaceC3048a, Integer, Unit>> m91063i() {
        return new Function1() { // from class: go2.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C90408s.m91064j((EGDSTableDataItem) obj);
            }
        };
    }

    /* renamed from: j */
    public static final Function2 m91064j(EGDSTableDataItem eGDSTableDataItem) {
        Intrinsics.checkNotNullParameter(eGDSTableDataItem, "<unused var>");
        return C30502a.f113960a.m91019a();
    }

    /* renamed from: k */
    public static final Function3<EGDSTableHeaderItem, C36537t, Function1<? super EnumC78664a, Unit>, Function2<InterfaceC3048a, Integer, Unit>> m91065k() {
        return new Function3() { // from class: go2.p
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C90408s.m91066l((EGDSTableHeaderItem) obj, (C36537t) obj2, (Function1) obj3);
            }
        };
    }

    /* renamed from: l */
    public static final Function2 m91066l(EGDSTableHeaderItem headerItem, C36537t c36537t, Function1 function1) {
        Intrinsics.checkNotNullParameter(headerItem, "headerItem");
        Intrinsics.checkNotNullParameter(c36537t, "<unused var>");
        return C76975c.m241306c(-447400674, true, new a(headerItem));
    }

    /* renamed from: m */
    public static final Function1<EGDSTableDataItem, Function2<InterfaceC3048a, Integer, Unit>> m91067m() {
        return new Function1() { // from class: go2.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C90408s.m91068n((EGDSTableDataItem) obj);
            }
        };
    }

    /* renamed from: n */
    public static final Function2 m91068n(EGDSTableDataItem dataItem) {
        Intrinsics.checkNotNullParameter(dataItem, "dataItem");
        return C76975c.m241306c(1453718703, true, new b(dataItem));
    }

    /* renamed from: o */
    public static final Function1<EGDSTableDataItem, Function2<InterfaceC3048a, Integer, Unit>> m91069o() {
        return new Function1() { // from class: go2.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C90408s.m91070p((EGDSTableDataItem) obj);
            }
        };
    }

    /* renamed from: p */
    public static final Function2 m91070p(EGDSTableDataItem dataItem) {
        Intrinsics.checkNotNullParameter(dataItem, "dataItem");
        return C76975c.m241306c(-1633919009, true, new c(dataItem));
    }
}
