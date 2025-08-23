package rg1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import vd0.PaymentDialogContent;
import vd0.PaymentDialogElement;
import vd0.PaymentIconDialog;

/* compiled from: PaymentDialogContent.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lvd0/d0;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvd0/d0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "secure-payment-fields_productionRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rg1.a */
/* loaded from: classes17.dex */
public final class C65407a {

    /* compiled from: PaymentDialogContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentDialogContent f262124d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PaymentDialogContent paymentDialogContent) {
            super(1);
            this.f262124d = paymentDialogContent;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f262124d.getImageContent().getImage().getDescription());
        }
    }

    /* compiled from: PaymentDialogContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentIconDialog f262125d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f262126e;

        /* renamed from: f */
        public final /* synthetic */ int f262127f;

        /* renamed from: g */
        public final /* synthetic */ int f262128g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PaymentIconDialog paymentIconDialog, Modifier modifier, int i14, int i15) {
            super(2);
            this.f262125d = paymentIconDialog;
            this.f262126e = modifier;
            this.f262127f = i14;
            this.f262128g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C65407a.m204630a(this.f262125d, this.f262126e, interfaceC3048a, C53512x1.m167679a(this.f262127f | 1), this.f262128g);
        }
    }

    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    /* renamed from: a */
    public static final void m204630a(@NotNull PaymentIconDialog data, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        C2038p1 c2038p1;
        Iterator it;
        boolean z14;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1274815969);
        Modifier modifier3 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1274815969, i14, -1, "com.eg.securePaymentFields.components.cvv.PaymentIconDialogContent (PaymentDialogContent.kt:24)");
        }
        C2008g c2008g = C2008g.f10113a;
        C18518c c18518c = C18518c.f60317a;
        int i16 = C18518c.f60318b;
        C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48152F5(interfaceC3048aMo12172C, i16));
        InterfaceC3070c.c cVarM12798a = InterfaceC3070c.INSTANCE.m12798a();
        Modifier modifier4 = modifier3;
        Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier3, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 2, null), "PaymentIconDialogContent");
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12798a, interfaceC3048aMo12172C, 48);
        ?? r54 = 0;
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2038p1 c2038p12 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12197N(110002694);
        Iterator it4 = data.getDialog().getPaymentDialogElement().m243614b().iterator();
        while (it4.hasNext()) {
            PaymentDialogContent paymentDialogContent = ((PaymentDialogElement.Content) it4.next()).getPaymentDialogContent();
            if (paymentDialogContent == null) {
                it = it4;
                z14 = r54;
                modifier2 = modifier4;
                c2038p1 = c2038p12;
            } else {
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p12, C77028m.m241495c(C2043r1.m7563G(Modifier.INSTANCE, null, r54, 3, null), new a(paymentDialogContent)), 1.0f, false, 2, null);
                c2038p1 = c2038p12;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, r54);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, r54);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                it = it4;
                z14 = false;
                C18400a1.m45686b(paymentDialogContent.getTextContent(), AbstractC52077e.t.f208340b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.t.f208349k << 3, 252);
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(paymentDialogContent.getImageContent().getImage().getUrl(), false, null, false, 14, null);
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                modifier2 = modifier4;
                C18399a0.m45666b(remote, null, paymentDialogContent.getImageContent().getImage().getDescription(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247576m, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8098);
                interfaceC3048aMo12172C = interfaceC3048a2;
                interfaceC3048aMo12172C.mo12244l();
            }
            modifier4 = modifier2;
            c2038p12 = c2038p1;
            r54 = z14;
            it4 = it;
        }
        Modifier modifier5 = modifier4;
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new b(data, modifier5, i14, i15));
    }
}
