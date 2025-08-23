package com.expedia.profile.action.resolver;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: ProfileSDUIActionResolver.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \u0010\t\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R.\u0010\t\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/action/resolver/ProfileSDUIActionResolver;", "Lcom/expedia/profile/action/resolver/SDUIActionResolver;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "", "Ljava/lang/Class;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "Lxt3/a;", "Lcom/expedia/bookings/data/sdui/transformer/ActionHandler;", "handlersMap", "<init>", "(Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;Ljava/util/Map;)V", "action", "", "resolve", "(Lcom/expedia/bookings/data/sdui/SDUIAction;)V", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "Ljava/util/Map;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes6.dex */
public final class ProfileSDUIActionResolver implements SDUIActionResolver {
    public static final int $stable = 8;

    @NotNull
    private final ProfileAnalyticsLogger analyticsLogger;

    @NotNull
    private final Map<Class<? extends SDUIAction>, InterfaceC83974a<ActionHandler>> handlersMap;

    public ProfileSDUIActionResolver(@NotNull ProfileAnalyticsLogger analyticsLogger, @NotNull Map<Class<? extends SDUIAction>, InterfaceC83974a<ActionHandler>> handlersMap) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(handlersMap, "handlersMap");
        this.analyticsLogger = analyticsLogger;
        this.handlersMap = handlersMap;
    }

    @Override // com.expedia.profile.action.resolver.SDUIActionResolver
    public void resolve(@NotNull SDUIAction action) {
        ActionHandler actionHandler;
        Intrinsics.checkNotNullParameter(action, "action");
        this.analyticsLogger.logEvent(action.getAnalytics());
        InterfaceC83974a<ActionHandler> interfaceC83974a = this.handlersMap.get(action.getClass());
        if (interfaceC83974a == null || (actionHandler = interfaceC83974a.get()) == null) {
            return;
        }
        actionHandler.handle(action);
    }
}
