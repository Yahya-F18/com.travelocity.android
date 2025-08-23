package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fc3.DayState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: DateSelectorComponent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yo2.a */
/* loaded from: classes2.dex */
public final class C85798a {

    /* renamed from: a */
    @NotNull
    public static final C85798a f353855a = new C85798a();

    /* renamed from: b */
    @NotNull
    public static Function5<InterfaceC2021k, DayState, Boolean, InterfaceC3048a, Integer, Unit> f353856b = C76975c.m241306c(1709438229, false, a.f353857d);

    /* compiled from: DateSelectorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.a$a */
    public static final class a implements Function5<InterfaceC2021k, DayState, Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f353857d = new a();

        /* renamed from: a */
        public final void m269399a(InterfaceC2021k createDateSelectorAttributes, DayState dayState, boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(createDateSelectorAttributes, "$this$createDateSelectorAttributes");
            Intrinsics.checkNotNullParameter(dayState, "dayState");
            if ((i14 & 48) == 0) {
                i15 = (interfaceC3048a.mo12268t(dayState) ? 32 : 16) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 384) == 0) {
                i15 |= interfaceC3048a.mo12274v(z14) ? 256 : 128;
            }
            if ((i15 & 1169) == 1168 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1709438229, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.ComposableSingletons$DateSelectorComponentKt.lambda-1.<anonymous> (DateSelectorComponent.kt:136)");
            }
            C85857x.m269544w(z14, dayState, interfaceC3048a, (i15 & 112) | ((i15 >> 6) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m269399a(interfaceC2021k, dayState, bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function5<InterfaceC2021k, DayState, Boolean, InterfaceC3048a, Integer, Unit> m269398a() {
        return f353856b;
    }
}
