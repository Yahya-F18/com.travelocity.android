package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import p052c3.C7442c;

/* compiled from: WindowInsets.android.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0010\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r\"\u0015\u0010\u0014\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r\"\u0015\u0010\u0016\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lc3/c;", "Landroidx/compose/foundation/layout/p0;", "g", "(Lc3/c;)Landroidx/compose/foundation/layout/p0;", "insets", "", "name", "Landroidx/compose/foundation/layout/w1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc3/c;Ljava/lang/String;)Landroidx/compose/foundation/layout/w1;", "Landroidx/compose/foundation/layout/y1$a;", "Landroidx/compose/foundation/layout/y1;", "b", "(Landroidx/compose/foundation/layout/y1$a;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/y1;", "ime", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "navigationBars", "e", "statusBars", PhoneLaunchActivity.TAG, "systemBars", "d", "safeDrawing", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.f2 */
/* loaded from: classes.dex */
public final class C2007f2 {
    @NotNull
    /* renamed from: a */
    public static final C2058w1 m7413a(@NotNull C7442c c7442c, @NotNull String str) {
        return new C2058w1(m7419g(c7442c), str);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final InterfaceC2064y1 m7414b(@NotNull InterfaceC2064y1.Companion companion, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1466917860, i14, -1, "androidx.compose.foundation.layout.<get-ime> (WindowInsets.android.kt:165)");
        }
        C2004f c2004fM7649d = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6).getIme();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2004fM7649d;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public static final InterfaceC2064y1 m7415c(@NotNull InterfaceC2064y1.Companion companion, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1596175702, i14, -1, "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:184)");
        }
        C2004f c2004fM7650e = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6).getNavigationBars();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2004fM7650e;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public static final InterfaceC2064y1 m7416d(@NotNull InterfaceC2064y1.Companion companion, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-49441252, i14, -1, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:234)");
        }
        InterfaceC2064y1 interfaceC2064y1M7652g = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6).getSafeDrawing();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC2064y1M7652g;
    }

    @JvmName
    @NotNull
    /* renamed from: e */
    public static final InterfaceC2064y1 m7417e(@NotNull InterfaceC2064y1.Companion companion, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-675090670, i14, -1, "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:192)");
        }
        C2004f c2004fM7653h = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6).getStatusBars();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2004fM7653h;
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public static final InterfaceC2064y1 m7418f(@NotNull InterfaceC2064y1.Companion companion, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-282936756, i14, -1, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:200)");
        }
        C2004f c2004fM7654i = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6).getSystemBars();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2004fM7654i;
    }

    @NotNull
    /* renamed from: g */
    public static final InsetsValues m7419g(@NotNull C7442c c7442c) {
        return new InsetsValues(c7442c.f38452a, c7442c.f38453b, c7442c.f38454c, c7442c.f38455d);
    }
}
