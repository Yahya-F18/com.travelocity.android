package com.expedia.bookings.user;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.BranchConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mr3.InterfaceC53109a;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieDomainProvider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/user/CookieDomainProviderImpl;", "Lcom/expedia/bookings/user/CookieDomainProvider;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "e3EndpointProviderInterface", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lmr3/a;Lmr3/a;)V", "", "originalUrl", "getParentDomainUrl", "(Ljava/lang/String;)Ljava/lang/String;", "", "getCookieDomainList", "()Ljava/util/Set;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lmr3/a;", "CookieDomainProviderEvent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CookieDomainProviderImpl implements CookieDomainProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53109a<BuildConfigProvider> buildConfigProvider;

    @NotNull
    private final EndpointProviderInterface e3EndpointProviderInterface;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    /* compiled from: CookieDomainProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/user/CookieDomainProviderImpl$CookieDomainProviderEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CookieDomainProviderEvent implements SystemEvent {

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.ERROR;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    public CookieDomainProviderImpl(@NotNull EndpointProviderInterface e3EndpointProviderInterface, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger, @NotNull InterfaceC53109a<BuildConfigProvider> buildConfigProvider) {
        Intrinsics.checkNotNullParameter(e3EndpointProviderInterface, "e3EndpointProviderInterface");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.e3EndpointProviderInterface = e3EndpointProviderInterface;
        this.systemEventLogger = systemEventLogger;
        this.buildConfigProvider = buildConfigProvider;
    }

    private final String getParentDomainUrl(String originalUrl) {
        try {
            HttpUrl httpUrl = HttpUrl.INSTANCE.get(originalUrl);
            List listSplit$default = StringsKt.split$default(httpUrl.host(), new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null);
            if (listSplit$default.size() == 1) {
                return originalUrl;
            }
            String strE0 = CollectionsKt.m123302E0(CollectionsKt.m123338j1(listSplit$default, 2), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
            String str = httpUrl.scheme() + "://" + strE0 + AgentHeaderCreator.AGENT_DIVIDER;
            if (httpUrl.pathSegments().isEmpty()) {
                return str;
            }
            return str + CollectionsKt.m123302E0(httpUrl.pathSegments(), AgentHeaderCreator.AGENT_DIVIDER, null, null, 0, null, null, 62, null);
        } catch (Exception e14) {
            this.systemEventLogger.get().log(new CookieDomainProviderEvent(), C41076s.m123584f(TuplesKt.m122991a("url", originalUrl)), e14);
            return originalUrl;
        }
    }

    @Override // com.expedia.bookings.user.CookieDomainProvider
    @NotNull
    public Set<String> getCookieDomainList() {
        HashSet hashSet = new HashSet();
        hashSet.add(this.e3EndpointProviderInterface.getE3EndpointUrl());
        if (Intrinsics.m123810e(this.buildConfigProvider.get().getFlavor(), "hcom")) {
            hashSet.add(getParentDomainUrl(this.e3EndpointProviderInterface.getE3EndpointUrl()));
        }
        return hashSet;
    }
}
