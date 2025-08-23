package g80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchContextCreatedResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lg80/d;", "Lma/m0;", "", "redirectUrl", "Lmd0/uq4;", "target", "<init>", "(Ljava/lang/String;Lmd0/uq4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/uq4;", "b", "()Lmd0/uq4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g80.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SearchContextCreatedResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String redirectUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final uq4 target;

    public SearchContextCreatedResponse(String str, uq4 uq4Var) {
        this.redirectUrl = str;
        this.target = uq4Var;
    }

    /* renamed from: a, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    /* renamed from: b, reason: from getter */
    public final uq4 getTarget() {
        return this.target;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchContextCreatedResponse)) {
            return false;
        }
        SearchContextCreatedResponse searchContextCreatedResponse = (SearchContextCreatedResponse) other;
        return Intrinsics.m123810e(this.redirectUrl, searchContextCreatedResponse.redirectUrl) && this.target == searchContextCreatedResponse.target;
    }

    public int hashCode() {
        String str = this.redirectUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        uq4 uq4Var = this.target;
        return iHashCode + (uq4Var != null ? uq4Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchContextCreatedResponse(redirectUrl=" + this.redirectUrl + ", target=" + this.target + ")";
    }
}
