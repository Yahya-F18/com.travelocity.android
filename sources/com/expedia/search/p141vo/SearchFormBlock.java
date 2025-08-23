package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormBlock.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0006R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/search/vo/SearchFormBlock;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "LodgingSearchFormBlock", "Lcom/expedia/search/vo/SearchFormBlock$LodgingSearchFormBlock;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchFormBlock extends Block {

    /* compiled from: SearchFormBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BlockViewType getBlockViewType(@NotNull SearchFormBlock searchFormBlock) {
            return BlockViewType.SEARCH_FORM;
        }
    }

    /* compiled from: SearchFormBlock.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/search/vo/SearchFormBlock$LodgingSearchFormBlock;", "Lcom/expedia/search/vo/SearchFormBlock;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LodgingSearchFormBlock implements SearchFormBlock {
        public static final int $stable = 0;

        @NotNull
        private final String id;

        /* JADX WARN: Multi-variable type inference failed */
        public LodgingSearchFormBlock() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ LodgingSearchFormBlock copy$default(LodgingSearchFormBlock lodgingSearchFormBlock, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = lodgingSearchFormBlock.id;
            }
            return lodgingSearchFormBlock.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final LodgingSearchFormBlock copy(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            return new LodgingSearchFormBlock(id4);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LodgingSearchFormBlock) && Intrinsics.m123810e(this.id, ((LodgingSearchFormBlock) other).id);
        }

        @Override // com.expedia.search.p141vo.SearchFormBlock, com.expedia.bookings.androidcommon.template.block.Block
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
            return "LodgingSearchFormBlock(id=" + this.id + ")";
        }

        public LodgingSearchFormBlock(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        public /* synthetic */ LodgingSearchFormBlock(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "lodging_search_form" : str);
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    BlockViewType getBlockViewType();
}
