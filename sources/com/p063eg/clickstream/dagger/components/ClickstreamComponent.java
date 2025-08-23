package com.p063eg.clickstream.dagger.components;

import android.content.Context;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TrackingAction;
import com.p063eg.clickstream.ApplicationDataProvider;
import com.p063eg.clickstream.Clickstream;
import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.ClickstreamTracker;
import com.p063eg.clickstream.DataCaptureTracker;
import com.p063eg.clickstream.android.ApplicationLifecycleEventProcessor;
import com.p063eg.clickstream.android.ClickstreamWebViewClient;
import com.p063eg.clickstream.dagger.modules.NetworkingModule;
import com.p063eg.clickstream.dagger.scopes.ClickstreamScope;
import com.p063eg.clickstream.debugger.EventValidator;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamComponent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u000eJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000f"}, m122960d2 = {"Lcom/eg/clickstream/dagger/components/ClickstreamComponent;", "", TrackingAction.JSON_PROPERTY_CLICKSTREAM, "Lcom/eg/clickstream/Clickstream;", "clickstreamTracker", "Lcom/eg/clickstream/ClickstreamTracker;", "clickstreamWebViewClient", "Lcom/eg/clickstream/android/ClickstreamWebViewClient;", "dataCaptureTracker", "Lcom/eg/clickstream/DataCaptureTracker;", "eventProcessor", "Lcom/eg/clickstream/android/ApplicationLifecycleEventProcessor;", "eventValidator", "Lcom/eg/clickstream/debugger/EventValidator;", "Factory", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ClickstreamScope
/* loaded from: classes12.dex */
public interface ClickstreamComponent {

    /* compiled from: ClickstreamComponent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/dagger/components/ClickstreamComponent$Factory;", "", "create", "Lcom/eg/clickstream/dagger/components/ClickstreamComponent;", "applicationDataProvider", "Lcom/eg/clickstream/ApplicationDataProvider;", "clickstreamApplicationDataProvider", "Lcom/eg/clickstream/ClickstreamApplicationDataProvider;", "subdomain", "", "androidApplicationContext", "Landroid/content/Context;", "okHttpClient", "Lokhttp3/OkHttpClient;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public interface Factory {

        /* compiled from: ClickstreamComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ ClickstreamComponent create$default(Factory factory, ApplicationDataProvider applicationDataProvider, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider, String str, Context context, OkHttpClient okHttpClient, int i14, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
                }
                if ((i14 & 16) != 0) {
                    okHttpClient = NetworkingModule.INSTANCE.defaultHttpClient();
                }
                return factory.create(applicationDataProvider, clickstreamApplicationDataProvider, str, context, okHttpClient);
            }
        }

        @NotNull
        ClickstreamComponent create(@NotNull ApplicationDataProvider applicationDataProvider, @NotNull ClickstreamApplicationDataProvider clickstreamApplicationDataProvider, @NotNull String subdomain, @NotNull Context androidApplicationContext, @NotNull OkHttpClient okHttpClient);
    }

    @NotNull
    Clickstream clickstream();

    @NotNull
    ClickstreamTracker clickstreamTracker();

    @NotNull
    ClickstreamWebViewClient clickstreamWebViewClient();

    @NotNull
    DataCaptureTracker dataCaptureTracker();

    @NotNull
    ApplicationLifecycleEventProcessor eventProcessor();

    @NotNull
    EventValidator eventValidator();
}
