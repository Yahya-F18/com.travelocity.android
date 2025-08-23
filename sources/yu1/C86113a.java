package yu1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_CreditCardIneligibleMessageBanner.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yu1.a */
/* loaded from: classes18.dex */
public final class C86113a {

    /* renamed from: a */
    @NotNull
    public static final C86113a f355249a = new C86113a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f355250b = C76975c.m241306c(310380534, false, a.f355252d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f355251c = C76975c.m241306c(-20725039, false, b.f355253d);

    /* compiled from: QueryComponents_CreditCardIneligibleMessageBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yu1.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f355252d = new a();

        /* renamed from: a */
        public final void m270374a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(310380534, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.ineligiblemessage.ComposableSingletons$QueryComponents_CreditCardIneligibleMessageBannerKt.lambda-1.<anonymous> (QueryComponents_CreditCardIneligibleMessageBanner.kt:43)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m270374a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_CreditCardIneligibleMessageBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yu1.a$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f355253d = new b();

        /* renamed from: a */
        public final void m270375a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-20725039, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.ineligiblemessage.ComposableSingletons$QueryComponents_CreditCardIneligibleMessageBannerKt.lambda-2.<anonymous> (QueryComponents_CreditCardIneligibleMessageBanner.kt:130)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m270375a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m270373a() {
        return f355250b;
    }
}
