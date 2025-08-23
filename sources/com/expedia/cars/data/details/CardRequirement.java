package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/data/details/CardRequirement;", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", TextNodeElement.JSON_PROPERTY_TEXT, "", "actionableItem", "Lcom/expedia/cars/data/details/CarActionableItem;", "<init>", "(Lcom/expedia/cars/data/details/Icon;Ljava/lang/String;Lcom/expedia/cars/data/details/CarActionableItem;)V", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getText", "()Ljava/lang/String;", "getActionableItem", "()Lcom/expedia/cars/data/details/CarActionableItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CardRequirement {
    public static final int $stable = 8;
    private final CarActionableItem actionableItem;

    @NotNull
    private final Icon icon;

    @NotNull
    private final String text;

    public CardRequirement(@NotNull Icon icon, @NotNull String text, CarActionableItem carActionableItem) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.icon = icon;
        this.text = text;
        this.actionableItem = carActionableItem;
    }

    public static /* synthetic */ CardRequirement copy$default(CardRequirement cardRequirement, Icon icon, String str, CarActionableItem carActionableItem, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            icon = cardRequirement.icon;
        }
        if ((i14 & 2) != 0) {
            str = cardRequirement.text;
        }
        if ((i14 & 4) != 0) {
            carActionableItem = cardRequirement.actionableItem;
        }
        return cardRequirement.copy(icon, str, carActionableItem);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final CarActionableItem getActionableItem() {
        return this.actionableItem;
    }

    @NotNull
    public final CardRequirement copy(@NotNull Icon icon, @NotNull String text, CarActionableItem actionableItem) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        return new CardRequirement(icon, text, actionableItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRequirement)) {
            return false;
        }
        CardRequirement cardRequirement = (CardRequirement) other;
        return Intrinsics.m123810e(this.icon, cardRequirement.icon) && Intrinsics.m123810e(this.text, cardRequirement.text) && Intrinsics.m123810e(this.actionableItem, cardRequirement.actionableItem);
    }

    public final CarActionableItem getActionableItem() {
        return this.actionableItem;
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.icon.hashCode() * 31) + this.text.hashCode()) * 31;
        CarActionableItem carActionableItem = this.actionableItem;
        return iHashCode + (carActionableItem == null ? 0 : carActionableItem.hashCode());
    }

    @NotNull
    public String toString() {
        return "CardRequirement(icon=" + this.icon + ", text=" + this.text + ", actionableItem=" + this.actionableItem + ")";
    }
}
