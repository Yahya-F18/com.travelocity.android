package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContext;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Action;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MojoAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/MojoAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Action;", "action", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "templateComponentId", "Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;", ModuleRequest.JSON_PROPERTY_LOCAL_STATE, "<init>", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/Action;Lmd0/vr0;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;)V", "component1", "()Lcom/expediagroup/ui/platform/mojo/protocol/model/Action;", "component2", "()Lmd0/vr0;", "component3", "()Ljava/lang/String;", "component4", "()Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;", "copy", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/Action;Lmd0/vr0;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;)Lcom/expedia/bookings/androidcommon/action/MojoAction;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Action;", "getAction", "Lmd0/vr0;", "getEventType", "Ljava/lang/String;", "getTemplateComponentId", "Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;", "getLocalState", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MojoAction implements StorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final Action action;

    @NotNull
    private final vr0 eventType;
    private final ILocalStateContext localState;
    private final String templateComponentId;

    public MojoAction(@NotNull Action action, @NotNull vr0 eventType, String str, ILocalStateContext iLocalStateContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.action = action;
        this.eventType = eventType;
        this.templateComponentId = str;
        this.localState = iLocalStateContext;
    }

    public static /* synthetic */ MojoAction copy$default(MojoAction mojoAction, Action action, vr0 vr0Var, String str, ILocalStateContext iLocalStateContext, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            action = mojoAction.action;
        }
        if ((i14 & 2) != 0) {
            vr0Var = mojoAction.eventType;
        }
        if ((i14 & 4) != 0) {
            str = mojoAction.templateComponentId;
        }
        if ((i14 & 8) != 0) {
            iLocalStateContext = mojoAction.localState;
        }
        return mojoAction.copy(action, vr0Var, str, iLocalStateContext);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final vr0 getEventType() {
        return this.eventType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    /* renamed from: component4, reason: from getter */
    public final ILocalStateContext getLocalState() {
        return this.localState;
    }

    @NotNull
    public final MojoAction copy(@NotNull Action action, @NotNull vr0 eventType, String templateComponentId, ILocalStateContext localState) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new MojoAction(action, eventType, templateComponentId, localState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MojoAction)) {
            return false;
        }
        MojoAction mojoAction = (MojoAction) other;
        return Intrinsics.m123810e(this.action, mojoAction.action) && this.eventType == mojoAction.eventType && Intrinsics.m123810e(this.templateComponentId, mojoAction.templateComponentId) && Intrinsics.m123810e(this.localState, mojoAction.localState);
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final vr0 getEventType() {
        return this.eventType;
    }

    public final ILocalStateContext getLocalState() {
        return this.localState;
    }

    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    public int hashCode() {
        int iHashCode = ((this.action.hashCode() * 31) + this.eventType.hashCode()) * 31;
        String str = this.templateComponentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ILocalStateContext iLocalStateContext = this.localState;
        return iHashCode2 + (iLocalStateContext != null ? iLocalStateContext.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MojoAction(action=" + this.action + ", eventType=" + this.eventType + ", templateComponentId=" + this.templateComponentId + ", localState=" + this.localState + ")";
    }

    public /* synthetic */ MojoAction(Action action, vr0 vr0Var, String str, ILocalStateContext iLocalStateContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(action, (i14 & 2) != 0 ? vr0.f205000g : vr0Var, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : iLocalStateContext);
    }
}
