package p318ig;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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
import md0.C48145h5;
import md0.C50405s2;
import md0.a10;
import md0.aa2;
import md0.aa3;
import md0.bf1;
import md0.bl2;
import md0.c33;
import md0.ca2;
import md0.cb3;
import md0.da2;
import md0.ea2;
import md0.ec0;
import md0.ed2;
import md0.ef1;
import md0.fa2;
import md0.fp3;
import md0.gc2;
import md0.hs2;
import md0.ic2;
import md0.id2;
import md0.jc3;
import md0.jf1;
import md0.kc2;
import md0.n03;
import md0.oy0;
import md0.p01;
import md0.pl2;
import md0.qd2;
import md0.rb2;
import md0.s13;
import md0.sa2;
import md0.sb2;
import md0.t11;
import md0.ta2;
import md0.tb2;
import md0.tc2;
import md0.th1;
import md0.tv2;
import md0.ud1;
import md0.v33;
import md0.vb2;
import md0.w92;
import md0.wb2;
import md0.x92;
import md0.ya2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;
import p016ak.C1239y;
import p405le.C43643d;
import p405le.C43655j;
import p790yw.C86220b;
import p790yw.C86221c;
import p790yw.C86222d;
import p790yw.C86239u;

/* compiled from: AndroidPackagesShoppingPathPrimersQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0003\b\u0092\u0001\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0007R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0007R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0007R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0007R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0007R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0007R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0007R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0007R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0007R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0007R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0007R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0007R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0007R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0007R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0007R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010\u0007R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0007R\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0007R\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0007R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0007R\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010\u0007R\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0007R\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0007R\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0007R\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010\u0007R\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010\u0007R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0007R\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010\u0007R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0007R\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0007R\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0007R\u001c\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0007R\u001c\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u0007R\u001c\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u0007R\u001c\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0007R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\u0007R\u001c\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\u0007R\u001c\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\u0007R!\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\u000f\n\u0005\b\u0093\u0001\u0010\u0007\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u0097\u0001"}, m122960d2 = {"Lig/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__primary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__secondaries", "d", "__contentHeader", "e", "__travelerDetails", PhoneLaunchActivity.TAG, "__departureDate", "g", "__journeyCriteria", "h", "__detailsCriteria", "i", "__errorMessage", "j", "__naturalKey", "k", "__fallbackError", "l", "__onMishopUIFlightContentPrimer", "m", "__primary1", "n", "__secondaries1", "o", "__propertyContentHeader", "p", "__shoppingContext", "q", "__changePropertyAction", "r", "__shoppingContext1", "s", "__changeRoomAction", "t", "__naturalKey1", "u", "__fallbackErrorCard", Defaults.ABLY_VERSION_PARAM, "__onMishopUIPropertyContentPrimer", "w", "__contentPrimers", "x", "__productContentPrimer", "y", "__travelers", "z", "__searchContext", "A", "__onMishopUIActivitiesCrossSellPrimer", "B", "__crossSellProductPrimers", "C", "__crossSellPrimer", "D", "__flights", "E", "__properties", "F", "__groundTransfers", "G", "__activities", "H", "__products", "I", "__shoppedProducts", "J", "__pricingDetailsPrimer", "K", "__onMishopUIHeaderText", "L", "__shoppingContext2", "M", "__onDetailsMultiItemShoppingAction", "N", "__action", "O", "__analytics", "P", "__onMishopDetailsUIAction", "Q", "__icon", "R", "__shoppingContext3", "S", "__onMultiItemShoppingAction", "T", "__action2", "U", "__analytics1", "V", "__onMishopUIExternalLinkButton", "W", "__action1", "X", "__onMishopUIHeaderText1", "Y", "__primary2", "Z", "__onMishopUIText", "a0", "__secondaries2", "b0", "__onMishopUIEmptyStateErrorElement", "c0", "__content", "d0", "__error", "e0", "__state", "f0", "__stepIndicatorPrimer", "g0", "__clickAnalytics", "h0", "__errorAnalytics", "i0", "__flights1", "j0", "__properties1", "k0", "__groundTransfers1", "l0", "__activities1", "m0", "__products1", "n0", "__totalPrice", "o0", "__checkoutButtonPrimer", "p0", "__tripSaveItemPrimer", "q0", "__primers", "r0", "__onShoppingPathPrimersQuery", "s0", "__shoppingPathPrimers", "t0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig.b */
/* loaded from: classes13.dex */
public final class C34207b {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIActivitiesCrossSellPrimer;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __crossSellProductPrimers;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __crossSellPrimer;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flights;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __properties;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __groundTransfers;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activities;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __products;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppedProducts;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricingDetailsPrimer;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIHeaderText;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext2;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onDetailsMultiItemShoppingAction;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopDetailsUIAction;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext3;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemShoppingAction;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action2;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIExternalLinkButton;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIHeaderText1;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary2;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIText;

    /* renamed from: a */
    @NotNull
    public static final C34207b f129950a = new C34207b();

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries2;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIEmptyStateErrorElement;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: c0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contentHeader;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __error;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerDetails;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __state;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __departureDate;

    /* renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepIndicatorPrimer;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyCriteria;

    /* renamed from: g0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsCriteria;

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessage;

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flights1;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __naturalKey;

    /* renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __properties1;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fallbackError;

    /* renamed from: k0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __groundTransfers1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIFlightContentPrimer;

    /* renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activities1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary1;

    /* renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __products1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries1;

    /* renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalPrice;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyContentHeader;

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutButtonPrimer;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: p0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripSaveItemPrimer;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changePropertyAction;

    /* renamed from: q0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primers;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext1;

    /* renamed from: r0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingPathPrimersQuery;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeRoomAction;

    /* renamed from: s0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingPathPrimers;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __naturalKey1;

    /* renamed from: t0, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fallbackErrorCard;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIPropertyContentPrimer;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contentPrimers;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productContentPrimer;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchContext;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __primary = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __secondaries = listM123518e2;
        ya2.Companion companion2 = ya2.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("primary", C46503v.m146498b(companion2.m162736a())).m146486e(listM123518e).m146484c();
        ic2.Companion companion3 = ic2.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m151548a())))).m146486e(listM123518e2).m146484c());
        __contentHeader = listM123530q;
        bf1.Companion companion4 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("ages", C46503v.m146497a(C46503v.m146498b(companion4.m147782a()))).m146484c(), new C46499t.a("count", C46503v.m146498b(companion4.m147782a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_TRAVELER_TYPE, C46503v.m146498b(fp3.INSTANCE.m150108a())).m146484c());
        __travelerDetails = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(C43655j.f174798a.m137091a()).m146494a());
        __departureDate = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("origin", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("destination", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("departureDate", C46503v.m146498b(ec0.INSTANCE.m149322a())).m146486e(listM123530q3).m146484c(), new C46499t.a("flightsCabinClass", C46503v.m146498b(t11.INSTANCE.m158328a())).m146484c());
        __journeyCriteria = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("travelerDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(kc2.INSTANCE.m152651a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("journeyCriteria", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ta2.INSTANCE.m158494a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("tripType", C46503v.m146498b(ud1.INSTANCE.m159105b())).m146484c());
        __detailsCriteria = listM123530q5;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __errorMessage = listM123518e3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey"));
        C86221c c86221c = C86221c.f355889a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, aVar.m146496c(c86221c.m270696a()).m146494a());
        __naturalKey = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("PackageUIMessagingCard", C41062e.m123518e("PackageUIMessagingCard"));
        C86220b c86220b = C86220b.f355880a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c86220b.m270695a()).m146494a());
        __fallbackError = listM123530q7;
        wb2.Companion companion5 = wb2.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("contentHeader", companion5.m161660a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("detailsCriteria", C46503v.m146498b(sa2.INSTANCE.m157205a())).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("errorMessage", C46503v.m146498b(companion3.m151548a())).m146486e(listM123518e3).m146484c();
        oy0.Companion companion6 = oy0.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("naturalKey", C46503v.m146498b(companion6.m155293a())).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("supportedAncillaries", C46503v.m146497a(C46503v.m146498b(p01.INSTANCE.m155337a()))).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a(FlightsConstants.UPSELL_OFFER_TOKEN, C46503v.m146498b(companion.m149368a())).m146484c();
        bl2.Companion companion7 = bl2.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, new C46499t.a("fallbackError", C46503v.m146498b(companion7.m147857a())).m146486e(listM123530q7).m146484c());
        __onMishopUIFlightContentPrimer = listM123530q8;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __primary1 = listM123518e4;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __secondaries1 = listM123518e5;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion2.m162736a())).m146486e(listM123518e4).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m151548a())))).m146486e(listM123518e5).m146484c());
        __propertyContentHeader = listM123530q9;
        C46499t c46499tM146484c10 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext"));
        C1192h0 c1192h0 = C1192h0.f6081a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c10, aVar3.m146496c(c1192h0.m3737a()).m146494a());
        __shoppingContext = listM123530q10;
        cb3.Companion companion8 = cb3.INSTANCE;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion8.m148242a())).m146486e(listM123530q10).m146484c());
        __changePropertyAction = listM123518e6;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(c1192h0.m3737a()).m146494a());
        __shoppingContext1 = listM123530q11;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion8.m148242a())).m146486e(listM123530q11).m146484c());
        __changeRoomAction = listM123518e7;
        C46499t c46499tM146484c11 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey"));
        C86239u c86239u = C86239u.f355980a;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c11, aVar4.m146496c(c86239u.m270714a()).m146494a());
        __naturalKey1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIMessagingCard", C41062e.m123518e("PackageUIMessagingCard")).m146496c(c86220b.m270695a()).m146494a());
        __fallbackErrorCard = listM123530q13;
        C46499t c46499tM146484c12 = new C46499t.a("propertyContentHeader", C46503v.m146498b(companion5.m161660a())).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("changePropertyAction", C46503v.m146498b(c33.INSTANCE.m148118a())).m146486e(listM123518e6).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("changeRoomAction", C46503v.m146498b(n03.INSTANCE.m154172a())).m146486e(listM123518e7).m146484c();
        s13.Companion companion9 = s13.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, new C46499t.a("naturalKey", C46503v.m146498b(companion9.m157084a())).m146486e(listM123530q12).m146484c(), new C46499t.a("fallbackErrorCard", C46503v.m146498b(companion7.m147857a())).m146486e(listM123530q13).m146484c(), new C46499t.a("relativeChangePropertyLink", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("relativeChangeRoomLink", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMishopUIPropertyContentPrimer = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIFlightContentPrimer", C41062e.m123518e("MishopUIFlightContentPrimer")).m146496c(listM123530q8).m146494a(), new C46501u.a("MishopUIPropertyContentPrimer", C41062e.m123518e("MishopUIPropertyContentPrimer")).m146496c(listM123530q14).m146494a());
        __contentPrimers = listM123530q15;
        List<AbstractC46511z> listM123518e8 = C41062e.m123518e(new C46499t.a("contentPrimers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(da2.INSTANCE.m148763a())))).m146486e(listM123530q15).m146484c());
        __productContentPrimer = listM123518e8;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("adults", C46503v.m146498b(companion4.m147782a())).m146484c(), new C46499t.a("childAges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m147782a())))).m146484c());
        __travelers = listM123530q16;
        List<AbstractC46511z> listM123518e9 = C41062e.m123518e(new C46499t.a("travelers", C46503v.m146498b(C48145h5.INSTANCE.m150904a())).m146486e(listM123530q16).m146484c());
        __searchContext = listM123518e9;
        List<AbstractC46511z> listM123518e10 = C41062e.m123518e(new C46499t.a("searchContext", C46503v.m146498b(tv2.INSTANCE.m158800a())).m146486e(listM123518e9).m146484c());
        __onMishopUIActivitiesCrossSellPrimer = listM123518e10;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIActivitiesCrossSellPrimer", C41062e.m123518e("MishopUIActivitiesCrossSellPrimer")).m146496c(listM123518e10).m146494a());
        __crossSellProductPrimers = listM123530q17;
        List<AbstractC46511z> listM123518e11 = C41062e.m123518e(new C46499t.a("crossSellProductPrimers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(fa2.INSTANCE.m149858a())))).m146486e(listM123530q17).m146484c());
        __crossSellPrimer = listM123518e11;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey")).m146496c(c86221c.m270696a()).m146494a());
        __flights = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey")).m146496c(c86239u.m270714a()).m146494a());
        __properties = listM123530q19;
        C46499t c46499tM146484c15 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar5 = new C46501u.a("GroundTransfersNaturalKey", C41062e.m123518e("GroundTransfersNaturalKey"));
        C86222d c86222d = C86222d.f355892a;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(c46499tM146484c15, aVar5.m146496c(c86222d.m270697a()).m146494a());
        __groundTransfers = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("offerToken", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("productToken", C46503v.m146498b(companion.m149368a())).m146484c());
        __activities = listM123530q21;
        C46499t c46499tM146484c16 = new C46499t.a("flights", C46503v.m146497a(C46503v.m146498b(companion6.m155293a()))).m146486e(listM123530q18).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("properties", C46503v.m146497a(C46503v.m146498b(companion9.m157084a()))).m146486e(listM123530q19).m146484c();
        jf1.Companion companion10 = jf1.INSTANCE;
        C46499t c46499tM146484c18 = new C46499t.a("groundTransfers", C46503v.m146497a(C46503v.m146498b(companion10.m152137a()))).m146486e(listM123530q20).m146484c();
        C50405s2.Companion companion11 = C50405s2.INSTANCE;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(c46499tM146484c16, c46499tM146484c17, c46499tM146484c18, new C46499t.a("activities", C46503v.m146497a(C46503v.m146498b(companion11.m157092a()))).m146486e(listM123530q21).m146484c());
        __products = listM123530q22;
        id2.Companion companion12 = id2.INSTANCE;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("products", C46503v.m146498b(companion12.m151566a())).m146486e(listM123530q22).m146484c(), new C46499t.a("shoppingPath", C46503v.m146498b(jc3.INSTANCE.m152101a())).m146484c());
        __shoppedProducts = listM123530q23;
        List<AbstractC46511z> listM123518e12 = C41062e.m123518e(new C46499t.a("shoppedProducts", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(aa3.INSTANCE.m147155a())))).m146486e(listM123530q23).m146484c());
        __pricingDetailsPrimer = listM123518e12;
        List<AbstractC46511z> listM123518e13 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onMishopUIHeaderText = listM123518e13;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(c1192h0.m3737a()).m146494a());
        __shoppingContext2 = listM123530q24;
        List<AbstractC46511z> listM123518e14 = C41062e.m123518e(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion8.m148242a())).m146486e(listM123530q24).m146484c());
        __onDetailsMultiItemShoppingAction = listM123518e14;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DetailsMultiItemShoppingAction", C41062e.m123518e("DetailsMultiItemShoppingAction")).m146496c(listM123518e14).m146494a());
        __action = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __analytics = listM123530q26;
        C46499t c46499tM146484c19 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        qd2.Companion companion13 = qd2.INSTANCE;
        C46499t c46499tM146484c20 = new C46499t.a("action", C46503v.m146498b(companion13.m156152a())).m146486e(listM123530q25).m146484c();
        a10.Companion companion14 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(c46499tM146484c19, c46499tM146484c20, new C46499t.a("analytics", C46503v.m146498b(companion14.m147017a())).m146486e(listM123530q26).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c());
        __onMishopDetailsUIAction = listM123530q27;
        List<AbstractC46511z> listM123518e15 = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon = listM123518e15;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(c1192h0.m3737a()).m146494a());
        __shoppingContext3 = listM123530q28;
        List<AbstractC46511z> listM123518e16 = C41062e.m123518e(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion8.m148242a())).m146486e(listM123530q28).m146484c());
        __onMultiItemShoppingAction = listM123518e16;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MultiItemShoppingAction", C41063f.m123530q("CarSearchMultiItemShoppingAction", "CheckoutMultiItemShoppingAction", "DetailsMultiItemShoppingAction", "FlightSearchMultiItemShoppingAction", "HomeMultiItemShoppingAction", "NoMultiItemShoppingAction", "PackageDetailsMultiItemShoppingAction", "PackageSearchMultiItemShoppingAction", "PropertyDetailsMultiItemShoppingAction", "PropertySearchMultiItemShoppingAction", "RetryMultiItemShoppingAction", "SelectPackageMultiItemShoppingAction")).m146496c(listM123518e16).m146494a());
        __action2 = listM123530q29;
        C46499t c46499tM146484c21 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar6 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q30 = C41063f.m123530q(c46499tM146484c21, aVar6.m146496c(c43643d.m137079a()).m146494a());
        __analytics1 = listM123530q30;
        List<AbstractC46511z> listM123530q31 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(companion13.m156152a())).m146486e(listM123530q29).m146484c(), new C46499t.a("analytics", C46503v.m146498b(companion14.m147017a())).m146486e(listM123530q30).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c());
        __onMishopUIExternalLinkButton = listM123530q31;
        List<AbstractC46511z> listM123530q32 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIExternalLinkButton", C41062e.m123518e("MishopUIExternalLinkButton")).m146496c(listM123530q31).m146494a());
        __action1 = listM123530q32;
        List<AbstractC46511z> listM123518e17 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onMishopUIHeaderText1 = listM123518e17;
        List<AbstractC46511z> listM123530q33 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIHeaderText", C41062e.m123518e("MishopUIHeaderText")).m146496c(listM123518e17).m146494a());
        __primary2 = listM123530q33;
        List<AbstractC46511z> listM123518e18 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onMishopUIText = listM123518e18;
        List<AbstractC46511z> listM123530q34 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIText", C41062e.m123518e("MishopUIText")).m146496c(listM123518e18).m146494a());
        __secondaries2 = listM123530q34;
        List<AbstractC46511z> listM123530q35 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123518e15).m146484c(), new C46499t.a("action", C46503v.m146498b(aa2.INSTANCE.m147153a())).m146486e(listM123530q32).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion2.m162736a())).m146486e(listM123530q33).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m151548a())))).m146486e(listM123530q34).m146484c());
        __onMishopUIEmptyStateErrorElement = listM123530q35;
        List<AbstractC46511z> listM123530q36 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIHeaderText", C41062e.m123518e("MishopUIHeaderText")).m146496c(listM123518e13).m146494a(), new C46501u.a("MishopDetailsUIAction", C41062e.m123518e("MishopDetailsUIAction")).m146496c(listM123530q27).m146494a(), new C46501u.a("MishopUIEmptyStateErrorElement", C41062e.m123518e("MishopUIEmptyStateErrorElement")).m146496c(listM123530q35).m146494a());
        __content = listM123530q36;
        List<AbstractC46511z> listM123518e19 = C41062e.m123518e(new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tb2.INSTANCE.m158506a())))).m146486e(listM123530q36).m146484c());
        __error = listM123518e19;
        List<AbstractC46511z> listM123518e20 = C41062e.m123518e(new C46499t.a("multiItemSessionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __state = listM123518e20;
        List<AbstractC46511z> listM123518e21 = C41062e.m123518e(new C46499t.a("multiItemSessionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __stepIndicatorPrimer = listM123518e21;
        List<AbstractC46511z> listM123530q37 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __clickAnalytics = listM123530q37;
        List<AbstractC46511z> listM123530q38 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __errorAnalytics = listM123530q38;
        List<AbstractC46511z> listM123530q39 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey")).m146496c(c86221c.m270696a()).m146494a());
        __flights1 = listM123530q39;
        List<AbstractC46511z> listM123530q40 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey")).m146496c(c86239u.m270714a()).m146494a());
        __properties1 = listM123530q40;
        List<AbstractC46511z> listM123530q41 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("GroundTransfersNaturalKey", C41062e.m123518e("GroundTransfersNaturalKey")).m146496c(c86222d.m270697a()).m146494a());
        __groundTransfers1 = listM123530q41;
        List<AbstractC46511z> listM123530q42 = C41063f.m123530q(new C46499t.a("offerToken", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("productToken", C46503v.m146498b(companion.m149368a())).m146484c());
        __activities1 = listM123530q42;
        List<AbstractC46511z> listM123530q43 = C41063f.m123530q(new C46499t.a("flights", C46503v.m146497a(C46503v.m146498b(companion6.m155293a()))).m146486e(listM123530q39).m146484c(), new C46499t.a("properties", C46503v.m146497a(C46503v.m146498b(companion9.m157084a()))).m146486e(listM123530q40).m146484c(), new C46499t.a("groundTransfers", C46503v.m146497a(C46503v.m146498b(companion10.m152137a()))).m146486e(listM123530q41).m146484c(), new C46499t.a("activities", C46503v.m146497a(C46503v.m146498b(companion11.m157092a()))).m146486e(listM123530q42).m146484c());
        __products1 = listM123530q43;
        List<AbstractC46511z> listM123530q44 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Money", C41062e.m123518e("Money")).m146496c(C1239y.f6337a.m3784a()).m146494a());
        __totalPrice = listM123530q44;
        List<AbstractC46511z> listM123530q45 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("clickAnalytics", C46503v.m146498b(companion14.m147017a())).m146486e(listM123530q37).m146484c(), new C46499t.a("errorAnalytics", C46503v.m146498b(companion14.m147017a())).m146486e(listM123530q38).m146484c(), new C46499t.a("products", C46503v.m146498b(companion12.m151566a())).m146486e(listM123530q43).m146484c(), new C46499t.a("responseOptions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hs2.INSTANCE.m151225a())))).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("totalPrice", tc2.INSTANCE.m158518a()).m146486e(listM123530q44).m146484c());
        __checkoutButtonPrimer = listM123530q45;
        List<AbstractC46511z> listM123518e22 = C41062e.m123518e(new C46499t.a("encodedItemId", C46503v.m146498b(companion.m149368a())).m146484c());
        __tripSaveItemPrimer = listM123518e22;
        List<AbstractC46511z> listM123530q46 = C41063f.m123530q(new C46499t.a("productContentPrimer", vb2.INSTANCE.m161097a()).m146486e(listM123518e8).m146484c(), new C46499t.a("crossSellPrimer", ea2.INSTANCE.m149302a()).m146486e(listM123518e11).m146484c(), new C46499t.a("pricingDetailsPrimer", rb2.INSTANCE.m156704a()).m146486e(listM123518e12).m146484c(), new C46499t.a("error", sb2.INSTANCE.m157222a()).m146486e(listM123518e19).m146484c(), new C46499t.a("state", x92.INSTANCE.m162188a()).m146486e(listM123518e20).m146484c(), new C46499t.a("stepIndicatorPrimer", gc2.INSTANCE.m150451a()).m146486e(listM123518e21).m146484c(), new C46499t.a("checkoutButtonPrimer", ca2.INSTANCE.m148226a()).m146486e(listM123530q45).m146484c(), new C46499t.a("tripSaveItemPrimer", pl2.INSTANCE.m155702a()).m146486e(listM123518e22).m146484c());
        __primers = listM123530q46;
        List<AbstractC46511z> listM123518e23 = C41062e.m123518e(new C46499t.a("primers", C46503v.m146498b(w92.INSTANCE.m161635a())).m146486e(listM123530q46).m146484c());
        __onShoppingPathPrimersQuery = listM123518e23;
        List<AbstractC46511z> listM123530q47 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingPathPrimersQuery", C41062e.m123518e("ShoppingPathPrimersQuery")).m146496c(listM123518e23).m146494a());
        __shoppingPathPrimers = listM123530q47;
        C46499t.a aVar7 = new C46499t.a("shoppingPathPrimers", C46503v.m146498b(ed2.INSTANCE.m149344a()));
        v33.Companion companion15 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar7.m146483b(C41063f.m123530q(new C46491p.a(companion15.m160881s9()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion15.m160895t9()).m146463b(new C46464b0("multiItemPriceToken")).m146462a(), new C46491p.a(companion15.m160909u9()).m146463b(new C46464b0("multiItemSessionId")).m146462a())).m146486e(listM123530q47).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m101925a() {
        return __root;
    }
}
