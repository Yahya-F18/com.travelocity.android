package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TierProgressionTableMapper.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go2.a */
/* loaded from: classes2.dex */
public final class C30502a {

    /* renamed from: a */
    @NotNull
    public static final C30502a f113960a = new C30502a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f113961b = C76975c.m241306c(1860535725, false, a.f113962d);

    /* compiled from: TierProgressionTableMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: go2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f113962d = new a();

        /* renamed from: a */
        public final void m91020a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1860535725, i14, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.ComposableSingletons$TierProgressionTableMapperKt.lambda-1.<anonymous> (TierProgressionTableMapper.kt:207)");
            }
            BoxKt.m7200a(Modifier.INSTANCE, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91020a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m91019a() {
        return f113961b;
    }
}
