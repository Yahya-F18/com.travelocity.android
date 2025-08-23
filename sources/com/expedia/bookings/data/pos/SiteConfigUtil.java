package com.expedia.bookings.data.pos;

import com.expedia.bookings.apollographql.SiteConfigurationsQuery;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SiteConfigUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/data/pos/SiteConfigUtil;", "", "<init>", "()V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SiteConfigUtil {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: SiteConfigUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/pos/SiteConfigUtil$Companion;", "", "<init>", "()V", "getConfigFromSiteId", "Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;", "siteId", "", "configs", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SiteConfigurationsQuery.SiteConfiguration getConfigFromSiteId(int siteId, @NotNull List<SiteConfigurationsQuery.SiteConfiguration> configs) {
            Object next;
            Intrinsics.checkNotNullParameter(configs, "configs");
            Iterator<T> it = configs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((SiteConfigurationsQuery.SiteConfiguration) next).getSiteId() == siteId) {
                    break;
                }
            }
            return (SiteConfigurationsQuery.SiteConfiguration) next;
        }

        private Companion() {
        }
    }
}
