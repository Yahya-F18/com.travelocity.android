package androidx.compose.foundation.lazy.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrefetchScheduler.android.kt */
@Metadata(m122959d1 = {"\u0000\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\"\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/lazy/layout/v0;", "androidx/compose/foundation/lazy/layout/w0$a", "Landroidx/compose/foundation/lazy/layout/w0$a;", "getRobolectricImpl$annotations", "()V", "RobolectricImpl", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.w0 */
/* loaded from: classes.dex */
public final class C2194w0 {

    /* renamed from: a */
    public static final a f10996a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        f10996a = Intrinsics.m123810e(lowerCase, "robolectric") ? new a() : null;
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2192v0 m8216a(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1141871251, i14, -1, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:32)");
        }
        InterfaceC2192v0 interfaceC2192v0 = f10996a;
        if (interfaceC2192v0 != null) {
            interfaceC3048a.mo12271u(1213893039);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1213931944);
            View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            boolean zMo12268t = interfaceC3048a.mo12268t(view);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new RunnableC2149a(view);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC2192v0 = (RunnableC2149a) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC2192v0;
    }

    /* compiled from: PrefetchScheduler.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/lazy/layout/w0$a", "Landroidx/compose/foundation/lazy/layout/v0;", "Landroidx/compose/foundation/lazy/layout/t0;", "prefetchRequest", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/t0;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.w0$a */
    public static final class a implements InterfaceC2192v0 {
        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2192v0
        /* renamed from: a */
        public void mo8007a(@NotNull InterfaceC2188t0 prefetchRequest) {
        }
    }
}
