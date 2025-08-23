package gr1;

import android.content.res.Resources;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18434i;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18461t0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import gr1.C30604o;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import sb3.Option;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import za3.C87004d;

/* compiled from: ProximityCard.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001aO\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, m122960d2 = {"Lgr1/u;", "cardState", "", "n", "(Lgr1/u;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", PillElement.JSON_PROPERTY_LABEL, "Lh1/c;", IconElement.JSON_PROPERTY_ICON, "travelTime", "editLabel", "editButtonContentDescription", "Lkotlin/Function0;", "onEditClick", "s", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lh1/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "u", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gr1.o */
/* loaded from: classes18.dex */
public final class C30604o {

    /* compiled from: ProximityCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gr1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C30610u f114327d;

        /* compiled from: ProximityCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gr1.o$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89730a extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
            public C89730a(Object obj) {
                super(1, obj, C30610u.class, "handleEnabledChanged", "handleEnabledChanged(Z)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.f159932a;
            }

            public final void invoke(boolean z14) {
                ((C30610u) this.receiver).m91390E(z14);
            }
        }

        /* compiled from: ProximityCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gr1.o$a$b */
        public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C30610u f114328d;

            public b(C30610u c30610u) {
                this.f114328d = c30610u;
            }

            /* renamed from: a */
            public final void m91341a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(191546222, i14, -1, "com.eg.shareduicomponents.common.map.proximity.ProximityCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProximityCard.kt:78)");
                }
                C30604o.m91332u(this.f114328d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                m91341a(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(C30610u c30610u) {
            this.f114327d = c30610u;
        }

        /* renamed from: h */
        public static final Unit m91339h(C30610u c30610u, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, c30610u.m91410x() ? c30610u.getData().getTravelTimeEnabledToggleContentDescription() : c30610u.getData().getTravelTimeDisabledToggleContentDescription());
            C77035t.m241666u0(semantics, "proximity_card_expanded_toggle");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m91340g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-103143776, i14, -1, "com.eg.shareduicomponents.common.map.proximity.ProximityCard.<anonymous>.<anonymous> (ProximityCard.kt:64)");
            }
            final C30610u c30610u = this.f114327d;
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
            interfaceC3048a.mo12271u(-731555650);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c30610u);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gr1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30604o.a.m91339h(c30610u, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            String toggleTitle = c30610u.getData().getToggleTitle();
            String toggleDescription = c30610u.getData().getToggleDescription();
            boolean zM91410x = c30610u.m91410x();
            interfaceC3048a.mo12271u(-731536729);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c30610u);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new C89730a(c30610u);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18461t0.m46410a(toggleTitle, (Function1) ((KFunction) objMo12199O2), modifierM241498f, zM91410x, toggleDescription, false, null, interfaceC3048a, 0, 96);
            C1811f.m6364d(c2044s, c30610u.m91410x(), null, null, null, null, C76975c.m241308e(191546222, true, new b(c30610u), interfaceC3048a, 54), interfaceC3048a, 1572870, 30);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91340g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProximityCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gr1.o$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f114329d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC31158c f114330e;

        /* renamed from: f */
        public final /* synthetic */ String f114331f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f114332g;

        /* renamed from: h */
        public final /* synthetic */ String f114333h;

        /* renamed from: i */
        public final /* synthetic */ String f114334i;

        public b(String str, AbstractC31158c abstractC31158c, String str2, Function0<Unit> function0, String str3, String str4) {
            this.f114329d = str;
            this.f114330e = abstractC31158c;
            this.f114331f = str2;
            this.f114332g = function0;
            this.f114333h = str3;
            this.f114334i = str4;
        }

        /* renamed from: a */
        public final void m91342a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Modifier.Companion companion;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1440234417, i14, -1, "com.eg.shareduicomponents.common.map.proximity.ProximityCardCollapsed.<anonymous> (ProximityCard.kt:97)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            String str = this.f114329d;
            AbstractC31158c abstractC31158c = this.f114330e;
            String str2 = this.f114331f;
            Function0<Unit> function0 = this.f114332g;
            String str3 = this.f114333h;
            String str4 = this.f114334i;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC52077e.i iVar = AbstractC52077e.i.f208233b;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion2, c18518c.m48120B5(interfaceC3048a, i15)), "proximity_card_collapsed_label");
            int i16 = AbstractC52077e.i.f208242k;
            C18400a1.m45686b(str, iVar, modifierM15206a, null, true, null, null, 0, interfaceC3048a, (i16 << 3) | 24576, 232);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-293971693);
            if (abstractC31158c != null) {
                companion = companion2;
                C18470y.m46501b(abstractC31158c, EnumC59867a.f237976g, C1998d1.m7352o(companion2, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a, i15), 0.0f, 11, null), null, null, interfaceC3048a, 48, 24);
            } else {
                companion = companion2;
            }
            interfaceC3048a.mo12262r();
            C18400a1.m45686b(str2, iVar, C3519q2.m15206a(companion, "proximity_card_collapsed_travel_time"), null, true, null, null, 0, interfaceC3048a, (i16 << 3) | 24960, 232);
            EGDSButtonKt.m45619h(new AbstractC82441k.Secondary(EnumC82438h.f340252f), function0, C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15)), "proximity_card_collapsed_edit_button"), null, str3, null, false, false, false, null, str4, interfaceC3048a, 6, 0, 1000);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m91342a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProximityCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gr1.o$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114335a;

        static {
            int[] iArr = new int[EnumC30611v.values().length];
            try {
                iArr[EnumC30611v.f114399d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30611v.f114400e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f114335a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m91309A(C30610u c30610u, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c30610u.m91392G(it);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m91310B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m91311C(C30610u c30610u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91332u(c30610u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m91325n(@NotNull final C30610u cardState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC31158c abstractC31158cM48573u;
        Intrinsics.checkNotNullParameter(cardState, "cardState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1214042320);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cardState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1214042320, i15, -1, "com.eg.shareduicomponents.common.map.proximity.ProximityCard (ProximityCard.kt:37)");
            }
            if (!cardState.m91411y()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gr1.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C30604o.m91326o(cardState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            Modifier modifierM7348k = C1998d1.m7348k(C2024l.f10204a.mo7508d(companion, companion2.m12799b()), C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b));
            String strM91405s = cardState.m91405s();
            int i16 = c.f114335a[cardState.m91388C().ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1342222876);
                abstractC31158cM48573u = C18522g.f60324a.m48573u(interfaceC3048aMo12172C, C18522g.f60325b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048aMo12172C.mo12271u(1342220268);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1342225307);
                abstractC31158cM48573u = C18522g.f60324a.m48572t(interfaceC3048aMo12172C, C18522g.f60325b);
                interfaceC3048aMo12172C.mo12262r();
            }
            AbstractC31158c abstractC31158c = abstractC31158cM48573u;
            String strM91386A = cardState.m91386A();
            String editButtonText = cardState.getData().getEditButtonText();
            String editButtonContentDescription = cardState.getData().getEditButtonContentDescription();
            interfaceC3048aMo12172C.mo12271u(1342233459);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(cardState);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gr1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30604o.m91327p(cardState);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m91330s(modifierM7348k, strM91405s, abstractC31158c, strM91386A, editButtonText, editButtonContentDescription, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            C2738f2 bottomSheetState = cardState.getBottomSheetState();
            interfaceC3048aMo12172C.mo12271u(1342243508);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(cardState);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: gr1.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30604o.m91328q(cardState);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(new AbstractC7990d.b((Function0) objMo12199O2, null, false, C76975c.m241308e(-103143776, true, new a(cardState), interfaceC3048aMo12172C, 54), 6, null), null, bottomSheetState, false, false, false, null, interfaceC3048aMo12172C, 199680 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 82);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: gr1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30604o.m91329r(cardState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m91326o(C30610u c30610u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91325n(c30610u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m91327p(C30610u c30610u) {
        c30610u.m91391F(true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m91328q(C30610u c30610u) {
        c30610u.m91391F(false);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m91329r(C30610u c30610u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91325n(c30610u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m91330s(final Modifier modifier, final String str, final AbstractC31158c abstractC31158c, final String str2, final String str3, final String str4, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-470737779);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(abstractC31158c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-470737779, i15, -1, "com.eg.shareduicomponents.common.map.proximity.ProximityCardCollapsed (ProximityCard.kt:95)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(true, modifier, null, null, null, false, false, false, null, null, C76975c.m241308e(-1440234417, true, new b(str, abstractC31158c, str2, function0, str3, str4), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i15 << 3) & 112) | 6, 6, 1020);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gr1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30604o.m91331t(modifier, str, abstractC31158c, str2, str3, str4, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m91331t(Modifier modifier, String str, AbstractC31158c abstractC31158c, String str2, String str3, String str4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91330s(modifier, str, abstractC31158c, str2, str3, str4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m91332u(@NotNull final C30610u cardState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C30610u c30610u;
        Intrinsics.checkNotNullParameter(cardState, "cardState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1880858926);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(cardState) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c30610u = cardState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1880858926, i15, -1, "com.eg.shareduicomponents.common.map.proximity.ProximityCardExpandedContent (ProximityCard.kt:130)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String walkButtonTitle = cardState.getData().getWalkButtonTitle();
            int i17 = C18515R.drawable.icon__directions_walk;
            boolean z14 = cardState.m91388C() == EnumC30611v.f114399d;
            String walkButtonContentDescription = cardState.getData().getWalkButtonContentDescription();
            Modifier modifierM7572g = C2043r1.m7572g(companion, 0.5f);
            interfaceC3048aMo12172C.mo12271u(-1504571745);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(cardState);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gr1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30604o.m91336y(cardState, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7572g, false, (Function1) objMo12199O, 1, null);
            Integer numValueOf = Integer.valueOf(i17);
            interfaceC3048aMo12172C.mo12271u(-1504580483);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(cardState);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function2() { // from class: gr1.j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C30604o.m91333v(cardState, ((Boolean) obj).booleanValue(), (String) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18434i.m45982c(walkButtonTitle, true, z14, modifierM241498f, null, numValueOf, walkButtonContentDescription, true, (Function2) objMo12199O2, interfaceC3048aMo12172C, 12582960, 16);
            String driveButtonTitle = cardState.getData().getDriveButtonTitle();
            int i18 = C18515R.drawable.icon__directions_car;
            boolean z15 = cardState.m91388C() == EnumC30611v.f114400e;
            String driveButtonContentDescription = cardState.getData().getDriveButtonContentDescription();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1504546015);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(cardState);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gr1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30604o.m91334w(cardState, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f2 = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O3, 1, null);
            Integer numValueOf2 = Integer.valueOf(i18);
            interfaceC3048aMo12172C.mo12271u(-1504554659);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(cardState);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function2() { // from class: gr1.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C30604o.m91335x(cardState, ((Boolean) obj).booleanValue(), (String) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            c30610u = cardState;
            C18434i.m45982c(driveButtonTitle, true, z15, modifierM241498f2, null, numValueOf2, driveButtonContentDescription, true, (Function2) objMo12199O4, interfaceC3048aMo12172C, 12582960, 16);
            interfaceC3048aMo12172C.mo12244l();
            String transitTimeLabel = c30610u.getData().getTransitTimeLabel();
            List<Option> listM91387B = c30610u.m91387B();
            Option optionM91412z = c30610u.m91412z();
            InterfaceC53449i1<Boolean> interfaceC53449i1M91409w = c30610u.m91409w();
            interfaceC3048aMo12172C.mo12271u(-590140906);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(c30610u);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: gr1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30604o.m91337z(c30610u, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f3 = C77028m.m241498f(companion, false, (Function1) objMo12199O5, 1, null);
            interfaceC3048aMo12172C.mo12271u(-590145955);
            boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(c30610u);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function1() { // from class: gr1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30604o.m91309A(c30610u, (Option) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            Function1 function1 = (Function1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-590133802);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new Function0() { // from class: gr1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30604o.m91310B();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75354a.m236218b(listM91387B, optionM91412z, function1, interfaceC53449i1M91409w, modifierM241498f3, (Function0) objMo12199O7, transitTimeLabel, null, null, false, null, false, false, null, interfaceC3048aMo12172C, 196608, 0, 16256);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gr1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30604o.m91311C(c30610u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m91333v(C30610u c30610u, boolean z14, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        c30610u.m91393H(EnumC30611v.f114399d);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m91334w(C30610u c30610u, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, c30610u.getData().getDriveButtonContentDescription());
        C77035t.m241666u0(semantics, "proximity_card_expanded_drive_button");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m91335x(C30610u c30610u, boolean z14, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        c30610u.m91393H(EnumC30611v.f114400e);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m91336y(C30610u c30610u, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, c30610u.getData().getWalkButtonContentDescription());
        C77035t.m241666u0(semantics, "proximity_card_expanded_walk_button");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m91337z(C30610u c30610u, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, c30610u.getData().getTransitTimeContentDescription());
        C77035t.m241666u0(semantics, "proximity_card_expanded_transit_time");
        return Unit.f159932a;
    }
}
