package com.expedia.cars.data.dropoff;

import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.Icon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffSelection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/CarDropOffTitle;", "", "action", "Lcom/expedia/cars/data/details/Action;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", TextNodeElement.JSON_PROPERTY_TEXT, "", "url", "<init>", "(Lcom/expedia/cars/data/details/Action;Lcom/expedia/cars/data/details/Icon;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getText", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarDropOffTitle {
    public static final int $stable = 8;

    @NotNull
    private final Action action;

    @NotNull
    private final Icon icon;

    @NotNull
    private final String text;
    private final String url;

    public CarDropOffTitle(@NotNull Action action, @NotNull Icon icon, @NotNull String text, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.action = action;
        this.icon = icon;
        this.text = text;
        this.url = str;
    }

    public static /* synthetic */ CarDropOffTitle copy$default(CarDropOffTitle carDropOffTitle, Action action, Icon icon, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            action = carDropOffTitle.action;
        }
        if ((i14 & 2) != 0) {
            icon = carDropOffTitle.icon;
        }
        if ((i14 & 4) != 0) {
            str = carDropOffTitle.text;
        }
        if ((i14 & 8) != 0) {
            str2 = carDropOffTitle.url;
        }
        return carDropOffTitle.copy(action, icon, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final CarDropOffTitle copy(@NotNull Action action, @NotNull Icon icon, @NotNull String text, String url) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        return new CarDropOffTitle(action, icon, text, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDropOffTitle)) {
            return false;
        }
        CarDropOffTitle carDropOffTitle = (CarDropOffTitle) other;
        return Intrinsics.m123810e(this.action, carDropOffTitle.action) && Intrinsics.m123810e(this.icon, carDropOffTitle.icon) && Intrinsics.m123810e(this.text, carDropOffTitle.text) && Intrinsics.m123810e(this.url, carDropOffTitle.url);
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((this.action.hashCode() * 31) + this.icon.hashCode()) * 31) + this.text.hashCode()) * 31;
        String str = this.url;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "CarDropOffTitle(action=" + this.action + ", icon=" + this.icon + ", text=" + this.text + ", url=" + this.url + ")";
    }
}
