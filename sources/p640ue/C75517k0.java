package p640ue;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48930kz;
import md0.C50725tm;
import md0.EnumC49136lz;
import md0.ef1;
import md0.hn0;
import md0.pr4;
import md0.qr4;
import md0.th1;
import md0.tq4;
import md0.u35;
import md0.uq4;
import md0.v05;
import md0.v15;
import md0.vp0;
import md0.w25;
import md0.xm1;
import md0.ye1;
import md0.yw1;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlInboundFileMessageFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lue/k0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onVirtualAgentControlAttachmentData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__attachmentMetadata", "d", "__icon", "e", "__onURI", PhoneLaunchActivity.TAG, "__resource", "g", "__action", "h", "__onEGDSStandardLink", "i", "__attachmentLink", "j", "__onVirtualAgentControlFileItem", "k", "__attachmentList", "l", "__onImage", "m", "__image", "n", "__onAvatar", "o", "__avatar", "p", "__onVirtualAgentControlMessageMetadata", "q", "__metadata", "r", "__chatInput", "s", "__stateUpdates", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ue.k0 */
/* loaded from: classes13.dex */
public final class C75517k0 {

    /* renamed from: a */
    @NotNull
    public static final C75517k0 f305892a = new C75517k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlAttachmentData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attachmentMetadata;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onURI;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSStandardLink;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attachmentLink;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlFileItem;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attachmentList;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onImage;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAvatar;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __avatar;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlMessageMetadata;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __metadata;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __chatInput;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stateUpdates;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: u */
    public static final int f305912u;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("mediaType", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(C20312i.a.f69502e, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("size", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("uniqueAttachmentId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onVirtualAgentControlAttachmentData = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlAttachmentData", C41062e.m123518e("VirtualAgentControlAttachmentData")).m146496c(listM123530q).m146494a());
        __attachmentMetadata = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onURI = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("URI", C41063f.m123530q("ClipboardURI", "FBMessengerURI", "GenericURI", "GeoURI", "HttpURI", "MailToURI", "MobileAppURI", "RelativeURI", "SelfReferencedURI", "SMSToURI", "TelURI", "Uri", "WhatsappURI")).m146496c(listM123530q3).m146494a());
        __resource = listM123530q4;
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("useRelativePath", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("resource", C46503v.m146498b(pr4.INSTANCE.m155782a())).m146486e(listM123530q4).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("target", C46503v.m146498b(uq4.INSTANCE.m159326a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __action = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("disabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("size", C46503v.m146498b(hn0.INSTANCE.m151153a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123518e).m146484c(), new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q5).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onEGDSStandardLink = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(listM123530q6).m146494a());
        __attachmentLink = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("attachmentMetadata", v05.INSTANCE.m159474a()).m146486e(listM123530q2).m146484c(), new C46499t.a("attachmentLink", C46503v.m146498b(vp0.INSTANCE.m161314a())).m146486e(listM123530q7).m146484c());
        __onVirtualAgentControlFileItem = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlFileItem", C41062e.m123518e("VirtualAgentControlFileItem")).m146496c(listM123530q8).m146494a());
        __attachmentList = listM123530q9;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __onImage = listM123518e2;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(listM123518e2).m146494a());
        __image = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q10).m146484c(), new C46499t.a("size", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __onAvatar = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Avatar", C41062e.m123518e("Avatar")).m146496c(listM123530q11).m146494a());
        __avatar = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("newMessageAccessibilityAnnouncement", companion.m149368a()).m146484c(), new C46499t.a("messageContextAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("timeStamp", companion.m149368a()).m146484c(), new C46499t.a("messageId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onVirtualAgentControlMessageMetadata = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlMessageMetadata", C41062e.m123518e("VirtualAgentControlMessageMetadata")).m146496c(listM123530q13).m146494a());
        __metadata = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("chatInputStatus", EnumC49136lz.INSTANCE.m153555a()).m146484c(), new C46499t.a("interactionMode", yw1.INSTANCE.m163093a()).m146484c());
        __chatInput = listM123530q15;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("chatInput", C48930kz.INSTANCE.m152993a()).m146486e(listM123530q15).m146484c());
        __stateUpdates = listM123518e3;
        __root = C41063f.m123530q(new C46499t.a("attachmentList", C46503v.m146497a(C46503v.m146498b(v15.INSTANCE.m159496a()))).m146486e(listM123530q9).m146484c(), new C46499t.a("eyebrow", companion.m149368a()).m146484c(), new C46499t.a("avatar", C50725tm.INSTANCE.m158657a()).m146486e(listM123530q12).m146484c(), new C46499t.a(Key.METADATA, C46503v.m146498b(w25.INSTANCE.m161541a())).m146486e(listM123530q14).m146484c(), new C46499t.a("stateUpdates", u35.INSTANCE.m158954a()).m146486e(listM123518e3).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f305912u = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m236727a() {
        return __root;
    }
}
