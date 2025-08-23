package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.sharedui.ButtonListItem;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.UIListItem;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EmptyStateListItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/EmptyStateListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/UIListItem;", "id", "", "heading", GrowthMobileProviderImpl.MESSAGE, IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "button", "Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;)V", "getId", "()Ljava/lang/String;", "getHeading", "getMessage", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getButton", "()Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EmptyStateListItem implements UIListItem {
    public static final int $stable = 0;
    private final ButtonListItem button;
    private final String heading;
    private final DrawableResource.ResIdHolder icon;

    @NotNull
    private final String id;

    @NotNull
    private final String message;

    public EmptyStateListItem(@NotNull String id4, String str, @NotNull String message, DrawableResource.ResIdHolder resIdHolder, ButtonListItem buttonListItem) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(message, "message");
        this.id = id4;
        this.heading = str;
        this.message = message;
        this.icon = resIdHolder;
        this.button = buttonListItem;
    }

    public static /* synthetic */ EmptyStateListItem copy$default(EmptyStateListItem emptyStateListItem, String str, String str2, String str3, DrawableResource.ResIdHolder resIdHolder, ButtonListItem buttonListItem, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = emptyStateListItem.id;
        }
        if ((i14 & 2) != 0) {
            str2 = emptyStateListItem.heading;
        }
        if ((i14 & 4) != 0) {
            str3 = emptyStateListItem.message;
        }
        if ((i14 & 8) != 0) {
            resIdHolder = emptyStateListItem.icon;
        }
        if ((i14 & 16) != 0) {
            buttonListItem = emptyStateListItem.button;
        }
        ButtonListItem buttonListItem2 = buttonListItem;
        String str4 = str3;
        return emptyStateListItem.copy(str, str2, str4, resIdHolder, buttonListItem2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component4, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component5, reason: from getter */
    public final ButtonListItem getButton() {
        return this.button;
    }

    @NotNull
    public final EmptyStateListItem copy(@NotNull String id4, String heading, @NotNull String message, DrawableResource.ResIdHolder icon, ButtonListItem button) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(message, "message");
        return new EmptyStateListItem(id4, heading, message, icon, button);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyStateListItem)) {
            return false;
        }
        EmptyStateListItem emptyStateListItem = (EmptyStateListItem) other;
        return Intrinsics.m123810e(this.id, emptyStateListItem.id) && Intrinsics.m123810e(this.heading, emptyStateListItem.heading) && Intrinsics.m123810e(this.message, emptyStateListItem.message) && Intrinsics.m123810e(this.icon, emptyStateListItem.icon) && Intrinsics.m123810e(this.button, emptyStateListItem.button);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return UIListItem.DefaultImpls.getBlockViewType(this);
    }

    public final ButtonListItem getButton() {
        return this.button;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.message.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode3 = (iHashCode2 + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        ButtonListItem buttonListItem = this.button;
        return iHashCode3 + (buttonListItem != null ? buttonListItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EmptyStateListItem(id=" + this.id + ", heading=" + this.heading + ", message=" + this.message + ", icon=" + this.icon + ", button=" + this.button + ")";
    }
}
