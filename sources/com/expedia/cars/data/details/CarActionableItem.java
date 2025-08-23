package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m122960d2 = {"Lcom/expedia/cars/data/details/CarActionableItem;", "", "action", "Lcom/expedia/cars/data/details/Action;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", "tel", "", TextNodeElement.JSON_PROPERTY_TEXT, "url", "Lcom/expedia/cars/data/details/Url;", "<init>", "(Lcom/expedia/cars/data/details/Action;Lcom/expedia/cars/data/details/Icon;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/cars/data/details/Url;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getTel", "()Ljava/lang/String;", "getText", "getUrl", "()Lcom/expedia/cars/data/details/Url;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarActionableItem {
    public static final int $stable = 8;

    @NotNull
    private final Action action;
    private final Icon icon;
    private final String tel;

    @NotNull
    private final String text;
    private final Url url;

    public CarActionableItem(@NotNull Action action, Icon icon, String str, @NotNull String text, Url url) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(text, "text");
        this.action = action;
        this.icon = icon;
        this.tel = str;
        this.text = text;
        this.url = url;
    }

    public static /* synthetic */ CarActionableItem copy$default(CarActionableItem carActionableItem, Action action, Icon icon, String str, String str2, Url url, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            action = carActionableItem.action;
        }
        if ((i14 & 2) != 0) {
            icon = carActionableItem.icon;
        }
        if ((i14 & 4) != 0) {
            str = carActionableItem.tel;
        }
        if ((i14 & 8) != 0) {
            str2 = carActionableItem.text;
        }
        if ((i14 & 16) != 0) {
            url = carActionableItem.url;
        }
        Url url2 = url;
        String str3 = str;
        return carActionableItem.copy(action, icon, str3, str2, url2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: component2, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTel() {
        return this.tel;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component5, reason: from getter */
    public final Url getUrl() {
        return this.url;
    }

    @NotNull
    public final CarActionableItem copy(@NotNull Action action, Icon icon, String tel, @NotNull String text, Url url) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(text, "text");
        return new CarActionableItem(action, icon, tel, text, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarActionableItem)) {
            return false;
        }
        CarActionableItem carActionableItem = (CarActionableItem) other;
        return Intrinsics.m123810e(this.action, carActionableItem.action) && Intrinsics.m123810e(this.icon, carActionableItem.icon) && Intrinsics.m123810e(this.tel, carActionableItem.tel) && Intrinsics.m123810e(this.text, carActionableItem.text) && Intrinsics.m123810e(this.url, carActionableItem.url);
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getTel() {
        return this.tel;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final Url getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        String str = this.tel;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.text.hashCode()) * 31;
        Url url = this.url;
        return iHashCode3 + (url != null ? url.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarActionableItem(action=" + this.action + ", icon=" + this.icon + ", tel=" + this.tel + ", text=" + this.text + ", url=" + this.url + ")";
    }
}
