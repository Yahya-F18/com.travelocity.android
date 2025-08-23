package com.expedia.bookings.data.hotels;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010\u0012¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/FilterEmptyData;", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "", IconElement.JSON_PROPERTY_ICON, "", "bodyText", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lvt3/b;", "", "clickAction", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lvt3/b;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lvt3/b;", "copy", "(ILjava/lang/String;Ljava/lang/String;Lvt3/b;)Lcom/expedia/bookings/data/hotels/FilterEmptyData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getIcon", "Ljava/lang/String;", "getBodyText", "getButtonText", "Lvt3/b;", "getClickAction", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FilterEmptyData implements ViewHolderData {

    @NotNull
    private final String bodyText;

    @NotNull
    private final String buttonText;

    @NotNull
    private final C78332b<Unit> clickAction;
    private final int icon;

    public FilterEmptyData(int i14, @NotNull String bodyText, @NotNull String buttonText, @NotNull C78332b<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.icon = i14;
        this.bodyText = bodyText;
        this.buttonText = buttonText;
        this.clickAction = clickAction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterEmptyData copy$default(FilterEmptyData filterEmptyData, int i14, String str, String str2, C78332b c78332b, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = filterEmptyData.icon;
        }
        if ((i15 & 2) != 0) {
            str = filterEmptyData.bodyText;
        }
        if ((i15 & 4) != 0) {
            str2 = filterEmptyData.buttonText;
        }
        if ((i15 & 8) != 0) {
            c78332b = filterEmptyData.clickAction;
        }
        return filterEmptyData.copy(i14, str, str2, c78332b);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getBodyText() {
        return this.bodyText;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final C78332b<Unit> component4() {
        return this.clickAction;
    }

    @NotNull
    public final FilterEmptyData copy(int icon, @NotNull String bodyText, @NotNull String buttonText, @NotNull C78332b<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        return new FilterEmptyData(icon, bodyText, buttonText, clickAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterEmptyData)) {
            return false;
        }
        FilterEmptyData filterEmptyData = (FilterEmptyData) other;
        return this.icon == filterEmptyData.icon && Intrinsics.m123810e(this.bodyText, filterEmptyData.bodyText) && Intrinsics.m123810e(this.buttonText, filterEmptyData.buttonText) && Intrinsics.m123810e(this.clickAction, filterEmptyData.clickAction);
    }

    @NotNull
    public final String getBodyText() {
        return this.bodyText;
    }

    @NotNull
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final C78332b<Unit> getClickAction() {
        return this.clickAction;
    }

    public final int getIcon() {
        return this.icon;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.icon) * 31) + this.bodyText.hashCode()) * 31) + this.buttonText.hashCode()) * 31) + this.clickAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "FilterEmptyData(icon=" + this.icon + ", bodyText=" + this.bodyText + ", buttonText=" + this.buttonText + ", clickAction=" + this.clickAction + ")";
    }
}
