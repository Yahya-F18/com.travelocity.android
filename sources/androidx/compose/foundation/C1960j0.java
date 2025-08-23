package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;

/* compiled from: Hoverable.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "La0/l;", "interactionSource", "", "enabled", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;La0/l;Z)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.j0 */
/* loaded from: classes.dex */
public final class C1960j0 {
    @NotNull
    /* renamed from: a */
    public static final Modifier m7179a(@NotNull Modifier modifier, @NotNull InterfaceC0016l interfaceC0016l, boolean z14) {
        return modifier.then(z14 ? new HoverableElement(interfaceC0016l) : Modifier.INSTANCE);
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m7180b(Modifier modifier, InterfaceC0016l interfaceC0016l, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return m7179a(modifier, interfaceC0016l, z14);
    }
}
