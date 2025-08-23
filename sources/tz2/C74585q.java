package tz2;

import bk0.ViewInfo;
import bk0.ViewMetadata;
import com.p063eg.clickstream.Event;
import jz2.ClickStreamAnalyticsEvent;
import jz2.UISPrimeAnalyticsEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mz2.ViewContext;
import org.jetbrains.annotations.NotNull;
import pj0.InterfaceC60320a;
import pj0.InterfaceC60321b;
import pj0.InterfaceC60322c;
import vx3.C78546a;

/* compiled from: LoggingDecoratedAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ltz2/q;", "Lpj0/c;", "<init>", "()V", "Lpj0/b;", "event", "Lpj0/a;", "context", "", "trackEvent", "(Lpj0/b;Lpj0/a;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.q */
/* loaded from: classes2.dex */
public final class C74585q implements InterfaceC60322c {
    @Override // pj0.InterfaceC60322c
    public void trackEvent(@NotNull InterfaceC60321b event, InterfaceC60320a context) {
        ViewMetadata viewMetadata;
        ViewInfo viewInfo;
        ViewMetadata viewMetadata2;
        ViewInfo viewInfo2;
        ViewMetadata viewMetadata3;
        ViewInfo viewInfo3;
        Intrinsics.checkNotNullParameter(event, "event");
        String pageName = null;
        ViewContext viewContext = context instanceof ViewContext ? (ViewContext) context : null;
        if (event instanceof ClickStreamAnalyticsEvent) {
            C78546a.b bVarM246645k = C78546a.INSTANCE.m246645k("SharedUI");
            ClickStreamAnalyticsEvent clickStreamAnalyticsEvent = (ClickStreamAnalyticsEvent) event;
            Event event2 = clickStreamAnalyticsEvent.getEvent();
            String serverPayload = clickStreamAnalyticsEvent.getServerPayload();
            if (viewContext != null && (viewMetadata3 = viewContext.getViewMetadata()) != null && (viewInfo3 = viewMetadata3.getViewInfo()) != null) {
                pageName = viewInfo3.getPageName();
            }
            bVarM246645k.mo246636a("ClickStream Event: Event Name " + event2 + ", server Payload " + serverPayload + ", context " + pageName, new Object[0]);
            return;
        }
        if (event instanceof UISPrimeAnalyticsEvent) {
            C78546a.b bVarM246645k2 = C78546a.INSTANCE.m246645k("SharedUI");
            if (viewContext != null && (viewMetadata2 = viewContext.getViewMetadata()) != null && (viewInfo2 = viewMetadata2.getViewInfo()) != null) {
                pageName = viewInfo2.getPageName();
            }
            bVarM246645k2.mo246636a("UisPrimeEvent: Event " + event + ", context " + pageName, new Object[0]);
            return;
        }
        C78546a.b bVarM246645k3 = C78546a.INSTANCE.m246645k("SharedUI");
        if (viewContext != null && (viewMetadata = viewContext.getViewMetadata()) != null && (viewInfo = viewMetadata.getViewInfo()) != null) {
            pageName = viewInfo.getPageName();
        }
        bVarM246645k3.mo246636a("Unhandled Event: " + event + ", context " + pageName, new Object[0]);
    }
}
