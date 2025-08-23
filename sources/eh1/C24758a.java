package eh1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;

/* compiled from: SystemFontScale.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)F", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eh1.a */
/* loaded from: classes18.dex */
public final class C24758a {
    /* renamed from: a */
    public static final float m73459a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-692067874);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-692067874, i14, -1, "com.eg.shareduicomponents.a11y.getSystemFontScale (SystemFontScale.kt:6)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }
}
