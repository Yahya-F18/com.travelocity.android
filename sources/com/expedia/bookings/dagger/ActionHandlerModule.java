package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.action.EGActionHandler;
import com.expedia.bookings.androidcommon.action.EGActionHandlerImpl;
import com.expedia.bookings.androidcommon.action.handler.DeepLinkEGActionHandler;
import com.expedia.bookings.androidcommon.searchentry.LobActionHandler;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActionHandlerModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\nH'¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ActionHandlerModule;", "", "bindsEGActionHandler", "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "impl", "Lcom/expedia/bookings/androidcommon/action/EGActionHandlerImpl;", "bindsLobActionHandler", "lobActionHandler", "Lcom/expedia/bookings/androidcommon/searchentry/LobActionHandler;", "bindsDeepLinkActionHandler", "Lcom/expedia/bookings/androidcommon/action/handler/DeepLinkEGActionHandler;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ActionHandlerModule {
    @NotNull
    EGActionHandler bindsDeepLinkActionHandler(@NotNull DeepLinkEGActionHandler impl);

    @NotNull
    EGActionHandler bindsEGActionHandler(@NotNull EGActionHandlerImpl impl);

    @NotNull
    EGActionHandler bindsLobActionHandler(@NotNull LobActionHandler lobActionHandler);
}
