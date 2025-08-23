package jz1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_EagerDirectFeedbackCallToAction.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jz1.c */
/* loaded from: classes18.dex */
public final class C38467c {

    /* renamed from: a */
    @NotNull
    public static final C38467c f148597a = new C38467c();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f148598b = C76975c.m241306c(-544091977, false, a.f148600d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f148599c = C76975c.m241306c(1739359826, false, b.f148601d);

    /* compiled from: QueryComponents_EagerDirectFeedbackCallToAction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz1.c$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f148600d = new a();

        /* renamed from: a */
        public final void m115072a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-544091977, i14, -1, "com.eg.shareduicomponents.directfeedback.ComposableSingletons$QueryComponents_EagerDirectFeedbackCallToActionKt.lambda-1.<anonymous> (QueryComponents_EagerDirectFeedbackCallToAction.kt:44)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m115072a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_EagerDirectFeedbackCallToAction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz1.c$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f148601d = new b();

        /* renamed from: a */
        public final void m115073a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1739359826, i14, -1, "com.eg.shareduicomponents.directfeedback.ComposableSingletons$QueryComponents_EagerDirectFeedbackCallToActionKt.lambda-2.<anonymous> (QueryComponents_EagerDirectFeedbackCallToAction.kt:122)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m115073a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m115071a() {
        return f148598b;
    }
}
