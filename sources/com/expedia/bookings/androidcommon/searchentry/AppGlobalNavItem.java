package com.expedia.bookings.androidcommon.searchentry;

import com.expedia.bookings.androidcommon.action.LobAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.InterfaceC88161b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppGlobalNavItem.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "Lzp2/b;", "", IconElement.JSON_PROPERTY_ICON, "", PillElement.JSON_PROPERTY_LABEL, "Lcom/expedia/bookings/androidcommon/action/LobAction;", "action", "Lmd0/s73;", "type", "<init>", "(ILjava/lang/String;Lcom/expedia/bookings/androidcommon/action/LobAction;Lmd0/s73;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/bookings/androidcommon/action/LobAction;", "component4", "()Lmd0/s73;", "copy", "(ILjava/lang/String;Lcom/expedia/bookings/androidcommon/action/LobAction;Lmd0/s73;)Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getIcon", "Ljava/lang/String;", "getLabel", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "getAction", "Lmd0/s73;", "getType", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AppGlobalNavItem implements InterfaceC88161b {
    public static final int $stable = 0;

    @NotNull
    private final LobAction action;
    private final int icon;

    @NotNull
    private final String label;

    @NotNull
    private final s73 type;

    public AppGlobalNavItem(int i14, @NotNull String label, @NotNull LobAction action, @NotNull s73 type) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        this.icon = i14;
        this.label = label;
        this.action = action;
        this.type = type;
    }

    public static /* synthetic */ AppGlobalNavItem copy$default(AppGlobalNavItem appGlobalNavItem, int i14, String str, LobAction lobAction, s73 s73Var, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = appGlobalNavItem.icon;
        }
        if ((i15 & 2) != 0) {
            str = appGlobalNavItem.label;
        }
        if ((i15 & 4) != 0) {
            lobAction = appGlobalNavItem.action;
        }
        if ((i15 & 8) != 0) {
            s73Var = appGlobalNavItem.type;
        }
        return appGlobalNavItem.copy(i14, str, lobAction, s73Var);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final LobAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final s73 getType() {
        return this.type;
    }

    @NotNull
    public final AppGlobalNavItem copy(int icon, @NotNull String label, @NotNull LobAction action, @NotNull s73 type) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        return new AppGlobalNavItem(icon, label, action, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGlobalNavItem)) {
            return false;
        }
        AppGlobalNavItem appGlobalNavItem = (AppGlobalNavItem) other;
        return this.icon == appGlobalNavItem.icon && Intrinsics.m123810e(this.label, appGlobalNavItem.label) && Intrinsics.m123810e(this.action, appGlobalNavItem.action) && this.type == appGlobalNavItem.type;
    }

    @NotNull
    public final LobAction getAction() {
        return this.action;
    }

    @Override // kotlin.InterfaceC88161b
    public int getIcon() {
        return this.icon;
    }

    @Override // kotlin.InterfaceC88161b
    @NotNull
    public String getLabel() {
        return this.label;
    }

    @Override // kotlin.InterfaceC88161b
    @NotNull
    public s73 getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.icon) * 31) + this.label.hashCode()) * 31) + this.action.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppGlobalNavItem(icon=" + this.icon + ", label=" + this.label + ", action=" + this.action + ", type=" + this.type + ")";
    }
}
