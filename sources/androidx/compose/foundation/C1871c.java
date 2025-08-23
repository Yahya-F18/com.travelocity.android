package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidOverscroll.android.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/b1;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.c */
/* loaded from: classes.dex */
public final class C1871c {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC1870b1 m6734a(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC1870b1 interfaceC1870b1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1476348564, i14, -1, "androidx.compose.foundation.rememberOverscrollEffect (AndroidOverscroll.android.kt:63)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) interfaceC3048a.mo12231e(C1867a1.m6712a());
        if (overscrollConfiguration != null) {
            interfaceC3048a.mo12271u(1586021609);
            boolean zMo12268t = interfaceC3048a.mo12268t(context) | interfaceC3048a.mo12268t(overscrollConfiguration);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C1868b(context, overscrollConfiguration);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC1870b1 = (C1868b) objMo12199O;
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1586120933);
            interfaceC3048a.mo12262r();
            interfaceC1870b1 = C2663y0.f13800a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1870b1;
    }
}
