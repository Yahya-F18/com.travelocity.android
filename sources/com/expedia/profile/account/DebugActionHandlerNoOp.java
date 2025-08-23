package com.expedia.profile.account;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugActionHandlerNoOp.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/profile/account/DebugActionHandlerNoOp;", "Lcom/expedia/profile/account/DebugActionHandler;", "<init>", "()V", "", "link", "", "handle", "(Ljava/lang/String;)Z", "Law3/e0;", "Lcom/expedia/profile/account/AccountNavigationAction;", CancelUrlParams.flow, "", "setNavigationStateFlow", "(Law3/e0;)V", "clickstreamDebugState", "Law3/e0;", "getClickstreamDebugState", "()Law3/e0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DebugActionHandlerNoOp implements DebugActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> clickstreamDebugState = C5629u0.m25784a(Boolean.FALSE);

    @Override // com.expedia.profile.account.DebugActionHandler
    @NotNull
    public InterfaceC5597e0<Boolean> getClickstreamDebugState() {
        return this.clickstreamDebugState;
    }

    @Override // com.expedia.profile.account.DebugActionHandler
    public boolean handle(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        return false;
    }

    @Override // com.expedia.profile.account.DebugActionHandler
    public void setNavigationStateFlow(@NotNull InterfaceC5597e0<AccountNavigationAction> flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }
}
