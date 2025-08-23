package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J>\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\"\u0010\u0010¨\u0006#"}, m122960d2 = {"Lcom/expedia/cars/data/details/ImportantInfoItem;", "", "Ltl/j;", "analytics", "", "", "description", "name", "subtext", "<init>", "(Ltl/j;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ltl/j;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/String;", "component4", "copy", "(Ltl/j;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/cars/data/details/ImportantInfoItem;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/j;", "getAnalytics", "Ljava/util/List;", "getDescription", "Ljava/lang/String;", "getName", "getSubtext", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ImportantInfoItem {
    public static final int $stable = 8;

    @NotNull
    private final CarAnalytics analytics;

    @NotNull
    private final List<String> description;

    @NotNull
    private final String name;

    @NotNull
    private final String subtext;

    public ImportantInfoItem(@NotNull CarAnalytics analytics, @NotNull List<String> description, @NotNull String name, @NotNull String subtext) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subtext, "subtext");
        this.analytics = analytics;
        this.description = description;
        this.name = name;
        this.subtext = subtext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportantInfoItem copy$default(ImportantInfoItem importantInfoItem, CarAnalytics carAnalytics, List list, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carAnalytics = importantInfoItem.analytics;
        }
        if ((i14 & 2) != 0) {
            list = importantInfoItem.description;
        }
        if ((i14 & 4) != 0) {
            str = importantInfoItem.name;
        }
        if ((i14 & 8) != 0) {
            str2 = importantInfoItem.subtext;
        }
        return importantInfoItem.copy(carAnalytics, list, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<String> component2() {
        return this.description;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    @NotNull
    public final ImportantInfoItem copy(@NotNull CarAnalytics analytics, @NotNull List<String> description, @NotNull String name, @NotNull String subtext) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subtext, "subtext");
        return new ImportantInfoItem(analytics, description, name, subtext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImportantInfoItem)) {
            return false;
        }
        ImportantInfoItem importantInfoItem = (ImportantInfoItem) other;
        return Intrinsics.m123810e(this.analytics, importantInfoItem.analytics) && Intrinsics.m123810e(this.description, importantInfoItem.description) && Intrinsics.m123810e(this.name, importantInfoItem.name) && Intrinsics.m123810e(this.subtext, importantInfoItem.subtext);
    }

    @NotNull
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<String> getDescription() {
        return this.description;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSubtext() {
        return this.subtext;
    }

    public int hashCode() {
        return (((((this.analytics.hashCode() * 31) + this.description.hashCode()) * 31) + this.name.hashCode()) * 31) + this.subtext.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImportantInfoItem(analytics=" + this.analytics + ", description=" + this.description + ", name=" + this.name + ", subtext=" + this.subtext + ")";
    }
}
