package com.expedia.bookings.sdui.triplist;

import android.content.Context;
import androidx.core.app.C3747q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv2.C74229b0;
import vj0.InterfaceC77835d;

/* compiled from: SDUIRequestNotificationPermissionViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/SDUIRequestNotificationPermissionViewModel;", "", "Lvj0/d;", "egSignalProvider", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "notificationsEnabled", "<init>", "(Lvj0/d;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "", "block", "requestNotificationPermission", "(Lkotlin/jvm/functions/Function0;)V", "Lvj0/d;", "Landroid/content/Context;", "Lkotlin/jvm/functions/Function0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SDUIRequestNotificationPermissionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final InterfaceC77835d egSignalProvider;

    @NotNull
    private final Function0<Boolean> notificationsEnabled;

    public SDUIRequestNotificationPermissionViewModel(@NotNull InterfaceC77835d egSignalProvider, @NotNull Context context, @NotNull Function0<Boolean> notificationsEnabled) {
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationsEnabled, "notificationsEnabled");
        this.egSignalProvider = egSignalProvider;
        this.context = context;
        this.notificationsEnabled = notificationsEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Context context) {
        return C3747q.m16418c(context).m16421a();
    }

    public final void requestNotificationPermission(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.notificationsEnabled.invoke().booleanValue()) {
            block.invoke();
        } else {
            this.egSignalProvider.publish(new C74229b0(block));
        }
    }

    public /* synthetic */ SDUIRequestNotificationPermissionViewModel(InterfaceC77835d interfaceC77835d, final Context context, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC77835d, context, (i14 & 4) != 0 ? new Function0() { // from class: com.expedia.bookings.sdui.triplist.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SDUIRequestNotificationPermissionViewModel._init_$lambda$0(context));
            }
        } : function0);
    }
}
