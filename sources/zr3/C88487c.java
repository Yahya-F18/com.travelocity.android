package zr3;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyList.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0014\u0010\f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u000f"}, m122960d2 = {"Lzr3/c;", "Lzr3/i;", "Landroidx/compose/foundation/lazy/l;", "lazyListItem", "<init>", "(Landroidx/compose/foundation/lazy/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/l;", "", "()I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "size", "lib_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: zr3.c */
/* loaded from: classes11.dex */
public final class C88487c extends SnapperLayoutItemInfo {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2135l lazyListItem;

    public C88487c(@NotNull InterfaceC2135l lazyListItem) {
        Intrinsics.checkNotNullParameter(lazyListItem, "lazyListItem");
        this.lazyListItem = lazyListItem;
    }

    @Override // zr3.SnapperLayoutItemInfo
    /* renamed from: a */
    public int mo278336a() {
        return this.lazyListItem.getIndex();
    }

    @Override // zr3.SnapperLayoutItemInfo
    /* renamed from: b */
    public int mo278337b() {
        return this.lazyListItem.getOffset();
    }

    @Override // zr3.SnapperLayoutItemInfo
    /* renamed from: c */
    public int mo278338c() {
        return this.lazyListItem.getSize();
    }
}
