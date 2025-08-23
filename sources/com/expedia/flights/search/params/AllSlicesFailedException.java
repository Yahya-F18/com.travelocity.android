package com.expedia.flights.search.params;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SliceHolder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/search/params/AllSlicesFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", GrowthMobileProviderImpl.MESSAGE, "", "data", "Lcom/expedia/flights/search/params/FlightsSearch;", "<init>", "(ILjava/lang/String;Lcom/expedia/flights/search/params/FlightsSearch;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "getData", "()Lcom/expedia/flights/search/params/FlightsSearch;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AllSlicesFailedException extends Exception {
    public static final int $stable = 8;
    private final int code;
    private final FlightsSearch data;
    private final String message;

    public AllSlicesFailedException() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ AllSlicesFailedException copy$default(AllSlicesFailedException allSlicesFailedException, int i14, String str, FlightsSearch flightsSearch, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = allSlicesFailedException.code;
        }
        if ((i15 & 2) != 0) {
            str = allSlicesFailedException.message;
        }
        if ((i15 & 4) != 0) {
            flightsSearch = allSlicesFailedException.data;
        }
        return allSlicesFailedException.copy(i14, str, flightsSearch);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component3, reason: from getter */
    public final FlightsSearch getData() {
        return this.data;
    }

    @NotNull
    public final AllSlicesFailedException copy(int code, String message, FlightsSearch data) {
        return new AllSlicesFailedException(code, message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllSlicesFailedException)) {
            return false;
        }
        AllSlicesFailedException allSlicesFailedException = (AllSlicesFailedException) other;
        return this.code == allSlicesFailedException.code && Intrinsics.m123810e(this.message, allSlicesFailedException.message) && Intrinsics.m123810e(this.data, allSlicesFailedException.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final FlightsSearch getData() {
        return this.data;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FlightsSearch flightsSearch = this.data;
        return iHashCode2 + (flightsSearch != null ? flightsSearch.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "AllSlicesFailedException(code=" + this.code + ", message=" + this.message + ", data=" + this.data + ")";
    }

    public /* synthetic */ AllSlicesFailedException(int i14, String str, FlightsSearch flightsSearch, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 235 : i14, (i15 & 2) != 0 ? null : str, (i15 & 4) != 0 ? null : flightsSearch);
    }

    public AllSlicesFailedException(int i14, String str, FlightsSearch flightsSearch) {
        this.code = i14;
        this.message = str;
        this.data = flightsSearch;
    }
}
