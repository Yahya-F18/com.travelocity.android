package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalNavWithFocusedSearchEntryBlock.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0006R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/search/vo/GlobalNavWithFocusedSearchEntryBlock;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "GlobalNavWithFocusedSearchEntryData", "Lcom/expedia/search/vo/GlobalNavWithFocusedSearchEntryBlock$GlobalNavWithFocusedSearchEntryData;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface GlobalNavWithFocusedSearchEntryBlock extends Block {

    /* compiled from: GlobalNavWithFocusedSearchEntryBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BlockViewType getBlockViewType(@NotNull GlobalNavWithFocusedSearchEntryBlock globalNavWithFocusedSearchEntryBlock) {
            return BlockViewType.GLOBAL_NAVIGATION_WITH_FOCUSED_SEARCH_ENTRY;
        }
    }

    /* compiled from: GlobalNavWithFocusedSearchEntryBlock.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/search/vo/GlobalNavWithFocusedSearchEntryBlock$GlobalNavWithFocusedSearchEntryData;", "Lcom/expedia/search/vo/GlobalNavWithFocusedSearchEntryBlock;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class GlobalNavWithFocusedSearchEntryData implements GlobalNavWithFocusedSearchEntryBlock {
        public static final int $stable = 0;

        @NotNull
        private final String id;

        /* JADX WARN: Multi-variable type inference failed */
        public GlobalNavWithFocusedSearchEntryData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ GlobalNavWithFocusedSearchEntryData copy$default(GlobalNavWithFocusedSearchEntryData globalNavWithFocusedSearchEntryData, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = globalNavWithFocusedSearchEntryData.id;
            }
            return globalNavWithFocusedSearchEntryData.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final GlobalNavWithFocusedSearchEntryData copy(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            return new GlobalNavWithFocusedSearchEntryData(id4);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GlobalNavWithFocusedSearchEntryData) && Intrinsics.m123810e(this.id, ((GlobalNavWithFocusedSearchEntryData) other).id);
        }

        @Override // com.expedia.search.p141vo.GlobalNavWithFocusedSearchEntryBlock, com.expedia.bookings.androidcommon.template.block.Block
        public BlockViewType getBlockViewType() {
            return DefaultImpls.getBlockViewType(this);
        }

        @Override // com.expedia.bookings.androidcommon.template.block.Block
        @NotNull
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "GlobalNavWithFocusedSearchEntryData(id=" + this.id + ")";
        }

        public GlobalNavWithFocusedSearchEntryData(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        public /* synthetic */ GlobalNavWithFocusedSearchEntryData(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? UIListItemIds.GLOBAL_NAV_WITH_FOCUSED_SEARCH_ENTRY : str);
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    BlockViewType getBlockViewType();
}
