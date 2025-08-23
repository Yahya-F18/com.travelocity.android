package p706wj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.aa3;
import md0.bf1;
import md0.bl0;
import md0.bl2;
import md0.bs2;
import md0.c33;
import md0.cb3;
import md0.db2;
import md0.eb2;
import md0.ec0;
import md0.ef1;
import md0.ek2;
import md0.fp3;
import md0.fq0;
import md0.gk2;
import md0.hk2;
import md0.hl2;
import md0.ic2;
import md0.id2;
import md0.jc3;
import md0.jl2;
import md0.kc2;
import md0.ll2;
import md0.n03;
import md0.oy0;
import md0.qd2;
import md0.qj2;
import md0.qk2;
import md0.rb2;
import md0.rj2;
import md0.rk2;
import md0.s13;
import md0.sa2;
import md0.sk2;
import md0.sq4;
import md0.t11;
import md0.ta2;
import md0.th1;
import md0.tj2;
import md0.tm0;
import md0.ud1;
import md0.v33;
import md0.vk2;
import md0.wb2;
import md0.x92;
import md0.xb2;
import md0.ya2;
import md0.zr2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;
import p288he.C31906j2;
import p405le.C43643d;
import p405le.C43655j;
import p405le.C43664n0;
import p790yw.C86221c;
import p790yw.C86235q;
import p790yw.C86239u;
import se.C68347fa;
import se.C68499r6;
import se.C68500r7;
import se.C68574x8;
import se.C68586y8;

/* compiled from: PackageDetailsPrimersQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bz\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0007R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0007R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0007R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0007R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0007R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0007R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0007R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0007R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0007R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0007R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0007R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0007R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0007R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0007R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0007R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010\u0007R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0007R\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0007R\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0007R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0007R\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010\u0007R\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0007R\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0007R\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0007R\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010\u0007R\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010\u0007R\u001d\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0007\u001a\u0004\b|\u0010}¨\u0006\u007f"}, m122960d2 = {"Lwj/r0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__notifications", "d", "__notificationPrimer", "e", "__activityHeaderPrimer", PhoneLaunchActivity.TAG, "__flightHeaderPrimer", "g", "__groundTransferHeaderPrimer", "h", "__propertyHeaderPrimer", "i", "__headerPrimer", "j", "__onPackageDetailsProductContentPrimer", "k", "__primary", "l", "__secondaries", "m", "__contentHeader", "n", "__button", "o", "__action1", "p", "__onPackageUIButton", "q", "__action", "r", "__graphic", "s", "__primary2", "t", "__secondaries1", "u", "__onPackageUIMessagingCard", Defaults.ABLY_VERSION_PARAM, "__fallbackError", "w", "__travelerDetails", "x", "__departureDate", "y", "__journeyCriteria", "z", "__detailsCriteria", "A", "__errorMessage", "B", "__naturalKey", "C", "__onMishopUIFlightContentPrimer", "D", "__shoppingContext", "E", "__changePropertyAction", "F", "__shoppingContext1", "G", "__changeRoomAction", "H", "__naturalKey1", "I", "__onMishopUIPropertyContentPrimer", "J", "__productContentPrimer", "K", "__productContentPrimers", "L", "__flights", "M", "__properties", "N", "__packages", "O", "__products", "P", "__shoppedProducts", "Q", "__pricingDetailsPrimer", "R", "__primers", "S", "__state", "T", "__action2", "U", "__analytics", "V", "__button1", "W", "__onPackageUIExternalLinkAction", "X", "__errorAction", "Y", "__icon", "Z", "__primary4", "a0", "__secondaries2", "b0", "__onPackageUIExternalLinkEmptyStateError", "c0", "__criticalModuleFailureError", "d0", "__onPrebundlePackageDetailsPrimersSuccess", "e0", "__onPackageDetailsPrimersError", "f0", "__prebundlePackageDetailsPrimers", "g0", "__packagePrimers", "h0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.r0 */
/* loaded from: classes13.dex */
public final class C79549r0 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessage;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __naturalKey;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIFlightContentPrimer;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changePropertyAction;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext1;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeRoomAction;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __naturalKey1;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIPropertyContentPrimer;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productContentPrimer;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productContentPrimers;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flights;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __properties;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packages;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __products;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppedProducts;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricingDetailsPrimer;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primers;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __state;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action2;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button1;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageUIExternalLinkAction;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorAction;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary4;

    /* renamed from: a */
    @NotNull
    public static final C79549r0 f328203a = new C79549r0();

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries2;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageUIExternalLinkEmptyStateError;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __notifications;

    /* renamed from: c0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __criticalModuleFailureError;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __notificationPrimer;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPrebundlePackageDetailsPrimersSuccess;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityHeaderPrimer;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageDetailsPrimersError;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightHeaderPrimer;

    /* renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prebundlePackageDetailsPrimers;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __groundTransferHeaderPrimer;

    /* renamed from: g0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packagePrimers;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyHeaderPrimer;

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __headerPrimer;

    /* renamed from: i0 */
    public static final int f328220i0;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageDetailsProductContentPrimer;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contentHeader;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageUIButton;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary2;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries1;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageUIMessagingCard;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fallbackError;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerDetails;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __departureDate;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyCriteria;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsCriteria;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading"));
        C68499r6 c68499r6 = C68499r6.f274443a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c68499r6.m214407a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIPlacardNotification", C41062e.m123518e("MishopUIPlacardNotification")).m146496c(C68574x8.f274822a.m214482a()).m146494a());
        __notifications = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("notifications", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(db2.INSTANCE.m148774a())))).m146486e(listM123530q2).m146484c());
        __notificationPrimer = listM123518e;
        xb2.Companion companion2 = xb2.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("productType", C46503v.m146498b(companion2.m162219a())).m146484c());
        __activityHeaderPrimer = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("productType", C46503v.m146498b(companion2.m162219a())).m146484c());
        __flightHeaderPrimer = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("productType", C46503v.m146498b(companion2.m162219a())).m146484c());
        __groundTransferHeaderPrimer = listM123518e4;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("productType", C46503v.m146498b(companion2.m162219a())).m146484c());
        __propertyHeaderPrimer = listM123518e5;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("activityHeaderPrimer", ek2.INSTANCE.m149457a()).m146486e(listM123518e2).m146484c(), new C46499t.a("flightHeaderPrimer", sk2.INSTANCE.m158046a()).m146486e(listM123518e3).m146484c(), new C46499t.a("groundTransferHeaderPrimer", vk2.INSTANCE.m161219a()).m146486e(listM123518e4).m146484c(), new C46499t.a("propertyHeaderPrimer", ll2.INSTANCE.m153327a()).m146486e(listM123518e5).m146484c());
        __headerPrimer = listM123530q3;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("headerPrimer", C46503v.m146498b(jl2.INSTANCE.m152218a())).m146486e(listM123530q3).m146484c());
        __onPackageDetailsProductContentPrimer = listM123518e6;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __primary = listM123518e7;
        List<AbstractC46511z> listM123518e8 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __secondaries = listM123518e8;
        C46499t c46499tM146484c2 = new C46499t.a("primary", C46503v.m146498b(ya2.INSTANCE.m162736a())).m146486e(listM123518e7).m146484c();
        ic2.Companion companion3 = ic2.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m151548a())))).m146486e(listM123518e8).m146484c());
        __contentHeader = listM123530q4;
        List<AbstractC46511z> listM123518e9 = C41062e.m123518e(new C46499t.a("primary", companion.m149368a()).m146484c());
        __button = listM123518e9;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a());
        __action1 = listM123530q5;
        bl0.Companion companion4 = bl0.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(companion4.m147853a())).m146486e(listM123518e9).m146484c(), new C46499t.a("action", C46503v.m146498b(hk2.INSTANCE.m151106a())).m146486e(listM123530q5).m146484c());
        __onPackageUIButton = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIButton", C41062e.m123518e("PackageUIButton")).m146496c(listM123530q6).m146494a());
        __action = listM123530q7;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C68500r7 c68500r7 = C68500r7.f274445a;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c68500r7.m214408a()).m146494a());
        __graphic = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(c68499r6.m214407a()).m146494a());
        __primary2 = listM123530q9;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem"));
        C31906j2 c31906j2 = C31906j2.f119926a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c4, aVar3.m146496c(c31906j2.m94593a()).m146494a());
        __secondaries1 = listM123530q10;
        C46499t c46499tM146484c5 = new C46499t.a("action", gk2.INSTANCE.m150582a()).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q8).m146484c();
        tm0.Companion companion5 = tm0.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("primary", companion5.m158659a()).m146486e(listM123530q9).m146484c();
        fq0.Companion companion6 = fq0.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m150115a())))).m146486e(listM123530q10).m146484c());
        __onPackageUIMessagingCard = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIMessagingCard", C41062e.m123518e("PackageUIMessagingCard")).m146496c(listM123530q11).m146494a());
        __fallbackError = listM123530q12;
        bf1.Companion companion7 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("ages", C46503v.m146497a(C46503v.m146498b(companion7.m147782a()))).m146484c(), new C46499t.a("count", C46503v.m146498b(companion7.m147782a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_TRAVELER_TYPE, C46503v.m146498b(fp3.INSTANCE.m150108a())).m146484c());
        __travelerDetails = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(C43655j.f174798a.m137091a()).m146494a());
        __departureDate = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("origin", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("destination", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("departureDate", C46503v.m146498b(ec0.INSTANCE.m149322a())).m146486e(listM123530q14).m146484c(), new C46499t.a("flightsCabinClass", C46503v.m146498b(t11.INSTANCE.m158328a())).m146484c());
        __journeyCriteria = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("travelerDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(kc2.INSTANCE.m152651a())))).m146486e(listM123530q13).m146484c(), new C46499t.a("journeyCriteria", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ta2.INSTANCE.m158494a())))).m146486e(listM123530q15).m146484c(), new C46499t.a("tripType", C46503v.m146498b(ud1.INSTANCE.m159105b())).m146484c());
        __detailsCriteria = listM123530q16;
        List<AbstractC46511z> listM123518e10 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __errorMessage = listM123518e10;
        C46499t c46499tM146484c8 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey"));
        C86221c c86221c = C86221c.f355889a;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(c46499tM146484c8, aVar4.m146496c(c86221c.m270696a()).m146494a());
        __naturalKey = listM123530q17;
        C46499t c46499tM146484c9 = new C46499t.a(FlightsConstants.UPSELL_OFFER_TOKEN, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("contentHeader", wb2.INSTANCE.m161660a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("fallbackError", C46503v.m146498b(bl2.INSTANCE.m147857a())).m146486e(listM123530q12).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("detailsCriteria", C46503v.m146498b(sa2.INSTANCE.m157205a())).m146486e(listM123530q16).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("errorMessage", C46503v.m146498b(companion3.m151548a())).m146486e(listM123518e10).m146484c();
        oy0.Companion companion8 = oy0.INSTANCE;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, new C46499t.a("naturalKey", C46503v.m146498b(companion8.m155293a())).m146486e(listM123530q17).m146484c());
        __onMishopUIFlightContentPrimer = listM123530q18;
        C46499t c46499tM146484c14 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar5 = new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext"));
        C1192h0 c1192h0 = C1192h0.f6081a;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(c46499tM146484c14, aVar5.m146496c(c1192h0.m3737a()).m146494a());
        __shoppingContext = listM123530q19;
        cb3.Companion companion9 = cb3.INSTANCE;
        List<AbstractC46511z> listM123518e11 = C41062e.m123518e(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion9.m148242a())).m146486e(listM123530q19).m146484c());
        __changePropertyAction = listM123518e11;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(c1192h0.m3737a()).m146494a());
        __shoppingContext1 = listM123530q20;
        List<AbstractC46511z> listM123518e12 = C41062e.m123518e(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion9.m148242a())).m146486e(listM123530q20).m146484c());
        __changeRoomAction = listM123518e12;
        C46499t c46499tM146484c15 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar6 = new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey"));
        C86239u c86239u = C86239u.f355980a;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(c46499tM146484c15, aVar6.m146496c(c86239u.m270714a()).m146494a());
        __naturalKey1 = listM123530q21;
        C46499t c46499tM146484c16 = new C46499t.a("changePropertyAction", C46503v.m146498b(c33.INSTANCE.m148118a())).m146486e(listM123518e11).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("changeRoomAction", C46503v.m146498b(n03.INSTANCE.m154172a())).m146486e(listM123518e12).m146484c();
        s13.Companion companion10 = s13.INSTANCE;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(c46499tM146484c16, c46499tM146484c17, new C46499t.a("naturalKey", C46503v.m146498b(companion10.m157084a())).m146486e(listM123530q21).m146484c(), new C46499t.a("relativeChangePropertyLink", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("relativeChangeRoomLink", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMishopUIPropertyContentPrimer = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIFlightContentPrimer", C41062e.m123518e("MishopUIFlightContentPrimer")).m146496c(listM123530q18).m146494a(), new C46501u.a("MishopUIPropertyContentPrimer", C41062e.m123518e("MishopUIPropertyContentPrimer")).m146496c(listM123530q22).m146494a());
        __productContentPrimer = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageDetailsProductContentPrimer", C41062e.m123518e("PackageDetailsProductContentPrimer")).m146496c(listM123518e6).m146494a(), new C46499t.a("productContentPrimer", C46503v.m146498b(hl2.INSTANCE.m151118a())).m146486e(listM123530q23).m146484c());
        __productContentPrimers = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey")).m146496c(c86221c.m270696a()).m146494a());
        __flights = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey")).m146496c(c86239u.m270714a()).m146494a());
        __properties = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageNaturalKey", C41062e.m123518e("PackageNaturalKey")).m146496c(C86235q.f355965a.m270710a()).m146494a());
        __packages = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("flights", C46503v.m146497a(C46503v.m146498b(companion8.m155293a()))).m146486e(listM123530q25).m146484c(), new C46499t.a("properties", C46503v.m146497a(C46503v.m146498b(companion10.m157084a()))).m146486e(listM123530q26).m146484c(), new C46499t.a(Constants.SERVICE_PACKAGES, C46503v.m146497a(C46503v.m146498b(rj2.INSTANCE.m156815a()))).m146486e(listM123530q27).m146484c());
        __products = listM123530q28;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(new C46499t.a("products", C46503v.m146498b(id2.INSTANCE.m151566a())).m146486e(listM123530q28).m146484c(), new C46499t.a("shoppingPath", C46503v.m146498b(jc3.INSTANCE.m152101a())).m146484c());
        __shoppedProducts = listM123530q29;
        List<AbstractC46511z> listM123518e13 = C41062e.m123518e(new C46499t.a("shoppedProducts", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(aa3.INSTANCE.m147155a())))).m146486e(listM123530q29).m146484c());
        __pricingDetailsPrimer = listM123518e13;
        List<AbstractC46511z> listM123530q30 = C41063f.m123530q(new C46499t.a("notificationPrimer", C46503v.m146498b(eb2.INSTANCE.m149314a())).m146486e(listM123518e).m146484c(), new C46499t.a("productContentPrimers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(qj2.INSTANCE.m156232a())))).m146486e(listM123530q24).m146484c(), new C46499t.a("pricingDetailsPrimer", C46503v.m146498b(rb2.INSTANCE.m156704a())).m146486e(listM123518e13).m146484c());
        __primers = listM123530q30;
        List<AbstractC46511z> listM123518e14 = C41062e.m123518e(new C46499t.a("multiItemSessionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __state = listM123518e14;
        List<AbstractC46511z> listM123530q31 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SelectPackageMultiItemShoppingAction", C41062e.m123518e("SelectPackageMultiItemShoppingAction")).m146496c(C68586y8.f274885a.m214494a()).m146494a());
        __action2 = listM123530q31;
        List<AbstractC46511z> listM123530q32 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q32;
        List<AbstractC46511z> listM123530q33 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __button1 = listM123530q33;
        List<AbstractC46511z> listM123530q34 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(qd2.INSTANCE.m156152a())).m146486e(listM123530q31).m146484c(), new C46499t.a("analytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q32).m146484c(), new C46499t.a("button", C46503v.m146498b(companion4.m147853a())).m146486e(listM123530q33).m146484c());
        __onPackageUIExternalLinkAction = listM123530q34;
        List<AbstractC46511z> listM123530q35 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIExternalLinkAction", C41062e.m123518e("PackageUIExternalLinkAction")).m146496c(listM123530q34).m146494a());
        __errorAction = listM123530q35;
        List<AbstractC46511z> listM123530q36 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c68500r7.m214408a()).m146494a());
        __icon = listM123530q36;
        List<AbstractC46511z> listM123530q37 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(c68499r6.m214407a()).m146494a());
        __primary4 = listM123530q37;
        List<AbstractC46511z> listM123530q38 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(c31906j2.m94593a()).m146494a());
        __secondaries2 = listM123530q38;
        List<AbstractC46511z> listM123530q39 = C41063f.m123530q(new C46499t.a("errorAction", qk2.INSTANCE.m156243a()).m146486e(listM123530q35).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q36).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion5.m158659a())).m146486e(listM123530q37).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m150115a())))).m146486e(listM123530q38).m146484c());
        __onPackageUIExternalLinkEmptyStateError = listM123530q39;
        List<AbstractC46511z> listM123530q40 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIExternalLinkEmptyStateError", C41062e.m123518e("PackageUIExternalLinkEmptyStateError")).m146496c(listM123530q39).m146494a());
        __criticalModuleFailureError = listM123530q40;
        List<AbstractC46511z> listM123530q41 = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(companion5.m158659a())).m146486e(listM123530q).m146484c(), new C46499t.a("primers", C46503v.m146498b(bs2.INSTANCE.m147967a())).m146486e(listM123530q30).m146484c(), new C46499t.a("state", C46503v.m146498b(x92.INSTANCE.m162188a())).m146486e(listM123518e14).m146484c(), new C46499t.a("criticalModuleFailureError", C46503v.m146498b(rk2.INSTANCE.m156831a())).m146486e(listM123530q40).m146484c());
        __onPrebundlePackageDetailsPrimersSuccess = listM123530q41;
        List<AbstractC46511z> listM123530q42 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageDetailsPrimersError", C41062e.m123518e("PackageDetailsPrimersError")).m146496c(C68347fa.f273655a.m214255a()).m146494a());
        __onPackageDetailsPrimersError = listM123530q42;
        List<AbstractC46511z> listM123530q43 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PrebundlePackageDetailsPrimersSuccess", C41062e.m123518e("PrebundlePackageDetailsPrimersSuccess")).m146496c(listM123530q41).m146494a(), new C46501u.a("PackageDetailsPrimersError", C41062e.m123518e("PackageDetailsPrimersError")).m146496c(listM123530q42).m146494a());
        __prebundlePackageDetailsPrimers = listM123530q43;
        C46499t.a aVar7 = new C46499t.a("prebundlePackageDetailsPrimers", C46503v.m146498b(zr2.INSTANCE.m163550a()));
        tj2.Companion companion11 = tj2.INSTANCE;
        List<AbstractC46511z> listM123518e15 = C41062e.m123518e(aVar7.m146483b(C41063f.m123530q(new C46491p.a(companion11.m158623b()).m146463b(new C46464b0("multiItemPriceToken")).m146462a(), new C46491p.a(companion11.m158624c()).m146463b(new C46464b0("multiItemSessionId")).m146462a())).m146486e(listM123530q43).m146484c());
        __packagePrimers = listM123518e15;
        __root = C41062e.m123518e(new C46499t.a("packagePrimers", C46503v.m146498b(companion11.m158622a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160447N6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e15).m146484c());
        f328220i0 = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250725a() {
        return __root;
    }
}
