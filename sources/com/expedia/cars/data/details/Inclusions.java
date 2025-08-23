package com.expedia.cars.data.details;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/data/details/Inclusions;", "", "Ltl/j;", "analytics", "", "description", OTUXParamsKeys.OT_UX_SUMMARY, "title", "<init>", "(Ltl/j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ltl/j;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ltl/j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/cars/data/details/Inclusions;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/j;", "getAnalytics", "Ljava/lang/String;", "getDescription", "getSummary", "getTitle", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Inclusions {
    public static final int $stable = CarAnalytics.f294720g;

    @NotNull
    private final CarAnalytics analytics;
    private final String description;
    private final String summary;

    @NotNull
    private final String title;

    public Inclusions(@NotNull CarAnalytics analytics, String str, String str2, @NotNull String title) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(title, "title");
        this.analytics = analytics;
        this.description = str;
        this.summary = str2;
        this.title = title;
    }

    public static /* synthetic */ Inclusions copy$default(Inclusions inclusions, CarAnalytics carAnalytics, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carAnalytics = inclusions.analytics;
        }
        if ((i14 & 2) != 0) {
            str = inclusions.description;
        }
        if ((i14 & 4) != 0) {
            str2 = inclusions.summary;
        }
        if ((i14 & 8) != 0) {
            str3 = inclusions.title;
        }
        return inclusions.copy(carAnalytics, str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final Inclusions copy(@NotNull CarAnalytics analytics, String description, String summary, @NotNull String title) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(title, "title");
        return new Inclusions(analytics, description, summary, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Inclusions)) {
            return false;
        }
        Inclusions inclusions = (Inclusions) other;
        return Intrinsics.m123810e(this.analytics, inclusions.analytics) && Intrinsics.m123810e(this.description, inclusions.description) && Intrinsics.m123810e(this.summary, inclusions.summary) && Intrinsics.m123810e(this.title, inclusions.title);
    }

    @NotNull
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.analytics.hashCode() * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.summary;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "Inclusions(analytics=" + this.analytics + ", description=" + this.description + ", summary=" + this.summary + ", title=" + this.title + ")";
    }
}
