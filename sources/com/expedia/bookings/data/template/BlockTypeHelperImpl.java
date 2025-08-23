package com.expedia.bookings.data.template;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlockTypeHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0006H\u0016R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/template/BlockTypeHelperImpl;", "Lcom/expedia/bookings/data/template/BlockTypeHelper;", "<init>", "()V", "map", "", "", "Lcom/expedia/bookings/data/template/BlockType;", "getMap", "()Ljava/util/Map;", "map$delegate", "Lkotlin/Lazy;", "blockType", "type", "blockTypeOrNull", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class BlockTypeHelperImpl implements BlockTypeHelper {

    /* renamed from: map$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy map = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.data.template.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BlockTypeHelperImpl.map_delegate$lambda$0();
        }
    });

    private final Map<String, BlockType> getMap() {
        return (Map) this.map.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map map_delegate$lambda$0() {
        BlockType[] blockTypeArrValues = BlockType.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(blockTypeArrValues.length), 16));
        for (BlockType blockType : blockTypeArrValues) {
            linkedHashMap.put(blockType.getType(), blockType);
        }
        return linkedHashMap;
    }

    @Override // com.expedia.bookings.data.template.BlockTypeHelper
    @NotNull
    public BlockType blockType(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (BlockType) C41077t.m123591k(getMap(), type);
    }

    @Override // com.expedia.bookings.data.template.BlockTypeHelper
    public BlockType blockTypeOrNull(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return getMap().get(type);
    }
}
