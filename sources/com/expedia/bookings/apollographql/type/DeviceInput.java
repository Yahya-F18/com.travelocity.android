package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/DeviceInput;", "", "type", "Lcom/expedia/bookings/apollographql/type/DeviceType;", "<init>", "(Lcom/expedia/bookings/apollographql/type/DeviceType;)V", "getType", "()Lcom/expedia/bookings/apollographql/type/DeviceType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DeviceInput {

    @NotNull
    private final DeviceType type;

    public DeviceInput(@NotNull DeviceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public static /* synthetic */ DeviceInput copy$default(DeviceInput deviceInput, DeviceType deviceType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            deviceType = deviceInput.type;
        }
        return deviceInput.copy(deviceType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DeviceType getType() {
        return this.type;
    }

    @NotNull
    public final DeviceInput copy(@NotNull DeviceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new DeviceInput(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeviceInput) && this.type == ((DeviceInput) other).type;
    }

    @NotNull
    public final DeviceType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceInput(type=" + this.type + ")";
    }
}
