package com.expedia.bookings.androidcommon.searchentry;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.AbstractEGActionHandler;
import com.expedia.bookings.androidcommon.action.LobAction;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LobActionHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/LobActionHandler;", "Lcom/expedia/bookings/androidcommon/action/AbstractEGActionHandler;", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "globalNavActionHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;)V", "action", "Landroid/content/Context;", "context", "Li7/p;", "navController", "", "actionContext", "", "onAction$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/action/LobAction;Landroid/content/Context;Li7/p;Ljava/lang/Object;)Z", "onAction", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LobActionHandler extends AbstractEGActionHandler<LobAction> {
    public static final int $stable = 8;

    @NotNull
    private final GlobalNavActionHandler globalNavActionHandler;

    public LobActionHandler(@NotNull GlobalNavActionHandler globalNavActionHandler) {
        Intrinsics.checkNotNullParameter(globalNavActionHandler, "globalNavActionHandler");
        this.globalNavActionHandler = globalNavActionHandler;
    }

    @Override // com.expedia.bookings.androidcommon.action.AbstractEGActionHandler
    public boolean onAction$AndroidCommon_release(@NotNull LobAction action, Context context, C33747p navController, Object actionContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (context == null) {
            return false;
        }
        this.globalNavActionHandler.handleGlobalNavAction(action, context);
        return true;
    }
}
