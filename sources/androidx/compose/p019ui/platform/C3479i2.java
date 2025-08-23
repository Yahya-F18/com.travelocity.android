package androidx.compose.p019ui.platform;

import android.graphics.RenderNode;
import androidx.compose.p019ui.graphics.AbstractC3223t1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RenderNodeApi29.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/platform/i2;", "", "<init>", "()V", "Landroid/graphics/RenderNode;", "renderNode", "Landroidx/compose/ui/graphics/t1;", "target", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/RenderNode;Landroidx/compose/ui/graphics/t1;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.i2 */
/* loaded from: classes.dex */
public final class C3479i2 {

    /* renamed from: a */
    @NotNull
    public static final C3479i2 f19560a = new C3479i2();

    /* renamed from: a */
    public final void m15071a(@NotNull RenderNode renderNode, AbstractC3223t1 target) {
        renderNode.setRenderEffect(target != null ? target.m13590a() : null);
    }
}
