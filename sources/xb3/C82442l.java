package xb3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EGDSButtonType.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Landroidx/compose/foundation/j;", "b", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xb3.l */
/* loaded from: classes7.dex */
public final class C82442l {
    /* renamed from: b */
    public static final BorderStroke m260430b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47414a3;
        interfaceC3048a.mo12271u(1007168276);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1007168276, i14, -1, "com.expediagroup.egds.components.core.model.button.buttonBorder (EGDSButtonType.kt:617)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(948873143);
            jM47414a3 = C18516a.f60310a.m47309W2(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(948875096);
            jM47414a3 = C18516a.f60310a.m47414a3(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        float fM48344e0 = C18518c.f60317a.m48344e0(interfaceC3048a, C18518c.f60318b);
        EGDSColorTheme c21572c = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (c21572c != null) {
            jM47414a3 = c21572c.getOutline();
        }
        BorderStroke c1959jM7183a = C1962k.m7183a(fM48344e0, jM47414a3);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c1959jM7183a;
    }
}
