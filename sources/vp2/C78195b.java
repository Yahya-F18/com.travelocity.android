package vp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlaybackUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Ll10/v0$a;", "Lke/l;", "b", "(Ll10/v0$a;)Lke/l;", "Ll10/v0;", "Lge/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/v0;)Lge/m1;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vp2.b */
/* loaded from: classes2.dex */
public final class C78195b {
    @NotNull
    /* renamed from: a */
    public static final EgdsButton m245605a(@NotNull EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment) {
        Intrinsics.checkNotNullParameter(eGDSSearchPlaybackFragment, "<this>");
        return eGDSSearchPlaybackFragment.getHideButton().getEgdsButton();
    }

    @NotNull
    /* renamed from: b */
    public static final ClientSideAnalytics m245606b(@NotNull EGDSSearchPlaybackFragment.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), null);
    }
}
