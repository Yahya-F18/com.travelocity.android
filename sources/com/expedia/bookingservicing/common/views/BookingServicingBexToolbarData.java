package com.expedia.bookingservicing.common.views;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingBexToolbar.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookingservicing/common/views/BookingServicingBexToolbarData;", "", "title", "", "subTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BookingServicingBexToolbarData {
    public static final int $stable = 0;
    private final String subTitle;

    @NotNull
    private final String title;

    public BookingServicingBexToolbarData(@NotNull String title, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.subTitle = str;
    }

    public static /* synthetic */ BookingServicingBexToolbarData copy$default(BookingServicingBexToolbarData bookingServicingBexToolbarData, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = bookingServicingBexToolbarData.title;
        }
        if ((i14 & 2) != 0) {
            str2 = bookingServicingBexToolbarData.subTitle;
        }
        return bookingServicingBexToolbarData.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final BookingServicingBexToolbarData copy(@NotNull String title, String subTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new BookingServicingBexToolbarData(title, subTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingBexToolbarData)) {
            return false;
        }
        BookingServicingBexToolbarData bookingServicingBexToolbarData = (BookingServicingBexToolbarData) other;
        return Intrinsics.m123810e(this.title, bookingServicingBexToolbarData.title) && Intrinsics.m123810e(this.subTitle, bookingServicingBexToolbarData.subTitle);
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subTitle;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "BookingServicingBexToolbarData(title=" + this.title + ", subTitle=" + this.subTitle + ")";
    }
}
