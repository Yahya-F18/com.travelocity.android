package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceDetailPriming.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/data/details/InfoDialog;", "", "__typename", "", "dialog", "Lcom/expedia/cars/data/details/Dialog;", "toggle", "Lcom/expedia/cars/data/details/Toggle;", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/Dialog;Lcom/expedia/cars/data/details/Toggle;)V", "get__typename", "()Ljava/lang/String;", "getDialog", "()Lcom/expedia/cars/data/details/Dialog;", "getToggle", "()Lcom/expedia/cars/data/details/Toggle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class InfoDialog {
    public static final int $stable = 8;

    @NotNull
    private final String __typename;

    @NotNull
    private final Dialog dialog;

    @NotNull
    private final Toggle toggle;

    public InfoDialog(@NotNull String __typename, @NotNull Dialog dialog, @NotNull Toggle toggle) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        this.__typename = __typename;
        this.dialog = dialog;
        this.toggle = toggle;
    }

    public static /* synthetic */ InfoDialog copy$default(InfoDialog infoDialog, String str, Dialog dialog, Toggle toggle, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = infoDialog.__typename;
        }
        if ((i14 & 2) != 0) {
            dialog = infoDialog.dialog;
        }
        if ((i14 & 4) != 0) {
            toggle = infoDialog.toggle;
        }
        return infoDialog.copy(str, dialog, toggle);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Toggle getToggle() {
        return this.toggle;
    }

    @NotNull
    public final InfoDialog copy(@NotNull String __typename, @NotNull Dialog dialog, @NotNull Toggle toggle) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        return new InfoDialog(__typename, dialog, toggle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoDialog)) {
            return false;
        }
        InfoDialog infoDialog = (InfoDialog) other;
        return Intrinsics.m123810e(this.__typename, infoDialog.__typename) && Intrinsics.m123810e(this.dialog, infoDialog.dialog) && Intrinsics.m123810e(this.toggle, infoDialog.toggle);
    }

    @NotNull
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    public final Toggle getToggle() {
        return this.toggle;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        return (((this.__typename.hashCode() * 31) + this.dialog.hashCode()) * 31) + this.toggle.hashCode();
    }

    @NotNull
    public String toString() {
        return "InfoDialog(__typename=" + this.__typename + ", dialog=" + this.dialog + ", toggle=" + this.toggle + ")";
    }
}
