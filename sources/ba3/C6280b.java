package ba3;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.InterfaceC76891d0;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSEasings.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lba3/b;", "", "<init>", "()V", "", DialogElement.JSON_PROPERTY_ANIMATION, "Lv/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/runtime/a;I)Lv/d0;", "b", "(Landroidx/compose/runtime/a;I)Lv/d0;", "EASING_FADE", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ba3.b */
/* loaded from: classes7.dex */
public final class C6280b {

    /* renamed from: a */
    @NotNull
    public static final C6280b f32621a = new C6280b();

    /* renamed from: d */
    public static final float m27575d(Interpolator interpolator, float f14) {
        return interpolator.getInterpolation(f14);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final InterfaceC76891d0 m27576b(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1025265876);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1025265876, i14, -1, "com.expediagroup.egds.components.core.composables.animation.EGDSEasings.<get-EASING_FADE> (EGDSEasings.kt:18)");
        }
        InterfaceC76891d0 interfaceC76891d0M27577c = m27577c(C18376R.anim.motion__easing__fade, interfaceC3048a, (i14 << 3) & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76891d0M27577c;
    }

    /* renamed from: c */
    public final InterfaceC76891d0 m27577c(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1110404055);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1110404055, i15, -1, "com.expediagroup.egds.components.core.composables.animation.EGDSEasings.getEasingFromAnimation (EGDSEasings.kt:21)");
        }
        final Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), i14);
        InterfaceC76891d0 interfaceC76891d0 = new InterfaceC76891d0() { // from class: ba3.a
            @Override // kotlin.InterfaceC76891d0
            /* renamed from: a */
            public final float mo27573a(float f14) {
                return C6280b.m27575d(interpolatorLoadInterpolator, f14);
            }
        };
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76891d0;
    }
}
