package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Scale.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u001a#\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "scaleX", "scaleY", "b", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "scale", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.draw.q */
/* loaded from: classes.dex */
public final class C3089q {
    @NotNull
    /* renamed from: a */
    public static final Modifier m12869a(@NotNull Modifier modifier, float f14) {
        return m12870b(modifier, f14, f14);
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m12870b(@NotNull Modifier modifier, float f14, float f15) {
        return (f14 == 1.0f && f15 == 1.0f) ? modifier : C3244y0.m13760c(modifier, f14, f15, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131068, null);
    }
}
