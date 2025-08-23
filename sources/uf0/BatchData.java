package uf0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import ff0.RawBatchEvent;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BatchData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Luf0/d;", "", "Luf0/e;", "id", "", "Lff0/f;", "data", "", Key.METADATA, "<init>", "(Luf0/e;Ljava/util/List;[B)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luf0/e;", "b", "()Luf0/e;", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[B", "()[B", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: uf0.d, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BatchData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BatchId id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RawBatchEvent> data;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final byte[] metadata;

    public BatchData(@NotNull BatchId id4, @NotNull List<RawBatchEvent> data, byte[] bArr) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        this.id = id4;
        this.data = data;
        this.metadata = bArr;
    }

    @NotNull
    /* renamed from: a */
    public final List<RawBatchEvent> m236852a() {
        return this.data;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BatchId getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final byte[] getMetadata() {
        return this.metadata;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(BatchData.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.core.internal.persistence.BatchData");
        BatchData batchData = (BatchData) other;
        if (!Intrinsics.m123810e(this.id, batchData.id) || !Intrinsics.m123810e(this.data, batchData.data)) {
            return false;
        }
        byte[] bArr = this.metadata;
        if (bArr != null) {
            byte[] bArr2 = batchData.metadata;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (batchData.metadata != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.data.hashCode()) * 31;
        byte[] bArr = this.metadata;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    @NotNull
    public String toString() {
        return "BatchData(id=" + this.id + ", data=" + this.data + ", metadata=" + Arrays.toString(this.metadata) + ")";
    }
}
