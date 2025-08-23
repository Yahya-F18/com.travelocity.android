package lo1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.composable.C9042e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lo1.C44468n;
import md0.mp2;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentFOPSelector;
import p513pi.PaymentInstrumentContainer;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentTypeLogo;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import to1.C73804f;
import ug1.CardDetails;

/* compiled from: PaymentFOPSelectorBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u001aU\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lpi/t3;", "selectedOption", "", "Lpi/y2$a;", "paymentInstrumentOptions", "Lkotlin/Function1;", "", "onClick", "Lug1/a;", "cardDetails", "", "filterFOPList", "g", "(Lpi/t3;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lug1/a;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "paymentInstrumentOption", "k", "(Lpi/y2$a;Landroidx/compose/runtime/a;I)V", "item", "m", "(Lpi/t3;Lug1/a;Landroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lo1.n */
/* loaded from: classes18.dex */
public final class C44468n {

    /* compiled from: PaymentFOPSelectorBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lo1.n$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentFOPSelector.SelectOption f178517d;

        public a(PaymentFOPSelector.SelectOption selectOption) {
            this.f178517d = selectOption;
        }

        /* renamed from: a */
        public final void m139939a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1565150603, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorBottomSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentFOPSelectorBottomSheet.kt:50)");
            }
            C44468n.m139933k(this.f178517d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m139939a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PaymentFOPSelectorBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lo1.n$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentInstrumentElement f178518d;

        /* renamed from: e */
        public final /* synthetic */ PaymentInstrumentContainer.Instrument f178519e;

        /* renamed from: f */
        public final /* synthetic */ Function1<PaymentInstrumentElement, Unit> f178520f;

        /* renamed from: g */
        public final /* synthetic */ CardDetails f178521g;

        /* compiled from: PaymentFOPSelectorBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: lo1.n$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PaymentInstrumentContainer.Instrument f178522d;

            /* renamed from: e */
            public final /* synthetic */ CardDetails f178523e;

            public a(PaymentInstrumentContainer.Instrument instrument, CardDetails cardDetails) {
                this.f178522d = instrument;
                this.f178523e = cardDetails;
            }

            /* renamed from: a */
            public final void m139943a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-15798579, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorBottomSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentFOPSelectorBottomSheet.kt:60)");
                }
                C44468n.m139935m(this.f178522d.getPaymentInstrumentElement(), this.f178523e, interfaceC3048a, CardDetails.f306266c << 3, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m139943a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(PaymentInstrumentElement paymentInstrumentElement, PaymentInstrumentContainer.Instrument instrument, Function1<? super PaymentInstrumentElement, Unit> function1, CardDetails cardDetails) {
            this.f178518d = paymentInstrumentElement;
            this.f178519e = instrument;
            this.f178520f = function1;
            this.f178521g = cardDetails;
        }

        /* renamed from: h */
        public static final Unit m139941h(Function1 function1, PaymentInstrumentContainer.Instrument instrument) {
            function1.invoke(instrument.getPaymentInstrumentElement());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m139942g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1075762978, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorBottomSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentFOPSelectorBottomSheet.kt:55)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PaymentFOPSelectorBottomSheetContentSectionItem");
            Boolean boolValueOf = Boolean.valueOf(Intrinsics.m123810e(this.f178518d.getElementId(), this.f178519e.getPaymentInstrumentElement().getElementId()));
            interfaceC3048a.mo12271u(-1931688410);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f178520f) | interfaceC3048a.mo12203Q(this.f178519e);
            final Function1<PaymentInstrumentElement, Unit> function1 = this.f178520f;
            final PaymentInstrumentContainer.Instrument instrument = this.f178519e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lo1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44468n.b.m139941h(function1, instrument);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18429g.m45916c(modifierM15206a, boolValueOf, false, false, false, (Function0) objMo12199O, C76975c.m241308e(-15798579, true, new a(this.f178519e, this.f178521g), interfaceC3048a, 54), interfaceC3048a, 1572870, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m139942g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0163  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139929g(@org.jetbrains.annotations.NotNull final p513pi.PaymentInstrumentElement r19, @org.jetbrains.annotations.NotNull final java.util.List<p513pi.PaymentFOPSelector.SelectOption> r20, kotlin.jvm.functions.Function1<? super p513pi.PaymentInstrumentElement, kotlin.Unit> r21, ug1.CardDetails r22, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lo1.C44468n.m139929g(pi.t3, java.util.List, kotlin.jvm.functions.Function1, ug1.a, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m139930h(PaymentInstrumentElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m139931i(List list, List list2, PaymentInstrumentElement paymentInstrumentElement, Function1 function1, CardDetails cardDetails, InterfaceC2252x LazyColumn) {
        ArrayList arrayList;
        InterfaceC2252x interfaceC2252x = LazyColumn;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            PaymentFOPSelector.SelectOption selectOption = (PaymentFOPSelector.SelectOption) obj;
            if (i14 != 0) {
                InterfaceC2252x.m8447f(interfaceC2252x, null, null, C44442a.f178440a.m139889a(), 3, null);
            }
            List<PaymentInstrumentContainer.Instrument> listM187979a = selectOption.getPaymentInstrumentContainer().m187979a();
            if (listM187979a != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listM187979a) {
                    List list3 = list2;
                    mp2 paymentMethod = ((PaymentInstrumentContainer.Instrument) obj2).getPaymentInstrumentElement().getPaymentMethod();
                    if (!CollectionsKt.m123339k0(list3, paymentMethod != null ? paymentMethod.getRawValue() : null)) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1565150603, true, new a(selectOption)), 3, null);
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1075762978, true, new b(paymentInstrumentElement, (PaymentInstrumentContainer.Instrument) it.next(), function1, cardDetails)), 3, null);
                }
            }
            interfaceC2252x = LazyColumn;
            i14 = i15;
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m139932j(PaymentInstrumentElement paymentInstrumentElement, List list, Function1 function1, CardDetails cardDetails, List list2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139929g(paymentInstrumentElement, list, function1, cardDetails, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m139933k(final PaymentFOPSelector.SelectOption selectOption, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1640856479);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selectOption) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1640856479, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorBottomSheetContentSectionTitle (PaymentFOPSelectorBottomSheet.kt:74)");
            }
            if (selectOption.getPaymentInstrumentContainer().getTitle() != null) {
                String title = selectOption.getPaymentInstrumentContainer().getTitle();
                AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18465v0.m46468a(title, cVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), "PaymentFOPSelectorBottomSheetContentSectionTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lo1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44468n.m139934l(selectOption, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m139934l(PaymentFOPSelector.SelectOption selectOption, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139933k(selectOption, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m139935m(@NotNull final PaymentInstrumentElement item, CardDetails cardDetails, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        String logo;
        final CardDetails cardDetails2 = cardDetails;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-341320564);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(cardDetails2) : interfaceC3048aMo12172C.mo12203Q(cardDetails2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                cardDetails2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-341320564, i16, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorBottomSheetListItem (PaymentFOPSelectorBottomSheet.kt:93)");
            }
            interfaceC3048aMo12172C.mo12271u(-635925044);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                if (!Intrinsics.m123810e(item.getViewType(), "newCardView") || cardDetails2 == null || (logo = cardDetails2.getLogo()) == null || (objMo12199O = C73804f.m232816f(logo)) == null) {
                    objMo12199O = item.getLogo().getPaymentTypeLogo();
                }
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            PaymentTypeLogo paymentTypeLogo = (PaymentTypeLogo) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-635917233);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                if (!Intrinsics.m123810e(item.getViewType(), "newCardView") || cardDetails2 == null) {
                    objMo12199O2 = item.getFopText().getText();
                } else {
                    objMo12199O2 = item.getFopText().getText() + " (" + cardDetails2.getMaskedCardNumber() + ")";
                }
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            String str = (String) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            String strM223057b = C71330i.m223057b(C9031R.string.payment_fop_list_item, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-635907319);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C73804f.m232815e(item, strM223057b);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final String str2 = (String) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            CardDetails cardDetails3 = cardDetails2;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C9042e0.m35731e(C3519q2.m15206a(companion2, "PaymentFOPSelectorBottomSheetListItemIcon"), paymentTypeLogo, interfaceC3048aMo12172C, 6, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "PaymentFOPSelectorBottomSheetListItemText");
            interfaceC3048aMo12172C.mo12271u(734311508);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: lo1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44468n.m139936n(str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O4), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 6, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            cardDetails2 = cardDetails3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lo1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44468n.m139937o(item, cardDetails2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m139936n(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m139937o(PaymentInstrumentElement paymentInstrumentElement, CardDetails cardDetails, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m139935m(paymentInstrumentElement, cardDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
