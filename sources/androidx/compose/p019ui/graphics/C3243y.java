package androidx.compose.p019ui.graphics;

import android.graphics.BlendModeColorFilter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidColorFilter.android.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/graphics/y;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/w;", "blendMode", "Landroid/graphics/BlendModeColorFilter;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JI)Landroid/graphics/BlendModeColorFilter;", "androidBlendModeColorFilter", "Landroidx/compose/ui/graphics/x;", "b", "(Landroid/graphics/BlendModeColorFilter;)Landroidx/compose/ui/graphics/x;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.y */
/* loaded from: classes.dex */
public final class C3243y {

    /* renamed from: a */
    @NotNull
    public static final C3243y f18351a = new C3243y();

    @NotNull
    /* renamed from: a */
    public final BlendModeColorFilter m13756a(long color, int blendMode) {
        return new BlendModeColorFilter(ColorKt.m279789toArgb8_81llA(color), C3149a.m13143a(blendMode));
    }

    @NotNull
    /* renamed from: b */
    public final BlendModeColorFilter m13757b(@NotNull BlendModeColorFilter androidBlendModeColorFilter) {
        return new BlendModeColorFilter(ColorKt.Color(androidBlendModeColorFilter.getColor()), C3149a.m13144b(androidBlendModeColorFilter.getMode()), androidBlendModeColorFilter, null);
    }
}
