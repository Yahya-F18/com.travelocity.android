package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;

/* compiled from: LazyLayoutPrefetchState.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/lazy/layout/f0;", "lazyLayoutPrefetchState", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/ui/Modifier;", "Ll2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "ZeroConstraints", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.g0 */
/* loaded from: classes.dex */
public final class C2162g0 {

    /* renamed from: a */
    public static final long f10823a = C42754c.m134740b(0, 0, 0, 0, 5, null);

    @NotNull
    /* renamed from: b */
    public static final Modifier m8065b(@NotNull Modifier modifier, C2160f0 c2160f0) {
        Modifier modifierThen;
        return (c2160f0 == null || (modifierThen = modifier.then(new TraversablePrefetchStateModifierElement(c2160f0))) == null) ? modifier : modifierThen;
    }
}
