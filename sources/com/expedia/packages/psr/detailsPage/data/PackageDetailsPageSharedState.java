package com.expedia.packages.psr.detailsPage.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightSearchCriteriaInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageDetailsPageSharedStateManager.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;", "", "", "sessionId", "priceToken", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/uy0;", "flightSearchCriteriaInput", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/w23;Lmd0/uy0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/w23;", "component4", "()Lmd0/uy0;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/w23;Lmd0/uy0;)Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSessionId", "getPriceToken", "Lmd0/w23;", "getPropertySearchCriteriaInput", "Lmd0/uy0;", "getFlightSearchCriteriaInput", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackageDetailsPageSharedState {
    public static final int $stable = 8;
    private final FlightSearchCriteriaInput flightSearchCriteriaInput;
    private final String priceToken;
    private final PropertySearchCriteriaInput propertySearchCriteriaInput;
    private final String sessionId;

    public PackageDetailsPageSharedState() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PackageDetailsPageSharedState copy$default(PackageDetailsPageSharedState packageDetailsPageSharedState, String str, String str2, PropertySearchCriteriaInput propertySearchCriteriaInput, FlightSearchCriteriaInput uy0Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packageDetailsPageSharedState.sessionId;
        }
        if ((i14 & 2) != 0) {
            str2 = packageDetailsPageSharedState.priceToken;
        }
        if ((i14 & 4) != 0) {
            propertySearchCriteriaInput = packageDetailsPageSharedState.propertySearchCriteriaInput;
        }
        if ((i14 & 8) != 0) {
            uy0Var = packageDetailsPageSharedState.flightSearchCriteriaInput;
        }
        return packageDetailsPageSharedState.copy(str, str2, propertySearchCriteriaInput, uy0Var);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPriceToken() {
        return this.priceToken;
    }

    /* renamed from: component3, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    /* renamed from: component4, reason: from getter */
    public final FlightSearchCriteriaInput getFlightSearchCriteriaInput() {
        return this.flightSearchCriteriaInput;
    }

    @NotNull
    public final PackageDetailsPageSharedState copy(String sessionId, String priceToken, PropertySearchCriteriaInput propertySearchCriteriaInput, FlightSearchCriteriaInput flightSearchCriteriaInput) {
        return new PackageDetailsPageSharedState(sessionId, priceToken, propertySearchCriteriaInput, flightSearchCriteriaInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageDetailsPageSharedState)) {
            return false;
        }
        PackageDetailsPageSharedState packageDetailsPageSharedState = (PackageDetailsPageSharedState) other;
        return Intrinsics.m123810e(this.sessionId, packageDetailsPageSharedState.sessionId) && Intrinsics.m123810e(this.priceToken, packageDetailsPageSharedState.priceToken) && Intrinsics.m123810e(this.propertySearchCriteriaInput, packageDetailsPageSharedState.propertySearchCriteriaInput) && Intrinsics.m123810e(this.flightSearchCriteriaInput, packageDetailsPageSharedState.flightSearchCriteriaInput);
    }

    public final FlightSearchCriteriaInput getFlightSearchCriteriaInput() {
        return this.flightSearchCriteriaInput;
    }

    public final String getPriceToken() {
        return this.priceToken;
    }

    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.priceToken;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.propertySearchCriteriaInput;
        int iHashCode3 = (iHashCode2 + (propertySearchCriteriaInput == null ? 0 : propertySearchCriteriaInput.hashCode())) * 31;
        FlightSearchCriteriaInput uy0Var = this.flightSearchCriteriaInput;
        return iHashCode3 + (uy0Var != null ? uy0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageDetailsPageSharedState(sessionId=" + this.sessionId + ", priceToken=" + this.priceToken + ", propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ", flightSearchCriteriaInput=" + this.flightSearchCriteriaInput + ")";
    }

    public PackageDetailsPageSharedState(String str, String str2, PropertySearchCriteriaInput propertySearchCriteriaInput, FlightSearchCriteriaInput uy0Var) {
        this.sessionId = str;
        this.priceToken = str2;
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
        this.flightSearchCriteriaInput = uy0Var;
    }

    public /* synthetic */ PackageDetailsPageSharedState(String str, String str2, PropertySearchCriteriaInput propertySearchCriteriaInput, FlightSearchCriteriaInput uy0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : propertySearchCriteriaInput, (i14 & 8) != 0 ? null : uy0Var);
    }
}
