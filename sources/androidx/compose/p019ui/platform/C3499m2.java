package androidx.compose.p019ui.platform;

import android.graphics.Rect;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p659v1.C77029n;

/* compiled from: SemanticsUtils.android.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/platform/m2;", "", "Lv1/n;", "semanticsNode", "Landroid/graphics/Rect;", "adjustedBounds", "<init>", "(Lv1/n;Landroid/graphics/Rect;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv1/n;", "b", "()Lv1/n;", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.m2 */
/* loaded from: classes.dex */
public final class C3499m2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C77029n semanticsNode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Rect adjustedBounds;

    public C3499m2(@NotNull C77029n c77029n, @NotNull Rect rect) {
        this.semanticsNode = c77029n;
        this.adjustedBounds = rect;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Rect getAdjustedBounds() {
        return this.adjustedBounds;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C77029n getSemanticsNode() {
        return this.semanticsNode;
    }
}
