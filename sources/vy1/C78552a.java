package vy1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import pq1.C60875j;

/* compiled from: DestinationRecommendationNeighborhoodsLoading.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vy1.a */
/* loaded from: classes18.dex */
public final class C78552a {

    /* renamed from: a */
    @NotNull
    public static final C78552a f321900a = new C78552a();

    /* renamed from: b */
    @NotNull
    public static Function3<Integer, InterfaceC3048a, Integer, Unit> f321901b = C76975c.m241306c(-103749639, false, a.f321902d);

    /* compiled from: DestinationRecommendationNeighborhoodsLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vy1.a$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f321902d = new a();

        /* renamed from: a */
        public final void m246714a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-103749639, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.ComposableSingletons$DestinationRecommendationNeighborhoodsLoadingKt.lambda-1.<anonymous> (DestinationRecommendationNeighborhoodsLoading.kt:50)");
            }
            C60875j.m190233i(null, null, 0.0f, C42759h.m134762p(C18518c.f60317a.m48477u5(interfaceC3048a, C18518c.f60318b) * 7), 0.0f, null, true, null, interfaceC3048a, 1572864, 183);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m246714a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Integer, InterfaceC3048a, Integer, Unit> m246713a() {
        return f321901b;
    }
}
