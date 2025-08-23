package e52;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d52.C21272c;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsActionHandler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Le52/h;", "", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Ltz2/v;", "tracking", "Le52/i;", "onAction", "<init>", "(Landroid/content/Context;Le52/e1;Ltz2/v;Le52/i;)V", "Le52/c;", "action", "", "b", "(Le52/c;)V", "Le52/d;", "analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Le52/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "()Landroid/content/Context;", "Le52/e1;", "Ltz2/v;", "d", "Le52/i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.h */
/* loaded from: classes19.dex */
public class C24064h {

    /* renamed from: e */
    public static final int f84918e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24057e1 flightsLinkLauncher;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: d, reason: from kotlin metadata */
    public final FlightsActionHandlerOnActionData onAction;

    public C24064h(@NotNull Context context, @NotNull InterfaceC24057e1 flightsLinkLauncher, InterfaceC74590v interfaceC74590v, FlightsActionHandlerOnActionData c24067i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        this.context = context;
        this.flightsLinkLauncher = flightsLinkLauncher;
        this.tracking = interfaceC74590v;
        this.onAction = c24067i;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: b */
    public void mo70884b(@NotNull AbstractC24049c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m70885c(action.getAnalytics());
        action.mo70839b(this.context, this.flightsLinkLauncher, this.onAction);
    }

    /* renamed from: c */
    public final void m70885c(FlightsActionAnalytics analytics) {
        InterfaceC74590v interfaceC74590v;
        if (analytics != null) {
            List<ClientActionFragment.AnalyticsList> listM70866b = analytics.m70866b();
            if (listM70866b != null) {
                for (ClientActionFragment.AnalyticsList analyticsList : listM70866b) {
                    InterfaceC74590v interfaceC74590v2 = this.tracking;
                    if (interfaceC74590v2 != null) {
                        C68042r.m213549l(interfaceC74590v2, analyticsList.getClientSideAnalytics());
                    }
                }
            }
            ClientSideAnalytics clientSideAnalyticsM70865a = analytics.getAnalytics();
            if (clientSideAnalyticsM70865a != null && (interfaceC74590v = this.tracking) != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM70865a);
            }
            List<UisPrimeClientSideAnalytics> listM70867c = analytics.m70867c();
            if (listM70867c != null) {
                for (UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics : listM70867c) {
                    InterfaceC74590v interfaceC74590v3 = this.tracking;
                    if (interfaceC74590v3 != null) {
                        C21272c.m62468g(interfaceC74590v3, uisPrimeClientSideAnalytics, null, 2, null);
                    }
                }
            }
        }
    }

    public /* synthetic */ C24064h(Context context, InterfaceC24057e1 interfaceC24057e1, InterfaceC74590v interfaceC74590v, FlightsActionHandlerOnActionData c24067i, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, interfaceC24057e1, (i14 & 4) != 0 ? null : interfaceC74590v, (i14 & 8) != 0 ? null : c24067i);
    }
}
