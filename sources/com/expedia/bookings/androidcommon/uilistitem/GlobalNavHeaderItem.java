package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalNavHeaderItem.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "logo", "", "getLogo", "()I", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV1Item;", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV2Item;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GlobalNavHeaderItem extends StorefrontItem {

    /* compiled from: GlobalNavHeaderItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BlockViewType getBlockViewType(@NotNull GlobalNavHeaderItem globalNavHeaderItem) {
            return StorefrontItem.DefaultImpls.getBlockViewType(globalNavHeaderItem);
        }
    }

    int getLogo();
}
