package com.expedia.bookings.androidcommon.trips;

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
import hz2.C33416e;
import it2.C35550b0;
import kb2.TripsSaveItemVM;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21061g;
import p658v0.C76975c;
import s30.TripsCoachmark;

/* compiled from: TripsFavouriteIcon.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFavouriteIcon$Content$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ TripsSaveItemVM $data;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isFullyVisible$delegate;
    final /* synthetic */ TripsFavouriteIcon this$0;

    public TripsFavouriteIcon$Content$1$1(TripsSaveItemVM tripsSaveItemVM, TripsFavouriteIcon tripsFavouriteIcon, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        this.$data = tripsSaveItemVM;
        this.this$0 = tripsFavouriteIcon;
        this.$isFullyVisible$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(TripsSaveItemVM tripsSaveItemVM, TripsFavouriteIcon tripsFavouriteIcon, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        String pageName;
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        TripsCoachmark coachMark = tripsSaveItemVM.getCoachMark();
        if (coachMark != null && (pageName = tripsFavouriteIcon.getPageName()) != null) {
            C35550b0.m106163g0(pageName, C21061g.m61896m(C3350x.m14162g(coordinates)), C21061g.m61897n(C3350x.m14162g(coordinates)), C21061g.m61896m(C3350x.m14161f(coordinates)) == 0.0f ? C21061g.m61896m(C3350x.m14162g(coordinates)) : C21061g.m61896m(C3350x.m14161f(coordinates)), C21061g.m61897n(C3350x.m14161f(coordinates)) == 0.0f ? C21061g.m61897n(C3350x.m14162g(coordinates)) : C21061g.m61897n(C3350x.m14161f(coordinates)), coordinates.mo14052b(), coachMark, tripsSaveItemVM);
            if (Intrinsics.m123810e(tripsFavouriteIcon.getPageName(), "LODGING_PDP")) {
                TripsFavouriteIcon.Content$lambda$6$lambda$4(interfaceC53449i1, tripsFavouriteIcon.checkIfFullyVisible(coordinates));
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1606886457, i14, -1, "com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon.Content.<anonymous>.<anonymous> (TripsFavouriteIcon.kt:48)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsFavouriteIcon");
        interfaceC3048a.mo12271u(377616510);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$data) | interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$isFullyVisible$delegate);
        final TripsSaveItemVM tripsSaveItemVM = this.$data;
        final TripsFavouriteIcon tripsFavouriteIcon = this.this$0;
        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isFullyVisible$delegate;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.trips.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripsFavouriteIcon$Content$1$1.invoke$lambda$3$lambda$2(tripsSaveItemVM, tripsFavouriteIcon, interfaceC53449i1, (InterfaceC3348w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O);
        TripsSaveItemVM tripsSaveItemVM2 = this.$data;
        TripsFavouriteIcon tripsFavouriteIcon2 = this.this$0;
        InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$isFullyVisible$delegate;
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14150a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2024l c2024l = C2024l.f10204a;
        C33416e.f126056a.m99020b(C76975c.m241308e(-1828034775, true, new TripsFavouriteIcon$Content$1$1$2$1(tripsSaveItemVM2, tripsFavouriteIcon2, interfaceC53449i12), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
