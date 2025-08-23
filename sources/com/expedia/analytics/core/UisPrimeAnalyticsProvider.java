package com.expedia.analytics.core;

import com.expedia.analytics.legacy.uisprime.UISPrimeReferrer;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.cars.utils.CarConstants;
import java.util.ArrayList;
import java.util.List;
import jz2.UISPrimeAnalyticsEvent;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kz2.UISPrimeMessage;
import mz2.ViewContext;
import org.jetbrains.annotations.NotNull;
import pj0.InterfaceC60320a;
import pj0.InterfaceC60321b;
import pj0.InterfaceC60322c;

/* compiled from: UisPrimeAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/analytics/core/UisPrimeAnalyticsProvider;", "Lpj0/c;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "uisPrimeService", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)V", "Lpj0/b;", "event", "Lpj0/a;", "context", "", "trackEvent", "(Lpj0/b;Lpj0/a;)V", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UisPrimeAnalyticsProvider implements InterfaceC60322c {

    @NotNull
    private final UISPrimeService uisPrimeService;

    public UisPrimeAnalyticsProvider(@NotNull UISPrimeService uisPrimeService) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        this.uisPrimeService = uisPrimeService;
    }

    @Override // pj0.InterfaceC60322c
    public void trackEvent(@NotNull InterfaceC60321b event, InterfaceC60320a context) {
        String referrerId;
        Intrinsics.checkNotNullParameter(event, "event");
        List listM123527n = null;
        UISPrimeAnalyticsEvent uISPrimeAnalyticsEvent = event instanceof UISPrimeAnalyticsEvent ? (UISPrimeAnalyticsEvent) event : null;
        if (uISPrimeAnalyticsEvent == null) {
            return;
        }
        ViewContext viewContext = context instanceof ViewContext ? (ViewContext) context : null;
        if (viewContext == null || (referrerId = uISPrimeAnalyticsEvent.getReferrerId()) == null) {
            return;
        }
        if (referrerId.length() <= 0) {
            referrerId = null;
        }
        if (referrerId == null) {
            return;
        }
        UISPrimeReferrer uISPrimeReferrer = new UISPrimeReferrer(referrerId, uISPrimeAnalyticsEvent.getLinkName(), EventType.INSTANCE.fromString(uISPrimeAnalyticsEvent.getEventType()).getType());
        List<UISPrimeMessage> listM115185f = uISPrimeAnalyticsEvent.m115185f();
        if (listM115185f != null) {
            List<UISPrimeMessage> list = listM115185f;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (UISPrimeMessage uISPrimeMessage : list) {
                listM123527n.add(new AnalyticsMicroMessage(uISPrimeMessage.getSchemaName(), uISPrimeMessage.getMessageContent()));
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AnalyticsMicroMessage("referrer", uISPrimeReferrer));
        UISPrimeMessage.PageIdentity pageIdentity = uISPrimeAnalyticsEvent.getPageIdentity();
        if (pageIdentity != null) {
            arrayList.add(new AnalyticsMicroMessage(CarConstants.KEY_PAGE_IDENTITY, pageIdentity));
        }
        arrayList.addAll(listM123527n);
        UISPrimeService.DefaultImpls.logMicroMessages$default(this.uisPrimeService, arrayList, viewContext.getViewMetadata().getInstanceId(), null, viewContext.getViewMetadata(), 4, null);
    }
}
