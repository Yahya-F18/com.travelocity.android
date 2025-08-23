package pz2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.AbstractC74583o;

/* compiled from: ExperimentKey.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\t\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\u0004\u001a\u001d\u0010\n\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u0004\u001a\u001d\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lpz2/e;", "", "shouldLog", "b", "(Lpz2/e;ZLandroidx/compose/runtime/a;II)Z", "Lpz2/i;", "variant", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpz2/e;Lpz2/i;ZLandroidx/compose/runtime/a;II)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "Lpz2/d;", "e", "(Lpz2/e;ZLandroidx/compose/runtime/a;II)Lpz2/d;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pz2.f */
/* loaded from: classes2.dex */
public final class C61719f {
    /* renamed from: a */
    public static final boolean m192516a(@NotNull InterfaceC61718e interfaceC61718e, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(interfaceC61718e, "<this>");
        interfaceC3048a.mo12271u(911545636);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(911545636, i14, -1, "com.eg.shareduicore.experimentation.isAnyVariant (ExperimentKey.kt:30)");
        }
        boolean z15 = !m192517b(interfaceC61718e, z14, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z15;
    }

    /* renamed from: b */
    public static final boolean m192517b(@NotNull InterfaceC61718e interfaceC61718e, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(interfaceC61718e, "<this>");
        interfaceC3048a.mo12271u(-501650304);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-501650304, i14, -1, "com.eg.shareduicore.experimentation.isControl (ExperimentKey.kt:15)");
        }
        boolean zIsControl = m192520e(interfaceC61718e, z14, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0).isControl();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsControl;
    }

    /* renamed from: c */
    public static final boolean m192518c(@NotNull InterfaceC61718e interfaceC61718e, @NotNull EnumC61722i variant, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(interfaceC61718e, "<this>");
        Intrinsics.checkNotNullParameter(variant, "variant");
        interfaceC3048a.mo12271u(1131559841);
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1131559841, i14, -1, "com.eg.shareduicore.experimentation.isVariant (ExperimentKey.kt:23)");
        }
        boolean z15 = m192520e(interfaceC61718e, z14, interfaceC3048a, ((i14 >> 3) & 112) | (i14 & 14), 0).getBucketValue() == variant;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z15;
    }

    /* renamed from: d */
    public static final boolean m192519d(@NotNull InterfaceC61718e interfaceC61718e, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(interfaceC61718e, "<this>");
        interfaceC3048a.mo12271u(-1809062280);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1809062280, i14, -1, "com.eg.shareduicore.experimentation.isVariant2 (ExperimentKey.kt:40)");
        }
        boolean zM192518c = m192518c(interfaceC61718e, EnumC61722i.f245441h, z15, interfaceC3048a, (i14 & 14) | 48 | ((i14 << 3) & 896), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM192518c;
    }

    /* renamed from: e */
    public static final InterfaceC61717d m192520e(InterfaceC61718e interfaceC61718e, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1247209468);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1247209468, i14, -1, "com.eg.shareduicore.experimentation.resolve (ExperimentKey.kt:49)");
        }
        AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        InterfaceC61717d interfaceC61717dResolveExperimentAndLog = z14 ? abstractC74583o.resolveExperimentAndLog(interfaceC61718e.getId()) : abstractC74583o.resolveExperiment(interfaceC61718e.getId());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC61717dResolveExperimentAndLog;
    }
}
