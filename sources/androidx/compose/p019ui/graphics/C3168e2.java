package androidx.compose.p019ui.graphics;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p437n2.C53612b;

/* compiled from: Shadow.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/graphics/d2;", "start", "stop", "", "fraction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/d2;Landroidx/compose/ui/graphics/d2;F)Landroidx/compose/ui/graphics/d2;", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.e2 */
/* loaded from: classes.dex */
public final class C3168e2 {
    @NotNull
    /* renamed from: a */
    public static final Shadow m13276a(@NotNull Shadow shadow, @NotNull Shadow shadow2, float f14) {
        return new Shadow(ColorKt.m279786lerpjxsXWHM(shadow.getColor(), shadow2.getColor(), f14), C21062h.m61913e(shadow.getOffset(), shadow2.getOffset(), f14), C53612b.m168073b(shadow.getBlurRadius(), shadow2.getBlurRadius(), f14), null);
    }
}
