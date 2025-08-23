package androidx.compose.material3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MaterialTheme.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/material3/v;", "", "<init>", "()V", "Landroidx/compose/material3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/compose/material3/e;", "colorScheme", "Landroidx/compose/material3/w1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/compose/material3/w1;", "typography", "Landroidx/compose/material3/w0;", "b", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material3/w0;", "shapes", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.v */
/* loaded from: classes.dex */
public final class C3004v {

    /* renamed from: a */
    @NotNull
    public static final C3004v f17500a = new C3004v();

    /* renamed from: b */
    public static final int f17501b = 0;

    @JvmName
    @NotNull
    /* renamed from: a */
    public final ColorScheme m12077a(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-561618718, i14, -1, "androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:83)");
        }
        ColorScheme colorScheme = (ColorScheme) interfaceC3048a.mo12231e(C2937f.m11707e());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return colorScheme;
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final Shapes m12078b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(419509830, i14, -1, "androidx.compose.material3.MaterialTheme.<get-shapes> (MaterialTheme.kt:99)");
        }
        Shapes shapes = (Shapes) interfaceC3048a.mo12231e(C3012x0.m12109c());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return shapes;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public final Typography m12079c(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-942794935, i14, -1, "androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:91)");
        }
        Typography typography = (Typography) interfaceC3048a.mo12231e(C3013x1.m12114b());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return typography;
    }
}
