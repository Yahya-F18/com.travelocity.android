package com.expedia.bookings.apollographql.type;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0018\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJP\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b \u0010\f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/IdentityInput;", "", "Lma/w0;", "Lcom/expedia/bookings/apollographql/type/AuthenticationState;", "authState", "", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "expUserId", "tuid", "<init>", "(Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/type/IdentityInput;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getAuthState", "Ljava/lang/String;", "getDuaid", "getExpUserId", "getTuid", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class IdentityInput {

    @NotNull
    private final AbstractC46506w0<AuthenticationState> authState;

    @NotNull
    private final String duaid;

    @NotNull
    private final AbstractC46506w0<String> expUserId;

    @NotNull
    private final AbstractC46506w0<String> tuid;

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityInput(@NotNull AbstractC46506w0<? extends AuthenticationState> authState, @NotNull String duaid, @NotNull AbstractC46506w0<String> expUserId, @NotNull AbstractC46506w0<String> tuid) {
        Intrinsics.checkNotNullParameter(authState, "authState");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(tuid, "tuid");
        this.authState = authState;
        this.duaid = duaid;
        this.expUserId = expUserId;
        this.tuid = tuid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IdentityInput copy$default(IdentityInput identityInput, AbstractC46506w0 abstractC46506w0, String str, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = identityInput.authState;
        }
        if ((i14 & 2) != 0) {
            str = identityInput.duaid;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = identityInput.expUserId;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w03 = identityInput.tuid;
        }
        return identityInput.copy(abstractC46506w0, str, abstractC46506w02, abstractC46506w03);
    }

    @NotNull
    public final AbstractC46506w0<AuthenticationState> component1() {
        return this.authState;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    public final AbstractC46506w0<String> component3() {
        return this.expUserId;
    }

    @NotNull
    public final AbstractC46506w0<String> component4() {
        return this.tuid;
    }

    @NotNull
    public final IdentityInput copy(@NotNull AbstractC46506w0<? extends AuthenticationState> authState, @NotNull String duaid, @NotNull AbstractC46506w0<String> expUserId, @NotNull AbstractC46506w0<String> tuid) {
        Intrinsics.checkNotNullParameter(authState, "authState");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(tuid, "tuid");
        return new IdentityInput(authState, duaid, expUserId, tuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityInput)) {
            return false;
        }
        IdentityInput identityInput = (IdentityInput) other;
        return Intrinsics.m123810e(this.authState, identityInput.authState) && Intrinsics.m123810e(this.duaid, identityInput.duaid) && Intrinsics.m123810e(this.expUserId, identityInput.expUserId) && Intrinsics.m123810e(this.tuid, identityInput.tuid);
    }

    @NotNull
    public final AbstractC46506w0<AuthenticationState> getAuthState() {
        return this.authState;
    }

    @NotNull
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    public final AbstractC46506w0<String> getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    public final AbstractC46506w0<String> getTuid() {
        return this.tuid;
    }

    public int hashCode() {
        return (((((this.authState.hashCode() * 31) + this.duaid.hashCode()) * 31) + this.expUserId.hashCode()) * 31) + this.tuid.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityInput(authState=" + this.authState + ", duaid=" + this.duaid + ", expUserId=" + this.expUserId + ", tuid=" + this.tuid + ")";
    }

    public /* synthetic */ IdentityInput(AbstractC46506w0 abstractC46506w0, String str, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
