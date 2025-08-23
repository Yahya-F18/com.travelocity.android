package ig2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import mf2.C52184u;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sy.LodgingPolicyDialog;

/* compiled from: OfferNotifications.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.a0 */
/* loaded from: classes19.dex */
public final class C34222a0 {

    /* renamed from: a */
    @NotNull
    public static final C34222a0 f130060a = new C34222a0();

    /* renamed from: b */
    @NotNull
    public static Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> f130061b = C76975c.m241306c(-1036846917, false, a.f130062d);

    /* compiled from: OfferNotifications.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.a0$a */
    public static final class a implements Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f130062d = new a();

        /* renamed from: a */
        public final void m101951a(LodgingPolicyDialog content, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(content, "content");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1036846917, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.ComposableSingletons$OfferNotificationsKt.lambda-1.<anonymous> (OfferNotifications.kt:35)");
            }
            C52184u.m164180x(null, content.getPolicyContent().getLodgingDetailedTimeline(), content.getAnalyticsPayload(), interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LodgingPolicyDialog lodgingPolicyDialog, InterfaceC3048a interfaceC3048a, Integer num) {
            m101951a(lodgingPolicyDialog, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> m101950a() {
        return f130061b;
    }
}
