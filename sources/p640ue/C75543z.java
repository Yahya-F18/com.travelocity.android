package p640ue;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a35;
import md0.bl0;
import md0.ef1;
import md0.kr4;
import md0.l15;
import md0.m15;
import md0.n15;
import md0.q25;
import md0.r05;
import md0.s25;
import md0.th1;
import md0.xq4;
import md0.ye1;
import md0.zj0;
import org.jetbrains.annotations.NotNull;
import se.C68400jb;

/* compiled from: VacQuickReplyItemSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lue/z;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__icon", "d", "__close", "e", "__text", PhoneLaunchActivity.TAG, "__icon1", "g", "__button1", "h", "__attributes", "i", "__flags", "j", "__sendMessage", "k", "__analytics", "l", "__openDialogButton", "m", "__dialog", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ue.z */
/* loaded from: classes13.dex */
public final class C75543z {

    /* renamed from: a */
    @NotNull
    public static final C75543z f306082a = new C75543z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __close;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __text;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attributes;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flags;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sendMessage;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __openDialogButton;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: o */
    public static final int f306096o;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C75498b.f305778a.m236708a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("primary", companion.m149368a()).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123518e).m146484c());
        __close = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __text = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon1 = listM123518e3;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123518e3).m146484c());
        __button1 = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("incomingEndChatMessageId", companion.m149368a()).m146484c(), new C46499t.a("travelerEndChat", companion.m149368a()).m146484c());
        __attributes = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("actionType", companion.m149368a()).m146484c();
        ye1.Companion companion3 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("disableUserInput", companion3.m162790a()).m146484c(), new C46499t.a("sourceMessageId", companion.m149368a()).m146484c());
        __flags = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(C20314k.a.f69536h, q25.INSTANCE.m155980a()).m146486e(listM123530q4).m146484c(), new C46499t.a("flags", s25.INSTANCE.m157103a()).m146486e(listM123530q5).m146484c(), new C46499t.a(CancelUrlParams.intent, companion.m149368a()).m146484c(), new C46499t.a("messageType", a35.INSTANCE.m147064a()).m146484c(), new C46499t.a("payload", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("umid", C46503v.m146498b(companion.m149368a())).m146484c());
        __sendMessage = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlAnalyticEvent", C41063f.m123530q("VirtualAgentControlImpressionAnalyticEvent", "VirtualAgentControlInteractionAnalyticEvent", "VirtualAgentControlOutcomeAnalyticEvent", "VirtualAgentControlPageViewAnalyticEvent")).m146496c(C68400jb.f273946a.m214308a()).m146494a());
        __analytics = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(xq4.INSTANCE.m162441a())).m146486e(listM123530q3).m146484c(), new C46499t.a("sendMessage", n15.INSTANCE.m154188a()).m146486e(listM123530q6).m146484c(), new C46499t.a("analytics", C46503v.m146497a(C46503v.m146498b(r05.INSTANCE.m156527a()))).m146486e(listM123530q7).m146484c());
        __openDialogButton = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("close", C46503v.m146498b(kr4.INSTANCE.m152872a())).m146486e(listM123530q2).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146497a(C46503v.m146498b(zj0.INSTANCE.m163421a()))).m146486e(listM123518e2).m146484c(), new C46499t.a("openDialogButton", m15.INSTANCE.m153603a()).m146486e(listM123530q8).m146484c());
        __dialog = listM123530q9;
        __root = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q).m146484c(), new C46499t.a("outboundMessage", companion.m149368a()).m146484c(), new C46499t.a("payload", companion.m149368a()).m146484c(), new C46499t.a("dialog", l15.INSTANCE.m153033a()).m146486e(listM123530q9).m146484c(), new C46499t.a("isSticky", C46503v.m146498b(companion3.m162790a())).m146484c(), new C46499t.a("isEndChat", C46503v.m146498b(companion3.m162790a())).m146484c());
        f306096o = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m236753a() {
        return __root;
    }
}
