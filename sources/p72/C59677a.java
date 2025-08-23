package p72;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_HelpCenterTripVirtualAgent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p72.a */
/* loaded from: classes19.dex */
public final class C59677a {

    /* renamed from: a */
    @NotNull
    public static final C59677a f237090a = new C59677a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f237091b = C76975c.m241306c(-662818087, false, a.f237093d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f237092c = C76975c.m241306c(-2128031394, false, b.f237094d);

    /* compiled from: QueryComponents_HelpCenterTripVirtualAgent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p72.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f237093d = new a();

        /* renamed from: a */
        public final void m186601a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-662818087, i14, -1, "com.eg.shareduicomponents.helpcenter.virtualagent.ComposableSingletons$QueryComponents_HelpCenterTripVirtualAgentKt.lambda-1.<anonymous> (QueryComponents_HelpCenterTripVirtualAgent.kt:41)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m186601a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_HelpCenterTripVirtualAgent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p72.a$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f237094d = new b();

        /* renamed from: a */
        public final void m186602a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2128031394, i14, -1, "com.eg.shareduicomponents.helpcenter.virtualagent.ComposableSingletons$QueryComponents_HelpCenterTripVirtualAgentKt.lambda-2.<anonymous> (QueryComponents_HelpCenterTripVirtualAgent.kt:116)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m186602a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m186600a() {
        return f237091b;
    }
}
