package ug2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomRateData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lug2/a;", "", "Lug2/d;", "header", "", "Lug2/e;", "items", "Lug2/c;", "expando", "<init>", "(Lug2/d;Ljava/util/List;Lug2/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lug2/d;", "b", "()Lug2/d;", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lug2/c;", "()Lug2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ug2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RoomRateData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final RoomRateHeader header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RoomRateItem> items;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final RoomRateExpando expando;

    public RoomRateData(@NotNull RoomRateHeader header, @NotNull List<RoomRateItem> items, RoomRateExpando roomRateExpando) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(items, "items");
        this.header = header;
        this.items = items;
        this.expando = roomRateExpando;
    }

    /* renamed from: a, reason: from getter */
    public final RoomRateExpando getExpando() {
        return this.expando;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final RoomRateHeader getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: c */
    public final List<RoomRateItem> m236899c() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomRateData)) {
            return false;
        }
        RoomRateData roomRateData = (RoomRateData) other;
        return Intrinsics.m123810e(this.header, roomRateData.header) && Intrinsics.m123810e(this.items, roomRateData.items) && Intrinsics.m123810e(this.expando, roomRateData.expando);
    }

    public int hashCode() {
        int iHashCode = ((this.header.hashCode() * 31) + this.items.hashCode()) * 31;
        RoomRateExpando roomRateExpando = this.expando;
        return iHashCode + (roomRateExpando == null ? 0 : roomRateExpando.hashCode());
    }

    @NotNull
    public String toString() {
        return "RoomRateData(header=" + this.header + ", items=" + this.items + ", expando=" + this.expando + ")";
    }
}
