package com.expedia.packages.shared.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.fp3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/packages/shared/data/TravelerDetail;", "", "", "age", "Lmd0/fp3;", "type", "<init>", "(Ljava/lang/Integer;Lmd0/fp3;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Lmd0/fp3;", "copy", "(Ljava/lang/Integer;Lmd0/fp3;)Lcom/expedia/packages/shared/data/TravelerDetail;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getAge", "Lmd0/fp3;", "getType", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TravelerDetail {
    public static final int $stable = 0;
    private final Integer age;

    @NotNull
    private final fp3 type;

    public TravelerDetail(Integer num, @NotNull fp3 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.age = num;
        this.type = type;
    }

    public static /* synthetic */ TravelerDetail copy$default(TravelerDetail travelerDetail, Integer num, fp3 fp3Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = travelerDetail.age;
        }
        if ((i14 & 2) != 0) {
            fp3Var = travelerDetail.type;
        }
        return travelerDetail.copy(num, fp3Var);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getAge() {
        return this.age;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final fp3 getType() {
        return this.type;
    }

    @NotNull
    public final TravelerDetail copy(Integer age, @NotNull fp3 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TravelerDetail(age, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerDetail)) {
            return false;
        }
        TravelerDetail travelerDetail = (TravelerDetail) other;
        return Intrinsics.m123810e(this.age, travelerDetail.age) && this.type == travelerDetail.type;
    }

    public final Integer getAge() {
        return this.age;
    }

    @NotNull
    public final fp3 getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.age;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerDetail(age=" + this.age + ", type=" + this.type + ")";
    }
}
