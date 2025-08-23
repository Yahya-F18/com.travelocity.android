package pv2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n10.EgdsSearchFormLocationField;
import pv2.C61188r;
import qr1.C62963h;
import qv2.EnumC63246c;
import qv2.InterfaceC63244a;
import qv2.RideShareLocationSelector;
import rv2.C66084a;
import sb3.EnumC68191p;
import sb3.IconData;
import v80.TripsUITripItemRideShareSummaryResponse;

/* compiled from: RideShareSummaryLocationSelector.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aM\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/r0$b;", "locationSelectorGroup", "Lqv2/d;", "pickUpSelector", "dropOffSelector", "Lkotlin/Function0;", "", "onSwapperClick", "Lkotlin/Function1;", "Lqv2/c;", "onInputClick", "e", "(Lv80/r0$b;Lqv2/d;Lqv2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lsb3/s;", "m", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)Lsb3/s;", "Lqv2/a;", "displayValue", "", "l", "(Lqv2/a;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pv2.r */
/* loaded from: classes2.dex */
public final class C61188r {

    /* compiled from: RideShareSummaryLocationSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pv2.r$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup f243383d;

        /* renamed from: e */
        public final /* synthetic */ RideShareLocationSelector f243384e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC63246c, Unit> f243385f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup locationSelectorGroup, RideShareLocationSelector rideShareLocationSelector, Function1<? super EnumC63246c, Unit> function1) {
            this.f243383d = locationSelectorGroup;
            this.f243384e = rideShareLocationSelector;
            this.f243385f = function1;
        }

        /* renamed from: h */
        public static final Unit m191149h(Function1 function1) {
            function1.invoke(EnumC63246c.f252237d);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m191150g(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1899971602, i14, -1, "com.eg.shareduicomponents.trips.rideshare.summary.RideShareSummaryLocationSelectors.<anonymous>.<anonymous> (RideShareSummaryLocationSelector.kt:35)");
            }
            EgdsSearchFormLocationField egdsSearchFormLocationFieldM207305d = C66084a.m207305d(this.f243383d);
            RideShareLocationSelector rideShareLocationSelector = this.f243384e;
            final Function1<EnumC63246c, Unit> function1 = this.f243385f;
            String label = egdsSearchFormLocationFieldM207305d.getLabel();
            if (label == null) {
                label = "";
            }
            String strM191146l = C61188r.m191146l(rideShareLocationSelector.getDisplayValue(), interfaceC3048a, 0);
            String str = label;
            String placeholder = egdsSearchFormLocationFieldM207305d.getPlaceholder();
            EgdsSearchFormLocationField.LeftIcon leftIcon = egdsSearchFormLocationFieldM207305d.getLeftIcon();
            Icon icon = leftIcon != null ? leftIcon.getIcon() : null;
            interfaceC3048a.mo12271u(-199290593);
            IconData iconDataM191147m = icon != null ? C61188r.m191147m(icon, interfaceC3048a, 0) : null;
            interfaceC3048a.mo12262r();
            EnumC68191p enumC68191p = EnumC68191p.f272825m;
            interfaceC3048a.mo12271u(-528241864);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pv2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61188r.a.m191149h(function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C75356c.m236281d(str, null, enumC68191p, strM191146l, placeholder, null, null, iconDataM191147m, null, false, false, false, 0, null, null, null, (Function0) objMo12199O, null, interfaceC3048a, (IconData.f272847d << 21) | 384, 0, 196450);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m191150g(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RideShareSummaryLocationSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pv2.r$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup f243386d;

        /* renamed from: e */
        public final /* synthetic */ RideShareLocationSelector f243387e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC63246c, Unit> f243388f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup locationSelectorGroup, RideShareLocationSelector rideShareLocationSelector, Function1<? super EnumC63246c, Unit> function1) {
            this.f243386d = locationSelectorGroup;
            this.f243387e = rideShareLocationSelector;
            this.f243388f = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m191152h(Function1 function1) {
            function1.invoke(EnumC63246c.f252238e);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m191153g(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(260584943, i14, -1, "com.eg.shareduicomponents.trips.rideshare.summary.RideShareSummaryLocationSelectors.<anonymous>.<anonymous> (RideShareSummaryLocationSelector.kt:48)");
            }
            EgdsSearchFormLocationField egdsSearchFormLocationFieldM207304c = C66084a.m207304c(this.f243386d);
            RideShareLocationSelector rideShareLocationSelector = this.f243387e;
            final Function1<EnumC63246c, Unit> function1 = this.f243388f;
            String label = egdsSearchFormLocationFieldM207304c.getLabel();
            if (label == null) {
                label = "";
            }
            String strM191146l = C61188r.m191146l(rideShareLocationSelector.getDisplayValue(), interfaceC3048a, 0);
            String str = label;
            String placeholder = egdsSearchFormLocationFieldM207304c.getPlaceholder();
            EgdsSearchFormLocationField.LeftIcon leftIcon = egdsSearchFormLocationFieldM207304c.getLeftIcon();
            Icon icon = leftIcon != null ? leftIcon.getIcon() : null;
            interfaceC3048a.mo12271u(-199272193);
            IconData iconDataM191147m = icon != null ? C61188r.m191147m(icon, interfaceC3048a, 0) : null;
            interfaceC3048a.mo12262r();
            EnumC68191p enumC68191p = EnumC68191p.f272825m;
            interfaceC3048a.mo12271u(-528223462);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pv2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61188r.b.m191152h(function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C75356c.m236281d(str, null, enumC68191p, strM191146l, placeholder, null, null, iconDataM191147m, null, false, false, false, 0, null, null, null, (Function0) objMo12199O, null, interfaceC3048a, (IconData.f272847d << 21) | 384, 0, 196450);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m191153g(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191139e(@org.jetbrains.annotations.NotNull final v80.TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup r17, @org.jetbrains.annotations.NotNull final qv2.RideShareLocationSelector r18, @org.jetbrains.annotations.NotNull final qv2.RideShareLocationSelector r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super qv2.EnumC63246c, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pv2.C61188r.m191139e(v80.r0$b, qv2.d, qv2.d, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m191140f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m191141g(EnumC63246c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m191142h(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m191143i(TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup locationSelectorGroup, RideShareLocationSelector rideShareLocationSelector, RideShareLocationSelector rideShareLocationSelector2, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191139e(locationSelectorGroup, rideShareLocationSelector, rideShareLocationSelector2, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final String m191146l(InterfaceC63244a interfaceC63244a, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(86277029);
        if (C3049b.m12463J()) {
            C3049b.m12472S(86277029, i14, -1, "com.eg.shareduicomponents.trips.rideshare.summary.getDisplayString (RideShareSummaryLocationSelector.kt:72)");
        }
        String string = interfaceC63244a instanceof InterfaceC63244a.ResourceValue ? ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getString(((InterfaceC63244a.ResourceValue) interfaceC63244a).getId()) : interfaceC63244a instanceof InterfaceC63244a.StringValue ? ((InterfaceC63244a.StringValue) interfaceC63244a).getText() : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    /* renamed from: m */
    public static final IconData m191147m(Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1832957447);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1832957447, i14, -1, "com.eg.shareduicomponents.trips.rideshare.summary.toEGDSIconData (RideShareSummaryLocationSelector.kt:64)");
        }
        Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048a, 0, 1);
        IconData iconData = numM195972m != null ? new IconData(numM195972m.intValue(), icon.getDescription(), null, 4, null) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }
}
