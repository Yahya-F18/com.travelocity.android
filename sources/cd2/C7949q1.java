package cd2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import pz2.InterfaceC61717d;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import w12.EnumC78671a;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: SearchResultsLogger.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$¨\u0006&"}, m122960d2 = {"Lcd2/q1;", "", "Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "<init>", "(Ltz2/o;Ltz2/u;)V", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lpz2/d;", "experiment", "", PhoneLaunchActivity.TAG, "(Lmd0/xx1;Lpz2/d;)V", "", "bannerName", "e", "(Ljava/lang/String;)V", "b", "()V", "Lyz2/a;", "event", "", "data", "d", "(Lyz2/a;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/o;", "Ltz2/u;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "()Z", "splunkLoggingEnabled", "", "Ljava/util/List;", "loggedEventKeys", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.q1 */
/* loaded from: classes19.dex */
public final class C7949q1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy splunkLoggingEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> loggedEventKeys;

    public C7949q1(@NotNull AbstractC74583o experimentProvider, InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.experimentProvider = experimentProvider;
        this.telemetryProvider = interfaceC74589u;
        this.splunkLoggingEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: cd2.p1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C7949q1.m32678g(this.f40787d));
            }
        });
        ArrayList arrayList = new ArrayList();
        this.loggedEventKeys = arrayList;
        arrayList.clear();
    }

    /* renamed from: g */
    public static final boolean m32678g(C7949q1 c7949q1) {
        return !c7949q1.experimentProvider.resolveExperiment(EnumC78671a.f322469V2.getId()).isControl();
    }

    /* renamed from: b */
    public final void m32679b() {
        this.loggedEventKeys.clear();
    }

    /* renamed from: c */
    public final boolean m32680c() {
        return ((Boolean) this.splunkLoggingEnabled.getValue()).booleanValue();
    }

    /* renamed from: d */
    public final void m32681d(SystemEvent event, Map<String, String> data) {
        InterfaceC74589u interfaceC74589u;
        if (!m32680c() || (interfaceC74589u = this.telemetryProvider) == null) {
            return;
        }
        InterfaceC74589u.a.m234666c(interfaceC74589u, event, data, null, null, 12, null);
    }

    /* renamed from: e */
    public final void m32682e(@NotNull String bannerName) {
        Intrinsics.checkNotNullParameter(bannerName, "bannerName");
        if (this.loggedEventKeys.contains(bannerName)) {
            return;
        }
        m32681d(new SystemEvent("ClientDrivenLoyaltyBannerAppeared", EnumC86408b.f356600e), C41076s.m123584f(TuplesKt.m122991a("bannerName", bannerName)));
        this.loggedEventKeys.add(bannerName);
    }

    /* renamed from: f */
    public final void m32683f(@NotNull xx1 lineOfBusiness, @NotNull InterfaceC61717d experiment) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        if (experiment.isControl()) {
            m32681d(new SystemEvent("ServerDrivenBannerDisabled", EnumC86408b.f356602g), C41077t.m123594n(TuplesKt.m122991a(CarConstants.KEY_LINE_OF_BUSINESS, lineOfBusiness.name()), TuplesKt.m122991a("bucketValue", experiment.getExperimentId() + ":" + experiment.getBucketValue())));
        }
    }
}
