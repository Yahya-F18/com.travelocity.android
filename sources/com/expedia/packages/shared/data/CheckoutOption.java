package com.expedia.packages.shared.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.j00;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/packages/shared/data/CheckoutOption;", "", "Lmd0/j00;", "type", "", "value", "<init>", "(Lmd0/j00;Ljava/lang/String;)V", "component1", "()Lmd0/j00;", "component2", "()Ljava/lang/String;", "copy", "(Lmd0/j00;Ljava/lang/String;)Lcom/expedia/packages/shared/data/CheckoutOption;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/j00;", "getType", "Ljava/lang/String;", "getValue", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class CheckoutOption {
    public static final int $stable = 0;

    @NotNull
    private final j00 type;

    @NotNull
    private final String value;

    public CheckoutOption(@NotNull j00 type, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.type = type;
        this.value = value;
    }

    public static /* synthetic */ CheckoutOption copy$default(CheckoutOption checkoutOption, j00 j00Var, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j00Var = checkoutOption.type;
        }
        if ((i14 & 2) != 0) {
            str = checkoutOption.value;
        }
        return checkoutOption.copy(j00Var, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final j00 getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final CheckoutOption copy(@NotNull j00 type, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        return new CheckoutOption(type, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutOption)) {
            return false;
        }
        CheckoutOption checkoutOption = (CheckoutOption) other;
        return this.type == checkoutOption.type && Intrinsics.m123810e(this.value, checkoutOption.value);
    }

    @NotNull
    public final j00 getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutOption(type=" + this.type + ", value=" + this.value + ")";
    }
}
