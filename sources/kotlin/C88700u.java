package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileButton;
import tz2.InterfaceC74590v;

/* compiled from: ProfileButtonOnClickProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lzv1/u;", "", "Lzv1/p;", "actionProvider", "Ltz2/v;", "tracking", "<init>", "(Lzv1/p;Ltz2/v;)V", "Ltm/g3$a;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/g3$a;)V", "", "payload", "Lcom/eg/clickstream/schema_v5/Event;", "event", "b", "(Ljava/lang/String;Lcom/eg/clickstream/schema_v5/Event;)V", "Lzv1/p;", "Ltz2/v;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv1.u */
/* loaded from: classes18.dex */
public final class C88700u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88685p actionProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C88700u(@NotNull InterfaceC88685p actionProvider, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(actionProvider, "actionProvider");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.actionProvider = actionProvider;
        this.tracking = tracking;
    }

    /* renamed from: a */
    public final void m278658a(@NotNull UniversalProfileButton.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Function0<Unit> function0Mo234083a = this.actionProvider.mo234083a(action);
        if (function0Mo234083a != null) {
            Iterator<T> it = action.m231203a().iterator();
            while (it.hasNext()) {
                UniversalProfileAnalyticEvent universalProfileAnalyticEvent = ((UniversalProfileButton.Analytic) it.next()).getUniversalProfileAnalyticEvent();
                Event eventM278536b = C88646c.m278536b(universalProfileAnalyticEvent);
                if (eventM278536b != null) {
                    m278659b(universalProfileAnalyticEvent.getPayload().toString(), eventM278536b);
                }
            }
            function0Mo234083a.invoke();
        }
    }

    /* renamed from: b */
    public final void m278659b(String payload, Event event) {
        this.tracking.track(event, payload);
    }
}
