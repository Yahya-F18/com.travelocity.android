package qu2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C90439w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import qu2.C63169d;
import r70.TripsUICancellationPolicyDetailsSheet;
import tz2.InterfaceC74590v;

/* compiled from: TripUICancellationPolicyOpenBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lr70/u;", "tripsUIOpenSheetActionFragment", "Ltz2/v;", "tracking", "Lcq1/j;", "bottomSheetDialogHelper", "Lkotlin/Function0;", "", "bottomSheetContent", "b", "(Lr70/u;Ltz2/v;Lcq1/j;Lkotlin/jvm/functions/Function2;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qu2.d */
/* loaded from: classes2.dex */
public final class C63169d {

    /* compiled from: TripUICancellationPolicyOpenBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qu2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f251954d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f251955e;

        /* compiled from: TripUICancellationPolicyOpenBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qu2.d$a$a, reason: collision with other inner class name */
        public static final class C90092a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f251956d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90092a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f251956d = function2;
            }

            /* renamed from: a */
            public final void m196529a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-485308985, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.openTripsUICancellationPolicyOpenSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripUICancellationPolicyOpenBottomSheet.kt:40)");
                }
                this.f251956d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m196529a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C20475j c20475j, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f251954d = c20475j;
            this.f251955e = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m196527h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m196528g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1804298332, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.openTripsUICancellationPolicyOpenSheet.<anonymous>.<anonymous>.<anonymous> (TripUICancellationPolicyOpenBottomSheet.kt:38)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-485308985, true, new C90092a(this.f251955e), interfaceC3048a, 54);
            interfaceC3048a.mo12271u(-1510061759);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f251954d);
            final C20475j c20475j = this.f251954d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qu2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63169d.a.m196527h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90439w.m207206f(interfaceC76973aM241308e, (Function0) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m196528g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m196524b(@NotNull TripsUICancellationPolicyDetailsSheet tripsUIOpenSheetActionFragment, @NotNull InterfaceC74590v tracking, @NotNull final C20475j bottomSheetDialogHelper, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> bottomSheetContent) {
        Intrinsics.checkNotNullParameter(tripsUIOpenSheetActionFragment, "tripsUIOpenSheetActionFragment");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(bottomSheetContent, "bottomSheetContent");
        tripsUIOpenSheetActionFragment.getContent().getTripsUICancellationPolicyContent().getPrimary();
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: qu2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C63169d.m196525c(bottomSheetDialogHelper);
            }
        }, C76975c.m241306c(1804298332, true, new a(bottomSheetDialogHelper, bottomSheetContent)), 0, 4, null), false, false, 6, null);
    }

    /* renamed from: c */
    public static final Unit m196525c(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }
}
