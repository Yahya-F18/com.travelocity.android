package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;

/* compiled from: PainterModifier.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lh1/c;", PlaceTypes.PAINTER, "", "sizeToIntrinsics", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lh1/c;ZLandroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.draw.n */
/* loaded from: classes.dex */
public final class C3086n {
    @NotNull
    /* renamed from: a */
    public static final Modifier m12852a(@NotNull Modifier modifier, @NotNull AbstractC31158c abstractC31158c, boolean z14, @NotNull InterfaceC3070c interfaceC3070c, @NotNull InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0) {
        return modifier.then(new PainterElement(abstractC31158c, z14, interfaceC3070c, interfaceC3323l, f14, c3186j0));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m12853b(Modifier modifier, AbstractC31158c abstractC31158c, boolean z14, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        boolean z15 = z14;
        if ((i14 & 4) != 0) {
            interfaceC3070c = InterfaceC3070c.INSTANCE.m12802e();
        }
        InterfaceC3070c interfaceC3070c2 = interfaceC3070c;
        if ((i14 & 8) != 0) {
            interfaceC3323l = InterfaceC3323l.INSTANCE.m14108f();
        }
        InterfaceC3323l interfaceC3323l2 = interfaceC3323l;
        if ((i14 & 16) != 0) {
            f14 = 1.0f;
        }
        float f15 = f14;
        if ((i14 & 32) != 0) {
            c3186j0 = null;
        }
        return m12852a(modifier, abstractC31158c, z15, interfaceC3070c2, interfaceC3323l2, f15, c3186j0);
    }
}
