package ru;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechBadge.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lru/a;", "Lma/m0;", "", "__typename", "Lru/m;", "insurtechStandardBadge", "<init>", "(Ljava/lang/String;Lru/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lru/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lru/m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ru.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechBadge implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InsurtechStandardBadge insurtechStandardBadge;

    public InsurtechBadge(@NotNull String __typename, InsurtechStandardBadge insurtechStandardBadge) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.insurtechStandardBadge = insurtechStandardBadge;
    }

    /* renamed from: a, reason: from getter */
    public final InsurtechStandardBadge getInsurtechStandardBadge() {
        return this.insurtechStandardBadge;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechBadge)) {
            return false;
        }
        InsurtechBadge insurtechBadge = (InsurtechBadge) other;
        return Intrinsics.m123810e(this.__typename, insurtechBadge.__typename) && Intrinsics.m123810e(this.insurtechStandardBadge, insurtechBadge.insurtechStandardBadge);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        InsurtechStandardBadge insurtechStandardBadge = this.insurtechStandardBadge;
        return iHashCode + (insurtechStandardBadge == null ? 0 : insurtechStandardBadge.hashCode());
    }

    @NotNull
    public String toString() {
        return "InsurtechBadge(__typename=" + this.__typename + ", insurtechStandardBadge=" + this.insurtechStandardBadge + ")";
    }
}
