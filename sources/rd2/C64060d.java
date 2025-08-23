package rd2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19436n;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qd2.C62271z;
import qd2.GalleryData;
import qd2.ImageMediaItem;
import qr2.AbstractC62980f;
import tz2.InterfaceC74590v;
import ul2.AbstractC75960d;

/* compiled from: LodgingImageAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015Ja\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u00020\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J5\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J;\u0010)\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010*J;\u0010,\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010-J\u001b\u0010/\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b/\u00100J+\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u00102J1\u00105\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0018\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001603H\u0002¢\u0006\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010<¨\u0006>"}, m122960d2 = {"Lrd2/d;", "Lrd2/c;", "<init>", "()V", "", "id", "Ltz2/v;", "tracking", "Lqd2/a;", "galleryData", "", "cardIndex", "indexAmongCards", "imageIndex", "Lrd2/b;", "analyticsType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ltz2/v;Lqd2/a;ILjava/lang/Integer;ILrd2/b;)V", "cardImageIndex", "l", "(Ljava/lang/String;Ltz2/v;Lqd2/a;Lrd2/b;Ljava/lang/Integer;I)V", "Lkotlin/Pair;", "analytics", "", "fromPackages", "j", "(Ljava/lang/String;Ltz2/v;Lrd2/b;ILqd2/a;Ljava/lang/Integer;Lkotlin/Pair;Z)V", "", "Lqd2/b;", "mediaItems", "Lul2/d$e;", "e", "(Ljava/util/List;Lrd2/b;I)Lul2/d$e;", "d", "()Ljava/lang/String;", "Lul2/d$i;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;ILjava/lang/Integer;Lqd2/a;)Lul2/d$i;", "Lke/m4;", "uisPrimeMessage", "h", "(Ljava/lang/String;Lke/m4;ILjava/lang/Integer;Lqd2/a;)Lul2/d$i;", "Lul2/d$f;", "i", "(Ljava/lang/String;Lke/m4;Lqd2/a;Ljava/lang/Integer;I)Lul2/d$f;", TypeaheadConstants.RESPONSE_FORMAT, "m", "(Ljava/lang/String;)Lul2/d$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrd2/b;Lqd2/a;)Lkotlin/Pair;", "", "schemaMsgPairList", "b", "(Lqd2/a;Ljava/util/List;)V", "", "Lrd2/a;", "Ljava/util/Set;", "loggedEvents", "Lcom/google/gson/e;", "Lcom/google/gson/e;", "gson", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rd2.d */
/* loaded from: classes19.dex */
public final class C64060d implements InterfaceC64059c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<AnalyticsEvent> loggedEvents = new LinkedHashSet();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C19427e gson = new C19427e();

    /* compiled from: LodgingImageAnalytics.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd2.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f255510a;

        static {
            int[] iArr = new int[EnumC64058b.values().length];
            try {
                iArr[EnumC64058b.f255501d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC64058b.f255502e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC64058b.f255504g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f255510a = iArr;
        }
    }

    /* renamed from: g */
    public static /* synthetic */ AbstractC75960d.ProductUISPrimeHotelProducts m199231g(C64060d c64060d, String str, int i14, Integer num, GalleryData galleryData, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        if ((i15 & 4) != 0) {
            num = null;
        }
        return c64060d.m199237f(str, i14, num, galleryData);
    }

    /* renamed from: k */
    public static /* synthetic */ void m199232k(C64060d c64060d, String str, InterfaceC74590v interfaceC74590v, EnumC64058b enumC64058b, int i14, GalleryData galleryData, Integer num, Pair pair, boolean z14, int i15, Object obj) {
        c64060d.m199240j(str, interfaceC74590v, enumC64058b, i14, galleryData, num, (i15 & 64) != 0 ? new Pair("", "") : pair, (i15 & 128) != 0 ? false : z14);
    }

    @Override // rd2.InterfaceC64059c
    /* renamed from: a */
    public void mo199229a(@NotNull String id4, @NotNull InterfaceC74590v tracking, @NotNull GalleryData galleryData, int cardIndex, Integer indexAmongCards, int imageIndex, @NotNull EnumC64058b analyticsType) {
        AnalyticsEvent analyticsEvent;
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(galleryData, "galleryData");
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        int i14 = a.f255510a[analyticsType.ordinal()];
        if (i14 == 1) {
            analyticsEvent = new AnalyticsEvent(analyticsType, id4);
        } else if (i14 == 2) {
            analyticsEvent = new AnalyticsEvent(analyticsType, id4 + FlightsConstants.MINUS_OPERATOR + imageIndex);
        } else {
            if (i14 != 3) {
                return;
            }
            analyticsEvent = new AnalyticsEvent(analyticsType, cardIndex + FlightsConstants.MINUS_OPERATOR + imageIndex);
        }
        if (this.loggedEvents.add(analyticsEvent)) {
            m199241l(id4, tracking, galleryData, analyticsType, indexAmongCards, imageIndex);
        }
    }

    /* renamed from: b */
    public final void m199233b(GalleryData galleryData, List<Pair<String, String>> schemaMsgPairList) {
        if (galleryData.getTravelAdsVideoContainer() != null) {
            AbstractC62980f.Video video = new AbstractC62980f.Video(Boolean.FALSE, null, 2, null);
            schemaMsgPairList.add(new Pair<>(video.m196016a(), this.gson.m53917x(video)));
        }
    }

    /* renamed from: c */
    public final Pair<String, String> m199234c(EnumC64058b analyticsType, GalleryData galleryData) {
        String referrerId;
        int i14 = a.f255510a[analyticsType.ordinal()];
        if (i14 == 1) {
            UisPrimeClientSideAnalytics intersectionAnalytics = galleryData.getIntersectionAnalytics();
            String linkName = intersectionAnalytics != null ? intersectionAnalytics.getLinkName() : null;
            if (linkName == null) {
                linkName = "";
            }
            referrerId = intersectionAnalytics != null ? intersectionAnalytics.getReferrerId() : null;
            return TuplesKt.m122991a(linkName, referrerId != null ? referrerId : "");
        }
        if (i14 == 2) {
            ImageMediaItem imageMediaItem = (ImageMediaItem) CollectionsKt.firstOrNull(galleryData.m193929e());
            ClientSideAnalytics clientSideAnalytics = imageMediaItem != null ? imageMediaItem.getClientSideAnalytics() : null;
            String linkName2 = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
            if (linkName2 == null) {
                linkName2 = "";
            }
            referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            return TuplesKt.m122991a(linkName2, referrerId != null ? referrerId : "");
        }
        if (i14 != 3) {
            return new Pair<>("", "");
        }
        ClientSideAnalytics navAnalytics = galleryData.getNavAnalytics();
        String linkName3 = navAnalytics != null ? navAnalytics.getLinkName() : null;
        if (linkName3 == null) {
            linkName3 = "";
        }
        referrerId = navAnalytics != null ? navAnalytics.getReferrerId() : null;
        return TuplesKt.m122991a(linkName3, referrerId != null ? referrerId : "");
    }

    /* renamed from: d */
    public final String m199235d() {
        return "SRP_PROPERTY_CARD_MULTI_IMAGE_GRID";
    }

    /* renamed from: e */
    public final AbstractC75960d.ProductImageTracking m199236e(List<ImageMediaItem> mediaItems, EnumC64058b analyticsType, int cardImageIndex) {
        ImageMediaItem imageMediaItem;
        ArrayList arrayList = new ArrayList();
        if (EnumC64058b.f255501d == analyticsType) {
            int i14 = 0;
            for (Object obj : mediaItems) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                arrayList.add(new AbstractC75960d.ProductImage(((ImageMediaItem) obj).getTrackingId(), Integer.valueOf(i14)));
                i14 = i15;
            }
        } else if (EnumC64058b.f255503f == analyticsType && (imageMediaItem = (ImageMediaItem) CollectionsKt.m123365x0(mediaItems, cardImageIndex)) != null) {
            arrayList.add(new AbstractC75960d.ProductImage(imageMediaItem.getTrackingId(), Integer.valueOf(cardImageIndex)));
        }
        return new AbstractC75960d.ProductImageTracking(m199235d(), HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_SINGLE_VALUE, 1, C41062e.m123518e(new AbstractC75960d.ProductImageGalleryMetaTags(String.valueOf(System.currentTimeMillis()), HotelDetailConstants.DEVICE_TIME_STAMP)), Integer.valueOf(cardImageIndex), arrayList);
    }

    /* renamed from: f */
    public final AbstractC75960d.ProductUISPrimeHotelProducts m199237f(String id4, int cardImageIndex, Integer indexAmongCards, GalleryData galleryData) {
        String id5;
        Integer intOrNull;
        ImageMediaItem imageMediaItem = (ImageMediaItem) CollectionsKt.m123365x0(galleryData.m193929e(), cardImageIndex);
        Integer intOrNull2 = StringsKt.toIntOrNull(id4);
        int iIntValue = -1;
        int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : -1;
        if (imageMediaItem != null && (id5 = imageMediaItem.getId()) != null && (intOrNull = StringsKt.toIntOrNull(id5)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return new AbstractC75960d.ProductUISPrimeHotelProducts(1, C41062e.m123518e(new AbstractC75960d.ProductUISHotelProduct(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue), imageMediaItem != null ? imageMediaItem.getTrackingId() : null, new AbstractC75960d.ProductImageGalleryAlgorithm(HotelDetailConstants.PDP_ANALYTICS_IMAGE_GALLERY_ALGOTHIM_CHANGE), indexAmongCards != null ? Integer.valueOf(indexAmongCards.intValue() + 1) : null, Boolean.FALSE)));
    }

    /* renamed from: h */
    public final AbstractC75960d.ProductUISPrimeHotelProducts m199238h(String id4, UisPrimeClientSideAnalytics uisPrimeMessage, int cardImageIndex, Integer indexAmongCards, GalleryData galleryData) {
        return new AbstractC75960d.ProductUISPrimeHotelProducts(1, C41062e.m123518e(m199239i(id4, uisPrimeMessage, galleryData, indexAmongCards, cardImageIndex)));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[PHI: r13
  0x0047: PHI (r13v12 java.lang.Integer) = (r13v2 java.lang.Integer), (r13v13 java.lang.Integer) binds: [B:28:0x005a, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ul2.AbstractC75960d.ProductUISHotelProduct m199239i(java.lang.String r9, ke.UisPrimeClientSideAnalytics r10, qd2.GalleryData r11, java.lang.Integer r12, int r13) {
        /*
            r8 = this;
            r0 = 0
            if (r10 == 0) goto L16
            java.util.List r10 = r10.m120756c()
            if (r10 == 0) goto L16
            java.lang.Object r10 = kotlin.collections.CollectionsKt.firstOrNull(r10)
            ke.m4$a r10 = (ke.UisPrimeClientSideAnalytics.UisPrimeMessage) r10
            if (r10 == 0) goto L16
            java.lang.String r10 = r10.getMessageContent()
            goto L17
        L16:
            r10 = r0
        L17:
            ul2.d$f r8 = r8.m199242m(r10)
            java.util.List r10 = r11.m193929e()
            java.lang.Object r10 = kotlin.collections.CollectionsKt.m123365x0(r10, r13)
            qd2.b r10 = (qd2.ImageMediaItem) r10
            r11 = -1
            if (r8 == 0) goto L33
            java.lang.Integer r13 = r8.getProductId()
            if (r13 == 0) goto L33
            int r9 = r13.intValue()
            goto L3f
        L33:
            java.lang.Integer r9 = kotlin.text.StringsKt.toIntOrNull(r9)
            if (r9 == 0) goto L3e
            int r9 = r9.intValue()
            goto L3f
        L3e:
            r9 = r11
        L3f:
            if (r8 == 0) goto L4c
            java.lang.Integer r13 = r8.getImageId()
            if (r13 == 0) goto L4c
        L47:
            int r11 = r13.intValue()
            goto L5d
        L4c:
            if (r10 == 0) goto L59
            java.lang.String r13 = r10.getId()
            if (r13 == 0) goto L59
            java.lang.Integer r13 = kotlin.text.StringsKt.toIntOrNull(r13)
            goto L5a
        L59:
            r13 = r0
        L5a:
            if (r13 == 0) goto L5d
            goto L47
        L5d:
            ul2.d$c r5 = new ul2.d$c
            if (r8 == 0) goto L6d
            ul2.d$c r13 = r8.getImageGalleryAlgorithm()
            if (r13 == 0) goto L6d
            java.lang.String r13 = r13.getName()
            if (r13 != 0) goto L6f
        L6d:
            java.lang.String r13 = "heroaesthetics.v20190411-hsc.v20190223"
        L6f:
            r5.<init>(r13)
            if (r8 == 0) goto L7d
            java.lang.String r13 = r8.getAlgoMediaGuid()
            if (r13 != 0) goto L7b
            goto L7d
        L7b:
            r4 = r13
            goto L85
        L7d:
            if (r10 == 0) goto L84
            java.lang.String r13 = r10.getTrackingId()
            goto L7b
        L84:
            r4 = r0
        L85:
            if (r8 == 0) goto L90
            java.lang.Integer r10 = r8.getSortPosition()
            if (r10 != 0) goto L8e
            goto L90
        L8e:
            r6 = r10
            goto L9d
        L90:
            if (r12 == 0) goto L9c
            int r10 = r12.intValue()
            int r10 = r10 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
        L9c:
            r6 = r0
        L9d:
            if (r8 == 0) goto Laa
            java.lang.Boolean r8 = r8.getSponsored()
            if (r8 == 0) goto Laa
            boolean r8 = r8.booleanValue()
            goto Lab
        Laa:
            r8 = 0
        Lab:
            ul2.d$f r1 = new ul2.d$f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r8)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rd2.C64060d.m199239i(java.lang.String, ke.m4, qd2.a, java.lang.Integer, int):ul2.d$f");
    }

    /* renamed from: j */
    public final void m199240j(String id4, InterfaceC74590v tracking, EnumC64058b analyticsType, int cardImageIndex, GalleryData galleryData, Integer indexAmongCards, Pair<String, String> analytics, boolean fromPackages) {
        int i14 = a.f255510a[analyticsType.ordinal()];
        AbstractC75960d.ProductUISPrimeHotelProducts productUISPrimeHotelProductsM199238h = null;
        if (i14 == 1) {
            UisPrimeClientSideAnalytics intersectionAnalytics = galleryData.getIntersectionAnalytics();
            String linkName = intersectionAnalytics != null ? intersectionAnalytics.getLinkName() : null;
            if (linkName == null) {
                linkName = "";
            }
            UisPrimeClientSideAnalytics intersectionAnalytics2 = galleryData.getIntersectionAnalytics();
            String referrerId = intersectionAnalytics2 != null ? intersectionAnalytics2.getReferrerId() : null;
            String str = referrerId != null ? referrerId : "";
            UisPrimeClientSideAnalytics intersectionAnalytics3 = galleryData.getIntersectionAnalytics();
            List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = intersectionAnalytics3 != null ? intersectionAnalytics3.m120756c() : null;
            if (listM120756c == null) {
                listM120756c = C41063f.m123527n();
            }
            productUISPrimeHotelProductsM199238h = m199238h(id4, new UisPrimeClientSideAnalytics(linkName, str, listM120756c), cardImageIndex, indexAmongCards, galleryData);
        } else if (i14 == 2 || i14 == 3) {
            productUISPrimeHotelProductsM199238h = m199231g(this, id4, cardImageIndex, null, galleryData, 4, null);
        }
        AbstractC75960d.ProductImageTracking productImageTrackingM199236e = m199236e(galleryData.m193929e(), analyticsType, cardImageIndex);
        AbstractC75960d.PageIdentity pageIdentity = fromPackages ? new AbstractC75960d.PageIdentity(20, "P", PackagesConstants.PACKAGES_FH_HSR) : new AbstractC75960d.PageIdentity(20, "H", HotelErrorTrackingConstantsKt.HOTELSV2_PAGE_NAME);
        ArrayList<Pair> arrayList = new ArrayList();
        if (productUISPrimeHotelProductsM199238h != null) {
            arrayList.add(new Pair<>(productUISPrimeHotelProductsM199238h.m237999a(), this.gson.m53917x(productUISPrimeHotelProductsM199238h)));
        }
        arrayList.add(new Pair<>(productImageTrackingM199236e.m237991a(), this.gson.m53917x(productImageTrackingM199236e)));
        arrayList.add(new Pair<>(pageIdentity.m237989a(), this.gson.m53917x(pageIdentity)));
        m199233b(galleryData, arrayList);
        UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessageM194011c = C62271z.m194011c(galleryData);
        if (uisPrimeMessageM194011c != null) {
            arrayList.add(new Pair<>(uisPrimeMessageM194011c.getSchemaName(), uisPrimeMessageM194011c.getMessageContent()));
        }
        String strM122971f = analytics.m122971f();
        String strM122970e = analytics.m122970e();
        String strName = analyticsType.name();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pairM122991a = TuplesKt.m122991a(pair.m122970e(), pair.m122971f());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        tracking.trackEvent(strM122971f, strM122970e, strName, C41077t.m123598r(linkedHashMap, TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES)));
    }

    /* renamed from: l */
    public final void m199241l(String id4, InterfaceC74590v tracking, GalleryData galleryData, EnumC64058b analyticsType, Integer indexAmongCards, int cardImageIndex) {
        int i14 = a.f255510a[analyticsType.ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            m199232k(this, id4, tracking, analyticsType, cardImageIndex, galleryData, indexAmongCards, m199234c(analyticsType, galleryData), false, 128, null);
        }
    }

    /* renamed from: m */
    public final AbstractC75960d.ProductUISHotelProduct m199242m(String json) {
        if (json != null && !StringsKt.m130339n0(json)) {
            try {
                AbstractC19433k abstractC19433kM53978d = C19436n.m53978d(json);
                if (abstractC19433kM53978d.m53960s()) {
                    return (AbstractC75960d.ProductUISHotelProduct) new C19427e().m53901g(abstractC19433kM53978d, AbstractC75960d.ProductUISHotelProduct.class);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
