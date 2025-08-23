package jg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStoreContent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljg0/a;", "", "T", "", "versionCode", "data", "<init>", "(ILjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: jg0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DataStoreContent<T> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int versionCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final T data;

    public DataStoreContent(int i14, T t14) {
        this.versionCode = i14;
        this.data = t14;
    }

    /* renamed from: a */
    public final T m109295a() {
        return this.data;
    }

    /* renamed from: b, reason: from getter */
    public final int getVersionCode() {
        return this.versionCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStoreContent)) {
            return false;
        }
        DataStoreContent dataStoreContent = (DataStoreContent) other;
        return this.versionCode == dataStoreContent.versionCode && Intrinsics.m123810e(this.data, dataStoreContent.data);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.versionCode) * 31;
        T t14 = this.data;
        return iHashCode + (t14 == null ? 0 : t14.hashCode());
    }

    @NotNull
    public String toString() {
        return "DataStoreContent(versionCode=" + this.versionCode + ", data=" + this.data + ")";
    }
}
