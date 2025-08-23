package com.expedia.bookings.data.sdui.search;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import com.expedia.bookings.data.sdui.element.EGDSButtonVO;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchFormElement.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;", "Lcom/expedia/bookings/data/sdui/element/EGDSButtonVO;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormActionable;", TextNodeElement.JSON_PROPERTY_TEXT, "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "enabled", "", "action", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;ZLcom/expedia/bookings/data/sdui/SDUISearchFormAction;)V", "getText", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getEnabled", "()Z", "getAction", "()Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUISearchFormButton implements EGDSButtonVO, SDUISearchFormActionable {
    private final SDUISearchFormAction action;
    private final boolean enabled;
    private final SDUIIcon icon;

    @NotNull
    private final String text;

    public SDUISearchFormButton(@NotNull String text, SDUIIcon sDUIIcon, boolean z14, SDUISearchFormAction sDUISearchFormAction) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.icon = sDUIIcon;
        this.enabled = z14;
        this.action = sDUISearchFormAction;
    }

    public static /* synthetic */ SDUISearchFormButton copy$default(SDUISearchFormButton sDUISearchFormButton, String str, SDUIIcon sDUIIcon, boolean z14, SDUISearchFormAction sDUISearchFormAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUISearchFormButton.text;
        }
        if ((i14 & 2) != 0) {
            sDUIIcon = sDUISearchFormButton.icon;
        }
        if ((i14 & 4) != 0) {
            z14 = sDUISearchFormButton.enabled;
        }
        if ((i14 & 8) != 0) {
            sDUISearchFormAction = sDUISearchFormButton.action;
        }
        return sDUISearchFormButton.copy(str, sDUIIcon, z14, sDUISearchFormAction);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUISearchFormAction getAction() {
        return this.action;
    }

    @NotNull
    public final SDUISearchFormButton copy(@NotNull String text, SDUIIcon icon, boolean enabled, SDUISearchFormAction action) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new SDUISearchFormButton(text, icon, enabled, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISearchFormButton)) {
            return false;
        }
        SDUISearchFormButton sDUISearchFormButton = (SDUISearchFormButton) other;
        return Intrinsics.m123810e(this.text, sDUISearchFormButton.text) && Intrinsics.m123810e(this.icon, sDUISearchFormButton.icon) && this.enabled == sDUISearchFormButton.enabled && Intrinsics.m123810e(this.action, sDUISearchFormButton.action);
    }

    @Override // com.expedia.bookings.data.sdui.search.SDUISearchFormActionable
    public SDUISearchFormAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.data.sdui.element.EGDSButtonVO
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // com.expedia.bookings.data.sdui.element.EGDSButtonVO
    public SDUIIcon getIcon() {
        return this.icon;
    }

    @Override // com.expedia.bookings.data.sdui.element.EGDSButtonVO
    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        SDUIIcon sDUIIcon = this.icon;
        int iHashCode2 = (((iHashCode + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31;
        SDUISearchFormAction sDUISearchFormAction = this.action;
        return iHashCode2 + (sDUISearchFormAction != null ? sDUISearchFormAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUISearchFormButton(text=" + this.text + ", icon=" + this.icon + ", enabled=" + this.enabled + ", action=" + this.action + ")";
    }
}
