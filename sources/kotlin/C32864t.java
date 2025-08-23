package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import er2.C25553i;
import fr2.AttachMarketingCoachMarkContent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QuickAccessAllFiltersCoachMark.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.t */
/* loaded from: classes2.dex */
public final class C32864t {

    /* renamed from: a */
    @NotNull
    public static final C32864t f123877a = new C32864t();

    /* renamed from: b */
    @NotNull
    public static Function5<Modifier, AttachMarketingCoachMarkContent, Function0<Unit>, InterfaceC3048a, Integer, Unit> f123878b = C76975c.m241306c(-475163224, false, a.f123879d);

    /* compiled from: QuickAccessAllFiltersCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.t$a */
    public static final class a implements Function5<Modifier, AttachMarketingCoachMarkContent, Function0<? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f123879d = new a();

        /* renamed from: a */
        public final void m97575a(Modifier modifier, AttachMarketingCoachMarkContent data, Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-475163224, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.ComposableSingletons$QuickAccessAllFiltersCoachMarkKt.lambda-1.<anonymous> (QuickAccessAllFiltersCoachMark.kt:88)");
            }
            C25553i.m75814j(modifier, data, onDismiss, interfaceC3048a, i14 & 1022, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, Function0<? extends Unit> function0, InterfaceC3048a interfaceC3048a, Integer num) {
            m97575a(modifier, attachMarketingCoachMarkContent, function0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function5<Modifier, AttachMarketingCoachMarkContent, Function0<Unit>, InterfaceC3048a, Integer, Unit> m97574a() {
        return f123878b;
    }
}
