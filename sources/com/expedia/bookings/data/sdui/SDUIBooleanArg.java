package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIArg.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIBooleanArg;", "Lcom/expedia/bookings/data/sdui/SDUIArg;", "", "id", "", "value", "<init>", "(Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Boolean;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIBooleanArg extends SDUIArg<Boolean> {

    @NotNull
    private final String id;
    private final boolean value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUIBooleanArg(@NotNull String id4, boolean z14) {
        super(null);
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.value = z14;
    }

    public static /* synthetic */ SDUIBooleanArg copy$default(SDUIBooleanArg sDUIBooleanArg, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIBooleanArg.id;
        }
        if ((i14 & 2) != 0) {
            z14 = sDUIBooleanArg.value;
        }
        return sDUIBooleanArg.copy(str, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getValue() {
        return this.value;
    }

    @NotNull
    public final SDUIBooleanArg copy(@NotNull String id4, boolean value) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SDUIBooleanArg(id4, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIBooleanArg)) {
            return false;
        }
        SDUIBooleanArg sDUIBooleanArg = (SDUIBooleanArg) other;
        return Intrinsics.m123810e(this.id, sDUIBooleanArg.id) && this.value == sDUIBooleanArg.value;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIArg
    @NotNull
    public String getId() {
        return this.id;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.bookings.data.sdui.SDUIArg
    @NotNull
    public Boolean getValue() {
        return Boolean.valueOf(this.value);
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + Boolean.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "SDUIBooleanArg(id=" + this.id + ", value=" + this.value + ")";
    }
}
