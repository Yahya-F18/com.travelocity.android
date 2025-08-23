package com.expedia.profile.common;

import android.os.Bundle;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;

/* compiled from: NavDirectionsFromId.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/common/NavDirectionsFromId;", "Li7/w;", "", "actionId", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/expedia/profile/common/NavDirectionsFromId;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getActionId", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class NavDirectionsFromId implements InterfaceC33754w {
    public static final int $stable = 8;
    private final int actionId;

    @NotNull
    private final Bundle arguments = C33545c.m99647a();

    public NavDirectionsFromId(int i14) {
        this.actionId = i14;
    }

    public static /* synthetic */ NavDirectionsFromId copy$default(NavDirectionsFromId navDirectionsFromId, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = navDirectionsFromId.actionId;
        }
        return navDirectionsFromId.copy(i14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getActionId() {
        return this.actionId;
    }

    @NotNull
    public final NavDirectionsFromId copy(int actionId) {
        return new NavDirectionsFromId(actionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavDirectionsFromId) && this.actionId == ((NavDirectionsFromId) other).actionId;
    }

    @Override // kotlin.InterfaceC33754w
    public int getActionId() {
        return this.actionId;
    }

    @Override // kotlin.InterfaceC33754w
    @NotNull
    public Bundle getArguments() {
        return this.arguments;
    }

    public int hashCode() {
        return Integer.hashCode(this.actionId);
    }

    @NotNull
    public String toString() {
        return "NavDirectionsFromId(actionId=" + this.actionId + ")";
    }
}
