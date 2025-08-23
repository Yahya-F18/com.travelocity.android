package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Country;", "", "name", "", "isoCode2", "isoCode3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getIsoCode2", "getIsoCode3", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class Country {
    public static final int $stable = 0;
    private final String isoCode2;
    private final String isoCode3;
    private final String name;

    public Country() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Country copy$default(Country country, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = country.name;
        }
        if ((i14 & 2) != 0) {
            str2 = country.isoCode2;
        }
        if ((i14 & 4) != 0) {
            str3 = country.isoCode3;
        }
        return country.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIsoCode2() {
        return this.isoCode2;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIsoCode3() {
        return this.isoCode3;
    }

    @NotNull
    public final Country copy(String name, String isoCode2, String isoCode3) {
        return new Country(name, isoCode2, isoCode3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Country)) {
            return false;
        }
        Country country = (Country) other;
        return Intrinsics.m123810e(this.name, country.name) && Intrinsics.m123810e(this.isoCode2, country.isoCode2) && Intrinsics.m123810e(this.isoCode3, country.isoCode3);
    }

    public final String getIsoCode2() {
        return this.isoCode2;
    }

    public final String getIsoCode3() {
        return this.isoCode3;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.isoCode2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.isoCode3;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Country(name=" + this.name + ", isoCode2=" + this.isoCode2 + ", isoCode3=" + this.isoCode3 + ")";
    }

    public Country(String str, String str2, String str3) {
        this.name = str;
        this.isoCode2 = str2;
        this.isoCode3 = str3;
    }

    public /* synthetic */ Country(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
