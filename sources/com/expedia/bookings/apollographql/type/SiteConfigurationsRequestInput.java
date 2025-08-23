package com.expedia.bookings.apollographql.type;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SiteConfigurationsRequestInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/SiteConfigurationsRequestInput;", "", "siteIds", "", "", "<init>", "(Ljava/util/List;)V", "getSiteIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SiteConfigurationsRequestInput {

    @NotNull
    private final List<Integer> siteIds;

    public SiteConfigurationsRequestInput(@NotNull List<Integer> siteIds) {
        Intrinsics.checkNotNullParameter(siteIds, "siteIds");
        this.siteIds = siteIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SiteConfigurationsRequestInput copy$default(SiteConfigurationsRequestInput siteConfigurationsRequestInput, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = siteConfigurationsRequestInput.siteIds;
        }
        return siteConfigurationsRequestInput.copy(list);
    }

    @NotNull
    public final List<Integer> component1() {
        return this.siteIds;
    }

    @NotNull
    public final SiteConfigurationsRequestInput copy(@NotNull List<Integer> siteIds) {
        Intrinsics.checkNotNullParameter(siteIds, "siteIds");
        return new SiteConfigurationsRequestInput(siteIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SiteConfigurationsRequestInput) && Intrinsics.m123810e(this.siteIds, ((SiteConfigurationsRequestInput) other).siteIds);
    }

    @NotNull
    public final List<Integer> getSiteIds() {
        return this.siteIds;
    }

    public int hashCode() {
        return this.siteIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "SiteConfigurationsRequestInput(siteIds=" + this.siteIds + ")";
    }
}
