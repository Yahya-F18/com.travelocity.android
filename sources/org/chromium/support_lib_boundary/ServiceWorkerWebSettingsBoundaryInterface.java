package org.chromium.support_lib_boundary;

import java.util.Set;

/* loaded from: classes11.dex */
public interface ServiceWorkerWebSettingsBoundaryInterface {
    boolean getAllowContentAccess();

    boolean getAllowFileAccess();

    boolean getBlockNetworkLoads();

    int getCacheMode();

    Set<String> getRequestedWithHeaderOriginAllowList();

    void setAllowContentAccess(boolean z14);

    void setAllowFileAccess(boolean z14);

    void setBlockNetworkLoads(boolean z14);

    void setCacheMode(int i14);

    void setRequestedWithHeaderOriginAllowList(Set<String> set);
}
