package ou2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;
import wt2.InterfaceC80868c;

/* compiled from: ManageNavigateToPhoneAction.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lke/s3;", "uILinkAction", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/s3;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ou2.a */
/* loaded from: classes2.dex */
public final class C58396a {
    /* renamed from: a */
    public static final void m182665a(@NotNull UiLinkAction uILinkAction, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super InterfaceC80868c, Unit> navAction) {
        Intrinsics.checkNotNullParameter(uILinkAction, "uILinkAction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        navAction.invoke(new InterfaceC80868c.NavigateToDialTelephone(uILinkAction.getResource().getUri().getValue()));
        UiLinkAction.Analytics analytics = uILinkAction.getAnalytics();
        C68042r.m213549l(tracking, new ClientSideAnalytics(analytics.getClientSideAnalytics().getLinkName(), analytics.getClientSideAnalytics().getReferrerId(), vr0.f205000g));
    }
}
