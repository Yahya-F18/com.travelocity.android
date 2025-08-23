package gd2;

import a03.C0074a;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import er2.C25553i;
import er2.EnumC25554j;
import fr2.AttachMarketingCoachMarkContent;
import kotlin.C32820k0;
import kotlin.C32865t0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchUniversalFiltersQuery;
import p662v4.C77246a;
import rz2.C66892f0;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;

/* compiled from: MarketingCoachMarkOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", "b", "(Landroidx/compose/foundation/layout/k;Landroidx/compose/runtime/a;I)V", "Ltz2/o;", "", "d", "(Ltz2/o;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gd2.c */
/* loaded from: classes19.dex */
public final class C29359c {

    /* compiled from: MarketingCoachMarkOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.coachmark.MarketingCoachMarkOverlayKt$MarketingCoachMarkOverlay$1$1", m123675f = "MarketingCoachMarkOverlay.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gd2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f109564d;

        /* renamed from: e */
        public final /* synthetic */ C32820k0 f109565e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<PropertySearchUniversalFiltersQuery.PropertySearch> f109566f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C32820k0 c32820k0, AbstractC76863d<PropertySearchUniversalFiltersQuery.PropertySearch> abstractC76863d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f109565e = c32820k0;
            this.f109566f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f109565e, this.f109566f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PropertySearchUniversalFiltersQuery.UniversalSortAndFilter universalSortAndFilter;
            C23268a.m68194g();
            if (this.f109564d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C32820k0 c32820k0 = this.f109565e;
            PropertySearchUniversalFiltersQuery.PropertySearch propertySearchMo240752a = this.f109566f.mo240752a();
            c32820k0.m97305u3((propertySearchMo240752a == null || (universalSortAndFilter = propertySearchMo240752a.getUniversalSortAndFilter()) == null) ? null : universalSortAndFilter.getShoppingSortAndFilterContentFragment());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m87272b(@NotNull final InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(interfaceC2021k, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1083927821);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1083927821, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.coachmark.MarketingCoachMarkOverlay (MarketingCoachMarkOverlay.kt:23)");
            }
            C0074a c0074aM209690o = C66892f0.m209690o(PropertySearchUniversalFiltersQuery.PropertySearch.class, "PropertyQuickFilterViewModel", interfaceC3048aMo12172C, 48, 0);
            AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(c0074aM209690o.m213o3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            C32820k0 c32820k0M97576a = C32865t0.m97576a(null, null, interfaceC3048aMo12172C, 0, 3);
            Object value = C77246a.m242495c(c0074aM209690o.m213o3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(2103301784);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c32820k0M97576a) | interfaceC3048aMo12172C.mo12203Q(abstractC76863d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c32820k0M97576a, abstractC76863d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O, interfaceC3048aMo12172C, AbstractC76863d.f311893d);
            if (c32820k0M97576a.m97300p3() != null) {
                PropertySearchUniversalFiltersQuery.PropertySearch propertySearch = (PropertySearchUniversalFiltersQuery.PropertySearch) abstractC76863d.mo240752a();
                if (!c32820k0M97576a.m97301q3(propertySearch != null ? propertySearch.getUniversalSortAndFilter() : null)) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                    Modifier modifierMo7508d = interfaceC2021k.mo7508d(companion, companion2.m12799b());
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(modifierMo7508d, 0.0f, 0.0f, c18518c.m48412m4(interfaceC3048aMo12172C, i16), c18518c.m48476u4(interfaceC3048aMo12172C, i16), 3, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                    Modifier modifierMo7508d2 = C2024l.f10204a.mo7508d(companion, companion2.m12799b());
                    AttachMarketingCoachMarkContent attachMarketingCoachMarkContentM97300p3 = c32820k0M97576a.m97300p3();
                    Intrinsics.m123812g(attachMarketingCoachMarkContentM97300p3);
                    C25553i.m75812h(modifierMo7508d2, attachMarketingCoachMarkContentM97300p3, EnumC25554j.f92205g, C29357a.f109559a.m87269a(), interfaceC3048aMo12172C, (AttachMarketingCoachMarkContent.f103356f << 3) | 3456, 0);
                    interfaceC3048aMo12172C.mo12244l();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gd2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29359c.m87273c(interfaceC2021k, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m87273c(InterfaceC2021k interfaceC2021k, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87272b(interfaceC2021k, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final boolean m87274d(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322448R1.getId()).isVariant1();
    }
}
