package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/data/details/ImportantInfo;", "", "importantInfoItems", "", "Lcom/expedia/cars/data/details/ImportantInfoItem;", "infos", "", "rulesAndRestrictions", "Lcom/expedia/cars/data/details/CarActionableItem;", "title", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/expedia/cars/data/details/CarActionableItem;Ljava/lang/String;)V", "getImportantInfoItems", "()Ljava/util/List;", "getInfos", "getRulesAndRestrictions", "()Lcom/expedia/cars/data/details/CarActionableItem;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ImportantInfo {
    public static final int $stable = 8;

    @NotNull
    private final List<ImportantInfoItem> importantInfoItems;

    @NotNull
    private final List<String> infos;

    @NotNull
    private final CarActionableItem rulesAndRestrictions;

    @NotNull
    private final String title;

    public ImportantInfo(@NotNull List<ImportantInfoItem> importantInfoItems, @NotNull List<String> infos, @NotNull CarActionableItem rulesAndRestrictions, @NotNull String title) {
        Intrinsics.checkNotNullParameter(importantInfoItems, "importantInfoItems");
        Intrinsics.checkNotNullParameter(infos, "infos");
        Intrinsics.checkNotNullParameter(rulesAndRestrictions, "rulesAndRestrictions");
        Intrinsics.checkNotNullParameter(title, "title");
        this.importantInfoItems = importantInfoItems;
        this.infos = infos;
        this.rulesAndRestrictions = rulesAndRestrictions;
        this.title = title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportantInfo copy$default(ImportantInfo importantInfo, List list, List list2, CarActionableItem carActionableItem, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = importantInfo.importantInfoItems;
        }
        if ((i14 & 2) != 0) {
            list2 = importantInfo.infos;
        }
        if ((i14 & 4) != 0) {
            carActionableItem = importantInfo.rulesAndRestrictions;
        }
        if ((i14 & 8) != 0) {
            str = importantInfo.title;
        }
        return importantInfo.copy(list, list2, carActionableItem, str);
    }

    @NotNull
    public final List<ImportantInfoItem> component1() {
        return this.importantInfoItems;
    }

    @NotNull
    public final List<String> component2() {
        return this.infos;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final CarActionableItem getRulesAndRestrictions() {
        return this.rulesAndRestrictions;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ImportantInfo copy(@NotNull List<ImportantInfoItem> importantInfoItems, @NotNull List<String> infos, @NotNull CarActionableItem rulesAndRestrictions, @NotNull String title) {
        Intrinsics.checkNotNullParameter(importantInfoItems, "importantInfoItems");
        Intrinsics.checkNotNullParameter(infos, "infos");
        Intrinsics.checkNotNullParameter(rulesAndRestrictions, "rulesAndRestrictions");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ImportantInfo(importantInfoItems, infos, rulesAndRestrictions, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImportantInfo)) {
            return false;
        }
        ImportantInfo importantInfo = (ImportantInfo) other;
        return Intrinsics.m123810e(this.importantInfoItems, importantInfo.importantInfoItems) && Intrinsics.m123810e(this.infos, importantInfo.infos) && Intrinsics.m123810e(this.rulesAndRestrictions, importantInfo.rulesAndRestrictions) && Intrinsics.m123810e(this.title, importantInfo.title);
    }

    @NotNull
    public final List<ImportantInfoItem> getImportantInfoItems() {
        return this.importantInfoItems;
    }

    @NotNull
    public final List<String> getInfos() {
        return this.infos;
    }

    @NotNull
    public final CarActionableItem getRulesAndRestrictions() {
        return this.rulesAndRestrictions;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.importantInfoItems.hashCode() * 31) + this.infos.hashCode()) * 31) + this.rulesAndRestrictions.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImportantInfo(importantInfoItems=" + this.importantInfoItems + ", infos=" + this.infos + ", rulesAndRestrictions=" + this.rulesAndRestrictions + ", title=" + this.title + ")";
    }
}
