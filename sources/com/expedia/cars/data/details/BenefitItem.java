package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/data/details/BenefitItem;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/Icon;)V", "getText", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BenefitItem {
    public static final int $stable = 8;
    private final Icon icon;

    @NotNull
    private final String text;

    public BenefitItem(@NotNull String text, Icon icon) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.icon = icon;
    }

    public static /* synthetic */ BenefitItem copy$default(BenefitItem benefitItem, String str, Icon icon, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = benefitItem.text;
        }
        if ((i14 & 2) != 0) {
            icon = benefitItem.icon;
        }
        return benefitItem.copy(str, icon);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final BenefitItem copy(@NotNull String text, Icon icon) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new BenefitItem(text, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BenefitItem)) {
            return false;
        }
        BenefitItem benefitItem = (BenefitItem) other;
        return Intrinsics.m123810e(this.text, benefitItem.text) && Intrinsics.m123810e(this.icon, benefitItem.icon);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        Icon icon = this.icon;
        return iHashCode + (icon == null ? 0 : icon.hashCode());
    }

    @NotNull
    public String toString() {
        return "BenefitItem(text=" + this.text + ", icon=" + this.icon + ")";
    }
}
