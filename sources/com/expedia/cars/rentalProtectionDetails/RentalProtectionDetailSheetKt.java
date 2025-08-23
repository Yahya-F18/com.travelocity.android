package com.expedia.cars.rentalProtectionDetails;

import android.view.View;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.cars.C13193R;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import tl.RentalProtectionCard;
import za3.C87006f;

/* compiled from: RentalProtectionDetailSheet.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ltl/u9$d;", "dialog", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "action", "RentalProtectionDetailSheet", "(Ltl/u9$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltl/u9$b;", "dialogContent", "DialogContent", "(Ltl/u9$b;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RentalProtectionDetailSheetKt {
    public static final void DialogContent(@NotNull final RentalProtectionCard.Content dialogContent, InterfaceC3048a interfaceC3048a, final int i14) {
        Icon icon;
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1063367932);
        int i15 = (i14 & 6) == 0 ? ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(dialogContent) : interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1063367932, i15, -1, "com.expedia.cars.rentalProtectionDetails.DialogContent (RentalProtectionDetailSheet.kt:68)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-443988755);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.rentalProtectionDetails.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RentalProtectionDetailSheetKt.DialogContent$lambda$6$lambda$5((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = 0;
            boolean z14 = true;
            C18465v0.m46468a(dialogContent.getTitle(), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), FocusableKt.m6657c(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            for (RentalProtectionCard.Description description : dialogContent.m230447a()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-443978974);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.rentalProtectionDetails.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RentalProtectionDetailSheetKt.DialogContent$lambda$8$lambda$7((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(companion, z14, (Function1) objMo12199O2);
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7352o2 = C1998d1.m7352o(modifierM241497e, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, i16);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, i16);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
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
                RentalProtectionCard.Icon1 icon2 = description.getIcon();
                String id4 = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getId();
                interfaceC3048aMo12172C.mo12271u(1510645866);
                if (id4 != null) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18470y.m46500a(ResourceExtensionsKt.toLocalResId("icon__" + id4, null, C18515R.drawable.icon__image, interfaceC3048a2, 0, 1), EnumC59867a.f237976g, C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 11, null), null, Integer.valueOf(C18515R.color.fill_default), interfaceC3048a2, 48, 8);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(description.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C.mo12244l();
                i16 = 0;
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.rentalProtectionDetails.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RentalProtectionDetailSheetKt.DialogContent$lambda$11(dialogContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogContent$lambda$11(RentalProtectionCard.Content content, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DialogContent(content, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogContent$lambda$6$lambda$5(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogContent$lambda$8$lambda$7(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    public static final void RentalProtectionDetailSheet(@NotNull final RentalProtectionCard.Dialog dialog, @NotNull final Function1<? super CarDetailEvents, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(256969698);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(dialog) : interfaceC3048aMo12172C.mo12203Q(dialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(256969698, i15, -1, "com.expedia.cars.rentalProtectionDetails.RentalProtectionDetailSheet (RentalProtectionDetailSheet.kt:32)");
            }
            String strM223057b = C71330i.m223057b(C13193R.string.car_rental_protection_details_live_announcement, interfaceC3048aMo12172C, 0);
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            view.setAccessibilityLiveRegion(1);
            view.announceForAccessibility(strM223057b);
            String title = dialog.getTitle();
            String strM223057b2 = C71330i.m223057b(C10001R.string.close_dialog, interfaceC3048aMo12172C, 0);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(-99766812);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.rentalProtectionDetails.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RentalProtectionDetailSheetKt.RentalProtectionDetailSheet$lambda$1$lambda$0(action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e(title, (Function0) objMo12199O, strM223057b2, enumC54971t, null, null, false, C76975c.m241308e(1800236059, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.rentalProtectionDetails.RentalProtectionDetailSheetKt.RentalProtectionDetailSheet.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1800236059, i17, -1, "com.expedia.cars.rentalProtectionDetails.RentalProtectionDetailSheet.<anonymous> (RentalProtectionDetailSheet.kt:48)");
                    }
                    Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b));
                    RentalProtectionCard.Dialog dialog2 = dialog;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    interfaceC3048a2.mo12271u(-1784123181);
                    Iterator<String> it = dialog2.m230452b().iterator();
                    while (it.hasNext()) {
                        C18465v0.m46468a(it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12271u(-1784117908);
                    Iterator<RentalProtectionCard.Content> it4 = dialog2.m230451a().iterator();
                    while (it4.hasNext()) {
                        RentalProtectionDetailSheetKt.DialogContent(it4.next(), interfaceC3048a2, RentalProtectionCard.Content.f295347c);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 48, null);
            boolean z15 = false;
            EnumC54971t enumC54971t2 = EnumC54971t.f217475e;
            interfaceC3048aMo12172C.mo12271u(-99745924);
            if (i16 == 32) {
                z15 = true;
            }
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.rentalProtectionDetails.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RentalProtectionDetailSheetKt.RentalProtectionDetailSheet$lambda$3$lambda$2(action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(null, enumC54971t2, (Function0) objMo12199O2, eVar, true, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 221232, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.rentalProtectionDetails.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RentalProtectionDetailSheetKt.RentalProtectionDetailSheet$lambda$4(dialog, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalProtectionDetailSheet$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(new CarDetailEvents.ShowRentalProtectionInfo(false, null, 2, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalProtectionDetailSheet$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(new CarDetailEvents.ShowRentalProtectionInfo(false, null, 2, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalProtectionDetailSheet$lambda$4(RentalProtectionCard.Dialog dialog, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RentalProtectionDetailSheet(dialog, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
