package androidx.compose.p019ui.graphics;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphicsLayerModifier.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÂ\u0001\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a,\u0010 \u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/n2;", "transformOrigin", "Landroidx/compose/ui/graphics/f2;", "shape", "", "clip", "Landroidx/compose/ui/graphics/t1;", "renderEffect", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/t0;", "compositingStrategy", "b", "(Landroidx/compose/ui/Modifier;FFFFFFFFFFJLandroidx/compose/ui/graphics/f2;ZLandroidx/compose/ui/graphics/t1;JJI)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "d", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.y0 */
/* loaded from: classes.dex */
public final class C3244y0 {
    @NotNull
    /* renamed from: a */
    public static final Modifier m13758a(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC3247z0, Unit> function1) {
        return modifier.then(new BlockGraphicsLayerElement(function1));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m13759b(@NotNull Modifier modifier, float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, float f27, long j14, @NotNull InterfaceC3172f2 interfaceC3172f2, boolean z14, AbstractC3223t1 abstractC3223t1, long j15, long j16, int i14) {
        return modifier.then(new GraphicsLayerElement(f14, f15, f16, f17, f18, f19, f24, f25, f26, f27, j14, interfaceC3172f2, z14, abstractC3223t1, j15, j16, i14, null));
    }

    /* renamed from: c */
    public static /* synthetic */ Modifier m13760c(Modifier modifier, float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, float f27, long j14, InterfaceC3172f2 interfaceC3172f2, boolean z14, AbstractC3223t1 abstractC3223t1, long j15, long j16, int i14, int i15, Object obj) {
        return m13759b(modifier, (i15 & 1) != 0 ? 1.0f : f14, (i15 & 2) != 0 ? 1.0f : f15, (i15 & 4) == 0 ? f16 : 1.0f, (i15 & 8) != 0 ? 0.0f : f17, (i15 & 16) != 0 ? 0.0f : f18, (i15 & 32) != 0 ? 0.0f : f19, (i15 & 64) != 0 ? 0.0f : f24, (i15 & 128) != 0 ? 0.0f : f25, (i15 & 256) == 0 ? f26 : 0.0f, (i15 & 512) != 0 ? 8.0f : f27, (i15 & 1024) != 0 ? C3204n2.INSTANCE.m13515a() : j14, (i15 & 2048) != 0 ? C3220s1.m13574a() : interfaceC3172f2, (i15 & 4096) != 0 ? false : z14, (i15 & Segment.SIZE) != 0 ? null : abstractC3223t1, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? C3151a1.m13146a() : j15, (32768 & i15) != 0 ? C3151a1.m13146a() : j16, (i15 & 65536) != 0 ? C3222t0.INSTANCE.m13587a() : i14);
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m13761d(@NotNull Modifier modifier) {
        return C3513p1.m15203b() ? modifier.then(m13760c(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null)) : modifier;
    }
}
