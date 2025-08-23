package m93;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.app_shell.C18374R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.InterfaceC76891d0;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamEasings.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lm93/b;", "", "<init>", "()V", "", DialogElement.JSON_PROPERTY_ANIMATION, "Lv/d0;", "d", "(ILandroidx/compose/runtime/a;I)Lv/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Lv/d0;", "EASING_MOVEMENT", "b", "EASING_FADE", "app-shell_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m93.b */
/* loaded from: classes7.dex */
public final class C46459b {

    /* renamed from: a */
    @NotNull
    public static final C46459b f186405a = new C46459b();

    /* renamed from: b */
    public static final int f186406b = 0;

    /* renamed from: e */
    public static final float m146330e(Interpolator interpolator, float f14) {
        return interpolator.getInterpolation(f14);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final InterfaceC76891d0 m146331b(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1360465215);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1360465215, i14, -1, "com.expediagroup.egds.components.app_shell.composables.animation.EGDSTeamEasings.<get-EASING_FADE> (EGDSTeamEasings.kt:18)");
        }
        InterfaceC76891d0 interfaceC76891d0M146333d = m146333d(C18374R.anim.motion__easing__fade, interfaceC3048a, (i14 << 3) & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76891d0M146333d;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public final InterfaceC76891d0 m146332c(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1002041823);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1002041823, i14, -1, "com.expediagroup.egds.components.app_shell.composables.animation.EGDSTeamEasings.<get-EASING_MOVEMENT> (EGDSTeamEasings.kt:16)");
        }
        InterfaceC76891d0 interfaceC76891d0M146333d = m146333d(C18374R.anim.motion__easing__movement, interfaceC3048a, (i14 << 3) & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76891d0M146333d;
    }

    /* renamed from: d */
    public final InterfaceC76891d0 m146333d(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(896330594);
        if (C3049b.m12463J()) {
            C3049b.m12472S(896330594, i15, -1, "com.expediagroup.egds.components.app_shell.composables.animation.EGDSTeamEasings.getEasingFromAnimation (EGDSTeamEasings.kt:21)");
        }
        final Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), i14);
        InterfaceC76891d0 interfaceC76891d0 = new InterfaceC76891d0() { // from class: m93.a
            @Override // kotlin.InterfaceC76891d0
            /* renamed from: a */
            public final float mo27573a(float f14) {
                return C46459b.m146330e(interpolatorLoadInterpolator, f14);
            }
        };
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76891d0;
    }
}
