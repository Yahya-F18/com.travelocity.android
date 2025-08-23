package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/data/details/Attribute;", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", "info", "Lcom/expedia/cars/data/details/Info;", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Lcom/expedia/cars/data/details/Icon;Lcom/expedia/cars/data/details/Info;Ljava/lang/String;)V", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getInfo", "()Lcom/expedia/cars/data/details/Info;", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Attribute {
    public static final int $stable = 8;
    private final Icon icon;
    private final Info info;
    private final String text;

    public Attribute(Icon icon, Info info, String str) {
        this.icon = icon;
        this.info = info;
        this.text = str;
    }

    public static /* synthetic */ Attribute copy$default(Attribute attribute, Icon icon, Info info, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            icon = attribute.icon;
        }
        if ((i14 & 2) != 0) {
            info = attribute.info;
        }
        if ((i14 & 4) != 0) {
            str = attribute.text;
        }
        return attribute.copy(icon, info, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component2, reason: from getter */
    public final Info getInfo() {
        return this.info;
    }

    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final Attribute copy(Icon icon, Info info, String text) {
        return new Attribute(icon, info, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Attribute)) {
            return false;
        }
        Attribute attribute = (Attribute) other;
        return Intrinsics.m123810e(this.icon, attribute.icon) && Intrinsics.m123810e(this.info, attribute.info) && Intrinsics.m123810e(this.text, attribute.text);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Info getInfo() {
        return this.info;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        Icon icon = this.icon;
        int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
        Info info = this.info;
        int iHashCode2 = (iHashCode + (info == null ? 0 : info.hashCode())) * 31;
        String str = this.text;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Attribute(icon=" + this.icon + ", info=" + this.info + ", text=" + this.text + ")";
    }
}
