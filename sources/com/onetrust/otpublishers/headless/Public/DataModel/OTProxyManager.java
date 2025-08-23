package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.Keep;
import java.net.URL;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyManager;", "", "getProxyDomain", "Ljava/net/URL;", "type", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyType;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public interface OTProxyManager {
    @Keep
    URL getProxyDomain(@NotNull OTProxyType type);
}
