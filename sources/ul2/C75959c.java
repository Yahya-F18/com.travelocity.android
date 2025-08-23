package ul2;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.google.gson.C19427e;
import gm2.EnumC30347a;
import gm2.EnumC30355i;
import gm2.EnumC30365s;
import gm2.ProductGalleryAnalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kf1.VideoPauseSelected;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.vr0;
import nf1.VideoPlaySelected;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductImageInfo;
import p681vt.ShoppingAdaptExEvent;
import qf1.AdditionalContext;
import qf1.Event;
import qf1.UserInterface;
import qf1.VideoPresented;
import tz2.InterfaceC74590v;
import uf1.VideoSelected;
import ul2.AbstractC75960d;
import ze1.ErrorListItem;
import ze1.VideoFailed;

/* compiled from: ProductAnalyticsImpl.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJE\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001f0\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b'\u0010(J#\u0010-\u001a\u00020,2\b\u0010)\u001a\u0004\u0018\u00010\u000b2\b\u0010+\u001a\u0004\u0018\u00010*H\u0001¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u001a2\u0006\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u001aH\u0001¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010;¨\u0006="}, m122960d2 = {"Lul2/c;", "Lul2/b;", "<init>", "()V", "Ltz2/v;", "tracking", "Lgm2/l;", "productGalleryAnalyticsData", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lgm2/l;)V", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "componentName", "errorName", "errorDescription", "Lgm2/s;", "event", "b", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgm2/s;)V", "campaignId", "", "Lvt/j;", "adaptExEvents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/util/List;)V", "Lgm2/i;", "analyticsType", "j", "(Ltz2/v;Lgm2/i;Lgm2/l;)V", "", "Lkotlin/Pair;", "customUisPrimeMessageList", "k", "(Ltz2/v;Lgm2/l;Ljava/util/List;Lgm2/i;)V", "Lul2/d$e;", "h", "(Lgm2/i;Lgm2/l;)Lul2/d$e;", "Lgm2/a;", "g", "(Lgm2/l;)Lgm2/a;", "productId", "Lns/v0$a;", "imageData", "Lul2/d$i;", "i", "(Ljava/lang/String;Lns/v0$a;)Lul2/d$i;", "Lgm2/l$a;", "interaction", PhoneLaunchActivity.TAG, "(Lgm2/l$a;)Lgm2/i;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lmd0/vr0;", "d", "(Lgm2/i;)Lmd0/vr0;", "Lul2/d$a;", "e", "()Lul2/d$a;", "Lcom/google/gson/e;", "Lcom/google/gson/e;", "gson", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ul2.c */
/* loaded from: classes2.dex */
public final class C75959c implements InterfaceC75958b {

    /* renamed from: a */
    @NotNull
    public static final C75959c f307788a = new C75959c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C19427e gson = new C19427e();

    /* renamed from: c */
    public static final int f307790c = 8;

    /* compiled from: ProductAnalyticsImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ul2.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f307791a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f307792b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f307793c;

        static {
            int[] iArr = new int[EnumC30365s.values().length];
            try {
                iArr[EnumC30365s.f113629g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30365s.f113630h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC30365s.f113627e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC30365s.f113628f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC30365s.f113631i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f307791a = iArr;
            int[] iArr2 = new int[EnumC30355i.values().length];
            try {
                iArr2[EnumC30355i.f113566e.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC30355i.f113571j.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC30355i.f113565d.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC30355i.f113567f.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC30355i.f113568g.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC30355i.f113569h.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC30355i.f113570i.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC30355i.f113572k.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            f307792b = iArr2;
            int[] iArr3 = new int[ProductGalleryAnalyticsData.a.values().length];
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113599h.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113596e.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113598g.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113595d.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113597f.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113601j.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113604m.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113602k.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113600i.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[ProductGalleryAnalyticsData.a.f113603l.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            f307793c = iArr3;
        }
    }

    @Override // ul2.InterfaceC75958b
    /* renamed from: a */
    public void mo237978a(@NotNull InterfaceC74590v tracking, @NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(productGalleryAnalyticsData, "productGalleryAnalyticsData");
        m237987j(tracking, m237983f(productGalleryAnalyticsData.getInteraction()), productGalleryAnalyticsData);
    }

    @Override // ul2.InterfaceC75958b
    /* renamed from: b */
    public void mo237979b(@NotNull InterfaceC74590v tracking, String serverPayload, @NotNull String componentName, String errorName, String errorDescription, @NotNull EnumC30365s event) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(event, "event");
        int i14 = a.f307791a[event.ordinal()];
        if (i14 == 1) {
            tracking.track(new VideoPresented(new Event(null, null, null, null, 15, null), new AdditionalContext(new UserInterface(componentName))), serverPayload);
            return;
        }
        if (i14 == 2) {
            tracking.track(new VideoSelected(new uf1.Event(null, null, null, null, 15, null), new uf1.AdditionalContext(new uf1.UserInterface(componentName))), serverPayload);
            return;
        }
        if (i14 == 3) {
            tracking.track(new VideoPlaySelected(new nf1.Event(null, null, null, null, 15, null), new nf1.AdditionalContext(new nf1.UserInterface(componentName))), serverPayload);
        } else if (i14 == 4) {
            tracking.track(new VideoPauseSelected(new kf1.Event(null, null, null, null, 15, null), new kf1.AdditionalContext(new kf1.UserInterface(componentName))), serverPayload);
        } else {
            if (i14 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            tracking.track(new VideoFailed(new ze1.Event(null, null, null, null, 15, null), new ze1.AdditionalContext(new ze1.UserInterface("Single Image View")), new ErrorListItem[]{new ErrorListItem(errorName, errorDescription)}), serverPayload);
        }
    }

    @Override // ul2.InterfaceC75958b
    /* renamed from: c */
    public void mo237980c(@NotNull InterfaceC74590v tracking, @NotNull String campaignId, @NotNull List<ShoppingAdaptExEvent> adaptExEvents) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(adaptExEvents, "adaptExEvents");
        if (adaptExEvents.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ShoppingAdaptExEvent shoppingAdaptExEvent : adaptExEvents) {
            String payloadId = shoppingAdaptExEvent.getPayloadId();
            String eventType = shoppingAdaptExEvent.getEventType();
            String str = eventType == null ? "" : eventType;
            String eventTarget = shoppingAdaptExEvent.getEventTarget();
            String str2 = eventTarget == null ? "" : eventTarget;
            Boolean banditDisplayed = shoppingAdaptExEvent.getBanditDisplayed();
            arrayList.add(new AbstractC75960d.ProductUISPrimeAdaptExEventData(payloadId, str, str2, banditDisplayed != null ? banditDisplayed.booleanValue() : false, null, 16, null));
        }
        AbstractC75960d.ProductUISPrimeAdaptExEvent productUISPrimeAdaptExEvent = new AbstractC75960d.ProductUISPrimeAdaptExEvent(campaignId, arrayList, null, 4, null);
        List<Pair> listW0 = CollectionsKt.m123320W0(C41062e.m123518e(TuplesKt.m122991a(productUISPrimeAdaptExEvent.m237998a(), gson.m53917x(productUISPrimeAdaptExEvent))), TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listW0, 10)), 16));
        for (Pair pair : listW0) {
            Pair pairM122991a = TuplesKt.m122991a(pair.m122970e(), pair.m122971f());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        InterfaceC74590v.a.m234672f(tracking, "", null, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, linkedHashMap, 2, null);
    }

    @NotNull
    /* renamed from: d */
    public final vr0 m237981d(@NotNull EnumC30355i eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        switch (a.f307792b[eventType.ordinal()]) {
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
                return vr0.f205000g;
            case 3:
            case 4:
                return vr0.f205001h;
            case 8:
                return vr0.f205002i;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: e */
    public final AbstractC75960d.PageIdentity m237982e() {
        return new AbstractC75960d.PageIdentity(30, "H", HotelDetailConstants.PDP_PAGE_IDENTITY_PAGE_IDENTIFIER_VALUE);
    }

    @NotNull
    /* renamed from: f */
    public final EnumC30355i m237983f(@NotNull ProductGalleryAnalyticsData.a interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        switch (a.f307793c[interaction.ordinal()]) {
            case 1:
                return EnumC30355i.f113570i;
            case 2:
            case 3:
                return EnumC30355i.f113571j;
            case 4:
            case 5:
            case 6:
                return EnumC30355i.f113565d;
            case 7:
                return EnumC30355i.f113569h;
            case 8:
                return EnumC30355i.f113568g;
            case 9:
            case 10:
                return EnumC30355i.f113566e;
            default:
                return EnumC30355i.f113572k;
        }
    }

    @NotNull
    /* renamed from: g */
    public final EnumC30347a m237984g(@NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(productGalleryAnalyticsData, "productGalleryAnalyticsData");
        return productGalleryAnalyticsData.getIsFullScreenGalleryAnalytics() ? EnumC30347a.f113541f : productGalleryAnalyticsData.getIsMainGalleryAnalytics() ? EnumC30347a.f113542g : EnumC30347a.f113540e;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC75960d.ProductImageTracking m237985h(@NotNull EnumC30355i analyticsType, @NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        Intrinsics.checkNotNullParameter(productGalleryAnalyticsData, "productGalleryAnalyticsData");
        String value = m237984g(productGalleryAnalyticsData).getValue();
        Integer imageListSize = productGalleryAnalyticsData.getImageListSize();
        List listM123516c = C41062e.m123516c();
        listM123516c.add(new AbstractC75960d.ProductImageGalleryMetaTags(String.valueOf(System.currentTimeMillis()), HotelDetailConstants.DEVICE_TIME_STAMP));
        if (analyticsType == EnumC30355i.f113567f) {
            listM123516c.add(new AbstractC75960d.ProductImageGalleryMetaTags(productGalleryAnalyticsData.getFilterSelection(), HotelDetailConstants.GALLERY_FILTER));
        }
        Unit unit = Unit.f159932a;
        List listM123514a = C41062e.m123514a(listM123516c);
        Integer imageIndex = productGalleryAnalyticsData.getImageIndex();
        ProductImageInfo.Analytics imageAnalytics = productGalleryAnalyticsData.getImageAnalytics();
        return new AbstractC75960d.ProductImageTracking(value, HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_SINGLE_VALUE, imageListSize, listM123514a, imageIndex, C41062e.m123518e(new AbstractC75960d.ProductImage(imageAnalytics != null ? imageAnalytics.getImageId() : null, productGalleryAnalyticsData.getImageIndex())));
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC75960d.ProductUISPrimeHotelProducts m237986i(String productId, ProductImageInfo.Analytics imageData) {
        return new AbstractC75960d.ProductUISPrimeHotelProducts(null, C41062e.m123518e(new AbstractC75960d.ProductUISHotelProduct(productId != null ? Integer.valueOf(Integer.parseInt(productId)) : null, null, imageData != null ? imageData.getTrackingId() : null, new AbstractC75960d.ProductImageGalleryAlgorithm(HotelDetailConstants.PDP_ANALYTICS_IMAGE_GALLERY_ALGOTHIM_CHANGE), null, null, 50, null)), 1, null);
    }

    /* renamed from: j */
    public final void m237987j(@NotNull InterfaceC74590v tracking, @NotNull EnumC30355i analyticsType, @NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        Intrinsics.checkNotNullParameter(productGalleryAnalyticsData, "productGalleryAnalyticsData");
        int i14 = a.f307792b[analyticsType.ordinal()];
        Pair pair = (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) ? new Pair(m237986i(productGalleryAnalyticsData.getProductId(), productGalleryAnalyticsData.getImageAnalytics()), m237985h(analyticsType, productGalleryAnalyticsData)) : new Pair(null, null);
        AbstractC75960d.ProductUISPrimeHotelProducts productUISPrimeHotelProducts = (AbstractC75960d.ProductUISPrimeHotelProducts) pair.m122967a();
        AbstractC75960d.ProductImageTracking productImageTracking = (AbstractC75960d.ProductImageTracking) pair.m122968b();
        m237988k(tracking, productGalleryAnalyticsData, CollectionsKt.m123358t1(C41063f.m123532s(productUISPrimeHotelProducts != null ? TuplesKt.m122991a(productUISPrimeHotelProducts.m237999a(), gson.m53917x(productUISPrimeHotelProducts)) : null, productImageTracking != null ? TuplesKt.m122991a(productImageTracking.m237991a(), gson.m53917x(productImageTracking)) : null, TuplesKt.m122991a(m237982e().m237989a(), gson.m53917x(m237982e())))), analyticsType);
    }

    /* renamed from: k */
    public final void m237988k(@NotNull InterfaceC74590v tracking, @NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData, @NotNull List<Pair<String, String>> customUisPrimeMessageList, @NotNull EnumC30355i analyticsType) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(productGalleryAnalyticsData, "productGalleryAnalyticsData");
        Intrinsics.checkNotNullParameter(customUisPrimeMessageList, "customUisPrimeMessageList");
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        String linkName = productGalleryAnalyticsData.getLinkName();
        String referrerId = productGalleryAnalyticsData.getReferrerId();
        if (referrerId == null) {
            referrerId = "";
        }
        String strName = m237981d(analyticsType).name();
        List<Pair<String, String>> list = customUisPrimeMessageList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Pair pairM122991a = TuplesKt.m122991a(pair.m122970e(), pair.m122971f());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        tracking.trackEvent(referrerId, linkName, strName, C41077t.m123598r(linkedHashMap, TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES)));
    }
}
