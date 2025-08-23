package qh2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.google.accompanist.flowlayout.EnumC18768e;
import com.google.accompanist.flowlayout.FlowKt;
import io.ably.lib.transport.Defaults;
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
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import qr1.C62959d;
import qr1.C62963h;
import sy.SpaceDetailsFloorPlan;
import sy.SpaceDetailsFragment;
import sy.SpaceDetailsHeader;
import sy.SpaceDetailsSpaces;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: SpaceDetails.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\fH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0018\u001a\u00020\u00072\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014*\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/ry;", "details", "", "isTabletMode", "Lkotlin/Function0;", "", "floorPlanClicked", "isContentPaddingRequired", "m", "(Landroidx/compose/ui/Modifier;Lsy/ry;ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "Lsy/uy;", "k", "(Lsy/uy;Landroidx/compose/runtime/a;I)V", "Lsy/ky;", "detailsFloorPlan", "detailsHeader", "h", "(Lsy/ky;Lsy/uy;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lsy/xy$b;", "spaces", "useLargeRows", "p", "(Ljava/util/List;ZLandroidx/compose/runtime/a;I)V", "spaceDetailsFragment", Defaults.ABLY_VERSION_PARAM, "(Lsy/ry;)Z", "Lsy/xy$a;", "Lqr1/d;", "w", "(Ljava/util/List;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qh2.h */
/* loaded from: classes19.dex */
public final class C62372h {

    /* compiled from: SpaceDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qh2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f248549d;

        /* renamed from: e */
        public final /* synthetic */ SpaceDetailsHeader f248550e;

        /* renamed from: f */
        public final /* synthetic */ SpaceDetailsFloorPlan f248551f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f248552g;

        /* renamed from: h */
        public final /* synthetic */ SpaceDetailsSpaces f248553h;

        /* renamed from: i */
        public final /* synthetic */ boolean f248554i;

        public a(Modifier modifier, SpaceDetailsHeader spaceDetailsHeader, SpaceDetailsFloorPlan spaceDetailsFloorPlan, Function0<Unit> function0, SpaceDetailsSpaces spaceDetailsSpaces, boolean z14) {
            this.f248549d = modifier;
            this.f248550e = spaceDetailsHeader;
            this.f248551f = spaceDetailsFloorPlan;
            this.f248552g = function0;
            this.f248553h = spaceDetailsSpaces;
            this.f248554i = z14;
        }

        /* renamed from: a */
        public final void m194428a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1677805209, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.spacedetails.SpaceDetailsCard.<anonymous> (SpaceDetails.kt:123)");
            }
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(this.f248549d, 0.0f, 1, null), null, false, 3, null);
            SpaceDetailsHeader spaceDetailsHeader = this.f248550e;
            SpaceDetailsFloorPlan spaceDetailsFloorPlan = this.f248551f;
            Function0<Unit> function0 = this.f248552g;
            SpaceDetailsSpaces spaceDetailsSpaces = this.f248553h;
            boolean z14 = this.f248554i;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7561E);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-685433539);
            if (spaceDetailsHeader != null) {
                C62372h.m194415k(spaceDetailsHeader, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-685428943);
            if (spaceDetailsFloorPlan != null && spaceDetailsHeader != null) {
                C62372h.m194412h(spaceDetailsFloorPlan, spaceDetailsHeader, function0, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-685417976);
            if (spaceDetailsSpaces != null) {
                C62372h.m194420p(spaceDetailsSpaces.m222519a(), z14, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194428a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SpaceDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qh2.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<SpaceDetailsSpaces.Space> f248555d;

        /* renamed from: e */
        public final /* synthetic */ float f248556e;

        public b(List<SpaceDetailsSpaces.Space> list, float f14) {
            this.f248555d = list;
            this.f248556e = f14;
        }

        /* renamed from: a */
        public final void m194429a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1304804454, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.spacedetails.Spaces.<anonymous> (SpaceDetails.kt:235)");
            }
            List<SpaceDetailsSpaces.Space> list = this.f248555d;
            float f14 = this.f248556e;
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                SpaceDetailsSpaces.Space space = (SpaceDetailsSpaces.Space) obj;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7572g(companion, f14), "Spaces " + i15);
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C18465v0.m46468a(space.getName(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.e.f208129f << 3, 60);
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "Spaces Icons " + i15);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM15206a2);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                List<SpaceDetailsSpaces.Icon> listM222523b = space.m222523b();
                List<C62959d> listM194427w = listM222523b != null ? C62372h.m194427w(listM222523b) : null;
                interfaceC3048a2.mo12271u(888457298);
                if (listM194427w != null) {
                    Iterator<T> it = listM194427w.iterator();
                    while (it.hasNext()) {
                        C62963h.m195963d(null, (C62959d) it.next(), null, null, null, null, interfaceC3048a2, C62959d.f251130g << 3, 61);
                        C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048a2, 0)), interfaceC3048a2, 0);
                    }
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                List<String> listM222522a = space.m222522a();
                interfaceC3048a2.mo12271u(-58905536);
                if (listM222522a != null) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a2, 0)), interfaceC3048a2, 0);
                    interfaceC3048a2.mo12271u(-58901369);
                    Iterator<T> it4 = listM222522a.iterator();
                    while (it4.hasNext()) {
                        C18465v0.m46468a((String) it4.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                        interfaceC3048a2 = interfaceC3048a;
                    }
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a2 = interfaceC3048a;
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194429a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m194412h(final SpaceDetailsFloorPlan spaceDetailsFloorPlan, final SpaceDetailsHeader spaceDetailsHeader, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(729801150);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(spaceDetailsFloorPlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(spaceDetailsHeader) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(729801150, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.spacedetails.FloorPlan (SpaceDetails.kt:177)");
            }
            SpaceDetailsFloorPlan.FloorPlan floorPlan = spaceDetailsFloorPlan.getFloorPlan();
            if (floorPlan != null) {
                interfaceC3048aMo12172C.mo12271u(245218096);
                if (!floorPlan.m220712a().isEmpty()) {
                    SpaceDetailsFloorPlan.Trigger trigger = floorPlan.getTrigger();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C2049t1.m7612a(C2043r1.m7574i(companion, C71327f.m223050a(spaceDetailsHeader.m222187b() != null ? C18515R.dimen.spacing__4x : C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "floorPlan");
                    AbstractC72106j.c cVar = new AbstractC72106j.c(trigger.getValue(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                    interfaceC3048aMo12172C.mo12271u(2047850154);
                    boolean z14 = (i15 & 896) == 256;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: qh2.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C62372h.m194413i(function0);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qh2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62372h.m194414j(spaceDetailsFloorPlan, spaceDetailsHeader, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m194413i(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m194414j(SpaceDetailsFloorPlan spaceDetailsFloorPlan, SpaceDetailsHeader spaceDetailsHeader, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194412h(spaceDetailsFloorPlan, spaceDetailsHeader, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m194415k(final SpaceDetailsHeader spaceDetailsHeader, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1432344175);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(spaceDetailsHeader) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1432344175, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.spacedetails.Header (SpaceDetails.kt:150)");
            }
            String text = spaceDetailsHeader.getHeader().getText();
            interfaceC3048aMo12172C.mo12271u(-1791186581);
            if (text != null) {
                C18465v0.m46468a(text, new AbstractC52073a.f(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "header"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f.f208130f << 3) | 384, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<String> listM222187b = spaceDetailsHeader.m222187b();
            if (listM222187b != null) {
                int i16 = 0;
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1791174675);
                for (Object obj : listM222187b) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    C18465v0.m46468a((String) obj, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "summary " + i16), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    i16 = i17;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qh2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C62372h.m194416l(spaceDetailsHeader, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m194416l(SpaceDetailsHeader spaceDetailsHeader, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194415k(spaceDetailsHeader, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m194417m(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final sy.SpaceDetailsFragment r25, final boolean r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qh2.C62372h.m194417m(androidx.compose.ui.Modifier, sy.ry, boolean, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m194418n(Modifier modifier, SpaceDetailsFragment spaceDetailsFragment, boolean z14, Function0 function0, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m194417m(modifier, spaceDetailsFragment, z14, function0, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m194419o(Modifier modifier, SpaceDetailsFragment spaceDetailsFragment, boolean z14, Function0 function0, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m194417m(modifier, spaceDetailsFragment, z14, function0, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m194420p(final List<SpaceDetailsSpaces.Space> list, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1604448736);
        int i16 = 2;
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1604448736, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.spacedetails.Spaces (SpaceDetails.kt:209)");
            }
            if (list == null || list.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qh2.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C62372h.m194421q(list, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (z14 && list.size() > 2) {
                i16 = 3;
            }
            FlowKt.m49506c(C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__4x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, false, 3, null), "spaces"), EnumC18768e.f61147d, null, 0.0f, null, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), null, C76975c.m241308e(1304804454, true, new b(list, 0.9999999f / i16), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582960, 92);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: qh2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62372h.m194422r(list, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m194421q(List list, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194420p(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m194422r(List list, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194420p(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m194426v(@NotNull SpaceDetailsFragment spaceDetailsFragment) {
        SpaceDetailsSpaces spaceDetailsSpaces;
        SpaceDetailsFloorPlan spaceDetailsFloorPlan;
        SpaceDetailsFloorPlan.FloorPlan floorPlan;
        SpaceDetailsFloorPlan.Trigger trigger;
        SpaceDetailsHeader spaceDetailsHeader;
        SpaceDetailsHeader spaceDetailsHeader2;
        SpaceDetailsHeader.Header header;
        Intrinsics.checkNotNullParameter(spaceDetailsFragment, "spaceDetailsFragment");
        SpaceDetailsFragment.SpaceDetails spaceDetails = spaceDetailsFragment.getSpaceDetails();
        List<SpaceDetailsSpaces.Space> listM222519a = null;
        String text = (spaceDetails == null || (spaceDetailsHeader2 = spaceDetails.getSpaceDetailsHeader()) == null || (header = spaceDetailsHeader2.getHeader()) == null) ? null : header.getText();
        SpaceDetailsFragment.SpaceDetails spaceDetails2 = spaceDetailsFragment.getSpaceDetails();
        List<String> listM222187b = (spaceDetails2 == null || (spaceDetailsHeader = spaceDetails2.getSpaceDetailsHeader()) == null) ? null : spaceDetailsHeader.m222187b();
        SpaceDetailsFragment.SpaceDetails spaceDetails3 = spaceDetailsFragment.getSpaceDetails();
        String value = (spaceDetails3 == null || (spaceDetailsFloorPlan = spaceDetails3.getSpaceDetailsFloorPlan()) == null || (floorPlan = spaceDetailsFloorPlan.getFloorPlan()) == null || (trigger = floorPlan.getTrigger()) == null) ? null : trigger.getValue();
        SpaceDetailsFragment.SpaceDetails spaceDetails4 = spaceDetailsFragment.getSpaceDetails();
        if (spaceDetails4 != null && (spaceDetailsSpaces = spaceDetails4.getSpaceDetailsSpaces()) != null) {
            listM222519a = spaceDetailsSpaces.m222519a();
        }
        if (text == null && listM222187b == null && value == null) {
            return (listM222519a == null || listM222519a.isEmpty()) ? false : true;
        }
        return true;
    }

    /* renamed from: w */
    public static final List<C62959d> m194427w(List<SpaceDetailsSpaces.Icon> list) {
        if (list == null) {
            return null;
        }
        List<SpaceDetailsSpaces.Icon> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((SpaceDetailsSpaces.Icon) it.next()).getIcon());
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(C62963h.m195969j((Icon) it4.next(), null, null, 3, null));
        }
        return arrayList2;
    }
}
