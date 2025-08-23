package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UIListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/UIListItem;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "Lcom/expedia/bookings/androidcommon/uilistitem/EmptyStateListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TextListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TripsListItem;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UIListItem extends Block {

    /* compiled from: UIListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BlockViewType getBlockViewType(@NotNull UIListItem uIListItem) {
            return Block.DefaultImpls.getBlockViewType(uIListItem);
        }
    }
}
