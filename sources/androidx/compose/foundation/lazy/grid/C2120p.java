package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;

/* compiled from: LazyGridItemScopeImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/p;", "Landroidx/compose/foundation/lazy/grid/o;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "Lv/n0;", "", "fadeInSpec", "Ll2/n;", "placementSpec", "fadeOutSpec", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lv/n0;Lv/n0;Lv/n0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.grid.p */
/* loaded from: classes.dex */
public final class C2120p implements InterfaceC2119o {

    /* renamed from: a */
    @NotNull
    public static final C2120p f10603a = new C2120p();

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2119o
    @NotNull
    /* renamed from: a */
    public Modifier mo7900a(@NotNull Modifier modifier, InterfaceC76931n0<Float> interfaceC76931n0, InterfaceC76931n0<C42765n> interfaceC76931n02, InterfaceC76931n0<Float> interfaceC76931n03) {
        return (interfaceC76931n0 == null && interfaceC76931n02 == null && interfaceC76931n03 == null) ? modifier : modifier.then(new LazyLayoutAnimateItemElement(interfaceC76931n0, interfaceC76931n02, interfaceC76931n03));
    }
}
