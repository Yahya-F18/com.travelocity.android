package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/data/details/DialogContent;", "", "breakupContent", "", "Lcom/expedia/cars/data/details/LineItem;", "commonDialog", "Lcom/expedia/cars/data/details/CommonDialog;", "<init>", "(Ljava/util/List;Lcom/expedia/cars/data/details/CommonDialog;)V", "getBreakupContent", "()Ljava/util/List;", "getCommonDialog", "()Lcom/expedia/cars/data/details/CommonDialog;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DialogContent {
    public static final int $stable = 8;
    private final List<LineItem> breakupContent;

    @NotNull
    private final CommonDialog commonDialog;

    public DialogContent(List<LineItem> list, @NotNull CommonDialog commonDialog) {
        Intrinsics.checkNotNullParameter(commonDialog, "commonDialog");
        this.breakupContent = list;
        this.commonDialog = commonDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DialogContent copy$default(DialogContent dialogContent, List list, CommonDialog commonDialog, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = dialogContent.breakupContent;
        }
        if ((i14 & 2) != 0) {
            commonDialog = dialogContent.commonDialog;
        }
        return dialogContent.copy(list, commonDialog);
    }

    public final List<LineItem> component1() {
        return this.breakupContent;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CommonDialog getCommonDialog() {
        return this.commonDialog;
    }

    @NotNull
    public final DialogContent copy(List<LineItem> breakupContent, @NotNull CommonDialog commonDialog) {
        Intrinsics.checkNotNullParameter(commonDialog, "commonDialog");
        return new DialogContent(breakupContent, commonDialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogContent)) {
            return false;
        }
        DialogContent dialogContent = (DialogContent) other;
        return Intrinsics.m123810e(this.breakupContent, dialogContent.breakupContent) && Intrinsics.m123810e(this.commonDialog, dialogContent.commonDialog);
    }

    public final List<LineItem> getBreakupContent() {
        return this.breakupContent;
    }

    @NotNull
    public final CommonDialog getCommonDialog() {
        return this.commonDialog;
    }

    public int hashCode() {
        List<LineItem> list = this.breakupContent;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.commonDialog.hashCode();
    }

    @NotNull
    public String toString() {
        return "DialogContent(breakupContent=" + this.breakupContent + ", commonDialog=" + this.commonDialog + ")";
    }
}
