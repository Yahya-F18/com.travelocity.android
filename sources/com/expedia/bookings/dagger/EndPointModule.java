package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.res.AssetManager;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.server.EndpointProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EndPointModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/EndPointModule;", "", "<init>", "()V", "provideEndpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EndPointModule {
    public static final int $stable = 0;

    @NotNull
    public static final EndPointModule INSTANCE = new EndPointModule();

    private EndPointModule() {
    }

    @NotNull
    public final EndpointProviderInterface provideEndpointProvider(@NotNull Context context) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String serverEndpointsConfigurationPath = ProductFlavorFeatureConfiguration.getInstance().getServerEndpointsConfigurationPath();
            AssetManager assets = context.getAssets();
            Intrinsics.m123812g(serverEndpointsConfigurationPath);
            InputStream inputStreamOpen = assets.open(serverEndpointsConfigurationPath);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return new EndpointProvider(context, inputStreamOpen);
        } catch (Exception e14) {
            throw new RuntimeException(e14);
        }
    }
}
