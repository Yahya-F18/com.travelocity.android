package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/data/details/RentalProtectionInfo;", "", "rentalProtectionCardList", "", "Lcom/expedia/cars/data/details/RentalProtectionCard;", "title", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getRentalProtectionCardList", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RentalProtectionInfo {
    public static final int $stable = 8;

    @NotNull
    private final List<RentalProtectionCard> rentalProtectionCardList;

    @NotNull
    private final String title;

    public RentalProtectionInfo(@NotNull List<RentalProtectionCard> rentalProtectionCardList, @NotNull String title) {
        Intrinsics.checkNotNullParameter(rentalProtectionCardList, "rentalProtectionCardList");
        Intrinsics.checkNotNullParameter(title, "title");
        this.rentalProtectionCardList = rentalProtectionCardList;
        this.title = title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RentalProtectionInfo copy$default(RentalProtectionInfo rentalProtectionInfo, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = rentalProtectionInfo.rentalProtectionCardList;
        }
        if ((i14 & 2) != 0) {
            str = rentalProtectionInfo.title;
        }
        return rentalProtectionInfo.copy(list, str);
    }

    @NotNull
    public final List<RentalProtectionCard> component1() {
        return this.rentalProtectionCardList;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final RentalProtectionInfo copy(@NotNull List<RentalProtectionCard> rentalProtectionCardList, @NotNull String title) {
        Intrinsics.checkNotNullParameter(rentalProtectionCardList, "rentalProtectionCardList");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RentalProtectionInfo(rentalProtectionCardList, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RentalProtectionInfo)) {
            return false;
        }
        RentalProtectionInfo rentalProtectionInfo = (RentalProtectionInfo) other;
        return Intrinsics.m123810e(this.rentalProtectionCardList, rentalProtectionInfo.rentalProtectionCardList) && Intrinsics.m123810e(this.title, rentalProtectionInfo.title);
    }

    @NotNull
    public final List<RentalProtectionCard> getRentalProtectionCardList() {
        return this.rentalProtectionCardList;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.rentalProtectionCardList.hashCode() * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "RentalProtectionInfo(rentalProtectionCardList=" + this.rentalProtectionCardList + ", title=" + this.title + ")";
    }
}
