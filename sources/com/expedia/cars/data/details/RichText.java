package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/data/details/RichText;", "", "style", "theme", "", "value", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "getStyle", "()Ljava/lang/Object;", "getTheme", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RichText {
    public static final int $stable = 8;
    private final Object style;
    private final String theme;

    @NotNull
    private final String value;

    public RichText(Object obj, String str, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.style = obj;
        this.theme = str;
        this.value = value;
    }

    public static /* synthetic */ RichText copy$default(RichText richText, Object obj, String str, String str2, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            obj = richText.style;
        }
        if ((i14 & 2) != 0) {
            str = richText.theme;
        }
        if ((i14 & 4) != 0) {
            str2 = richText.value;
        }
        return richText.copy(obj, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final Object getStyle() {
        return this.style;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final RichText copy(Object style, String theme, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new RichText(style, theme, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RichText)) {
            return false;
        }
        RichText richText = (RichText) other;
        return Intrinsics.m123810e(this.style, richText.style) && Intrinsics.m123810e(this.theme, richText.theme) && Intrinsics.m123810e(this.value, richText.value);
    }

    public final Object getStyle() {
        return this.style;
    }

    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        Object obj = this.style;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.theme;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "RichText(style=" + this.style + ", theme=" + this.theme + ", value=" + this.value + ")";
    }
}
