package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3151a1;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Shadow.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aF\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", "elevation", "Landroidx/compose/ui/graphics/f2;", "shape", "", "clip", "Landroidx/compose/ui/graphics/Color;", "ambientColor", "spotColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/f2;ZJJ)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.draw.s */
/* loaded from: classes.dex */
public final class C3091s {
    @NotNull
    /* renamed from: a */
    public static final Modifier m12876a(@NotNull Modifier modifier, float f14, @NotNull InterfaceC3172f2 interfaceC3172f2, boolean z14, long j14, long j15) {
        return (C42759h.m134761m(f14, C42759h.m134762p((float) 0)) > 0 || z14) ? modifier.then(new ShadowGraphicsLayerElement(f14, interfaceC3172f2, z14, j14, j15, null)) : modifier;
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m12877b(Modifier modifier, float f14, InterfaceC3172f2 interfaceC3172f2, boolean z14, long j14, long j15, int i14, Object obj) {
        boolean z15;
        InterfaceC3172f2 interfaceC3172f2M13574a = (i14 & 2) != 0 ? C3220s1.m13574a() : interfaceC3172f2;
        if ((i14 & 4) != 0) {
            z15 = false;
            if (C42759h.m134761m(f14, C42759h.m134762p(0)) > 0) {
                z15 = true;
            }
        } else {
            z15 = z14;
        }
        return m12876a(modifier, f14, interfaceC3172f2M13574a, z15, (i14 & 8) != 0 ? C3151a1.m13146a() : j14, (i14 & 16) != 0 ? C3151a1.m13146a() : j15);
    }
}
