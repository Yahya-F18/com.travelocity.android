package p724x1;

import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: TextMeasurerHelper.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"", "cacheSize", "Lx1/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;II)Lx1/q0;", "I", "DefaultCacheSize", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.r0 */
/* loaded from: classes.dex */
public final class C81429r0 {

    /* renamed from: a */
    public static final int f336545a = 8;

    @NotNull
    /* renamed from: a */
    public static final C81427q0 m257750a(int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        boolean z14 = true;
        if ((i16 & 1) != 0) {
            i14 = f336545a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1538166871, i15, -1, "androidx.compose.ui.text.rememberTextMeasurer (TextMeasurerHelper.kt:45)");
        }
        AbstractC7402n.b bVar = (AbstractC7402n.b) interfaceC3048a.mo12231e(C3448c1.m14928i());
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
        boolean zMo12268t = interfaceC3048a.mo12268t(bVar) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12268t(enumC42771t);
        if ((((i15 & 14) ^ 6) <= 4 || !interfaceC3048a.mo12283y(i14)) && (i15 & 6) != 4) {
            z14 = false;
        }
        boolean z15 = zMo12268t | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C81427q0(bVar, interfaceC42755d, enumC42771t, i14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C81427q0 c81427q0 = (C81427q0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c81427q0;
    }
}
