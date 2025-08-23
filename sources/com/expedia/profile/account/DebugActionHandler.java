package com.expedia.profile.account;

import aw3.InterfaceC5597e0;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugActionHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H&¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/account/DebugActionHandler;", "", "", "link", "", "handle", "(Ljava/lang/String;)Z", "Law3/e0;", "Lcom/expedia/profile/account/AccountNavigationAction;", CancelUrlParams.flow, "", "setNavigationStateFlow", "(Law3/e0;)V", "getClickstreamDebugState", "()Law3/e0;", "clickstreamDebugState", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface DebugActionHandler {
    @NotNull
    InterfaceC5597e0<Boolean> getClickstreamDebugState();

    boolean handle(@NotNull String link);

    void setNavigationStateFlow(@NotNull InterfaceC5597e0<AccountNavigationAction> flow);
}
