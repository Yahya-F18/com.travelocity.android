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

/* compiled from: LodgingPropertyUnitCategorization.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.z */
/* loaded from: classes19.dex */
public final class C34508z {

    /* renamed from: a */
    @NotNull
    public static final C34508z f131309a = new C34508z();

    /* renamed from: b */
    @NotNull
    public static Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> f131310b = C76975c.m241306c(1899593965, false, a.f131311d);

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.z$a */
    public static final class a implements Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f131311d = new a();

        /* renamed from: a */
        public final void m102786a(LodgingPolicyDialog content, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(content, "content");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1899593965, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.ComposableSingletons$LodgingPropertyUnitCategorizationKt.lambda-1.<anonymous> (LodgingPropertyUnitCategorization.kt:2003)");
            }
            C52184u.m164180x(null, content.getPolicyContent().getLodgingDetailedTimeline(), content.getAnalyticsPayload(), interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LodgingPolicyDialog lodgingPolicyDialog, InterfaceC3048a interfaceC3048a, Integer num) {
            m102786a(lodgingPolicyDialog, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> m102785a() {
        return f131310b;
    }
}
