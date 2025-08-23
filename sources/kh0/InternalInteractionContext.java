package kh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vh0.ActionEvent;

/* compiled from: InternalInteractionContext.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lkh0/d;", "", "", "viewId", "Lvh0/a$d;", "actionType", "", "eventCreatedAtNanos", "<init>", "(Ljava/lang/String;Lvh0/a$d;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lvh0/a$d;", "()Lvh0/a$d;", "J", "()J", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: kh0.d, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InternalInteractionContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActionEvent.d actionType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long eventCreatedAtNanos;

    public InternalInteractionContext(@NotNull String viewId, @NotNull ActionEvent.d actionType, long j14) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.viewId = viewId;
        this.actionType = actionType;
        this.eventCreatedAtNanos = j14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ActionEvent.d getActionType() {
        return this.actionType;
    }

    /* renamed from: b, reason: from getter */
    public final long getEventCreatedAtNanos() {
        return this.eventCreatedAtNanos;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InternalInteractionContext)) {
            return false;
        }
        InternalInteractionContext internalInteractionContext = (InternalInteractionContext) other;
        return Intrinsics.m123810e(this.viewId, internalInteractionContext.viewId) && this.actionType == internalInteractionContext.actionType && this.eventCreatedAtNanos == internalInteractionContext.eventCreatedAtNanos;
    }

    public int hashCode() {
        return (((this.viewId.hashCode() * 31) + this.actionType.hashCode()) * 31) + Long.hashCode(this.eventCreatedAtNanos);
    }

    @NotNull
    public String toString() {
        return "InternalInteractionContext(viewId=" + this.viewId + ", actionType=" + this.actionType + ", eventCreatedAtNanos=" + this.eventCreatedAtNanos + ")";
    }
}
