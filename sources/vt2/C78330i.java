package vt2;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripsUIMenu.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcq1/j;", "bottomSheetDialogHelper", "Lkotlin/Function1;", "", "actionContent", "b", "(Lcq1/j;Lkotlin/jvm/functions/Function3;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vt2.i */
/* loaded from: classes2.dex */
public final class C78330i {

    /* compiled from: TripsUIMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vt2.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<C20475j, InterfaceC3048a, Integer, Unit> f320852d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f320853e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super C20475j, ? super InterfaceC3048a, ? super Integer, Unit> function3, C20475j c20475j) {
            this.f320852d = function3;
            this.f320853e = c20475j;
        }

        /* renamed from: a */
        public final void m246045a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-44739960, i14, -1, "com.eg.shareduicomponents.trips.common.menu.handleBottomMenuClick.<anonymous> (TripsUIMenu.kt:69)");
            }
            C78324c.m246031e(C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14), this.f320852d, this.f320853e, interfaceC3048a, C2738f2.f14586e | (C20475j.f70343e << 6));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246045a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m246043b(@NotNull final C20475j bottomSheetDialogHelper, @NotNull Function3<? super C20475j, ? super InterfaceC3048a, ? super Integer, Unit> actionContent) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(actionContent, "actionContent");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: vt2.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78330i.m246044c(bottomSheetDialogHelper);
            }
        }, C76975c.m241306c(-44739960, true, new a(actionContent, bottomSheetDialogHelper)), 0, 4, null), false, false, 6, null);
    }

    /* renamed from: c */
    public static final Unit m246044c(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }
}
