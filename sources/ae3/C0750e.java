package ae3;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSTeamTabsIconAndText.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lae3/e;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "Lae3/b;", "currentTabPosition", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lae3/b;)Landroidx/compose/ui/Modifier;", "Ll2/h;", "currentTabWidth", "indicatorOffset", "landing-optimization_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ae3.e */
/* loaded from: classes8.dex */
public final class C0750e {

    /* renamed from: a */
    @NotNull
    public static final C0750e f3802a = new C0750e();

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ae3.e$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CustomTabPosition f3803d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CustomTabPosition customTabPosition) {
            super(1);
            this.f3803d = customTabPosition;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("tabIndicatorOffset");
            c3523r1.m15215e(this.f3803d);
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ae3.e$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ CustomTabPosition f3804d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CustomTabPosition customTabPosition) {
            super(3);
            this.f3804d = customTabPosition;
        }

        /* renamed from: g */
        private static final float m2458g(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        /* renamed from: h */
        private static final float m2459h(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m2460a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12197N(-1644100217);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1644100217, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.TabRowDefaults.egdsTeamTabIndicatorOffset.<anonymous> (EGDSTeamTabsIconAndText.kt:517)");
            }
            InterfaceC53426d3<C42759h> interfaceC53426d3M240889c = C76886c.m240889c(this.f3804d.getWidth(), C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null), null, null, interfaceC3048a, 0, 12);
            Modifier modifierM7557A = C2043r1.m7557A(C2066z0.m7644e(C2043r1.m7563G(C2043r1.m7573h(composed, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12801d(), false, 2, null), m2459h(C76886c.m240889c(this.f3804d.getLeft(), C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null), null, null, interfaceC3048a, 0, 12)), 0.0f, 2, null), m2458g(interfaceC53426d3M240889c));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return modifierM7557A;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m2460a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public final Modifier m2457a(@NotNull Modifier modifier, @NotNull CustomTabPosition currentTabPosition) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(currentTabPosition, "currentTabPosition");
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new a(currentTabPosition) : C3513p1.m15202a(), new b(currentTabPosition));
    }
}
