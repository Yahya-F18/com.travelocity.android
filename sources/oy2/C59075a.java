package oy2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: DynamicCardCarousel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy2.a */
/* loaded from: classes2.dex */
public final class C59075a {

    /* renamed from: a */
    @NotNull
    public static final C59075a f234883a = new C59075a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f234884b = C76975c.m241306c(837448318, false, a.f234885d);

    /* compiled from: DynamicCardCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f234885d = new a();

        /* renamed from: a */
        public final void m184875a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(837448318, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.ComposableSingletons$DynamicCardCarouselKt.lambda-1.<anonymous> (DynamicCardCarousel.kt:36)");
            }
            System.out.println((Object) "Loading");
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m184875a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m184874a() {
        return f234884b;
    }
}
