package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/EssId;", "", "sourceName", "", "sourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSourceName", "()Ljava/lang/String;", "getSourceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class EssId {
    public static final int $stable = 0;
    private final String sourceId;
    private final String sourceName;

    /* JADX WARN: Multi-variable type inference failed */
    public EssId() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EssId copy$default(EssId essId, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = essId.sourceName;
        }
        if ((i14 & 2) != 0) {
            str2 = essId.sourceId;
        }
        return essId.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSourceName() {
        return this.sourceName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @NotNull
    public final EssId copy(String sourceName, String sourceId) {
        return new EssId(sourceName, sourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EssId)) {
            return false;
        }
        EssId essId = (EssId) other;
        return Intrinsics.m123810e(this.sourceName, essId.sourceName) && Intrinsics.m123810e(this.sourceId, essId.sourceId);
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public int hashCode() {
        String str = this.sourceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sourceId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EssId(sourceName=" + this.sourceName + ", sourceId=" + this.sourceId + ")";
    }

    public EssId(String str, String str2) {
        this.sourceName = str;
        this.sourceId = str2;
    }

    public /* synthetic */ EssId(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
    }
}
