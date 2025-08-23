package com.expedia.bookings.data.template;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66206d2;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: BlockInfo.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tBE\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001d¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/data/template/BlockInfo;", "", "", "id", "Lcom/expedia/bookings/data/template/BlockType;", "type", "", "config", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/template/BlockType;Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/template/BlockType;Ljava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/template/BlockInfo;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/template/BlockType;", "component3", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/template/BlockType;Ljava/util/Map;)Lcom/expedia/bookings/data/template/BlockInfo;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/data/template/BlockType;", "getType", "Ljava/util/Map;", "getConfig", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class BlockInfo {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Map<String, String> config;

    @NotNull
    private final String id;

    @NotNull
    private final BlockType type;

    /* compiled from: BlockInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/template/BlockInfo$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/template/BlockInfo;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<BlockInfo> serializer() {
            return BlockInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        InterfaceC56343d<BlockType> interfaceC56343dSerializer = BlockType.INSTANCE.serializer();
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{null, interfaceC56343dSerializer, new C66195b1(c66302x2, c66302x2)};
    }

    public /* synthetic */ BlockInfo(int i14, String str, BlockType blockType, Map map, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, BlockInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = blockType;
        if ((i14 & 4) == 0) {
            this.config = C41077t.m123590j();
        } else {
            this.config = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BlockInfo copy$default(BlockInfo blockInfo, String str, BlockType blockType, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = blockInfo.id;
        }
        if ((i14 & 2) != 0) {
            blockType = blockInfo.type;
        }
        if ((i14 & 4) != 0) {
            map = blockInfo.config;
        }
        return blockInfo.copy(str, blockType, map);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(BlockInfo self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.id);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.type);
        if (!output.mo196960F(serialDesc, 2) && Intrinsics.m123810e(self.config, C41077t.m123590j())) {
            return;
        }
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.config);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final BlockType getType() {
        return this.type;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.config;
    }

    @NotNull
    public final BlockInfo copy(@NotNull String id4, @NotNull BlockType type, @NotNull Map<String, String> config) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        return new BlockInfo(id4, type, config);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockInfo)) {
            return false;
        }
        BlockInfo blockInfo = (BlockInfo) other;
        return Intrinsics.m123810e(this.id, blockInfo.id) && this.type == blockInfo.type && Intrinsics.m123810e(this.config, blockInfo.config);
    }

    @NotNull
    public final Map<String, String> getConfig() {
        return this.config;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final BlockType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.config.hashCode();
    }

    @NotNull
    public String toString() {
        return "BlockInfo(id=" + this.id + ", type=" + this.type + ", config=" + this.config + ")";
    }

    public BlockInfo(@NotNull String id4, @NotNull BlockType type, @NotNull Map<String, String> config) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        this.id = id4;
        this.type = type;
        this.config = config;
    }

    public /* synthetic */ BlockInfo(String str, BlockType blockType, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, blockType, (i14 & 4) != 0 ? C41077t.m123590j() : map);
    }
}
