package com.expedia.bookings.androidcommon.trips;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import hb2.C31739k2;
import it2.C35549b;
import it2.C35550b0;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rz2.C66903q;
import vj0.InterfaceC77835d;

/* compiled from: TripsFavouriteIcon.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFavouriteIcon$Content$1$1$2$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ TripsSaveItemVM $data;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isFullyVisible$delegate;
    final /* synthetic */ TripsFavouriteIcon this$0;

    public TripsFavouriteIcon$Content$1$1$2$1(TripsSaveItemVM tripsSaveItemVM, TripsFavouriteIcon tripsFavouriteIcon, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        this.$data = tripsSaveItemVM;
        this.this$0 = tripsFavouriteIcon;
        this.$isFullyVisible$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(TripsFavouriteIcon tripsFavouriteIcon, TripsViewData tripsViewData) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        tripsFavouriteIcon.handleViewData(tripsViewData);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(TripsFavouriteIcon tripsFavouriteIcon) {
        tripsFavouriteIcon.getShowLoader().invoke(Boolean.TRUE);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        String pageName;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1828034775, i14, -1, "com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsFavouriteIcon.kt:77)");
        }
        TripsSaveItemVM tripsSaveItemVM = this.$data;
        interfaceC3048a.mo12271u(168811266);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final TripsFavouriteIcon tripsFavouriteIcon = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.trips.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripsFavouriteIcon$Content$1$1$2$1.invoke$lambda$1$lambda$0(tripsFavouriteIcon, (TripsViewData) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(168815211);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
        final TripsFavouriteIcon tripsFavouriteIcon2 = this.this$0;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.trips.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripsFavouriteIcon$Content$1$1$2$1.invoke$lambda$3$lambda$2(tripsFavouriteIcon2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C31739k2.m94229R(null, tripsSaveItemVM, false, function1, null, null, (Function0) objMo12199O2, null, interfaceC3048a, TripsSaveItemVM.f151658p << 3, 181);
        if (TripsFavouriteIcon.Content$lambda$6$lambda$3(this.$isFullyVisible$delegate) && C35550b0.m106165h0(this.$data) && (pageName = this.this$0.getPageName()) != null) {
            C35549b.m106123e(pageName, (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L()));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
