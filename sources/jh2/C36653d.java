package jh2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Iterator;
import java.util.List;
import jh2.C36653d;
import ke.ClientSideAnalytics;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.vr0;
import md3.AbstractC52077e;
import oc3.ExpandoPeekLink;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sy.TravelerSortAndFilter;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: PopularMentions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/jz$g;", "data", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "item", "", "onClick", "d", "(Lsy/jz$g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsy/jz$e;", "option", "", "selected", "Ltz2/v;", "tracking", "k", "(Lsy/jz$e;ZLtz2/v;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jh2.d */
/* loaded from: classes19.dex */
public final class C36653d {

    /* compiled from: PopularMentions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jh2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelerSortAndFilter.SortAndFilter f140780d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f140781e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f140782f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<TravelerSortAndFilter.Option> f140783g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TravelerSortAndFilter.SortAndFilter sortAndFilter, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1, InterfaceC53449i1<TravelerSortAndFilter.Option> interfaceC53449i1) {
            this.f140780d = sortAndFilter;
            this.f140781e = interfaceC74590v;
            this.f140782f = function1;
            this.f140783g = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m109554a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1398205029, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.popularmentions.PopularMentions.<anonymous>.<anonymous> (PopularMentions.kt:132)");
            }
            C36653d.m109548f(this.f140780d, this.f140781e, this.f140782f, this.f140783g, null, 9, interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109554a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PopularMentions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jh2.d$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelerSortAndFilter.SortAndFilter f140784d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f140785e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f140786f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<TravelerSortAndFilter.Option> f140787g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TravelerSortAndFilter.SortAndFilter sortAndFilter, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1, InterfaceC53449i1<TravelerSortAndFilter.Option> interfaceC53449i1) {
            this.f140784d = sortAndFilter;
            this.f140785e = interfaceC74590v;
            this.f140786f = function1;
            this.f140787g = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m109555a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(840220966, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.popularmentions.PopularMentions.<anonymous>.<anonymous> (PopularMentions.kt:135)");
            }
            C36653d.m109548f(this.f140784d, this.f140785e, this.f140786f, this.f140787g, null, 0, interfaceC3048a, 0, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109555a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PopularMentions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jh2.d$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelerSortAndFilter.SortAndFilter f140788d;

        /* renamed from: e */
        public final /* synthetic */ int f140789e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f140790f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f140791g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<TravelerSortAndFilter.Option> f140792h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(TravelerSortAndFilter.SortAndFilter sortAndFilter, int i14, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1, InterfaceC53449i1<TravelerSortAndFilter.Option> interfaceC53449i1) {
            this.f140788d = sortAndFilter;
            this.f140789e = i14;
            this.f140790f = interfaceC74590v;
            this.f140791g = function1;
            this.f140792h = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m109558i(InterfaceC53449i1 interfaceC53449i1, TravelerSortAndFilter.Option option, InterfaceC74590v interfaceC74590v, Function1 function1) {
            Object value = interfaceC53449i1.getValue();
            if (((TravelerSortAndFilter.Option) value) == null) {
                value = null;
            }
            TravelerSortAndFilter.Option option2 = (TravelerSortAndFilter.Option) value;
            if (option2 != null) {
                C36653d.m109553k(option2, false, interfaceC74590v);
            }
            C36653d.m109553k(option, true, interfaceC74590v);
            String optionValue = option.getOptionValue();
            if (optionValue == null) {
                optionValue = "";
            }
            function1.invoke(optionValue);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m109559k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241446b());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m109560h(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-368723197, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.popularmentions.PopularMentions.<anonymous>.Pills.<anonymous> (PopularMentions.kt:71)");
            }
            List<TravelerSortAndFilter.Option> listSubList = this.f140788d.m220569g().subList(0, C41123b.m123974l(this.f140789e, this.f140788d.m220569g().size()));
            final InterfaceC74590v interfaceC74590v = this.f140790f;
            final Function1<String, Unit> function1 = this.f140791g;
            final InterfaceC53449i1<TravelerSortAndFilter.Option> interfaceC53449i1 = this.f140792h;
            for (final TravelerSortAndFilter.Option option : listSubList) {
                interfaceC3048a2.mo12271u(-584678782);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12203Q(option) | interfaceC3048a2.mo12268t(function1);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jh2.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36653d.c.m109558i(interfaceC53449i1, option, interfaceC74590v, function1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a2.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(Modifier.INSTANCE, false, option.getAriaLabel(), null, function0, 5, null);
                interfaceC3048a2.mo12271u(-584642955);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: jh2.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36653d.c.m109559k((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null);
                String label = option.getLabel();
                if (label == null) {
                    label = "";
                }
                InterfaceC53449i1<TravelerSortAndFilter.Option> interfaceC53449i12 = interfaceC53449i1;
                C18439k0.m46044c(label, option.getIsSelected(), modifierM241498f, null, null, false, null, false, null, function0, interfaceC3048a2, 0, 504);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC53449i1 = interfaceC53449i12;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m109560h(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m109546d(final TravelerSortAndFilter.SortAndFilter sortAndFilter, @NotNull final Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        Object obj;
        int i16;
        int i17;
        Object next;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(352528806);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sortAndFilter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            int i18 = -1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(352528806, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.popularmentions.PopularMentions (PopularMentions.kt:37)");
            }
            if (sortAndFilter == null || sortAndFilter.m220569g().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jh2.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return C36653d.m109547e(sortAndFilter, onClick, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Iterator<TravelerSortAndFilter.Option> it = sortAndFilter.m220569g().iterator();
            int i19 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getIsSelected()) {
                    i18 = i19;
                    break;
                }
                i19++;
            }
            interfaceC3048aMo12172C.mo12271u(1835957790);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(i18 > 9), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1835961379);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                Iterator<T> it4 = sortAndFilter.m220569g().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it4.next();
                        if (((TravelerSortAndFilter.Option) next).getIsSelected()) {
                            break;
                        }
                    }
                }
                objMo12199O2 = C53513x2.m167685f(next, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i24), 7, null), "TITLE");
            String label = sortAndFilter.getLabel();
            String str = label == null ? "" : label;
            String placeholder = sortAndFilter.getPlaceholder();
            C18400a1.m45685a(modifierM15206a, new EGDSTypographyAttributes(str, placeholder == null ? "" : placeholder, false, null, null, 0, 60, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 0);
            if (sortAndFilter.m220569g().size() > 9) {
                interfaceC3048aMo12172C.mo12271u(413205068);
                boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
                interfaceC3048aMo12172C.mo12271u(-1787783435);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sortAndFilter) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: jh2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C36653d.m109549g(interfaceC53449i1, sortAndFilter, tracking, ((Boolean) obj2).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function1 function1 = (Function1) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                EnumC72105i enumC72105i = EnumC72105i.f289076g;
                TravelerSortAndFilter.ShowListOptions showListOptions = sortAndFilter.getShowListOptions();
                String seeMoreLabel = showListOptions != null ? showListOptions.getSeeMoreLabel() : null;
                String str2 = seeMoreLabel == null ? "" : seeMoreLabel;
                TravelerSortAndFilter.ShowListOptions showListOptions2 = sortAndFilter.getShowListOptions();
                String seeLessLabel = showListOptions2 != null ? showListOptions2.getSeeLessLabel() : null;
                C18462u.m46435b(zBooleanValue, function1, new ExpandoPeekLink(enumC72105i, str2, seeLessLabel == null ? "" : seeLessLabel, null, null, 24, null), false, C76975c.m241308e(1398205029, true, new a(sortAndFilter, tracking, onClick, interfaceC53449i12), interfaceC3048aMo12172C, 54), C76975c.m241308e(840220966, true, new b(sortAndFilter, tracking, onClick, interfaceC53449i12), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (ExpandoPeekLink.f227343f << 6) | 221184, 8);
                interfaceC3048aMo12172C.mo12262r();
                obj = null;
                i16 = 6;
                companion = companion3;
                i17 = 1;
            } else {
                interfaceC3048aMo12172C.mo12271u(414419834);
                companion = companion3;
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i24), 7, null);
                obj = null;
                i16 = 6;
                i17 = 1;
                m109548f(sortAndFilter, tracking, onClick, interfaceC53449i12, modifierM7352o, 0, interfaceC3048aMo12172C, 0, 2);
                interfaceC3048aMo12172C.mo12262r();
            }
            C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, i17, obj), interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: jh2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C36653d.m109550h(sortAndFilter, onClick, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m109547e(TravelerSortAndFilter.SortAndFilter sortAndFilter, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109546d(sortAndFilter, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m109548f(TravelerSortAndFilter.SortAndFilter sortAndFilter, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1, InterfaceC53449i1<TravelerSortAndFilter.Option> interfaceC53449i1, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(-1761300280);
        Modifier modifier2 = (i16 & 1) != 0 ? Modifier.INSTANCE : modifier;
        int i17 = (i16 & 2) != 0 ? Integer.MAX_VALUE : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1761300280, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.popularmentions.PopularMentions.<anonymous>.Pills (PopularMentions.kt:65)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(modifier2, "PILLS_CONTAINER");
        C2008g c2008g = C2008g.f10113a;
        C18518c c18518c = C18518c.f60317a;
        int i18 = C18518c.f60318b;
        C1997d0.m7318a(modifierM15206a, c2008g.m7434o(c18518c.m48112A5(interfaceC3048a, i18)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048a, i18)), 0, 0, null, C76975c.m241308e(-368723197, true, new c(sortAndFilter, i17, interfaceC74590v, function1, interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: g */
    public static final Unit m109549g(InterfaceC53449i1 interfaceC53449i1, TravelerSortAndFilter.SortAndFilter sortAndFilter, InterfaceC74590v interfaceC74590v, boolean z14) {
        ClientSideAnalytics clientSideAnalytics;
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        TravelerSortAndFilter.ClickAnalytics1 clickAnalytics = sortAndFilter.getClickAnalytics();
        if (clickAnalytics != null && (clientSideAnalytics = clickAnalytics.getClientSideAnalytics()) != null) {
            String str = ((Boolean) interfaceC53449i1.getValue()).booleanValue() ? "ShowMore" : "ShowLess";
            String str2 = clientSideAnalytics.getReferrerId() + TypeaheadConstants.DOT_VALUE + str;
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, str2, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m109550h(TravelerSortAndFilter.SortAndFilter sortAndFilter, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109546d(sortAndFilter, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m109553k(TravelerSortAndFilter.Option option, boolean z14, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        TravelerSortAndFilter.ClickAnalytics clickAnalytics = option.getClickAnalytics();
        if (clickAnalytics == null || (clientSideAnalytics = clickAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        String str = z14 ? "True" : "False";
        String str2 = clientSideAnalytics.getReferrerId() + TypeaheadConstants.DOT_VALUE + str;
        String linkName = clientSideAnalytics.getLinkName();
        vr0 eventType = clientSideAnalytics.getEventType();
        InterfaceC74590v.a.m234672f(interfaceC74590v, str2, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
    }
}
