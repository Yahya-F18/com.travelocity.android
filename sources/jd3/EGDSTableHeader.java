package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, m122960d2 = {"Ljd3/k;", "", "", "header", "sortIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getSortIdentifier", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTableHeader {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String sortIdentifier;

    public EGDSTableHeader(@NotNull String header, String str) {
        Intrinsics.checkNotNullParameter(header, "header");
        this.header = header;
        this.sortIdentifier = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTableHeader)) {
            return false;
        }
        EGDSTableHeader eGDSTableHeader = (EGDSTableHeader) other;
        return Intrinsics.m123810e(this.header, eGDSTableHeader.header) && Intrinsics.m123810e(this.sortIdentifier, eGDSTableHeader.sortIdentifier);
    }

    public int hashCode() {
        int iHashCode = this.header.hashCode() * 31;
        String str = this.sortIdentifier;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSTableHeader(header=" + this.header + ", sortIdentifier=" + this.sortIdentifier + ")";
    }

    public /* synthetic */ EGDSTableHeader(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2);
    }
}
