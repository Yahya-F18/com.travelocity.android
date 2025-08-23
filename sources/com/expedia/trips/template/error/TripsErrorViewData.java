package com.expedia.trips.template.error;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsErrorViewData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/trips/template/error/TripsErrorViewData;", "", "title", "", "heading", "description", "buttonLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getHeading", "getDescription", "getButtonLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsErrorViewData {
    public static final int $stable = 0;
    private final String buttonLabel;

    @NotNull
    private final String description;

    @NotNull
    private final String heading;
    private final String title;

    public TripsErrorViewData(String str, @NotNull String heading, @NotNull String description, String str2) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(description, "description");
        this.title = str;
        this.heading = heading;
        this.description = description;
        this.buttonLabel = str2;
    }

    public static /* synthetic */ TripsErrorViewData copy$default(TripsErrorViewData tripsErrorViewData, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsErrorViewData.title;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsErrorViewData.heading;
        }
        if ((i14 & 4) != 0) {
            str3 = tripsErrorViewData.description;
        }
        if ((i14 & 8) != 0) {
            str4 = tripsErrorViewData.buttonLabel;
        }
        return tripsErrorViewData.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    public final TripsErrorViewData copy(String title, @NotNull String heading, @NotNull String description, String buttonLabel) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(description, "description");
        return new TripsErrorViewData(title, heading, description, buttonLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsErrorViewData)) {
            return false;
        }
        TripsErrorViewData tripsErrorViewData = (TripsErrorViewData) other;
        return Intrinsics.m123810e(this.title, tripsErrorViewData.title) && Intrinsics.m123810e(this.heading, tripsErrorViewData.heading) && Intrinsics.m123810e(this.description, tripsErrorViewData.description) && Intrinsics.m123810e(this.buttonLabel, tripsErrorViewData.buttonLabel);
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str2 = this.buttonLabel;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsErrorViewData(title=" + this.title + ", heading=" + this.heading + ", description=" + this.description + ", buttonLabel=" + this.buttonLabel + ")";
    }

    public /* synthetic */ TripsErrorViewData(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, str2, str3, (i14 & 8) != 0 ? null : str4);
    }
}
