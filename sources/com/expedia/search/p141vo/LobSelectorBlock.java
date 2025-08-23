package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import dq2.ProductSelectorGridList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LobSelectorBlock.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/search/vo/LobSelectorBlock;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "LobSelectorBlockData", "Lcom/expedia/search/vo/LobSelectorBlock$LobSelectorBlockData;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LobSelectorBlock extends Block {

    /* compiled from: LobSelectorBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BlockViewType getBlockViewType(@NotNull LobSelectorBlock lobSelectorBlock) {
            return Block.DefaultImpls.getBlockViewType(lobSelectorBlock);
        }
    }

    /* compiled from: LobSelectorBlock.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/search/vo/LobSelectorBlock$LobSelectorBlockData;", "Lcom/expedia/search/vo/LobSelectorBlock;", "Ldq2/f;", "productSelectorGridList", "", "id", "<init>", "(Ldq2/f;Ljava/lang/String;)V", "component1", "()Ldq2/f;", "component2", "()Ljava/lang/String;", "copy", "(Ldq2/f;Ljava/lang/String;)Lcom/expedia/search/vo/LobSelectorBlock$LobSelectorBlockData;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ldq2/f;", "getProductSelectorGridList", "Ljava/lang/String;", "getId", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LobSelectorBlockData implements LobSelectorBlock {
        public static final int $stable = 0;

        @NotNull
        private final String id;

        @NotNull
        private final ProductSelectorGridList productSelectorGridList;

        public LobSelectorBlockData(@NotNull ProductSelectorGridList productSelectorGridList, @NotNull String id4) {
            Intrinsics.checkNotNullParameter(productSelectorGridList, "productSelectorGridList");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.productSelectorGridList = productSelectorGridList;
            this.id = id4;
        }

        public static /* synthetic */ LobSelectorBlockData copy$default(LobSelectorBlockData lobSelectorBlockData, ProductSelectorGridList productSelectorGridList, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                productSelectorGridList = lobSelectorBlockData.productSelectorGridList;
            }
            if ((i14 & 2) != 0) {
                str = lobSelectorBlockData.id;
            }
            return lobSelectorBlockData.copy(productSelectorGridList, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ProductSelectorGridList getProductSelectorGridList() {
            return this.productSelectorGridList;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final LobSelectorBlockData copy(@NotNull ProductSelectorGridList productSelectorGridList, @NotNull String id4) {
            Intrinsics.checkNotNullParameter(productSelectorGridList, "productSelectorGridList");
            Intrinsics.checkNotNullParameter(id4, "id");
            return new LobSelectorBlockData(productSelectorGridList, id4);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LobSelectorBlockData)) {
                return false;
            }
            LobSelectorBlockData lobSelectorBlockData = (LobSelectorBlockData) other;
            return Intrinsics.m123810e(this.productSelectorGridList, lobSelectorBlockData.productSelectorGridList) && Intrinsics.m123810e(this.id, lobSelectorBlockData.id);
        }

        @Override // com.expedia.bookings.androidcommon.template.block.Block
        public BlockViewType getBlockViewType() {
            return DefaultImpls.getBlockViewType(this);
        }

        @Override // com.expedia.bookings.androidcommon.template.block.Block
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final ProductSelectorGridList getProductSelectorGridList() {
            return this.productSelectorGridList;
        }

        public int hashCode() {
            return (this.productSelectorGridList.hashCode() * 31) + this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "LobSelectorBlockData(productSelectorGridList=" + this.productSelectorGridList + ", id=" + this.id + ")";
        }

        public /* synthetic */ LobSelectorBlockData(ProductSelectorGridList productSelectorGridList, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(productSelectorGridList, (i14 & 2) != 0 ? "lob_selector" : str);
        }
    }
}
