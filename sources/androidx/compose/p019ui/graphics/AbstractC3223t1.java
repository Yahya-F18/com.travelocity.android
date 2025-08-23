package androidx.compose.p019ui.graphics;

import android.graphics.RenderEffect;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidRenderEffect.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H%¢\u0006\u0004\b\u0007\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/graphics/t1;", "", "<init>", "()V", "Landroid/graphics/RenderEffect;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/graphics/RenderEffect;", "b", "Landroid/graphics/RenderEffect;", "internalRenderEffect", "Landroidx/compose/ui/graphics/a0;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.t1 */
/* loaded from: classes.dex */
public abstract class AbstractC3223t1 {

    /* renamed from: a, reason: from kotlin metadata */
    public RenderEffect internalRenderEffect;

    public /* synthetic */ AbstractC3223t1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public final RenderEffect m13590a() {
        RenderEffect renderEffect = this.internalRenderEffect;
        if (renderEffect != null) {
            return renderEffect;
        }
        RenderEffect renderEffectMo13145b = mo13145b();
        this.internalRenderEffect = renderEffectMo13145b;
        return renderEffectMo13145b;
    }

    @NotNull
    /* renamed from: b */
    public abstract RenderEffect mo13145b();

    public AbstractC3223t1() {
    }
}
