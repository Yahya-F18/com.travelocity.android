package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pc3.EnumC59867a;

/* compiled from: FullScreenCarouselGenericError.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.b */
/* loaded from: classes19.dex */
public final class C77047b {

    /* renamed from: a */
    @NotNull
    public static final C77047b f312976a = new C77047b();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f312977b = C76975c.m241306c(929970953, false, a.f312978d);

    /* compiled from: FullScreenCarouselGenericError.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v12.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f312978d = new a();

        /* renamed from: a */
        public final void m241686a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(929970953, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.ComposableSingletons$FullScreenCarouselGenericErrorKt.lambda-1.<anonymous> (FullScreenCarouselGenericError.kt:57)");
            }
            C18470y.m46500a(C18515R.drawable.icon__close, EnumC59867a.f237977h, null, null, null, interfaceC3048a, 48, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m241686a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m241685a() {
        return f312977b;
    }
}
