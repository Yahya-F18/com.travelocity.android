package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutDomainInfoInput.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CheckoutDomainInfoInput;", "", "name", "", "refId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getRefId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CheckoutDomainInfoInput {

    @NotNull
    private final String name;

    @NotNull
    private final String refId;

    public CheckoutDomainInfoInput(@NotNull String name, @NotNull String refId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(refId, "refId");
        this.name = name;
        this.refId = refId;
    }

    public static /* synthetic */ CheckoutDomainInfoInput copy$default(CheckoutDomainInfoInput checkoutDomainInfoInput, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = checkoutDomainInfoInput.name;
        }
        if ((i14 & 2) != 0) {
            str2 = checkoutDomainInfoInput.refId;
        }
        return checkoutDomainInfoInput.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    @NotNull
    public final CheckoutDomainInfoInput copy(@NotNull String name, @NotNull String refId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(refId, "refId");
        return new CheckoutDomainInfoInput(name, refId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutDomainInfoInput)) {
            return false;
        }
        CheckoutDomainInfoInput checkoutDomainInfoInput = (CheckoutDomainInfoInput) other;
        return Intrinsics.m123810e(this.name, checkoutDomainInfoInput.name) && Intrinsics.m123810e(this.refId, checkoutDomainInfoInput.refId);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getRefId() {
        return this.refId;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.refId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutDomainInfoInput(name=" + this.name + ", refId=" + this.refId + ")";
    }
}
