package com.expedia.flights.pricedrop.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDropProtectionDialogModels.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r0\tHÆ\u0003J]\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u001a\b\u0002\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r0\tHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\"HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006."}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "Landroid/os/Parcelable;", "toolbarCloseText", "", "footerButton", "Lcom/expedia/flights/pricedrop/data/FlightsActionButton;", "footerLink", "Lcom/expedia/flights/pricedrop/data/StandardLink;", "dialogContent", "", "Lcom/expedia/flights/pricedrop/data/DialogElement;", "dialogId", "closeAnalytics", "Lkotlin/Pair;", "<init>", "(Ljava/lang/String;Lcom/expedia/flights/pricedrop/data/FlightsActionButton;Lcom/expedia/flights/pricedrop/data/StandardLink;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getToolbarCloseText", "()Ljava/lang/String;", "getFooterButton", "()Lcom/expedia/flights/pricedrop/data/FlightsActionButton;", "getFooterLink", "()Lcom/expedia/flights/pricedrop/data/StandardLink;", "getDialogContent", "()Ljava/util/List;", "getDialogId", "getCloseAnalytics", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceDropProtectionInfoDialog implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PriceDropProtectionInfoDialog> CREATOR = new Creator();

    @NotNull
    private final List<Pair<String, String>> closeAnalytics;

    @NotNull
    private final List<DialogElement> dialogContent;

    @NotNull
    private final String dialogId;

    @NotNull
    private final FlightsActionButton footerButton;

    @NotNull
    private final StandardLink footerLink;

    @NotNull
    private final String toolbarCloseText;

    /* compiled from: PriceDropProtectionDialogModels.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<PriceDropProtectionInfoDialog> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceDropProtectionInfoDialog createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            FlightsActionButton flightsActionButtonCreateFromParcel = FlightsActionButton.CREATOR.createFromParcel(parcel);
            StandardLink standardLinkCreateFromParcel = StandardLink.CREATOR.createFromParcel(parcel);
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(parcel.readParcelable(PriceDropProtectionInfoDialog.class.getClassLoader()));
            }
            String string2 = parcel.readString();
            int i16 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i16);
            for (int i17 = 0; i17 != i16; i17++) {
                arrayList2.add(parcel.readSerializable());
            }
            return new PriceDropProtectionInfoDialog(string, flightsActionButtonCreateFromParcel, standardLinkCreateFromParcel, arrayList, string2, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceDropProtectionInfoDialog[] newArray(int i14) {
            return new PriceDropProtectionInfoDialog[i14];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriceDropProtectionInfoDialog(@NotNull String toolbarCloseText, @NotNull FlightsActionButton footerButton, @NotNull StandardLink footerLink, @NotNull List<? extends DialogElement> dialogContent, @NotNull String dialogId, @NotNull List<Pair<String, String>> closeAnalytics) {
        Intrinsics.checkNotNullParameter(toolbarCloseText, "toolbarCloseText");
        Intrinsics.checkNotNullParameter(footerButton, "footerButton");
        Intrinsics.checkNotNullParameter(footerLink, "footerLink");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        this.toolbarCloseText = toolbarCloseText;
        this.footerButton = footerButton;
        this.footerLink = footerLink;
        this.dialogContent = dialogContent;
        this.dialogId = dialogId;
        this.closeAnalytics = closeAnalytics;
    }

    public static /* synthetic */ PriceDropProtectionInfoDialog copy$default(PriceDropProtectionInfoDialog priceDropProtectionInfoDialog, String str, FlightsActionButton flightsActionButton, StandardLink standardLink, List list, String str2, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceDropProtectionInfoDialog.toolbarCloseText;
        }
        if ((i14 & 2) != 0) {
            flightsActionButton = priceDropProtectionInfoDialog.footerButton;
        }
        if ((i14 & 4) != 0) {
            standardLink = priceDropProtectionInfoDialog.footerLink;
        }
        if ((i14 & 8) != 0) {
            list = priceDropProtectionInfoDialog.dialogContent;
        }
        if ((i14 & 16) != 0) {
            str2 = priceDropProtectionInfoDialog.dialogId;
        }
        if ((i14 & 32) != 0) {
            list2 = priceDropProtectionInfoDialog.closeAnalytics;
        }
        String str3 = str2;
        List list3 = list2;
        return priceDropProtectionInfoDialog.copy(str, flightsActionButton, standardLink, list, str3, list3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getToolbarCloseText() {
        return this.toolbarCloseText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final FlightsActionButton getFooterButton() {
        return this.footerButton;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final StandardLink getFooterLink() {
        return this.footerLink;
    }

    @NotNull
    public final List<DialogElement> component4() {
        return this.dialogContent;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    public final List<Pair<String, String>> component6() {
        return this.closeAnalytics;
    }

    @NotNull
    public final PriceDropProtectionInfoDialog copy(@NotNull String toolbarCloseText, @NotNull FlightsActionButton footerButton, @NotNull StandardLink footerLink, @NotNull List<? extends DialogElement> dialogContent, @NotNull String dialogId, @NotNull List<Pair<String, String>> closeAnalytics) {
        Intrinsics.checkNotNullParameter(toolbarCloseText, "toolbarCloseText");
        Intrinsics.checkNotNullParameter(footerButton, "footerButton");
        Intrinsics.checkNotNullParameter(footerLink, "footerLink");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        return new PriceDropProtectionInfoDialog(toolbarCloseText, footerButton, footerLink, dialogContent, dialogId, closeAnalytics);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDropProtectionInfoDialog)) {
            return false;
        }
        PriceDropProtectionInfoDialog priceDropProtectionInfoDialog = (PriceDropProtectionInfoDialog) other;
        return Intrinsics.m123810e(this.toolbarCloseText, priceDropProtectionInfoDialog.toolbarCloseText) && Intrinsics.m123810e(this.footerButton, priceDropProtectionInfoDialog.footerButton) && Intrinsics.m123810e(this.footerLink, priceDropProtectionInfoDialog.footerLink) && Intrinsics.m123810e(this.dialogContent, priceDropProtectionInfoDialog.dialogContent) && Intrinsics.m123810e(this.dialogId, priceDropProtectionInfoDialog.dialogId) && Intrinsics.m123810e(this.closeAnalytics, priceDropProtectionInfoDialog.closeAnalytics);
    }

    @NotNull
    public final List<Pair<String, String>> getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    public final List<DialogElement> getDialogContent() {
        return this.dialogContent;
    }

    @NotNull
    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    public final FlightsActionButton getFooterButton() {
        return this.footerButton;
    }

    @NotNull
    public final StandardLink getFooterLink() {
        return this.footerLink;
    }

    @NotNull
    public final String getToolbarCloseText() {
        return this.toolbarCloseText;
    }

    public int hashCode() {
        return (((((((((this.toolbarCloseText.hashCode() * 31) + this.footerButton.hashCode()) * 31) + this.footerLink.hashCode()) * 31) + this.dialogContent.hashCode()) * 31) + this.dialogId.hashCode()) * 31) + this.closeAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDropProtectionInfoDialog(toolbarCloseText=" + this.toolbarCloseText + ", footerButton=" + this.footerButton + ", footerLink=" + this.footerLink + ", dialogContent=" + this.dialogContent + ", dialogId=" + this.dialogId + ", closeAnalytics=" + this.closeAnalytics + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.toolbarCloseText);
        this.footerButton.writeToParcel(dest, flags);
        this.footerLink.writeToParcel(dest, flags);
        List<DialogElement> list = this.dialogContent;
        dest.writeInt(list.size());
        Iterator<DialogElement> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
        dest.writeString(this.dialogId);
        List<Pair<String, String>> list2 = this.closeAnalytics;
        dest.writeInt(list2.size());
        Iterator<Pair<String, String>> it4 = list2.iterator();
        while (it4.hasNext()) {
            dest.writeSerializable(it4.next());
        }
    }
}
