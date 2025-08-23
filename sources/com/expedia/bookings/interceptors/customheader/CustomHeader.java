package com.expedia.bookings.interceptors.customheader;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomHeaderModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/customheader/CustomHeader;", "", "name", "", "property", "Lcom/expedia/bookings/interceptors/customheader/CustomHeaderData;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/interceptors/customheader/CustomHeaderData;)V", "getName", "()Ljava/lang/String;", "getProperty", "()Lcom/expedia/bookings/interceptors/customheader/CustomHeaderData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CustomHeader {
    public static final int $stable = 0;

    @NotNull
    private final String name;

    @NotNull
    private final CustomHeaderData property;

    public CustomHeader(@NotNull String name, @NotNull CustomHeaderData property) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(property, "property");
        this.name = name;
        this.property = property;
    }

    public static /* synthetic */ CustomHeader copy$default(CustomHeader customHeader, String str, CustomHeaderData customHeaderData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = customHeader.name;
        }
        if ((i14 & 2) != 0) {
            customHeaderData = customHeader.property;
        }
        return customHeader.copy(str, customHeaderData);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CustomHeaderData getProperty() {
        return this.property;
    }

    @NotNull
    public final CustomHeader copy(@NotNull String name, @NotNull CustomHeaderData property) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(property, "property");
        return new CustomHeader(name, property);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomHeader)) {
            return false;
        }
        CustomHeader customHeader = (CustomHeader) other;
        return Intrinsics.m123810e(this.name, customHeader.name) && Intrinsics.m123810e(this.property, customHeader.property);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final CustomHeaderData getProperty() {
        return this.property;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.property.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomHeader(name=" + this.name + ", property=" + this.property + ")";
    }
}
