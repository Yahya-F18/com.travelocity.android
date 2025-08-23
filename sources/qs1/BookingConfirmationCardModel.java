package qs1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingConfirmationModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lqs1/a;", "", "", "title", "actionText", "iconResource", "linkContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingConfirmationCardModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconResource;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String linkContentDescription;

    public BookingConfirmationCardModel(@NotNull String title, @NotNull String actionText, @NotNull String iconResource, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        Intrinsics.checkNotNullParameter(iconResource, "iconResource");
        this.title = title;
        this.actionText = actionText;
        this.iconResource = iconResource;
        this.linkContentDescription = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActionText() {
        return this.actionText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getIconResource() {
        return this.iconResource;
    }

    @NotNull
    /* renamed from: c */
    public final String m196039c() {
        String str = this.linkContentDescription;
        return str == null ? this.actionText : str;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingConfirmationCardModel)) {
            return false;
        }
        BookingConfirmationCardModel bookingConfirmationCardModel = (BookingConfirmationCardModel) other;
        return Intrinsics.m123810e(this.title, bookingConfirmationCardModel.title) && Intrinsics.m123810e(this.actionText, bookingConfirmationCardModel.actionText) && Intrinsics.m123810e(this.iconResource, bookingConfirmationCardModel.iconResource) && Intrinsics.m123810e(this.linkContentDescription, bookingConfirmationCardModel.linkContentDescription);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.actionText.hashCode()) * 31) + this.iconResource.hashCode()) * 31;
        String str = this.linkContentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "BookingConfirmationCardModel(title=" + this.title + ", actionText=" + this.actionText + ", iconResource=" + this.iconResource + ", linkContentDescription=" + this.linkContentDescription + ")";
    }

    public /* synthetic */ BookingConfirmationCardModel(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? null : str4);
    }
}
