package xo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.ClientSideImpressionEventAnalyticsFragment;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FallbackTravelersSelectorAnalytics.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010 \u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0014\u0010\"\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0014\u0010$\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u000bR\u0014\u0010&\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u000bR\u0014\u0010(\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u000bR\u0014\u0010*\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u000bR\u0014\u0010,\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u000b\u0082\u0001\u0002-.¨\u0006/"}, m122960d2 = {"Lxo2/c;", "", "<init>", "()V", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lke/l;", "b", "()Lke/l;", "actionFragment", "i", "doneButton", "h", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Ll10/c;", "j", "()Ll10/c;", "errorSummary", "e", "adultTravelerRemoved", "d", "adultTravelerAdded", "l", "infantInSeatRemoved", "k", "infantInSeatAdded", "n", "infantOnLapRemoved", "m", "infantOnLapAdded", "g", "childRemoved", PhoneLaunchActivity.TAG, "childAdded", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "addRoom", "q", "removeRoom", "p", "petsSelected", "o", "petsDeselected", "Lxo2/d;", "Lxo2/e;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xo2.c */
/* loaded from: classes2.dex */
public abstract class AbstractC83558c {
    public /* synthetic */ AbstractC83558c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public final ClientSideAnalytics m263348a(@NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        return new ClientSideAnalytics(linkName, referrerId, vr0.f205000g);
    }

    @NotNull
    /* renamed from: b */
    public abstract ClientSideAnalytics mo263349b();

    @NotNull
    /* renamed from: c */
    public abstract ClientSideAnalytics mo263350c();

    @NotNull
    /* renamed from: d */
    public abstract ClientSideAnalytics mo263351d();

    @NotNull
    /* renamed from: e */
    public abstract ClientSideAnalytics mo263352e();

    @NotNull
    /* renamed from: f */
    public abstract ClientSideAnalytics mo263353f();

    @NotNull
    /* renamed from: g */
    public abstract ClientSideAnalytics mo263354g();

    @NotNull
    /* renamed from: h */
    public abstract ClientSideAnalytics mo263355h();

    @NotNull
    /* renamed from: i */
    public abstract ClientSideAnalytics mo263356i();

    @NotNull
    /* renamed from: j */
    public abstract ClientSideImpressionEventAnalyticsFragment mo263357j();

    @NotNull
    /* renamed from: k */
    public abstract ClientSideAnalytics mo263358k();

    @NotNull
    /* renamed from: l */
    public abstract ClientSideAnalytics mo263359l();

    @NotNull
    /* renamed from: m */
    public abstract ClientSideAnalytics mo263360m();

    @NotNull
    /* renamed from: n */
    public abstract ClientSideAnalytics mo263361n();

    @NotNull
    /* renamed from: o */
    public abstract ClientSideAnalytics mo263362o();

    @NotNull
    /* renamed from: p */
    public abstract ClientSideAnalytics mo263363p();

    @NotNull
    /* renamed from: q */
    public abstract ClientSideAnalytics mo263364q();

    public AbstractC83558c() {
    }
}
