package com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTypeaheadResponse.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterValue;", "", "externalId", "", TabElement.JSON_PROPERTY_DISPLAY_NAME, "refinementGroupSet", "", "legacyId", "legacyValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getExternalId", "()Ljava/lang/String;", "getDisplayName", "getRefinementGroupSet", "()Ljava/util/List;", "getLegacyId", "getLegacyValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class FilterValue {
    public static final int $stable = 8;

    @NotNull
    private final String displayName;

    @NotNull
    private final String externalId;

    @NotNull
    private final String legacyId;

    @NotNull
    private final String legacyValue;

    @NotNull
    private final List<String> refinementGroupSet;

    public FilterValue(@NotNull String externalId, @NotNull String displayName, @NotNull List<String> refinementGroupSet, @NotNull String legacyId, @NotNull String legacyValue) {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(refinementGroupSet, "refinementGroupSet");
        Intrinsics.checkNotNullParameter(legacyId, "legacyId");
        Intrinsics.checkNotNullParameter(legacyValue, "legacyValue");
        this.externalId = externalId;
        this.displayName = displayName;
        this.refinementGroupSet = refinementGroupSet;
        this.legacyId = legacyId;
        this.legacyValue = legacyValue;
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

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final List<String> component3() {
        return this.refinementGroupSet;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLegacyId() {
        return this.legacyId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getLegacyValue() {
        return this.legacyValue;
    }

    @NotNull
    public final FilterValue copy(@NotNull String externalId, @NotNull String displayName, @NotNull List<String> refinementGroupSet, @NotNull String legacyId, @NotNull String legacyValue) {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(refinementGroupSet, "refinementGroupSet");
        Intrinsics.checkNotNullParameter(legacyId, "legacyId");
        Intrinsics.checkNotNullParameter(legacyValue, "legacyValue");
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

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getExternalId() {
        return this.externalId;
    }

    @NotNull
    public final String getLegacyId() {
        return this.legacyId;
    }

    @NotNull
    public final String getLegacyValue() {
        return this.legacyValue;
    }

    @NotNull
    public final List<String> getRefinementGroupSet() {
        return this.refinementGroupSet;
    }

    public int hashCode() {
        return (((((((this.externalId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.refinementGroupSet.hashCode()) * 31) + this.legacyId.hashCode()) * 31) + this.legacyValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "FilterValue(externalId=" + this.externalId + ", displayName=" + this.displayName + ", refinementGroupSet=" + this.refinementGroupSet + ", legacyId=" + this.legacyId + ", legacyValue=" + this.legacyValue + ")";
    }
}
