package com.expedia.packages.psr.sortAndFilter.compose;

import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2790p;
import androidx.compose.material.C2808s;
import androidx.compose.material.InterfaceC2785o;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.packages.C16389R;
import com.expedia.packages.psr.sortAndFilter.compose.UiFloatingActionButtonKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FontWeight;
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
import org.jetbrains.annotations.NotNull;
import p396l2.C42774w;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.UiFloatingActionButton;
import pc3.EnumC59867a;
import qr1.C62963h;

/* compiled from: UiFloatingActionButton.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a=\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lzj/ad;", "action", "", "isMap", "Lkotlin/Function0;", "", "openSortAndFilter", "onMapsClick", "MapsAndFiltersPill", "(Lzj/ad;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "MapOnlyPill", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "isSinglePill", "onClick", "", "contentDesc", "MapsListToggle", "(ZZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "button", "SortAndFilterBadgeButton", "(Lzj/ad;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class UiFloatingActionButtonKt {

    /* compiled from: UiFloatingActionButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.sortAndFilter.compose.UiFloatingActionButtonKt$MapsListToggle$2 */
    public static final class C168162 implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $contentDesc;
        final /* synthetic */ boolean $isMap;

        public C168162(boolean z14, String str) {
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
                C3049b.m12472S(536928230, i14, -1, "com.expedia.packages.psr.sortAndFilter.compose.MapsListToggle.<anonymous> (UiFloatingActionButton.kt:115)");
            }
            Integer numM195972m = C62963h.m195972m(this.$isMap ? "icon__map" : "icon__view_list", null, interfaceC3048a, 0, 1);
            int iIntValue = numM195972m != null ? numM195972m.intValue() : 0;
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            C18470y.m46503d(iIntValue, enumC59867a, null, null, c18516a.m47865r2(interfaceC3048a, i15), interfaceC3048a, 48, 12);
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7587v(companion, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0)), interfaceC3048a, 0);
            String strM223057b = C71330i.m223057b(this.$isMap ? C16389R.string.packages_map_button_map : C16389R.string.packages_map_button_list, interfaceC3048a, 0);
            long jM47891s2 = c18516a.m47891s2(interfaceC3048a, i15);
            FontWeight fontWeightM31077c = FontWeight.INSTANCE.m31077c();
            long jM134876f = C42774w.m134876f(14);
            interfaceC3048a.mo12271u(1157572868);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$contentDesc);
            final String str = this.$contentDesc;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.psr.sortAndFilter.compose.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UiFloatingActionButtonKt.C168162.invoke$lambda$1$lambda$0(str, (InterfaceC77038w) obj);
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

    public static final void MapOnlyPill(boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1431818165);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(244289489);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.packages.psr.sortAndFilter.compose.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.f159932a;
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1431818165, i16, -1, "com.expedia.packages.psr.sortAndFilter.compose.MapOnlyPill (UiFloatingActionButton.kt:77)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7555a(Modifier.INSTANCE, EnumC2048t0.Min), "PSRMapOnlyComponent");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strM223057b = C71330i.m223057b(z14 ? C10001R.string.show_map : C10001R.string.show_list, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-658610465);
            boolean z16 = (i16 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.packages.psr.sortAndFilter.compose.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UiFloatingActionButtonKt.MapOnlyPill$lambda$12$lambda$11$lambda$10(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            z15 = z14;
            MapsListToggle(z15, true, (Function0) objMo12199O2, strM223057b, interfaceC3048aMo12172C, (i16 & 14) | 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.sortAndFilter.compose.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UiFloatingActionButtonKt.MapOnlyPill$lambda$13(z15, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapOnlyPill$lambda$12$lambda$11$lambda$10(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapOnlyPill$lambda$13(boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MapOnlyPill(z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MapsAndFiltersPill(@org.jetbrains.annotations.NotNull final p813zj.UiFloatingActionButton r17, final boolean r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.sortAndFilter.compose.UiFloatingActionButtonKt.MapsAndFiltersPill(zj.ad, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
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
    public static final Unit MapsAndFiltersPill$lambda$7(UiFloatingActionButton uiFloatingActionButton, boolean z14, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MapsAndFiltersPill(uiFloatingActionButton, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MapsListToggle(final boolean r21, final boolean r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, java.lang.String r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.sortAndFilter.compose.UiFloatingActionButtonKt.MapsListToggle(boolean, boolean, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapsListToggle$lambda$15$lambda$14(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapsListToggle$lambda$16(boolean z14, boolean z15, Function0 function0, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MapsListToggle(z14, z15, function0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void SortAndFilterBadgeButton(@NotNull final UiFloatingActionButton button, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47433am;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-190435632);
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
                C3049b.m12472S(-190435632, i15, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterBadgeButton (UiFloatingActionButton.kt:134)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(C3519q2.m15206a(Modifier.INSTANCE, "SortAndFilterFloatingPill"), null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(2045933029);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(button);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.psr.sortAndFilter.compose.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UiFloatingActionButtonKt.SortAndFilterBadgeButton$lambda$18$lambda$17(button, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7563G, false, (Function1) objMo12199O, 1, null);
            boolean z14 = !button.getDisabled();
            RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(0.0f, C71327f.m223050a(C18515R.dimen.button__floating__corner_radius, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.button__floating__corner_radius, interfaceC3048aMo12172C, 0), 0.0f, 9, null);
            int i16 = i15;
            C2790p c2790p = C2790p.f15262a;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(2045948224);
                jM47433am = C18516a.f60310a.m47651j(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2045949474);
                jM47433am = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            InterfaceC2785o interfaceC2785oM11100h = c2790p.m11100h(jM47433am, C18516a.f60310a.m47813p2(interfaceC3048aMo12172C, C18516a.f60311b), 0L, interfaceC3048aMo12172C, C2790p.f15273l << 9, 4);
            interfaceC3048aMo12172C.mo12271u(2045999523);
            boolean z15 = (i16 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.packages.psr.sortAndFilter.compose.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UiFloatingActionButtonKt.SortAndFilterBadgeButton$lambda$20$lambda$19(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2808s.m11167a((Function0) objMo12199O2, modifierM241498f, z14, null, null, roundedCornerShapeM8722f, null, interfaceC2785oM11100h, null, C76975c.m241308e(1202188512, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.sortAndFilter.compose.UiFloatingActionButtonKt.SortAndFilterBadgeButton.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a3, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC2035o1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x009b  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(androidx.compose.foundation.layout.InterfaceC2035o1 r26, androidx.compose.runtime.InterfaceC3048a r27, int r28) throws android.content.res.Resources.NotFoundException {
                    /*
                        Method dump skipped, instructions count: 302
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.sortAndFilter.compose.UiFloatingActionButtonKt.C168173.invoke(androidx.compose.foundation.layout.o1, androidx.compose.runtime.a, int):void");
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 805306368, 344);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.sortAndFilter.compose.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UiFloatingActionButtonKt.SortAndFilterBadgeButton$lambda$21(button, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterBadgeButton$lambda$18$lambda$17(UiFloatingActionButton uiFloatingActionButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = uiFloatingActionButton.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterBadgeButton$lambda$20$lambda$19(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterBadgeButton$lambda$21(UiFloatingActionButton uiFloatingActionButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SortAndFilterBadgeButton(uiFloatingActionButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
