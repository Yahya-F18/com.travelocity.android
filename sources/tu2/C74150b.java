package tu2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripsPricingAndRewardsComponentView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tu2.b */
/* loaded from: classes2.dex */
public final class C74150b {

    /* renamed from: a */
    @NotNull
    public static final C74150b f299682a = new C74150b();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f299683b = C76975c.m241306c(-1579908633, false, a.f299684d);

    /* compiled from: TripsPricingAndRewardsComponentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tu2.b$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f299684d = new a();

        /* renamed from: a */
        public final void m233792a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1579908633, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.ComposableSingletons$TripsPricingAndRewardsComponentViewKt.lambda-1.<anonymous> (TripsPricingAndRewardsComponentView.kt:32)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m233792a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m233791a() {
        return f299683b;
    }
}
