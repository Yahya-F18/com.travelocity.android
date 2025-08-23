package com.quantummetric.instrument;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\u0006\n\u0004\b\b\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "quantumMetricEncrypt", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "quantumMetricMask", "quantumMetricWhitelist", "", "KEY_QM_ENCRYPT", "Ljava/lang/String;", "KEY_QM_MASK", "KEY_QM_WHITELIST"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class QuantumMetricModifiersKt {

    @NotNull
    public static final String KEY_QM_ENCRYPT = "QuantumMetricEncrypt";

    @NotNull
    public static final String KEY_QM_MASK = "QuantumMetricMask";

    @NotNull
    public static final String KEY_QM_WHITELIST = "QuantumMetricWhitelist";

    @NotNull
    public static final Modifier quantumMetricEncrypt(@NotNull Modifier modifier) {
        return C77028m.m241498f(modifier, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.quantummetric.instrument.QuantumMetricModifiersKt.1
            /* renamed from: a */
            public final void m56154a(@NotNull InterfaceC77038w interfaceC77038w) {
                interfaceC77038w.mo241479b(new C77037v(QuantumMetricModifiersKt.KEY_QM_ENCRYPT, null, 2, null), Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m56154a(interfaceC77038w);
                return Unit.f159932a;
            }
        }, 1, null);
    }

    @NotNull
    public static final Modifier quantumMetricMask(@NotNull Modifier modifier) {
        return C77028m.m241498f(modifier, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.quantummetric.instrument.QuantumMetricModifiersKt.2
            /* renamed from: a */
            public final void m56155a(@NotNull InterfaceC77038w interfaceC77038w) {
                interfaceC77038w.mo241479b(new C77037v(QuantumMetricModifiersKt.KEY_QM_MASK, null, 2, null), Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m56155a(interfaceC77038w);
                return Unit.f159932a;
            }
        }, 1, null);
    }

    @NotNull
    public static final Modifier quantumMetricWhitelist(@NotNull Modifier modifier) {
        return C77028m.m241498f(modifier, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.quantummetric.instrument.QuantumMetricModifiersKt.3
            /* renamed from: a */
            public final void m56156a(@NotNull InterfaceC77038w interfaceC77038w) {
                interfaceC77038w.mo241479b(new C77037v(QuantumMetricModifiersKt.KEY_QM_WHITELIST, null, 2, null), Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m56156a(interfaceC77038w);
                return Unit.f159932a;
            }
        }, 1, null);
    }
}
