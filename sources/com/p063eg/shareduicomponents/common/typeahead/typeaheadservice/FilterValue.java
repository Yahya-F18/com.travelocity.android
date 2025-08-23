package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterValue;", "", "externalId", "", TabElement.JSON_PROPERTY_DISPLAY_NAME, "refinementGroupSet", "", "legacyId", "legacyValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getExternalId", "()Ljava/lang/String;", "getDisplayName", "getRefinementGroupSet", "()Ljava/util/List;", "getLegacyId", "getLegacyValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class FilterValue {
    public static final int $stable = 8;
    private final String displayName;
    private final String externalId;
    private final String legacyId;
    private final String legacyValue;
    private final List<String> refinementGroupSet;

    public FilterValue(String str, String str2, List<String> list, String str3, String str4) {
        this.externalId = str;
        this.displayName = str2;
        this.refinementGroupSet = list;
        this.legacyId = str3;
        this.legacyValue = str4;
    }

    public static /* synthetic */ FilterValue copy$default(FilterValue filterValue, String str, String str2, List list, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = filterValue.externalId;
        }
        if ((i14 & 2) != 0) {
            str2 = filterValue.displayName;
        }
        if ((i14 & 4) != 0) {
            list = filterValue.refinementGroupSet;
        }
        if ((i14 & 8) != 0) {
            str3 = filterValue.legacyId;
        }
        if ((i14 & 16) != 0) {
            str4 = filterValue.legacyValue;
        }
        String str5 = str4;
        List list2 = list;
        return filterValue.copy(str, str2, list2, str3, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final List<String> component3() {
        return this.refinementGroupSet;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLegacyId() {
        return this.legacyId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLegacyValue() {
        return this.legacyValue;
    }

    @NotNull
    public final FilterValue copy(String externalId, String displayName, List<String> refinementGroupSet, String legacyId, String legacyValue) {
        return new FilterValue(externalId, displayName, refinementGroupSet, legacyId, legacyValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterValue)) {
            return false;
        }
        FilterValue filterValue = (FilterValue) other;
        return Intrinsics.m123810e(this.externalId, filterValue.externalId) && Intrinsics.m123810e(this.displayName, filterValue.displayName) && Intrinsics.m123810e(this.refinementGroupSet, filterValue.refinementGroupSet) && Intrinsics.m123810e(this.legacyId, filterValue.legacyId) && Intrinsics.m123810e(this.legacyValue, filterValue.legacyValue);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getExternalId() {
        return this.externalId;
    }

    public final String getLegacyId() {
        return this.legacyId;
    }

    public final String getLegacyValue() {
        return this.legacyValue;
    }

    public final List<String> getRefinementGroupSet() {
        return this.refinementGroupSet;
    }

    public int hashCode() {
        String str = this.externalId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.refinementGroupSet;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.legacyId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.legacyValue;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FilterValue(externalId=" + this.externalId + ", displayName=" + this.displayName + ", refinementGroupSet=" + this.refinementGroupSet + ", legacyId=" + this.legacyId + ", legacyValue=" + this.legacyValue + ")";
    }

    public /* synthetic */ FilterValue(String str, String str2, List list, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, list, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4);
    }
}
