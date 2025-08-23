package com.expedia.packages.udp.interaction;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.udp.interaction.PackageInteraction;
import com.expedia.packages.udp.interaction.PackagesSaveItemKt;
import hb2.C31739k2;
import it2.C35549b;
import it2.C35550b0;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mt0;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import rz2.C66903q;
import s30.TripsCoachmark;
import s30.TripsSaveItem;
import vj0.InterfaceC77835d;

/* compiled from: PackagesSaveItem.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011*\n\u0010\u0013\"\u00020\u00122\u00020\u0012*\n\u0010\u0015\"\u00020\u00142\u00020\u0014¨\u0006\u0018²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ls30/zj;", "tripsSaveItem", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/expedia/packages/udp/interaction/PackageInteraction;", "", "interaction", "PackagesTripSaveItem", "(Ls30/zj;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/layout/w;", "coordinates", "Ls30/w4;", "coachMark", "Lkb2/s1;", "data", "handlePositioned", "(Landroidx/compose/ui/layout/w;Ls30/w4;Lkb2/s1;)V", "Lcom/expedia/packages/udp/interaction/PackageInteraction$SaveTripItemResponse;", "SaveTripItemResponse", "Lcom/expedia/packages/udp/interaction/PackageInteraction$SaveTripItemLoadingState;", "SaveTripItemLoadingState", "", "isFullyVisible", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSaveItemKt {
    public static final void PackagesTripSaveItem(@NotNull final TripsSaveItem tripsSaveItem, @NotNull final Modifier modifier, @NotNull final Function1<? super PackageInteraction, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1661010240);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsSaveItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1661010240, i15, -1, "com.expedia.packages.udp.interaction.PackagesTripSaveItem (PackagesSaveItem.kt:34)");
            }
            final InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3M116916t = C39129y1.m116916t(tripsSaveItem, mt0.f195971m, interfaceC3048aMo12172C, (i15 & 14) | 48);
            Object objPackagesTripSaveItem$lambda$0 = PackagesTripSaveItem$lambda$0(interfaceC53426d3M116916t);
            interfaceC3048aMo12172C.mo12271u(-1337283091);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(objPackagesTripSaveItem$lambda$0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1337280083);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M116916t) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: q83.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesSaveItemKt.PackagesTripSaveItem$lambda$6$lambda$5(interfaceC53426d3M116916t, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifier, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14150a);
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
            TripsSaveItemVM tripsSaveItemVMPackagesTripSaveItem$lambda$0 = PackagesTripSaveItem$lambda$0(interfaceC53426d3M116916t);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "Packages Favourite " + PackagesTripSaveItem$lambda$0(interfaceC53426d3M116916t).getItemId());
            interfaceC3048aMo12172C.mo12271u(-1755585682);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: q83.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesSaveItemKt.PackagesTripSaveItem$lambda$11$lambda$8$lambda$7(interaction, (TripsViewData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1755589349);
            boolean z15 = i16 == 256;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: q83.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesSaveItemKt.PackagesTripSaveItem$lambda$11$lambda$10$lambda$9(interaction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C31739k2.m94229R(modifierM15206a, tripsSaveItemVMPackagesTripSaveItem$lambda$0, false, function1, null, null, (Function0) objMo12199O4, null, interfaceC3048aMo12172C, TripsSaveItemVM.f151658p << 3, 180);
            interfaceC3048aMo12172C.mo12271u(-1755579645);
            if (PackagesTripSaveItem$lambda$2(interfaceC53449i1) && C35550b0.m106165h0(PackagesTripSaveItem$lambda$0(interfaceC53426d3M116916t))) {
                C35549b.m106123e("PACKAGES_UDP", (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L()));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: q83.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesSaveItemKt.PackagesTripSaveItem$lambda$12(tripsSaveItem, modifier, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TripsSaveItemVM PackagesTripSaveItem$lambda$0(InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesTripSaveItem$lambda$11$lambda$10$lambda$9(Function1 function1) {
        function1.invoke(new PackageInteraction.SaveTripItemLoadingState(true));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesTripSaveItem$lambda$11$lambda$8$lambda$7(Function1 function1, TripsViewData tripsViewData) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        function1.invoke(new PackageInteraction.SaveTripItemLoadingState(false));
        function1.invoke(new PackageInteraction.SaveTripItemResponse(tripsViewData));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesTripSaveItem$lambda$12(TripsSaveItem tripsSaveItem, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackagesTripSaveItem(tripsSaveItem, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final boolean PackagesTripSaveItem$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void PackagesTripSaveItem$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesTripSaveItem$lambda$6$lambda$5(InterfaceC53426d3 interfaceC53426d3, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        TripsCoachmark coachMark = PackagesTripSaveItem$lambda$0(interfaceC53426d3).getCoachMark();
        if (coachMark != null) {
            handlePositioned(coordinates, coachMark, PackagesTripSaveItem$lambda$0(interfaceC53426d3));
            PackagesTripSaveItem$lambda$3(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    private static final void handlePositioned(InterfaceC3348w interfaceC3348w, TripsCoachmark tripsCoachmark, TripsSaveItemVM tripsSaveItemVM) {
        C35550b0.m106163g0("PACKAGES_UDP", C21061g.m61896m(C3350x.m14162g(interfaceC3348w)), C21061g.m61897n(C3350x.m14162g(interfaceC3348w)), C21061g.m61896m(C3350x.m14162g(interfaceC3348w)), C21061g.m61897n(C3350x.m14161f(interfaceC3348w)), interfaceC3348w.mo14052b(), tripsCoachmark, tripsSaveItemVM);
    }
}
