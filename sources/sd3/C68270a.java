package sd3;

import android.content.Context;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xd3.EGDSTeamExpandoListItemWithNoChevron;

/* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u000f\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"", "Lxd3/a;", "items", "Landroidx/compose/ui/Modifier;", "modifier", "", "disabled", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "it", "", "expandedContentDescription", "collapsedContentDescription", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/layout/q;Lxd3/a;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "content", "b", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sd3.a */
/* loaded from: classes8.dex */
public final class C68270a {

    /* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: sd3.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f273224d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f273224d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f273224d);
        }
    }

    /* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sd3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamExpandoListItemWithNoChevron> f273225d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f273226e;

        /* renamed from: f */
        public final /* synthetic */ boolean f273227f;

        /* renamed from: g */
        public final /* synthetic */ int f273228g;

        /* renamed from: h */
        public final /* synthetic */ int f273229h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<EGDSTeamExpandoListItemWithNoChevron> list, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f273225d = list;
            this.f273226e = modifier;
            this.f273227f = z14;
            this.f273228g = i14;
            this.f273229h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C68270a.m214173a(this.f273225d, this.f273226e, this.f273227f, interfaceC3048a, C53512x1.m167679a(this.f273228g | 1), this.f273229h);
        }
    }

    /* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sd3.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f273230d;

        /* renamed from: e */
        public final /* synthetic */ int f273231e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f273230d = function2;
            this.f273231e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C68270a.m214174b(this.f273230d, interfaceC3048a, C53512x1.m167679a(this.f273231e | 1));
        }
    }

    /* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sd3.a$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f273232d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamExpandoListItemWithNoChevron f273233e;

        /* renamed from: f */
        public final /* synthetic */ boolean f273234f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, EGDSTeamExpandoListItemWithNoChevron eGDSTeamExpandoListItemWithNoChevron, boolean z15) {
            super(0);
            this.f273232d = z14;
            this.f273233e = eGDSTeamExpandoListItemWithNoChevron;
            this.f273234f = z15;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f273232d) {
                return;
            }
            this.f273233e.m260514e().invoke(Boolean.valueOf(!this.f273234f));
        }
    }

    /* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: sd3.a$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamExpandoListItemWithNoChevron f273235d;

        /* renamed from: e */
        public final /* synthetic */ boolean f273236e;

        /* renamed from: f */
        public final /* synthetic */ String f273237f;

        /* renamed from: g */
        public final /* synthetic */ String f273238g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EGDSTeamExpandoListItemWithNoChevron eGDSTeamExpandoListItemWithNoChevron, boolean z14, String str, String str2) {
            super(1);
            this.f273235d = eGDSTeamExpandoListItemWithNoChevron;
            this.f273236e = z14;
            this.f273237f = str;
            this.f273238g = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f273235d.getExpandoTitleAccessibilityEnabled()) {
                C77035t.m241664t0(semantics, this.f273236e ? this.f273237f : this.f273238g);
            } else {
                C77035t.m241675z(semantics);
            }
        }
    }

    /* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/animation/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/g;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: sd3.a$f */
    public static final class f extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamExpandoListItemWithNoChevron f273239d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EGDSTeamExpandoListItemWithNoChevron eGDSTeamExpandoListItemWithNoChevron) {
            super(3);
            this.f273239d = eGDSTeamExpandoListItemWithNoChevron;
        }

        /* renamed from: a */
        public final void m214178a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1527065637, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.ListItem.<anonymous> (EGDSTeamExpandoListWithNoChevron.kt:122)");
            }
            C68270a.m214174b(this.f273239d.m260511b(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m214178a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamExpandoListWithNoChevron.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sd3.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2039q f273240d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamExpandoListItemWithNoChevron f273241e;

        /* renamed from: f */
        public final /* synthetic */ String f273242f;

        /* renamed from: g */
        public final /* synthetic */ String f273243g;

        /* renamed from: h */
        public final /* synthetic */ boolean f273244h;

        /* renamed from: i */
        public final /* synthetic */ int f273245i;

        /* renamed from: j */
        public final /* synthetic */ int f273246j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC2039q interfaceC2039q, EGDSTeamExpandoListItemWithNoChevron eGDSTeamExpandoListItemWithNoChevron, String str, String str2, boolean z14, int i14, int i15) {
            super(2);
            this.f273240d = interfaceC2039q;
            this.f273241e = eGDSTeamExpandoListItemWithNoChevron;
            this.f273242f = str;
            this.f273243g = str2;
            this.f273244h = z14;
            this.f273245i = i14;
            this.f273246j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C68270a.m214175c(this.f273240d, this.f273241e, this.f273242f, this.f273243g, this.f273244h, interfaceC3048a, C53512x1.m167679a(this.f273245i | 1), this.f273246j);
        }
    }

    /* renamed from: a */
    public static final void m214173a(@NotNull List<EGDSTeamExpandoListItemWithNoChevron> items, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1862902094);
        if ((i15 & 2) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        boolean z15 = (i15 & 4) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1862902094, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.EGDSTeamExpandoListWithNoChevron (EGDSTeamExpandoListWithNoChevron.kt:45)");
        }
        String string = C37921a.m113651c((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.focused_list_content_description_TEMPLATE).m113662l("total", String.valueOf(items.size())).m113657b().toString();
        String strM223057b = C71330i.m223057b(C18376R.string.accessibility_cont_desc_expanded, interfaceC3048aMo12172C, 0);
        String strM223057b2 = C71330i.m223057b(C18376R.string.accessibility_cont_desc_collapsed, interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12271u(-1393689180);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(string);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifier2, false, (Function1) objMo12199O, 1, null), "EGDSTeamExpandoListWithNoChevron");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12271u(1722883180);
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            m214175c(c2044s, (EGDSTeamExpandoListItemWithNoChevron) it.next(), strM223057b, strM223057b2, z15, interfaceC3048aMo12172C, 6 | ((i14 << 6) & 57344), 0);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(items, modifier2, z15, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m214174b(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-477279712);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-477279712, i15, -1, "com.expediagroup.egds.components.flights_shopping.composables.ExpandoListContent (EGDSTeamExpandoListWithNoChevron.kt:131)");
            }
            Modifier modifierM6657c = FocusableKt.m6657c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48164H1(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), false, null, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i15 & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(function2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0189  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214175c(androidx.compose.foundation.layout.InterfaceC2039q r28, xd3.EGDSTeamExpandoListItemWithNoChevron r29, java.lang.String r30, java.lang.String r31, boolean r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sd3.C68270a.m214175c(androidx.compose.foundation.layout.q, xd3.a, java.lang.String, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }
}
