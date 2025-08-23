package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.deeplink.FatherTripsDeeplink;
import com.expedia.bookings.deeplink.SharedItineraryDeepLink;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80858z;
import zs3.InterfaceC88517g;

/* compiled from: TripsDeeplinkRouter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/TripsDeeplinkRouter;", "", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "<init>", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "Landroid/content/Context;", "context", "", "sharableUrl", "", "gotoSharedItin", "(Landroid/content/Context;Ljava/lang/String;)V", "", "value", "Lws3/z;", "simpleSingle", "(Z)Lws3/z;", "goFetchSharedItinSingle", "(Landroid/content/Context;Ljava/lang/String;)Lws3/z;", "Lcom/expedia/bookings/deeplink/FatherTripsDeeplink;", "deeplinkFather", "handle", "(Landroid/content/Context;Lcom/expedia/bookings/deeplink/FatherTripsDeeplink;)V", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsDeeplinkRouter {

    @NotNull
    private static final String ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP = "ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP";

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripsDeeplinkRouter.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/TripsDeeplinkRouter$Companion;", "", "<init>", "()V", "ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TripsDeeplinkRouter(@NotNull INavUtilsWrapper navUtils) {
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        this.navUtils = navUtils;
    }

    private final AbstractC80858z<Boolean> goFetchSharedItinSingle(final Context context, final String sharableUrl) {
        AbstractC80858z<Boolean> abstractC80858zM255834k = AbstractC80858z.m255834k(new Callable() { // from class: com.expedia.bookings.itin.utils.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TripsDeeplinkRouter.goFetchSharedItinSingle$lambda$1(this.f48583d, context, sharableUrl);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255834k, "fromCallable(...)");
        return abstractC80858zM255834k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean goFetchSharedItinSingle$lambda$1(TripsDeeplinkRouter tripsDeeplinkRouter, Context context, String str) {
        tripsDeeplinkRouter.gotoSharedItin(context, str);
        return Boolean.TRUE;
    }

    private final void gotoSharedItin(Context context, String sharableUrl) {
        Intent launchIntent = this.navUtils.getLaunchIntent(context);
        launchIntent.setFlags(603979776);
        launchIntent.putExtra("ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP", sharableUrl);
        context.startActivity(launchIntent);
    }

    private final AbstractC80858z<Boolean> simpleSingle(final boolean value) {
        AbstractC80858z<Boolean> abstractC80858zM255834k = AbstractC80858z.m255834k(new Callable() { // from class: com.expedia.bookings.itin.utils.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(value);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255834k, "fromCallable(...)");
        return abstractC80858zM255834k;
    }

    public final void handle(@NotNull final Context context, @NotNull FatherTripsDeeplink deeplinkFather) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkFather, "deeplinkFather");
        (deeplinkFather instanceof SharedItineraryDeepLink ? goFetchSharedItinSingle(context, ((SharedItineraryDeepLink) deeplinkFather).getUrl()) : simpleSingle(false)).m255847q(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.utils.TripsDeeplinkRouter.handle.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean handled) {
                Intrinsics.checkNotNullParameter(handled, "handled");
                if (handled.booleanValue()) {
                    return;
                }
                TripsDeeplinkRouter.this.navUtils.goToItinFromConfirmation(context);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.itin.utils.TripsDeeplinkRouter.handle.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable th4) {
                Intrinsics.checkNotNullParameter(th4, "<unused var>");
            }
        }).dispose();
    }
}
