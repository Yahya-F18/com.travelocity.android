package androidx.compose.animation;

import android.view.ViewConfiguration;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76883b0;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: SplineBasedFloatDecayAnimationSpec.android.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m122960d2 = {"T", "Lv/z;", "b", "(Landroidx/compose/runtime/a;I)Lv/z;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "platformFlingScrollFriction", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.z0 */
/* loaded from: classes.dex */
public final class C1851z0 {

    /* renamed from: a */
    public static final float f9015a = ViewConfiguration.getScrollFriction();

    /* renamed from: a */
    public static final float m6637a() {
        return f9015a;
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC76970z<T> m6638b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(904445851, i14, -1, "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        boolean zMo12277w = interfaceC3048a.mo12277w(interfaceC42755d.getDensity());
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C76883b0.m240854d(new C1849y0(interfaceC42755d));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC76970z<T> interfaceC76970z = (InterfaceC76970z) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC76970z;
    }
}
