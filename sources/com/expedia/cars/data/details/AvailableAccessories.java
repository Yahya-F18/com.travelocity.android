package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/cars/data/details/AvailableAccessories;", "", "accessories", "", "Lcom/expedia/cars/data/details/Accessory;", "description", "", "title", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAccessories", "()Ljava/util/List;", "getDescription", "()Ljava/lang/String;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AvailableAccessories {
    public static final int $stable = 8;
    private final List<Accessory> accessories;

    @NotNull
    private final String description;

    @NotNull
    private final String title;

    public AvailableAccessories(List<Accessory> list, @NotNull String description, @NotNull String title) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        this.accessories = list;
        this.description = description;
        this.title = title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailableAccessories copy$default(AvailableAccessories availableAccessories, List list, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = availableAccessories.accessories;
        }
        if ((i14 & 2) != 0) {
            str = availableAccessories.description;
        }
        if ((i14 & 4) != 0) {
            str2 = availableAccessories.title;
        }
        return availableAccessories.copy(list, str, str2);
    }

    public final List<Accessory> component1() {
        return this.accessories;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final AvailableAccessories copy(List<Accessory> accessories, @NotNull String description, @NotNull String title) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        return new AvailableAccessories(accessories, description, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableAccessories)) {
            return false;
        }
        AvailableAccessories availableAccessories = (AvailableAccessories) other;
        return Intrinsics.m123810e(this.accessories, availableAccessories.accessories) && Intrinsics.m123810e(this.description, availableAccessories.description) && Intrinsics.m123810e(this.title, availableAccessories.title);
    }

    public final List<Accessory> getAccessories() {
        return this.accessories;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        List<Accessory> list = this.accessories;
        return ((((list == null ? 0 : list.hashCode()) * 31) + this.description.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "AvailableAccessories(accessories=" + this.accessories + ", description=" + this.description + ", title=" + this.title + ")";
    }
}
