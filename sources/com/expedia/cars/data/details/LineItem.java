package com.expedia.cars.data.details;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J}\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00065"}, m122960d2 = {"Lcom/expedia/cars/data/details/LineItem;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "dialogContent", "Lcom/expedia/cars/data/details/DialogContent;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", "mark", "Lcom/expedia/cars/data/details/Mark;", "openDialogAction", "Lcom/expedia/cars/data/details/Action;", "subText", TextNodeElement.JSON_PROPERTY_TEXT, "value", "richValue", "Lcom/expedia/cars/data/details/RichText;", "theme", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/DialogContent;Lcom/expedia/cars/data/details/Icon;Lcom/expedia/cars/data/details/Mark;Lcom/expedia/cars/data/details/Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/cars/data/details/RichText;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getDialogContent", "()Lcom/expedia/cars/data/details/DialogContent;", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getMark", "()Lcom/expedia/cars/data/details/Mark;", "getOpenDialogAction", "()Lcom/expedia/cars/data/details/Action;", "getSubText", "getText", "getValue", "getRichValue", "()Lcom/expedia/cars/data/details/RichText;", "getTheme", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LineItem {
    public static final int $stable = 8;
    private final String accessibility;
    private final DialogContent dialogContent;
    private final Icon icon;
    private final Mark mark;
    private final Action openDialogAction;
    private final RichText richValue;
    private final String subText;

    @NotNull
    private final String text;
    private final String theme;

    @NotNull
    private final String value;

    public LineItem(String str, DialogContent dialogContent, Icon icon, Mark mark, Action action, String str2, @NotNull String text, @NotNull String value, RichText richText, String str3) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(value, "value");
        this.accessibility = str;
        this.dialogContent = dialogContent;
        this.icon = icon;
        this.mark = mark;
        this.openDialogAction = action;
        this.subText = str2;
        this.text = text;
        this.value = value;
        this.richValue = richText;
        this.theme = str3;
    }

    public static /* synthetic */ LineItem copy$default(LineItem lineItem, String str, DialogContent dialogContent, Icon icon, Mark mark, Action action, String str2, String str3, String str4, RichText richText, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lineItem.accessibility;
        }
        if ((i14 & 2) != 0) {
            dialogContent = lineItem.dialogContent;
        }
        if ((i14 & 4) != 0) {
            icon = lineItem.icon;
        }
        if ((i14 & 8) != 0) {
            mark = lineItem.mark;
        }
        if ((i14 & 16) != 0) {
            action = lineItem.openDialogAction;
        }
        if ((i14 & 32) != 0) {
            str2 = lineItem.subText;
        }
        if ((i14 & 64) != 0) {
            str3 = lineItem.text;
        }
        if ((i14 & 128) != 0) {
            str4 = lineItem.value;
        }
        if ((i14 & 256) != 0) {
            richText = lineItem.richValue;
        }
        if ((i14 & 512) != 0) {
            str5 = lineItem.theme;
        }
        RichText richText2 = richText;
        String str6 = str5;
        String str7 = str3;
        String str8 = str4;
        Action action2 = action;
        String str9 = str2;
        return lineItem.copy(str, dialogContent, icon, mark, action2, str9, str7, str8, richText2, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component10, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* renamed from: component2, reason: from getter */
    public final DialogContent getDialogContent() {
        return this.dialogContent;
    }

    /* renamed from: component3, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final Mark getMark() {
        return this.mark;
    }

    /* renamed from: component5, reason: from getter */
    public final Action getOpenDialogAction() {
        return this.openDialogAction;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component9, reason: from getter */
    public final RichText getRichValue() {
        return this.richValue;
    }

    @NotNull
    public final LineItem copy(String accessibility, DialogContent dialogContent, Icon icon, Mark mark, Action openDialogAction, String subText, @NotNull String text, @NotNull String value, RichText richValue, String theme) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(value, "value");
        return new LineItem(accessibility, dialogContent, icon, mark, openDialogAction, subText, text, value, richValue, theme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LineItem)) {
            return false;
        }
        LineItem lineItem = (LineItem) other;
        return Intrinsics.m123810e(this.accessibility, lineItem.accessibility) && Intrinsics.m123810e(this.dialogContent, lineItem.dialogContent) && Intrinsics.m123810e(this.icon, lineItem.icon) && Intrinsics.m123810e(this.mark, lineItem.mark) && Intrinsics.m123810e(this.openDialogAction, lineItem.openDialogAction) && Intrinsics.m123810e(this.subText, lineItem.subText) && Intrinsics.m123810e(this.text, lineItem.text) && Intrinsics.m123810e(this.value, lineItem.value) && Intrinsics.m123810e(this.richValue, lineItem.richValue) && Intrinsics.m123810e(this.theme, lineItem.theme);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final DialogContent getDialogContent() {
        return this.dialogContent;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Mark getMark() {
        return this.mark;
    }

    public final Action getOpenDialogAction() {
        return this.openDialogAction;
    }

    public final RichText getRichValue() {
        return this.richValue;
    }

    public final String getSubText() {
        return this.subText;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DialogContent dialogContent = this.dialogContent;
        int iHashCode2 = (iHashCode + (dialogContent == null ? 0 : dialogContent.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        Mark mark = this.mark;
        int iHashCode4 = (iHashCode3 + (mark == null ? 0 : mark.hashCode())) * 31;
        Action action = this.openDialogAction;
        int iHashCode5 = (iHashCode4 + (action == null ? 0 : action.hashCode())) * 31;
        String str2 = this.subText;
        int iHashCode6 = (((((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.text.hashCode()) * 31) + this.value.hashCode()) * 31;
        RichText richText = this.richValue;
        int iHashCode7 = (iHashCode6 + (richText == null ? 0 : richText.hashCode())) * 31;
        String str3 = this.theme;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LineItem(accessibility=" + this.accessibility + ", dialogContent=" + this.dialogContent + ", icon=" + this.icon + ", mark=" + this.mark + ", openDialogAction=" + this.openDialogAction + ", subText=" + this.subText + ", text=" + this.text + ", value=" + this.value + ", richValue=" + this.richValue + ", theme=" + this.theme + ")";
    }

    public /* synthetic */ LineItem(String str, DialogContent dialogContent, Icon icon, Mark mark, Action action, String str2, String str3, String str4, RichText richText, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : dialogContent, (i14 & 4) != 0 ? null : icon, (i14 & 8) != 0 ? null : mark, (i14 & 16) != 0 ? null : action, str2, str3, str4, (i14 & 256) != 0 ? null : richText, (i14 & 512) != 0 ? null : str5);
    }
}
