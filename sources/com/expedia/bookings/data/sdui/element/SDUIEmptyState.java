package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIEmptyState.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIEmptyState;", "", "id", "", "heading", "body", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "button", "Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/element/SDUIButton;)V", "getId", "()Ljava/lang/String;", "getHeading", "getBody", "getIcon", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getButton", "()Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIEmptyState {

    @NotNull
    private final String body;
    private final SDUIButton button;
    private final String heading;
    private final SDUIIcon icon;
    private final String id;

    public SDUIEmptyState(String str, String str2, @NotNull String body, SDUIIcon sDUIIcon, SDUIButton sDUIButton) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.id = str;
        this.heading = str2;
        this.body = body;
        this.icon = sDUIIcon;
        this.button = sDUIButton;
    }

    public static /* synthetic */ SDUIEmptyState copy$default(SDUIEmptyState sDUIEmptyState, String str, String str2, String str3, SDUIIcon sDUIIcon, SDUIButton sDUIButton, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIEmptyState.id;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUIEmptyState.heading;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUIEmptyState.body;
        }
        if ((i14 & 8) != 0) {
            sDUIIcon = sDUIEmptyState.icon;
        }
        if ((i14 & 16) != 0) {
            sDUIButton = sDUIEmptyState.button;
        }
        SDUIButton sDUIButton2 = sDUIButton;
        String str4 = str3;
        return sDUIEmptyState.copy(str, str2, str4, sDUIIcon, sDUIButton2);
    }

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
    public final String getBody() {
        return this.body;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIButton getButton() {
        return this.button;
    }

    @NotNull
    public final SDUIEmptyState copy(String id4, String heading, @NotNull String body, SDUIIcon icon, SDUIButton button) {
        Intrinsics.checkNotNullParameter(body, "body");
        return new SDUIEmptyState(id4, heading, body, icon, button);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIEmptyState)) {
            return false;
        }
        SDUIEmptyState sDUIEmptyState = (SDUIEmptyState) other;
        return Intrinsics.m123810e(this.id, sDUIEmptyState.id) && Intrinsics.m123810e(this.heading, sDUIEmptyState.heading) && Intrinsics.m123810e(this.body, sDUIEmptyState.body) && Intrinsics.m123810e(this.icon, sDUIEmptyState.icon) && Intrinsics.m123810e(this.button, sDUIEmptyState.button);
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final SDUIButton getButton() {
        return this.button;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.heading;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.body.hashCode()) * 31;
        SDUIIcon sDUIIcon = this.icon;
        int iHashCode3 = (iHashCode2 + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        SDUIButton sDUIButton = this.button;
        return iHashCode3 + (sDUIButton != null ? sDUIButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIEmptyState(id=" + this.id + ", heading=" + this.heading + ", body=" + this.body + ", icon=" + this.icon + ", button=" + this.button + ")";
    }
}
