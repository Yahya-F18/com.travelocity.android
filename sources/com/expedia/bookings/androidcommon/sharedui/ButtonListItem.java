package com.expedia.bookings.androidcommon.sharedui;

import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya2.InterfaceC85172a;

/* compiled from: ButtonListItem.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;", "Lya2/a;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/androidcommon/action/AppAction;", "action", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/androidcommon/action/AppAction;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component3", "()Lcom/expedia/bookings/androidcommon/action/AppAction;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/androidcommon/action/AppAction;)Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "Lcom/expedia/bookings/androidcommon/action/AppAction;", "getAction", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ButtonListItem implements InterfaceC85172a {
    public static final int $stable = 0;

    @NotNull
    private final AppAction action;
    private final SDUIIcon icon;

    @NotNull
    private final String text;

    public ButtonListItem(@NotNull String text, SDUIIcon sDUIIcon, @NotNull AppAction action) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        this.text = text;
        this.icon = sDUIIcon;
        this.action = action;
    }

    public static /* synthetic */ ButtonListItem copy$default(ButtonListItem buttonListItem, String str, SDUIIcon sDUIIcon, AppAction appAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = buttonListItem.text;
        }
        if ((i14 & 2) != 0) {
            sDUIIcon = buttonListItem.icon;
        }
        if ((i14 & 4) != 0) {
            appAction = buttonListItem.action;
        }
        return buttonListItem.copy(str, sDUIIcon, appAction);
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

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AppAction getAction() {
        return this.action;
    }

    @NotNull
    public final ButtonListItem copy(@NotNull String text, SDUIIcon icon, @NotNull AppAction action) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        return new ButtonListItem(text, icon, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonListItem)) {
            return false;
        }
        ButtonListItem buttonListItem = (ButtonListItem) other;
        return Intrinsics.m123810e(this.text, buttonListItem.text) && Intrinsics.m123810e(this.icon, buttonListItem.icon) && Intrinsics.m123810e(this.action, buttonListItem.action);
    }

    @NotNull
    public final AppAction getAction() {
        return this.action;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    @Override // ya2.InterfaceC85172a
    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        SDUIIcon sDUIIcon = this.icon;
        return ((iHashCode + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "ButtonListItem(text=" + this.text + ", icon=" + this.icon + ", action=" + this.action + ")";
    }
}
