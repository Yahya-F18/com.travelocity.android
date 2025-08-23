package com.expedia.cars.components;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2790p;
import androidx.compose.material.C2808s;
import androidx.compose.material.InterfaceC2785o;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.C13193R;
import com.expedia.cars.components.UiFloatingActionButtonKt;
import com.expedia.cars.utils.MapFilterPill;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42774w;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.UiFloatingActionButton;
import pc3.EnumC59867a;
import tl.CarMap;

/* compiled from: UiFloatingActionButton.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aK\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lzj/ad;", "action", "", "isMap", "Lkotlin/Function0;", "", "openSortAndFilter", "onMapsClick", "Ltl/n1$d;", "mapButton", "MapsAndFiltersPill", "(Lzj/ad;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ltl/n1$d;Landroidx/compose/runtime/a;II)V", "button", "onClick", "", "contentDesc", "MapsListToggle", "(ZLzj/ad;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "SortAndFilterBadgeButton", "(Lzj/ad;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UiFloatingActionButtonKt {

    /* compiled from: UiFloatingActionButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.UiFloatingActionButtonKt$MapsListToggle$2 */
    public static final class C132452 implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $contentDesc;
        final /* synthetic */ boolean $isMap;

        public C132452(boolean z14, String str) {
            this.$isMap = z14;
            this.$contentDesc = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (str == null) {
                str = "";
            }
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1199713886, i14, -1, "com.expedia.cars.components.MapsListToggle.<anonymous> (UiFloatingActionButton.kt:87)");
            }
            Integer localResId = ResourceExtensionsKt.toLocalResId(this.$isMap ? "icon__map" : MapFilterPill.ICON_MENU, null, interfaceC3048a, 0, 1);
            int iIntValue = localResId != null ? localResId.intValue() : 0;
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            C18470y.m46503d(iIntValue, enumC59867a, null, null, c18516a.m47865r2(interfaceC3048a, i15), interfaceC3048a, 48, 12);
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7587v(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            String strM223057b = C71330i.m223057b(this.$isMap ? C13193R.string.car_map_button_map : C13193R.string.car_map_button_list, interfaceC3048a, 0);
            long jM47891s2 = c18516a.m47891s2(interfaceC3048a, i15);
            FontWeight fontWeightM31077c = FontWeight.INSTANCE.m31077c();
            long jM134876f = C42774w.m134876f(14);
            interfaceC3048a.mo12271u(869821186);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$contentDesc);
            final String str = this.$contentDesc;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.vf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UiFloatingActionButtonKt.C132452.invoke$lambda$1$lambda$0(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2711a4.m10603b(strM223057b, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), jM47891s2, jM134876f, null, fontWeightM31077c, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a, 199680, 0, 131024);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MapsAndFiltersPill(@org.jetbrains.annotations.NotNull final p813zj.UiFloatingActionButton r18, boolean r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, tl.CarMap.MapButton r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.UiFloatingActionButtonKt.MapsAndFiltersPill(zj.ad, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, tl.n1$d, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapsAndFiltersPill$lambda$6$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapsAndFiltersPill$lambda$6$lambda$5$lambda$4(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapsAndFiltersPill$lambda$7(UiFloatingActionButton uiFloatingActionButton, boolean z14, Function0 function0, Function0 function02, CarMap.MapButton mapButton, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MapsAndFiltersPill(uiFloatingActionButton, z14, function0, function02, mapButton, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MapsListToggle(boolean r24, @org.jetbrains.annotations.NotNull final p813zj.UiFloatingActionButton r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, java.lang.String r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.UiFloatingActionButtonKt.MapsListToggle(boolean, zj.ad, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapsListToggle$lambda$10(boolean z14, UiFloatingActionButton uiFloatingActionButton, Function0 function0, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MapsListToggle(z14, uiFloatingActionButton, function0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapsListToggle$lambda$9$lambda$8(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    public static final void SortAndFilterBadgeButton(@NotNull final UiFloatingActionButton button, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(702984732);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(button) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(702984732, i15, -1, "com.expedia.cars.components.SortAndFilterBadgeButton (UiFloatingActionButton.kt:106)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(C3519q2.m15206a(Modifier.INSTANCE, "SortAndFilterFloatingPill"), null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(-868374685);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(button);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.mf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UiFloatingActionButtonKt.SortAndFilterBadgeButton$lambda$12$lambda$11(button, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7563G, false, (Function1) objMo12199O, 1, null);
            boolean z14 = !button.getDisabled();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(0.0f, c18518c.m48250S(interfaceC3048aMo12172C, i16), c18518c.m48250S(interfaceC3048aMo12172C, i16), 0.0f, 9, null);
            int i17 = i15;
            C2790p c2790p = C2790p.f15262a;
            C18516a c18516a = C18516a.f60310a;
            int i18 = C18516a.f60311b;
            InterfaceC2785o interfaceC2785oM11100h = c2790p.m11100h(c18516a.m47839q2(interfaceC3048aMo12172C, i18), c18516a.m47891s2(interfaceC3048aMo12172C, i18), 0L, interfaceC3048aMo12172C, C2790p.f15273l << 9, 4);
            interfaceC3048aMo12172C.mo12271u(-868320159);
            boolean z15 = (i17 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.nf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UiFloatingActionButtonKt.SortAndFilterBadgeButton$lambda$14$lambda$13(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2808s.m11167a((Function0) objMo12199O2, modifierM241498f, z14, null, null, roundedCornerShapeM8722f, null, interfaceC2785oM11100h, null, C76975c.m241308e(1275628044, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.UiFloatingActionButtonKt.SortAndFilterBadgeButton.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2035o1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0097  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(androidx.compose.foundation.layout.InterfaceC2035o1 r26, androidx.compose.runtime.InterfaceC3048a r27, int r28) {
                    /*
                        Method dump skipped, instructions count: 282
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.UiFloatingActionButtonKt.C132463.invoke(androidx.compose.foundation.layout.o1, androidx.compose.runtime.a, int):void");
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 805306368, 344);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.of
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UiFloatingActionButtonKt.SortAndFilterBadgeButton$lambda$15(button, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterBadgeButton$lambda$12$lambda$11(UiFloatingActionButton uiFloatingActionButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = uiFloatingActionButton.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterBadgeButton$lambda$14$lambda$13(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterBadgeButton$lambda$15(UiFloatingActionButton uiFloatingActionButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SortAndFilterBadgeButton(uiFloatingActionButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
