package zb3;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ea3.C24398b;
import fc3.DayState;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: EGDSCalendarAttributes.kt */
@Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.a */
/* loaded from: classes7.dex */
public final class C87065a {

    /* renamed from: a */
    @NotNull
    public static final C87065a f359971a = new C87065a();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> f359972b = C76975c.m241306c(1437071059, false, a.f359974d);

    /* renamed from: c */
    @NotNull
    public static Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> f359973c = C76975c.m241306c(1810896266, false, b.f359975d);

    /* compiled from: EGDSCalendarAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "Lfc3/b;", "dayState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;Lfc3/b;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: zb3.a$a */
    public static final class a extends Lambda implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f359974d = new a();

        public a() {
            super(4);
        }

        /* renamed from: a */
        public final void m273272a(@NotNull InterfaceC2021k $receiver, @NotNull DayState dayState, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            Intrinsics.checkNotNullParameter(dayState, "dayState");
            if ((i14 & 112) == 0) {
                i14 |= interfaceC3048a.mo12268t(dayState) ? 32 : 16;
            }
            if ((i14 & 721) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1437071059, i14, -1, "com.expediagroup.egds.components.core.model.calendar.attributes.ComposableSingletons$EGDSCalendarAttributesKt.lambda-1.<anonymous> (EGDSCalendarAttributes.kt:12)");
            }
            C24398b.m72131a(dayState, !dayState.getDate().isBefore(LocalDate.now()), null, null, interfaceC3048a, (i14 >> 3) & 14, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) {
            m273272a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCalendarAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "Lfc3/b;", "dayState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;Lfc3/b;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: zb3.a$b */
    public static final class b extends Lambda implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f359975d = new b();

        public b() {
            super(4);
        }

        /* renamed from: a */
        public final void m273273a(@NotNull InterfaceC2021k $receiver, @NotNull DayState dayState, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            Intrinsics.checkNotNullParameter(dayState, "dayState");
            if ((i14 & 112) == 0) {
                i14 |= interfaceC3048a.mo12268t(dayState) ? 32 : 16;
            }
            if ((i14 & 721) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1810896266, i14, -1, "com.expediagroup.egds.components.core.model.calendar.attributes.ComposableSingletons$EGDSCalendarAttributesKt.lambda-2.<anonymous> (EGDSCalendarAttributes.kt:30)");
            }
            C24398b.m72131a(dayState, !dayState.getDate().isBefore(LocalDate.now()), null, null, interfaceC3048a, (i14 >> 3) & 14, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) {
            m273273a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> m273270a() {
        return f359972b;
    }

    @NotNull
    /* renamed from: b */
    public final Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> m273271b() {
        return f359973c;
    }
}
