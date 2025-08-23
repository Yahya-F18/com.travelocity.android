package com.expedia.cars.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2790p;
import androidx.compose.material.C2808s;
import androidx.compose.material.InterfaceC2785o;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.cars.C13193R;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.MapFilterPill;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p607t1.C71330i;
import p658v0.C76975c;
import p723x0.C81225c;
import p813zj.UiFloatingActionButton;
import pc3.EnumC59867a;

/* compiled from: SortAndFilterLegacyPill.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aE\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "isMapsEnabled", "Lzj/ad;", "action", "isMapScreen", "Lkotlin/Function0;", "", "openSortAndFilter", "onMapsClick", "SortAndFilterLegacyPill", "(ZLzj/ad;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "lastPressedButton", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SortAndFilterLegacyPillKt {
    public static final void SortAndFilterLegacyPill(boolean z14, @NotNull final UiFloatingActionButton action, boolean z15, @NotNull final Function0<Unit> openSortAndFilter, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        boolean z16;
        int i16;
        final boolean z17;
        final boolean z18 = z15;
        final Function0<Unit> onMapsClick = function0;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(openSortAndFilter, "openSortAndFilter");
        Intrinsics.checkNotNullParameter(onMapsClick, "onMapsClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(508899460);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            z16 = z14;
        } else if ((i14 & 6) == 0) {
            z16 = z14;
            i16 = (interfaceC3048aMo12172C.mo12274v(z16) ? 4 : 2) | i14;
        } else {
            z16 = z14;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z18) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(openSortAndFilter) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onMapsClick) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z17 = z16;
        } else {
            boolean z19 = i17 != 0 ? false : z16;
            if (C3049b.m12463J()) {
                C3049b.m12472S(508899460, i16, -1, "com.expedia.cars.components.SortAndFilterLegacyPill (SortAndFilterLegacyPill.kt:56)");
            }
            interfaceC3048aMo12172C.mo12271u(788841728);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(788844165);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.le
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SortAndFilterLegacyPillKt.SortAndFilterLegacyPill$lambda$2$lambda$1();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16;
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6);
            final InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            interfaceC3048aMo12172C.mo12271u(788848914);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(interfaceC4149x);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.me
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SortAndFilterLegacyPillKt.SortAndFilterLegacyPill$lambda$8$lambda$7(interfaceC4149x, c3143y, interfaceC53449i1, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(interfaceC4149x, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "SortAndFilterLegacyPill");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i19)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            boolean z24 = z19;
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, FocusableKt.m6657c(C3144z.m13102a(C3519q2.m15206a(companion2, CarsTestingTags.component), c3143y), true, null, 2, null), 0.7f, false, 2, null);
            C2790p c2790p = C2790p.f15262a;
            C18516a c18516a = C18516a.f60310a;
            int i24 = C18516a.f60311b;
            long jM47387Z2 = c18516a.m47387Z2(interfaceC3048aMo12172C, i24);
            long jM47468c3 = c18516a.m47468c3(interfaceC3048aMo12172C, i24);
            int i25 = C2790p.f15273l;
            InterfaceC2785o interfaceC2785oM11100h = c2790p.m11100h(jM47387Z2, jM47468c3, 0L, interfaceC3048aMo12172C, i25 << 9, 4);
            BorderStroke borderStrokeM7183a = C1962k.m7183a(c18518c.m48344e0(interfaceC3048aMo12172C, i19), c18516a.m47414a3(interfaceC3048aMo12172C, i24));
            interfaceC3048aMo12172C.mo12271u(212399795);
            boolean zMo12268t2 = ((i18 & 7168) == 2048) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.cars.components.ne
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SortAndFilterLegacyPillKt.SortAndFilterLegacyPill$lambda$13$lambda$10$lambda$9(openSortAndFilter, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2808s.m11167a((Function0) objMo12199O4, modifierM7538e, false, null, null, null, borderStrokeM7183a, interfaceC2785oM11100h, null, C76975c.m241308e(-974325800, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.SortAndFilterLegacyPillKt$SortAndFilterLegacyPill$2$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC2035o1, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0097  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(androidx.compose.foundation.layout.InterfaceC2035o1 r26, androidx.compose.runtime.InterfaceC3048a r27, int r28) {
                    /*
                        Method dump skipped, instructions count: 306
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.SortAndFilterLegacyPillKt$SortAndFilterLegacyPill$2$2.invoke(androidx.compose.foundation.layout.o1, androidx.compose.runtime.a, int):void");
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 805306368, 316);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(212405329);
            if (z24) {
                Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(companion2, CarsTestingTags.component), 0.3f, false, 2, null);
                InterfaceC2785o interfaceC2785oM11100h2 = c2790p.m11100h(c18516a.m47387Z2(interfaceC3048aMo12172C, i24), c18516a.m47468c3(interfaceC3048aMo12172C, i24), 0L, interfaceC3048aMo12172C, i25 << 9, 4);
                BorderStroke borderStrokeM7183a2 = C1962k.m7183a(c18518c.m48344e0(interfaceC3048aMo12172C, i19), c18516a.m47414a3(interfaceC3048aMo12172C, i24));
                interfaceC3048aMo12172C.mo12271u(212423539);
                boolean z25 = (i18 & 57344) == 16384;
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (z25 || objMo12199O5 == companion.m12453a()) {
                    onMapsClick = function0;
                    objMo12199O5 = new Function0() { // from class: com.expedia.cars.components.oe
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SortAndFilterLegacyPillKt.SortAndFilterLegacyPill$lambda$13$lambda$12$lambda$11(onMapsClick);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                } else {
                    onMapsClick = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                z18 = z15;
                C2808s.m11167a((Function0) objMo12199O5, modifierM7538e2, false, null, null, null, borderStrokeM7183a2, interfaceC2785oM11100h2, null, C76975c.m241308e(-1997055821, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.SortAndFilterLegacyPillKt$SortAndFilterLegacyPill$2$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC2035o1, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a2, int i26) {
                        Intrinsics.checkNotNullParameter(Button, "$this$Button");
                        if ((i26 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1997055821, i26, -1, "com.expedia.cars.components.SortAndFilterLegacyPill.<anonymous>.<anonymous> (SortAndFilterLegacyPill.kt:148)");
                        }
                        int localResId = ResourceExtensionsKt.toLocalResId(z18 ? MapFilterPill.ICON_MENU : "icon__map", null, C18515R.drawable.icon__map, interfaceC3048a2, 0, 1);
                        EnumC59867a enumC59867a = EnumC59867a.f237976g;
                        C18516a c18516a2 = C18516a.f60310a;
                        int i27 = C18516a.f60311b;
                        C18470y.m46503d(localResId, enumC59867a, null, null, c18516a2.m47441b3(interfaceC3048a2, i27), interfaceC3048a2, 48, 12);
                        C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48516z4(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                        C2711a4.m10603b(C71330i.m223057b(C13193R.string.car_map_button_map, interfaceC3048a2, 0), null, c18516a2.m47468c3(interfaceC3048a2, i27), 0L, null, null, null, 0L, null, null, 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, null, interfaceC3048a2, 0, 3120, 120826);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 805306368, 316);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                z18 = z15;
                onMapsClick = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z17 = z24;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.pe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortAndFilterLegacyPillKt.SortAndFilterLegacyPill$lambda$14(z17, action, z18, openSortAndFilter, onMapsClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterLegacyPill$lambda$13$lambda$10$lambda$9(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        function0.invoke();
        interfaceC53449i1.setValue(CarsTestingTags.component);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterLegacyPill$lambda$13$lambda$12$lambda$11(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterLegacyPill$lambda$14(boolean z14, UiFloatingActionButton uiFloatingActionButton, boolean z15, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        SortAndFilterLegacyPill(z14, uiFloatingActionButton, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 SortAndFilterLegacyPill$lambda$2$lambda$1() {
        return C53513x2.m167685f("", null, 2, null);
    }

    private static final String SortAndFilterLegacyPill$lambda$3(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 SortAndFilterLegacyPill$lambda$8$lambda$7(final InterfaceC4149x interfaceC4149x, final C3143y c3143y, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: com.expedia.cars.components.qe
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                SortAndFilterLegacyPillKt.SortAndFilterLegacyPill$lambda$8$lambda$7$lambda$5(c3143y, interfaceC53449i1, interfaceC4149x2, aVar);
            }
        };
        interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
        return new InterfaceC53418c0() { // from class: com.expedia.cars.components.SortAndFilterLegacyPillKt$SortAndFilterLegacyPill$lambda$8$lambda$7$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                interfaceC4149x.getLifecycle().mo18746d(interfaceC4139u);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SortAndFilterLegacyPill$lambda$8$lambda$7$lambda$5(C3143y c3143y, InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_RESUME && Intrinsics.m123810e(SortAndFilterLegacyPill$lambda$3(interfaceC53449i1), CarsTestingTags.component)) {
            c3143y.m13095g();
            interfaceC53449i1.setValue("");
        }
    }
}
