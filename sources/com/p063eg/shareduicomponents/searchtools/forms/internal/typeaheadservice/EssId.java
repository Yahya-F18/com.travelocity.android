package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;", "", "sourceName", "", "sourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSourceName", "()Ljava/lang/String;", "getSourceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class EssId {
    public static final int $stable = 0;

    @NotNull
    private final String sourceId;

    @NotNull
    private final String sourceName;

    public EssId(@NotNull String sourceName, @NotNull String sourceId) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        this.sourceName = sourceName;
        this.sourceId = sourceId;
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

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSourceName() {
        return this.sourceName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @NotNull
    public final EssId copy(@NotNull String sourceName, @NotNull String sourceId) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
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

    @NotNull
    public final String getSourceId() {
        return this.sourceId;
    }

    @NotNull
    public final String getSourceName() {
        return this.sourceName;
    }

    public int hashCode() {
        return (this.sourceName.hashCode() * 31) + this.sourceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "EssId(sourceName=" + this.sourceName + ", sourceId=" + this.sourceId + ")";
    }
}
