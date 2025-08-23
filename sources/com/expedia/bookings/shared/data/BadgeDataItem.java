package com.expedia.bookings.shared.data;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.shared.data.ColorResource;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BadgeDataItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/shared/data/BadgeDataItem;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "textColorResource", "Lcom/expedia/bookings/shared/data/ColorResource;", "background", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/shared/data/ColorResource;ILjava/lang/Integer;)V", "getText", "()Ljava/lang/CharSequence;", "getTextColorResource", "()Lcom/expedia/bookings/shared/data/ColorResource;", "getBackground", "()I", "getIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/shared/data/ColorResource;ILjava/lang/Integer;)Lcom/expedia/bookings/shared/data/BadgeDataItem;", "equals", "", "other", "hashCode", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BadgeDataItem {
    public static final int $stable = 8;
    private final int background;
    private final Integer icon;

    @NotNull
    private final CharSequence text;

    @NotNull
    private final ColorResource textColorResource;

    public BadgeDataItem(@NotNull CharSequence text, @NotNull ColorResource textColorResource, int i14, Integer num) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textColorResource, "textColorResource");
        this.text = text;
        this.textColorResource = textColorResource;
        this.background = i14;
        this.icon = num;
    }

    public static /* synthetic */ BadgeDataItem copy$default(BadgeDataItem badgeDataItem, CharSequence charSequence, ColorResource colorResource, int i14, Integer num, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = badgeDataItem.text;
        }
        if ((i15 & 2) != 0) {
            colorResource = badgeDataItem.textColorResource;
        }
        if ((i15 & 4) != 0) {
            i14 = badgeDataItem.background;
        }
        if ((i15 & 8) != 0) {
            num = badgeDataItem.icon;
        }
        return badgeDataItem.copy(charSequence, colorResource, i14, num);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ColorResource getTextColorResource() {
        return this.textColorResource;
    }

    /* renamed from: component3, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    @NotNull
    public final BadgeDataItem copy(@NotNull CharSequence text, @NotNull ColorResource textColorResource, int background, Integer icon) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textColorResource, "textColorResource");
        return new BadgeDataItem(text, textColorResource, background, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeDataItem)) {
            return false;
        }
        BadgeDataItem badgeDataItem = (BadgeDataItem) other;
        return Intrinsics.m123810e(this.text, badgeDataItem.text) && Intrinsics.m123810e(this.textColorResource, badgeDataItem.textColorResource) && this.background == badgeDataItem.background && Intrinsics.m123810e(this.icon, badgeDataItem.icon);
    }

    public final int getBackground() {
        return this.background;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    @NotNull
    public final CharSequence getText() {
        return this.text;
    }

    @NotNull
    public final ColorResource getTextColorResource() {
        return this.textColorResource;
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.textColorResource.hashCode()) * 31) + Integer.hashCode(this.background)) * 31;
        Integer num = this.icon;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        return "BadgeDataItem(text=" + ((Object) charSequence) + ", textColorResource=" + this.textColorResource + ", background=" + this.background + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ BadgeDataItem(CharSequence charSequence, ColorResource colorResource, int i14, Integer num, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i15 & 2) != 0 ? new ColorResource.ResIdHolder(C18515R.color.badge__notification_2__text_color) : colorResource, (i15 & 4) != 0 ? C9671R.drawable.uds_badge_notification2_background : i14, (i15 & 8) != 0 ? null : num);
    }
}
