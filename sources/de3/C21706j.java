package de3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2803r3;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import db3.C21585p;
import db3.EGDSColorTheme;
import de3.C21706j;
import ie3.EGDSTeamSegmentedControlsOptions;
import ie3.EnumC34185b;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p307i2.C33529t;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;

/* compiled from: EGDSTeamSegmentedControls.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\n\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u000e\u0010\r\u001a-\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"", "Lie3/a;", "optionsList", "", "selectedOptionIndex", "Lie3/b;", "segmentedControlsType", "Lkotlin/Function1;", "", "onOptionSelected", "g", "(Ljava/util/List;ILie3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "i", "(ILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "k", "option", "", "isSelected", "Lkotlin/Function0;", "m", "(Lie3/a;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: de3.j */
/* loaded from: classes8.dex */
public final class C21706j {

    /* compiled from: EGDSTeamSegmentedControls.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de3.j$a */
    public static final class a implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f75118d;

        /* renamed from: e */
        public final /* synthetic */ long f75119e;

        public a(int i14, long j14) {
            this.f75118d = i14;
            this.f75119e = j14;
        }

        /* renamed from: a */
        public final void m63785a(List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-806362180, i14, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.EqualWidthSegmentedControl.<anonymous> (EGDSTeamSegmentedControls.kt:93)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPositions.get(this.f75118d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6777c(C2043r1.m7574i(modifierM11125e, c18518c.m48428o4(interfaceC3048a, i15)), this.f75119e, C2329e.m8720d(c18518c.m48337d1(interfaceC3048a, i15))), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m63785a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamSegmentedControls.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: de3.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamSegmentedControlsOptions> f75120d;

        /* renamed from: e */
        public final /* synthetic */ int f75121e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f75122f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSTeamSegmentedControlsOptions> list, int i14, Function1<? super Integer, Unit> function1) {
            this.f75120d = list;
            this.f75121e = i14;
            this.f75122f = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m63787h(Function1 function1, int i14) {
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m63788g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(228824508, i14, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.EqualWidthSegmentedControl.<anonymous> (EGDSTeamSegmentedControls.kt:101)");
            }
            List<EGDSTeamSegmentedControlsOptions> list = this.f75120d;
            int i15 = this.f75121e;
            final Function1<Integer, Unit> function1 = this.f75122f;
            final int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTeamSegmentedControlsOptions eGDSTeamSegmentedControlsOptions = (EGDSTeamSegmentedControlsOptions) obj;
                boolean z14 = i16 == i15;
                interfaceC3048a.mo12271u(474822631);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12283y(i16);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: de3.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21706j.b.m63787h(function1, i16);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C21706j.m63781m(eGDSTeamSegmentedControlsOptions, z14, (Function0) objMo12199O, interfaceC3048a, 0);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m63788g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamSegmentedControls.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de3.j$c */
    public static final class c implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f75123d;

        /* renamed from: e */
        public final /* synthetic */ long f75124e;

        public c(int i14, long j14) {
            this.f75123d = i14;
            this.f75124e = j14;
        }

        /* renamed from: a */
        public final void m63789a(List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-477951175, i14, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.NaturalWidthSegmentedControl.<anonymous> (EGDSTeamSegmentedControls.kt:130)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPositions.get(this.f75123d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6777c(C2043r1.m7574i(modifierM11125e, c18518c.m48428o4(interfaceC3048a, i15)), this.f75124e, C2329e.m8720d(c18518c.m48337d1(interfaceC3048a, i15))), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m63789a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamSegmentedControls.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: de3.j$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamSegmentedControlsOptions> f75125d;

        /* renamed from: e */
        public final /* synthetic */ int f75126e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f75127f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<EGDSTeamSegmentedControlsOptions> list, int i14, Function1<? super Integer, Unit> function1) {
            this.f75125d = list;
            this.f75126e = i14;
            this.f75127f = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m63791h(Function1 function1, int i14) {
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m63792g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1195097401, i14, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.NaturalWidthSegmentedControl.<anonymous> (EGDSTeamSegmentedControls.kt:138)");
            }
            List<EGDSTeamSegmentedControlsOptions> list = this.f75125d;
            int i15 = this.f75126e;
            final Function1<Integer, Unit> function1 = this.f75127f;
            final int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTeamSegmentedControlsOptions eGDSTeamSegmentedControlsOptions = (EGDSTeamSegmentedControlsOptions) obj;
                boolean z14 = i16 == i15;
                interfaceC3048a.mo12271u(-983045166);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12283y(i16);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: de3.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21706j.d.m63791h(function1, i16);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C21706j.m63781m(eGDSTeamSegmentedControlsOptions, z14, (Function0) objMo12199O, interfaceC3048a, 0);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m63792g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m63775g(@NotNull final List<EGDSTeamSegmentedControlsOptions> optionsList, final int i14, EnumC34185b enumC34185b, @NotNull final Function1<? super Integer, Unit> onOptionSelected, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(optionsList, "optionsList");
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2090643729);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(optionsList) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        int i18 = i16 & 4;
        if (i18 != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(enumC34185b) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onOptionSelected) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i18 != 0) {
                enumC34185b = EnumC34185b.f129811d;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2090643729, i17, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.EGDSTeamSegmentedControls (EGDSTeamSegmentedControls.kt:58)");
            }
            long surfaceContainer = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getSurfaceContainer();
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6777c(C2043r1.m7574i(modifierM7573h, c18518c.m48428o4(interfaceC3048aMo12172C, i19)), surfaceContainer, C2329e.m8720d(c18518c.m48337d1(interfaceC3048aMo12172C, i19))), c18518c.m48517z5(interfaceC3048aMo12172C, i19));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7435p(c18518c.m48517z5(interfaceC3048aMo12172C, i19), companion.m12808k()), companion.m12809l(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (enumC34185b == EnumC34185b.f129811d) {
                interfaceC3048aMo12172C.mo12271u(-428481514);
                int i24 = i17 >> 3;
                m63777i(i14, optionsList, onOptionSelected, interfaceC3048aMo12172C, (i24 & 896) | ((i17 << 3) & 112) | (i24 & 14));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-428478184);
                int i25 = i17 >> 3;
                m63779k(i14, optionsList, onOptionSelected, interfaceC3048aMo12172C, (i25 & 896) | ((i17 << 3) & 112) | (i25 & 14));
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final EnumC34185b enumC34185b2 = enumC34185b;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: de3.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21706j.m63776h(optionsList, i14, enumC34185b2, onOptionSelected, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m63776h(List list, int i14, EnumC34185b enumC34185b, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m63775g(list, i14, enumC34185b, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m63777i(final int i14, @NotNull final List<EGDSTeamSegmentedControlsOptions> optionsList, @NotNull final Function1<? super Integer, Unit> onOptionSelected, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(optionsList, "optionsList");
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(342444580);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(optionsList) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onOptionSelected) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(342444580, i16, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.EqualWidthSegmentedControl (EGDSTeamSegmentedControls.kt:81)");
            }
            long surface = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getSurface();
            long surfaceContainer = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getSurfaceContainer();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2803r3.m11146b(i14, C3080h.m12843a(C3519q2.m15206a(C2043r1.m7574i(companion, c18518c.m48428o4(interfaceC3048aMo12172C, i17)), "equalWidthSegmentedControl"), C2329e.m8720d(c18518c.m48337d1(interfaceC3048aMo12172C, i17))), surfaceContainer, 0L, C76975c.m241308e(-806362180, true, new a(i14, surface), interfaceC3048aMo12172C, 54), C21697a.f75087a.m63760a(), C76975c.m241308e(228824508, true, new b(optionsList, i14, onOptionSelected), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 14) | 1794048, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: de3.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21706j.m63778j(i14, optionsList, onOptionSelected, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m63778j(int i14, List list, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63777i(i14, list, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m63779k(final int i14, @NotNull final List<EGDSTeamSegmentedControlsOptions> optionsList, @NotNull final Function1<? super Integer, Unit> onOptionSelected, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(optionsList, "optionsList");
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1965037145);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(optionsList) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onOptionSelected) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1965037145, i16, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.NaturalWidthSegmentedControl (EGDSTeamSegmentedControls.kt:116)");
            }
            long surface = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getSurface();
            long surfaceContainer = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getSurfaceContainer();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2803r3.m11145a(i14, C3080h.m12843a(C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), c18518c.m48428o4(interfaceC3048aMo12172C, i17)), "naturalWidthSegmentedControl"), C2329e.m8720d(c18518c.m48337d1(interfaceC3048aMo12172C, i17))), surfaceContainer, 0L, c18518c.m48380i4(interfaceC3048aMo12172C, i17), C76975c.m241308e(-477951175, true, new c(i14, surface), interfaceC3048aMo12172C, 54), C21697a.f75087a.m63761b(), C76975c.m241308e(1195097401, true, new d(optionsList, i14, onOptionSelected), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 14) | 14352384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: de3.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21706j.m63780l(i14, optionsList, onOptionSelected, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m63780l(int i14, List list, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63779k(i14, list, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m63781m(@NotNull final EGDSTeamSegmentedControlsOptions option, final boolean z14, @NotNull final Function0<Unit> onOptionSelected, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1253311833);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(option) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onOptionSelected) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1253311833, i15, -1, "com.expediagroup.egds.components.lodging.composables.segmentedControls.SegmentedControlItem (EGDSTeamSegmentedControls.kt:152)");
            }
            interfaceC3048aMo12172C.mo12271u(-112393438);
            float fM48600h = option.getEnabled() ? 1.0f : C18525j.f60330a.m48600h(interfaceC3048aMo12172C, C18525j.f60331b);
            interfaceC3048aMo12172C.mo12262r();
            long onSurface = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getOnSurface();
            interfaceC3048aMo12172C.mo12271u(-112388569);
            final String strM223057b = z14 ? "" : C71330i.m223057b(C18376R.string.pill_unselected_content_description, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean enabled = option.getEnabled();
            interfaceC3048aMo12172C.mo12271u(-112376554);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-112374683);
            boolean z15 = (i15 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: de3.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21706j.m63783o(onOptionSelected);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8469b = C2258n.m8469b(companion, interfaceC0016l, null, enabled, null, null, (Function0) objMo12199O2, 24, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(C3274k.m13892a(C3080h.m12843a(companion, C2329e.m8720d(c18518c.m48337d1(interfaceC3048aMo12172C, i16))), 1.0f).then(modifierM8469b), c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-112365621);
            boolean zMo12268t = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(strM223057b) | interfaceC3048aMo12172C.mo12203Q(option);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: de3.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21706j.m63784p(z14, strM223057b, option, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7348k, (Function1) objMo12199O3);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7435p(c18518c.m48516z4(interfaceC3048aMo12172C, i16), companion3.m12804g()), companion3.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Integer icon = option.getIcon();
            interfaceC3048aMo12172C.mo12271u(1823701064);
            if (icon != null) {
                C18470y.m46503d(icon.intValue(), EnumC59867a.f237976g, C3073a.m12816a(companion, fM48600h), null, onSurface, interfaceC3048aMo12172C, 48, 8);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(option.getText(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C3073a.m12816a(companion, fM48600h), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: de3.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21706j.m63782n(option, z14, onOptionSelected, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m63782n(EGDSTeamSegmentedControlsOptions eGDSTeamSegmentedControlsOptions, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m63781m(eGDSTeamSegmentedControlsOptions, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m63783o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m63784p(boolean z14, String str, EGDSTeamSegmentedControlsOptions eGDSTeamSegmentedControlsOptions, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241451g());
        C77035t.m241656p0(clearAndSetSemantics, z14);
        C77035t.m241664t0(clearAndSetSemantics, str);
        C77035t.m241632d0(clearAndSetSemantics, eGDSTeamSegmentedControlsOptions.getAccessibility());
        return Unit.f159932a;
    }
}
