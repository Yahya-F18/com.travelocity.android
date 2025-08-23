package com.expedia.bookings.account;

import android.content.Context;
import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.facebook.C18749v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import li3.C44051a;
import org.jetbrains.annotations.NotNull;

/* compiled from: FacebookInitializer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/account/FacebookInitializer;", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lli3/a$b;", "completionHandler", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/server/EndpointProviderInterface;Lli3/a$b;)V", "", "initialize", "()V", "Landroid/content/Context;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lli3/a$b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FacebookInitializer implements Initializer {
    public static final int $stable = 8;

    @NotNull
    private final C44051a.b completionHandler;

    @NotNull
    private final Context context;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    public FacebookInitializer(@NotNull Context context, @NotNull EndpointProviderInterface endpointProvider, @NotNull C44051a.b completionHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        this.context = context;
        this.endpointProvider = endpointProvider;
        this.completionHandler = completionHandler;
    }

    @Override // com.expedia.bookings.androidcommon.util.Initializer
    public void initialize() {
        C18749v.m49429V(this.endpointProvider.getFacebookEndpointAppID());
        C18749v.m49430W(this.endpointProvider.getFacebookEndpointClientToken());
        C18749v.m49420M(this.context);
        C44051a.m138471d(this.context, this.completionHandler);
    }
}
