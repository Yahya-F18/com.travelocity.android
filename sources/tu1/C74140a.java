package tu1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SessionTimeoutAndInactivityWarningScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tu1.a */
/* loaded from: classes18.dex */
public final class C74140a {

    /* renamed from: a */
    @NotNull
    public static final C74140a f299643a = new C74140a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f299644b = C76975c.m241306c(1366343548, false, a.f299646d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f299645c = C76975c.m241306c(-635830612, false, b.f299647d);

    /* compiled from: SessionTimeoutAndInactivityWarningScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tu1.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f299646d = new a();

        /* renamed from: a */
        public final void m233772a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1366343548, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.sessiontimeout.ComposableSingletons$SessionTimeoutAndInactivityWarningScreenKt.lambda-1.<anonymous> (SessionTimeoutAndInactivityWarningScreen.kt:35)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233772a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SessionTimeoutAndInactivityWarningScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tu1.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f299647d = new b();

        /* renamed from: a */
        public final void m233773a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-635830612, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.sessiontimeout.ComposableSingletons$SessionTimeoutAndInactivityWarningScreenKt.lambda-2.<anonymous> (SessionTimeoutAndInactivityWarningScreen.kt:68)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233773a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m233770a() {
        return f299644b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m233771b() {
        return f299645c;
    }
}
