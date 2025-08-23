package ke3;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.maps.C18502R;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.List;
import ke3.C40285b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me3.C52150a;
import od3.EGDSTypeaheadDefaultAttributes;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.EGDSTypeaheadNestedListItem;
import od3.EmptyResultAttributes;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59867a;
import zc3.AbstractC87105b;

/* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke3.b */
/* loaded from: classes8.dex */
public final class C40285b {

    /* renamed from: a */
    @NotNull
    public static final C40285b f156714a = new C40285b();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f156715b = C76975c.m241306c(-1977452015, false, a.f156717d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f156716c = C76975c.m241306c(2072208648, false, b.f156718d);

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f156717d = new a();

        /* renamed from: a */
        public final void m121021a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1977452015, i14, -1, "com.expediagroup.egds.components.maps.composables.ComposableSingletons$EGDSTypeaheadMultiselectWithClearKt.lambda-1.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:602)");
            }
            C18470y.m46502c(C18522g.f60324a.m48568p(interfaceC3048a, C18522g.f60325b), EnumC59867a.f237976g, C52150a.f208644a.m163976c(interfaceC3048a, 6), null, C71330i.m223057b(C18502R.string.clear_text_input_cont_desc, interfaceC3048a, 0), interfaceC3048a, 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121021a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.b$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f156718d = new b();

        /* renamed from: C */
        public static final Unit m121022C(InterfaceC53449i1 interfaceC53449i1) {
            m121031w(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final boolean m121028n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: r */
        public static final Unit m121029r(InterfaceC53449i1 interfaceC53449i1, InterfaceC57374c it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m121031w(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m121030v(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final void m121031w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: x */
        public static final Unit m121032x(InterfaceC53449i1 interfaceC53449i1) {
            m121031w(interfaceC53449i1, !m121028n(interfaceC53449i1));
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m121033y(InterfaceC53449i1 interfaceC53449i1) {
            m121031w(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121034m(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m121034m(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2072208648, i14, -1, "com.expediagroup.egds.components.maps.composables.ComposableSingletons$EGDSTypeaheadMultiselectWithClearKt.lambda-2.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:1054)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            interfaceC3048a.mo12271u(-1768002038);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            AbstractC87105b.c cVar = AbstractC87105b.c.f360156b;
            interfaceC3048a.mo12271u(-1767995462);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ke3.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40285b.b.m121032x(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18439k0.m46043b("Trigger Typehead", null, null, cVar, true, (Function0) objMo12199O2, null, false, null, null, interfaceC3048a, 224262, 966);
            List listM123518e = C41062e.m123518e(new EGDSTypeaheadList("Title", C41063f.m123530q(new EGDSTypeaheadListItem("Paris", null, null, 6, null), new EGDSTypeaheadListItem("Rome", "Italy", C41063f.m123530q(new EGDSTypeaheadNestedListItem("Pantheon", "Rome"), new EGDSTypeaheadNestedListItem("Colosseum", "Rome")))), C18502R.drawable.icon__place, null, "Icon", 8, null));
            EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes = new EGDSTypeaheadDefaultAttributes("Where are you going?", TypeaheadConstants.MY_LOCATION_TEXT, "Selected Items", "Google Attribution Enabled", new EmptyResultAttributes(C18502R.drawable.icon__search, "Search by destination, accomodations, or landmark", "No Results yet!.", "Tell us where you'd like to go"));
            boolean zM121028n = m121028n(interfaceC53449i1);
            interfaceC3048a.mo12271u(-1767941177);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ke3.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40285b.b.m121033y(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1767936953);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new Function0() { // from class: ke3.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40285b.b.m121022C(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Function0 function02 = (Function0) objMo12199O4;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1767939161);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion3.m12453a()) {
                objMo12199O5 = new Function1() { // from class: ke3.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40285b.b.m121029r(interfaceC53449i1, (InterfaceC57374c) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1767934902);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (objMo12199O6 == companion3.m12453a()) {
                objMo12199O6 = new Function1() { // from class: ke3.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40285b.b.m121030v((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C40344u1.m121141P(listM123518e, eGDSTypeaheadDefaultAttributes, function0, function02, function1, null, null, zM121028n, false, (Function1) objMo12199O6, false, null, null, false, false, interfaceC3048a, EGDSTypeaheadList.f227995f | 805334400, 0, 32096);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m121020a() {
        return f156715b;
    }
}
