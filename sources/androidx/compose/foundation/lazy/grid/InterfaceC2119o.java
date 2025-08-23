package androidx.compose.foundation.lazy.grid;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;

/* compiled from: LazyGridItemScope.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001JI\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u0002*\u00020\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0017¢\u0006\u0004\b\f\u0010\r\u0082\u0001\u0001\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/o;", "", "Landroidx/compose/ui/Modifier;", "Lv/n0;", "", "fadeInSpec", "Ll2/n;", "placementSpec", "fadeOutSpec", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lv/n0;Lv/n0;Lv/n0;)Landroidx/compose/ui/Modifier;", "animationSpec", "b", "(Landroidx/compose/ui/Modifier;Lv/n0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/lazy/grid/p;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.grid.o */
/* loaded from: classes.dex */
public interface InterfaceC2119o {
    @NotNull
    /* renamed from: a */
    Modifier mo7900a(@NotNull Modifier modifier, InterfaceC76931n0<Float> interfaceC76931n0, InterfaceC76931n0<C42765n> interfaceC76931n02, InterfaceC76931n0<Float> interfaceC76931n03);

    @Deprecated
    @NotNull
    /* renamed from: b */
    default Modifier m7901b(@NotNull Modifier modifier, @NotNull InterfaceC76931n0<C42765n> interfaceC76931n0) {
        return mo7900a(modifier, null, interfaceC76931n0, null);
    }
}
