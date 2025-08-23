package ar2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSelection.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "Lar2/c;", "prevSelections", "Lar2/h;", "resetFilterSelection", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lar2/h;)Ljava/util/List;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ar2.d */
/* loaded from: classes2.dex */
public final class C5121d {
    @NotNull
    /* renamed from: a */
    public static final List<AbstractC5120c> m24123a(@NotNull List<? extends AbstractC5120c> prevSelections, @NotNull ResetFilterByIdSelection resetFilterSelection) {
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        Intrinsics.checkNotNullParameter(resetFilterSelection, "resetFilterSelection");
        ArrayList arrayList = new ArrayList();
        for (Object obj : prevSelections) {
            AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
            if (abstractC5120c instanceof OptionSelection) {
                OptionSelection optionSelection = (OptionSelection) abstractC5120c;
                if (Intrinsics.m123810e(optionSelection.getOption().getShoppingSortAndFilterOptionFields().getId(), resetFilterSelection.getId()) || Intrinsics.m123810e(optionSelection.getOption().getValue(), resetFilterSelection.getId())) {
                }
            }
            arrayList.add(obj);
        }
        return CollectionsKt.m123358t1(arrayList);
    }
}
