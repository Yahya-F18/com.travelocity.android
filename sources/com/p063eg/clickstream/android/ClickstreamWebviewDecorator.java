package com.p063eg.clickstream.android;

import android.webkit.WebView;
import com.expedia.cars.utils.CarsTestingTags;
import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.api.DeviceContextProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamWebviewDecorator.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/eg/clickstream/android/ClickstreamWebviewDecorator;", "", "deviceContextProvider", "Lcom/eg/clickstream/api/DeviceContextProvider;", "applicationContextProvider", "Lcom/eg/clickstream/ClickstreamApplicationDataProvider;", "(Lcom/eg/clickstream/api/DeviceContextProvider;Lcom/eg/clickstream/ClickstreamApplicationDataProvider;)V", "clickstreamOverrideString", "", "getClickstreamOverrideString", "()Ljava/lang/String;", "enableClickstream", "", CarsTestingTags.WEB_VIEW, "Landroid/webkit/WebView;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ClickstreamWebviewDecorator {

    @NotNull
    private final ClickstreamApplicationDataProvider applicationContextProvider;

    @NotNull
    private final DeviceContextProvider deviceContextProvider;

    public ClickstreamWebviewDecorator(@NotNull DeviceContextProvider deviceContextProvider, @NotNull ClickstreamApplicationDataProvider applicationContextProvider) {
        Intrinsics.checkNotNullParameter(deviceContextProvider, "deviceContextProvider");
        Intrinsics.checkNotNullParameter(applicationContextProvider, "applicationContextProvider");
        this.deviceContextProvider = deviceContextProvider;
        this.applicationContextProvider = applicationContextProvider;
    }

    private final String getClickstreamOverrideString() {
        String str = String.format("\n                window.eg_clickstream_overrides = {\n                    \"device_type\" : \"%s\",\n                    \"device_os\" : \"%s\",\n                    \"device_os_version\" : \"%s\",\n                    \"experience_type\" : \"Native App\",\n                    \"device_user_agent_id\" : \"%s\"\n                };\n                ", this.deviceContextProvider.getDevice_type(), this.deviceContextProvider.getDevice_os(), this.deviceContextProvider.getDevice_os_version(), this.applicationContextProvider.getApplicationDataV5().getIdentifiers().getDeviceUserAgentId());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void enableClickstream(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.evaluateJavascript(getClickstreamOverrideString(), null);
    }
}
