package androidx.compose.foundation.lazy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyListHeaders.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\u001aM\u0010\u000b\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "Landroidx/compose/foundation/lazy/s;", "composedVisibleItems", "Landroidx/compose/foundation/lazy/t;", "itemProvider", "", "", "headerIndexes", "beforeContentPadding", "layoutWidth", "layoutHeight", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/foundation/lazy/t;Ljava/util/List;III)Landroidx/compose/foundation/lazy/s;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.i */
/* loaded from: classes.dex */
public final class C2132i {
    /* renamed from: a */
    public static final C2206s m7964a(@NotNull List<C2206s> list, @NotNull AbstractC2248t abstractC2248t, @NotNull List<Integer> list2, int i14, int i15, int i16) {
        int index = ((C2206s) CollectionsKt.m123361v0(list)).getIndex();
        int size = list2.size();
        int iIntValue = -1;
        int iIntValue2 = -1;
        int i17 = 0;
        while (i17 < size && list2.get(i17).intValue() <= index) {
            iIntValue2 = list2.get(i17).intValue();
            i17++;
            iIntValue = ((i17 < 0 || i17 > C41063f.m123529p(list2)) ? -1 : list2.get(i17)).intValue();
        }
        int size2 = list.size();
        int offset = Integer.MIN_VALUE;
        int offset2 = Integer.MIN_VALUE;
        int i18 = -1;
        for (int i19 = 0; i19 < size2; i19++) {
            C2206s c2206s = list.get(i19);
            if (c2206s.getIndex() == iIntValue2) {
                offset = c2206s.getOffset();
                i18 = i19;
            } else if (c2206s.getIndex() == iIntValue) {
                offset2 = c2206s.getOffset();
            }
        }
        if (iIntValue2 == -1) {
            return null;
        }
        C2206s c2206sM8437e = AbstractC2248t.m8437e(abstractC2248t, iIntValue2, 0L, 2, null);
        c2206sM8437e.mo7938f(true);
        int iMax = offset != Integer.MIN_VALUE ? Math.max(-i14, offset) : -i14;
        if (offset2 != Integer.MIN_VALUE) {
            iMax = Math.min(iMax, offset2 - c2206sM8437e.getSize());
        }
        c2206sM8437e.m8250q(iMax, i15, i16);
        if (i18 != -1) {
            list.set(i18, c2206sM8437e);
            return c2206sM8437e;
        }
        list.add(0, c2206sM8437e);
        return c2206sM8437e;
    }
}
