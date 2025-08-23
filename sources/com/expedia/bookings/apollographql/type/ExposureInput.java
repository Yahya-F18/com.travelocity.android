package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExposureInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/ExposureInput;", "", "bucket", "", "id", "", "<init>", "(ILjava/lang/String;)V", "getBucket", "()I", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ExposureInput {
    private final int bucket;

    @NotNull
    private final String id;

    public ExposureInput(int i14, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.bucket = i14;
        this.id = id4;
    }

    public static /* synthetic */ ExposureInput copy$default(ExposureInput exposureInput, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = exposureInput.bucket;
        }
        if ((i15 & 2) != 0) {
            str = exposureInput.id;
        }
        return exposureInput.copy(i14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBucket() {
        return this.bucket;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ExposureInput copy(int bucket, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new ExposureInput(bucket, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExposureInput)) {
            return false;
        }
        ExposureInput exposureInput = (ExposureInput) other;
        return this.bucket == exposureInput.bucket && Intrinsics.m123810e(this.id, exposureInput.id);
    }

    public final int getBucket() {
        return this.bucket;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return (Integer.hashCode(this.bucket) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExposureInput(bucket=" + this.bucket + ", id=" + this.id + ")";
    }
}
