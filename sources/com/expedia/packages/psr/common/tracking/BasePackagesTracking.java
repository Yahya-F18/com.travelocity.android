package com.expedia.packages.psr.common.tracking;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: BasePackagesTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "Ltz2/w;", "", "", "", "getExtensions", "()Ljava/util/Map;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface BasePackagesTracking extends InterfaceC74591w {

    /* compiled from: BasePackagesTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static Map<String, Object> getExtensions(@NotNull BasePackagesTracking basePackagesTracking) {
            return null;
        }
    }

    Map<String, Object> getExtensions();

    @Override // tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();
}
