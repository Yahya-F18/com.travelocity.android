package com.expedia.cars.detail;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.cars.data.details.Icon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailViewState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/cars/detail/DetailError;", "", "title", "", "subTitle", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/cars/data/details/Icon;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getButtonText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DetailError {
    public static final int $stable = 8;
    private final String buttonText;
    private final Icon icon;
    private final String subTitle;
    private final String title;

    public DetailError() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DetailError copy$default(DetailError detailError, String str, String str2, Icon icon, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = detailError.title;
        }
        if ((i14 & 2) != 0) {
            str2 = detailError.subTitle;
        }
        if ((i14 & 4) != 0) {
            icon = detailError.icon;
        }
        if ((i14 & 8) != 0) {
            str3 = detailError.buttonText;
        }
        return detailError.copy(str, str2, icon, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: component3, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final DetailError copy(String title, String subTitle, Icon icon, String buttonText) {
        return new DetailError(title, subTitle, icon, buttonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailError)) {
            return false;
        }
        DetailError detailError = (DetailError) other;
        return Intrinsics.m123810e(this.title, detailError.title) && Intrinsics.m123810e(this.subTitle, detailError.subTitle) && Intrinsics.m123810e(this.icon, detailError.icon) && Intrinsics.m123810e(this.buttonText, detailError.buttonText);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        String str3 = this.buttonText;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetailError(title=" + this.title + ", subTitle=" + this.subTitle + ", icon=" + this.icon + ", buttonText=" + this.buttonText + ")";
    }

    public DetailError(String str, String str2, Icon icon, String str3) {
        this.title = str;
        this.subTitle = str2;
        this.icon = icon;
        this.buttonText = str3;
    }

    public /* synthetic */ DetailError(String str, String str2, Icon icon, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : icon, (i14 & 8) != 0 ? null : str3);
    }
}
