package ou2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.Event;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import q30.UILinkActionFragment;
import s72.C68042r;
import t50.TripsUiLinkAction;
import tz2.InterfaceC74590v;
import wt2.InterfaceC80868c;

/* compiled from: ManageUILinkAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001aE\u0010\u0013\u001a\u00020\u0006*\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lq30/p;", "uILinkActionFragment", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "b", "(Lq30/p;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lke/s3;", "uILinkAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/s3;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lt50/h5;", "Lcom/eg/clickstream/Event;", "event", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lt50/h5;Ltz2/v;Lcom/eg/clickstream/Event;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ou2.e */
/* loaded from: classes2.dex */
public final class C58400e {
    @Deprecated
    /* renamed from: a */
    public static final void m182679a(UiLinkAction uiLinkAction, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super InterfaceC80868c, Unit> navAction) {
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        boolean z14 = (uiLinkAction != null ? uiLinkAction.getTarget() : null) != uq4.f202407h;
        if (uiLinkAction == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) {
            return;
        }
        navAction.invoke(new InterfaceC80868c.e(uri.getValue(), z14, false, false, false, 28, null));
        UiLinkAction.Analytics analytics = uiLinkAction.getAnalytics();
        C68042r.m213549l(tracking, new ClientSideAnalytics(analytics.getClientSideAnalytics().getLinkName(), analytics.getClientSideAnalytics().getReferrerId(), vr0.f205001h));
    }

    /* renamed from: b */
    public static final void m182680b(UILinkActionFragment uILinkActionFragment, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super InterfaceC80868c, Unit> navAction) {
        UILinkActionFragment.Resource resource;
        String value;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        boolean z14 = (uILinkActionFragment != null ? uILinkActionFragment.getTarget() : null) != uq4.f202407h;
        if (uILinkActionFragment == null || (resource = uILinkActionFragment.getResource()) == null || (value = resource.getValue()) == null) {
            return;
        }
        navAction.invoke(new InterfaceC80868c.e(value, z14, false, false, false, 28, null));
        UILinkActionFragment.Analytics analytics = uILinkActionFragment.getAnalytics();
        C68042r.m213549l(tracking, new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), vr0.f205001h));
    }

    /* renamed from: c */
    public static final void m182681c(@NotNull TripsUiLinkAction tripsUiLinkAction, @NotNull InterfaceC74590v tracking, Event event, String str, @NotNull Function1<? super InterfaceC80868c, Unit> navAction) {
        Intrinsics.checkNotNullParameter(tripsUiLinkAction, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        navAction.invoke(new InterfaceC80868c.e(tripsUiLinkAction.getResource().getUri().getValue(), tripsUiLinkAction.getTarget() != uq4.f202407h, false, false, false, 28, null));
        if (event != null) {
            tracking.track(event, str);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m182682d(TripsUiLinkAction tripsUiLinkAction, InterfaceC74590v interfaceC74590v, Event event, String str, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            event = null;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        m182681c(tripsUiLinkAction, interfaceC74590v, event, str, function1);
    }
}
