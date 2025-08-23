package com.expedia.cars.components;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.selection.C2322d;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.data.details.Accessory;
import com.expedia.cars.data.details.AvailableAccessories;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ExtrasTestingTags;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC52003zu;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;

/* compiled from: ExtrasComponent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000b\u001a;\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015²\u0006\u0012\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"", "enable", "Ln0/i1;", "extrasToggleState", "Lcom/expedia/cars/data/details/AvailableAccessories;", "availableAccessories", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "action", "ExtrasComponent", "(ZLn0/i1;Lcom/expedia/cars/data/details/AvailableAccessories;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "ExtrasContent", "Lw1/a;", "state", "Lcom/expedia/cars/data/details/Accessory;", "accessory", "Lkotlin/Function0;", "onCheckChanged", "ExtrasItem", "(ZLn0/i1;Lcom/expedia/cars/data/details/Accessory;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ExtrasComponentKt {
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ExtrasComponent(final boolean r22, kotlin.InterfaceC53449i1<java.lang.Boolean> r23, @org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.AvailableAccessories r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.ExtrasComponentKt.ExtrasComponent(boolean, n0.i1, com.expedia.cars.data.details.AvailableAccessories, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtrasComponent$lambda$0(boolean z14, InterfaceC53449i1 interfaceC53449i1, AvailableAccessories availableAccessories, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ExtrasComponent(z14, interfaceC53449i1, availableAccessories, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ExtrasContent(final boolean r34, kotlin.InterfaceC53449i1<java.lang.Boolean> r35, @org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.AvailableAccessories r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.ExtrasComponentKt.ExtrasContent(boolean, n0.i1, com.expedia.cars.data.details.AvailableAccessories, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtrasContent$lambda$10$lambda$2$lambda$1(AvailableAccessories availableAccessories, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, availableAccessories.getTitle());
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    private static final InterfaceC53449i1<EnumC78664a> ExtrasContent$lambda$10$lambda$9$lambda$3(InterfaceC53449i1<InterfaceC53449i1<EnumC78664a>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtrasContent$lambda$10$lambda$9$lambda$8$lambda$7(AvailableAccessories availableAccessories, Function1 function1, Accessory accessory, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        ExtrasContent$lambda$10$lambda$9$lambda$3(interfaceC53449i12).setValue(C18448p.m46219u(ExtrasContent$lambda$10$lambda$9$lambda$3(interfaceC53449i12).getValue()));
        List<Accessory> accessories = availableAccessories.getAccessories();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(accessories, 10));
        for (Accessory accessoryCopy$default : accessories) {
            if (Intrinsics.m123810e(accessoryCopy$default.getId(), accessory.getId())) {
                accessoryCopy$default = Accessory.copy$default(accessoryCopy$default, null, null, null, null, null, null, ExtrasContent$lambda$10$lambda$9$lambda$3(interfaceC53449i12).getValue() == EnumC78664a.On ? EnumC52003zu.f207887h : EnumC52003zu.f207886g, null, 191, null);
            }
            arrayList.add(accessoryCopy$default);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Accessory) obj).getSelectionState() == EnumC52003zu.f207887h) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Accessory) it.next()).getId());
        }
        function1.invoke(new CarDetailEvents.AccessoryUpdated(arrayList3, arrayList, accessory.getToken(), ExtrasContent$lambda$10$lambda$9$lambda$3(interfaceC53449i12).getValue() == EnumC78664a.On ? EnumC52003zu.f207887h : EnumC52003zu.f207886g));
        function1.invoke(new CarDetailEvents.SendAnalytics(accessory.getAnalytics()));
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtrasContent$lambda$11(boolean z14, InterfaceC53449i1 interfaceC53449i1, AvailableAccessories availableAccessories, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ExtrasContent(z14, interfaceC53449i1, availableAccessories, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ExtrasItem(final boolean z14, @NotNull final InterfaceC53449i1<EnumC78664a> state, @NotNull final Accessory accessory, @NotNull final Function0<Unit> onCheckChanged, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(accessory, "accessory");
        Intrinsics.checkNotNullParameter(onCheckChanged, "onCheckChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2139005739);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(accessory) : interfaceC3048aMo12172C.mo12203Q(accessory) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCheckChanged) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2139005739, i15, -1, "com.expedia.cars.components.ExtrasItem (ExtrasComponent.kt:127)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            boolean z15 = state.getValue() == EnumC78664a.On;
            C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241446b());
            interfaceC3048aMo12172C.mo12271u(1861878426);
            boolean z16 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.t7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ExtrasComponentKt.ExtrasItem$lambda$13$lambda$12(onCheckChanged, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2322d.m8693b(modifierM7352o, z15, z14, c77024iM241438h, (Function1) objMo12199O), ExtrasTestingTags.EXTRAS_ITEM);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            CustomCheckBoxKt.m279953CustomCheckBoxAjpBEmI(c18518c.m48128C5(interfaceC3048aMo12172C, i16), state.getValue(), C3519q2.m15206a(companion, CarsTestingTags.CHECKBOX_COMPONENT), false, interfaceC3048aMo12172C, 384, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(accessory.getName(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            InterfaceC3070c.b bVarM12807j = companion2.m12807j();
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String price = accessory.getPrice();
            C18465v0.m46468a(price == null ? "" : price, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
            String pricePeriod = accessory.getPricePeriod();
            C18465v0.m46468a(pricePeriod == null ? "" : pricePeriod, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.u7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExtrasComponentKt.ExtrasItem$lambda$16(z14, state, accessory, onCheckChanged, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtrasItem$lambda$13$lambda$12(Function0 function0, boolean z14) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtrasItem$lambda$16(boolean z14, InterfaceC53449i1 interfaceC53449i1, Accessory accessory, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ExtrasItem(z14, interfaceC53449i1, accessory, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
