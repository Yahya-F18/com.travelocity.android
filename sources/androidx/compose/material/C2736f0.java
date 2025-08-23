package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContentAlpha.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/material/f0;", "", "<init>", "()V", "", "highContrastAlpha", "lowContrastAlpha", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFLandroidx/compose/runtime/a;I)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)F", "high", "d", "medium", "b", "disabled", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.f0 */
/* loaded from: classes.dex */
public final class C2736f0 {

    /* renamed from: a */
    @NotNull
    public static final C2736f0 f14579a = new C2736f0();

    /* renamed from: b */
    public static final int f14580b = 0;

    /* renamed from: a */
    public final float m10791a(float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1528360391, i14, -1, "androidx.compose.material.ContentAlpha.contentAlpha (ContentAlpha.kt:76)");
        }
        long value = ((Color) interfaceC3048a.mo12231e(C2746h0.m10846a())).getValue();
        if (!C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11289o() ? ColorKt.m279787luminance8_81llA(value) >= 0.5d : ColorKt.m279787luminance8_81llA(value) <= 0.5d) {
            f14 = f15;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return f14;
    }

    @JvmName
    /* renamed from: b */
    public final float m10792b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(621183615, i14, -1, "androidx.compose.material.ContentAlpha.<get-disabled> (ContentAlpha.kt:57)");
        }
        float fM10791a = m10791a(0.38f, 0.38f, interfaceC3048a, ((i14 << 6) & 896) | 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return fM10791a;
    }

    @JvmName
    /* renamed from: c */
    public final float m10793c(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(629162431, i14, -1, "androidx.compose.material.ContentAlpha.<get-high> (ContentAlpha.kt:35)");
        }
        float fM10791a = m10791a(1.0f, 0.87f, interfaceC3048a, ((i14 << 6) & 896) | 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return fM10791a;
    }

    @JvmName
    /* renamed from: d */
    public final float m10794d(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1999054879, i14, -1, "androidx.compose.material.ContentAlpha.<get-medium> (ContentAlpha.kt:46)");
        }
        float fM10791a = m10791a(0.74f, 0.6f, interfaceC3048a, ((i14 << 6) & 896) | 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return fM10791a;
    }
}
