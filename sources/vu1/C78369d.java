package vu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.CreditCardApplicationBenefitCardContainer;

/* compiled from: PillarPageCardContainer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu1.d */
/* loaded from: classes18.dex */
public final class C78369d {

    /* renamed from: a */
    @NotNull
    public static final C78369d f321013a = new C78369d();

    /* renamed from: b */
    @NotNull
    public static Function3<List<CreditCardApplicationBenefitCardContainer.Disclaimer>, InterfaceC3048a, Integer, Unit> f321014b = C76975c.m241306c(990003824, false, a.f321016d);

    /* renamed from: c */
    @NotNull
    public static Function3<List<CreditCardApplicationBenefitCardContainer.Disclaimer>, InterfaceC3048a, Integer, Unit> f321015c = C76975c.m241306c(1643085479, false, b.f321017d);

    /* compiled from: PillarPageCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vu1.d$a */
    public static final class a implements Function3<List<? extends CreditCardApplicationBenefitCardContainer.Disclaimer>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f321016d = new a();

        /* renamed from: a */
        public final void m246138a(List<CreditCardApplicationBenefitCardContainer.Disclaimer> list, InterfaceC3048a interfaceC3048a, int i14) {
            ArrayList arrayList;
            if (C3049b.m12463J()) {
                C3049b.m12472S(990003824, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComposableSingletons$PillarPageCardContainerKt.lambda-1.<anonymous> (PillarPageCardContainer.kt:109)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            if (list != null) {
                List<CreditCardApplicationBenefitCardContainer.Disclaimer> list2 = list;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CreditCardApplicationBenefitCardContainer.Disclaimer) it.next()).getEgdsSpannableText());
                }
            } else {
                arrayList = null;
            }
            C78402t0.m246266c(modifierM7352o, arrayList, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CreditCardApplicationBenefitCardContainer.Disclaimer> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m246138a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vu1.d$b */
    public static final class b implements Function3<List<? extends CreditCardApplicationBenefitCardContainer.Disclaimer>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f321017d = new b();

        /* renamed from: a */
        public final void m246139a(List<CreditCardApplicationBenefitCardContainer.Disclaimer> list, InterfaceC3048a interfaceC3048a, int i14) {
            ArrayList arrayList;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1643085479, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComposableSingletons$PillarPageCardContainerKt.lambda-2.<anonymous> (PillarPageCardContainer.kt:151)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            if (list != null) {
                List<CreditCardApplicationBenefitCardContainer.Disclaimer> list2 = list;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CreditCardApplicationBenefitCardContainer.Disclaimer) it.next()).getEgdsSpannableText());
                }
            } else {
                arrayList = null;
            }
            C78402t0.m246266c(modifierM7348k, arrayList, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CreditCardApplicationBenefitCardContainer.Disclaimer> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m246139a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<List<CreditCardApplicationBenefitCardContainer.Disclaimer>, InterfaceC3048a, Integer, Unit> m246136a() {
        return f321014b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<List<CreditCardApplicationBenefitCardContainer.Disclaimer>, InterfaceC3048a, Integer, Unit> m246137b() {
        return f321015c;
    }
}
