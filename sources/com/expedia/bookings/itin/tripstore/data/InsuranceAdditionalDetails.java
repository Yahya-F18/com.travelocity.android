package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetails;", "", "content", "Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetailsContent;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetailsContent;)V", "getContent", "()Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetailsContent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class InsuranceAdditionalDetails {

    @NotNull
    private final InsuranceAdditionalDetailsContent content;

    public InsuranceAdditionalDetails(@NotNull InsuranceAdditionalDetailsContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
    }

    public static /* synthetic */ InsuranceAdditionalDetails copy$default(InsuranceAdditionalDetails insuranceAdditionalDetails, InsuranceAdditionalDetailsContent insuranceAdditionalDetailsContent, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            insuranceAdditionalDetailsContent = insuranceAdditionalDetails.content;
        }
        return insuranceAdditionalDetails.copy(insuranceAdditionalDetailsContent);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final InsuranceAdditionalDetailsContent getContent() {
        return this.content;
    }

    @NotNull
    public final InsuranceAdditionalDetails copy(@NotNull InsuranceAdditionalDetailsContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new InsuranceAdditionalDetails(content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InsuranceAdditionalDetails) && Intrinsics.m123810e(this.content, ((InsuranceAdditionalDetails) other).content);
    }

    @NotNull
    public final InsuranceAdditionalDetailsContent getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsuranceAdditionalDetails(content=" + this.content + ")";
    }
}
