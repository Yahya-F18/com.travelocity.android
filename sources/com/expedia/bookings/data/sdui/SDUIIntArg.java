package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIArg.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIIntArg;", "Lcom/expedia/bookings/data/sdui/SDUIArg;", "", "id", "", "value", "<init>", "(Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Integer;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIIntArg extends SDUIArg<Integer> {

    @NotNull
    private final String id;
    private final int value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUIIntArg(@NotNull String id4, int i14) {
        super(null);
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.value = i14;
    }

    public static /* synthetic */ SDUIIntArg copy$default(SDUIIntArg sDUIIntArg, String str, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = sDUIIntArg.id;
        }
        if ((i15 & 2) != 0) {
            i14 = sDUIIntArg.value;
        }
        return sDUIIntArg.copy(str, i14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @NotNull
    public final SDUIIntArg copy(@NotNull String id4, int value) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SDUIIntArg(id4, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIIntArg)) {
            return false;
        }
        SDUIIntArg sDUIIntArg = (SDUIIntArg) other;
        return Intrinsics.m123810e(this.id, sDUIIntArg.id) && this.value == sDUIIntArg.value;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIArg
    @NotNull
    public String getId() {
        return this.id;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.bookings.data.sdui.SDUIArg
    @NotNull
    public Integer getValue() {
        return Integer.valueOf(this.value);
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + Integer.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "SDUIIntArg(id=" + this.id + ", value=" + this.value + ")";
    }
}
