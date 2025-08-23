package com.p063eg.clickstream.dagger.modules;

import android.content.Context;
import androidx.view.C4120n0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TrackingAction;
import com.google.gson.C19427e;
import com.p063eg.clickstream.CachedWorkerDelegate;
import com.p063eg.clickstream.Clickstream;
import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.android.AndroidDeviceContextProvider;
import com.p063eg.clickstream.android.ApplicationLifecycleEventProcessor;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.android.ClickstreamWebViewClient;
import com.p063eg.clickstream.android.ClickstreamWebviewDecorator;
import com.p063eg.clickstream.api.DeviceContextProvider;
import com.p063eg.clickstream.dagger.scopes.ClickstreamScope;
import com.p063eg.clickstream.storage.Persistence;
import com.p063eg.clickstream.time.DateTimeProvider;
import com.p063eg.clickstream.time.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ClickstreamModule.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010#J\u001f\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020'H\u0007¢\u0006\u0004\b,\u0010-J7\u0010\u000b\u001a\u00020\n2\u0006\u0010/\u001a\u00020.2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0001\u00101\u001a\u000200H\u0007¢\u0006\u0004\b\u000b\u00102¨\u00064"}, m122960d2 = {"Lcom/eg/clickstream/dagger/modules/ClickstreamModule;", "", "<init>", "()V", "Lcom/eg/clickstream/storage/Persistence;", "", "", "persistentCache", "Landroid/content/Context;", "appContext", "Lcom/eg/clickstream/CachedWorkerDelegate;", "cachedWorkerDelegate", "Lcom/eg/clickstream/Clickstream;", TrackingAction.JSON_PROPERTY_CLICKSTREAM, "(Lcom/eg/clickstream/storage/Persistence;Landroid/content/Context;Lcom/eg/clickstream/CachedWorkerDelegate;)Lcom/eg/clickstream/Clickstream;", "delay", "()J", "", "retries", "()I", "Lxv3/o0;", "scope", "()Lxv3/o0;", "Lcom/eg/clickstream/time/DateTimeProvider;", "provider", "Lcom/eg/clickstream/time/DateTimeSource;", "DateTimeSource", "(Lcom/eg/clickstream/time/DateTimeProvider;)Lcom/eg/clickstream/time/DateTimeSource;", "context", "Lcom/eg/clickstream/api/DeviceContextProvider;", "deviceIdContextProvider", "(Landroid/content/Context;)Lcom/eg/clickstream/api/DeviceContextProvider;", "Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor$LifecycleTracker;", "lifecycleTracker", "Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor;", "(Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor$LifecycleTracker;)Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor;", "deviceContextProvider", "Lcom/eg/clickstream/ClickstreamApplicationDataProvider;", "applicationContextProvider", "Lcom/eg/clickstream/android/ClickstreamWebviewDecorator;", "clickstreamWebviewDecorator", "(Lcom/eg/clickstream/api/DeviceContextProvider;Lcom/eg/clickstream/ClickstreamApplicationDataProvider;)Lcom/eg/clickstream/android/ClickstreamWebviewDecorator;", "decorator", "Lcom/eg/clickstream/android/ClickstreamWebViewClient;", "clickstreamWebViewClient", "(Lcom/eg/clickstream/android/ClickstreamWebviewDecorator;)Lcom/eg/clickstream/android/ClickstreamWebViewClient;", "Lcom/eg/clickstream/android/ClickstreamApi;", "api", "Lcom/google/gson/e;", "gson", "(Lcom/eg/clickstream/android/ClickstreamApi;Lcom/eg/clickstream/storage/Persistence;Lcom/google/gson/e;)Lcom/eg/clickstream/CachedWorkerDelegate;", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ClickstreamModule {

    @NotNull
    public static final String CLICKSTREAM_PUBLISHER_CONTEXT = "ClickstreamPublisherContext";

    @NotNull
    public static final String CLICKSTREAM_PUBLISHER_RETRIES = "ClickstreamPublisherRetries";

    @NotNull
    public static final String CLICKSTREAM_PUBLISHER_RETRY_DELAY_MS = "ClickstreamPublisherRetryDelayMs";

    @NotNull
    public static final String CLICKSTREAM_PUBLISHER_SCOPE = "ClickstreamPublisherScope";

    @ClickstreamScope
    @NotNull
    public final DateTimeSource DateTimeSource(@NotNull DateTimeProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }

    @ClickstreamScope
    @NotNull
    public final CachedWorkerDelegate cachedWorkerDelegate(@NotNull ClickstreamApi api, @NotNull Persistence<Long, String> persistentCache, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(persistentCache, "persistentCache");
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new CachedWorkerDelegate(api, persistentCache, gson);
    }

    @ClickstreamScope
    @NotNull
    public final Clickstream clickstream(@NotNull Persistence<Long, String> persistentCache, @NotNull Context appContext, @NotNull CachedWorkerDelegate cachedWorkerDelegate) {
        Intrinsics.checkNotNullParameter(persistentCache, "persistentCache");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cachedWorkerDelegate, "cachedWorkerDelegate");
        return new Clickstream(persistentCache, appContext, cachedWorkerDelegate);
    }

    @ClickstreamScope
    @NotNull
    public final ClickstreamWebViewClient clickstreamWebViewClient(@NotNull ClickstreamWebviewDecorator decorator) {
        Intrinsics.checkNotNullParameter(decorator, "decorator");
        return new ClickstreamWebViewClient(decorator);
    }

    @ClickstreamScope
    @NotNull
    public final ClickstreamWebviewDecorator clickstreamWebviewDecorator(@NotNull DeviceContextProvider deviceContextProvider, @NotNull ClickstreamApplicationDataProvider applicationContextProvider) {
        Intrinsics.checkNotNullParameter(deviceContextProvider, "deviceContextProvider");
        Intrinsics.checkNotNullParameter(applicationContextProvider, "applicationContextProvider");
        return new ClickstreamWebviewDecorator(deviceContextProvider, applicationContextProvider);
    }

    @ClickstreamScope
    public final long delay() {
        return 750L;
    }

    @ClickstreamScope
    @NotNull
    public final DeviceContextProvider deviceIdContextProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidDeviceContextProvider(context);
    }

    @ClickstreamScope
    @NotNull
    public final ApplicationLifecycleEventProcessor lifecycleTracker(@NotNull ApplicationLifecycleEventProcessor.LifecycleTracker lifecycleTracker) {
        Intrinsics.checkNotNullParameter(lifecycleTracker, "lifecycleTracker");
        return new ApplicationLifecycleEventProcessor(lifecycleTracker);
    }

    @ClickstreamScope
    public final int retries() {
        return 3;
    }

    @ClickstreamScope
    @NotNull
    public final InterfaceC84103o0 scope() {
        InterfaceC4149x interfaceC4149xM18726k = C4120n0.m18726k();
        Intrinsics.checkNotNullExpressionValue(interfaceC4149xM18726k, "get(...)");
        return C84107p0.m264721h(C4151y.m18797a(interfaceC4149xM18726k), C84060e1.m264495b());
    }
}
