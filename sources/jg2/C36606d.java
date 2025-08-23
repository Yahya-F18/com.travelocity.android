package jg2;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.google.gson.C19427e;
import com.p063eg.clickstream.serde.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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
import kotlin.text.StringsKt;
import md0.vr0;
import nq1.CarouselImageTrackingData;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingAdaptExEvent;
import p681vt.ShoppingAdaptExEvent;
import tz2.InterfaceC74590v;
import ul2.AbstractC75960d;
import vc2.PropertyGalleryAnalyticsData;

/* compiled from: RoomGalleryAnalyticsHandler.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J-\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00062\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001f0\u001e2\u0006\u0010\u001a\u001a\u00020\u0017H\u0001¢\u0006\u0004\b!\u0010\"J#\u0010'\u001a\u00020&2\b\u0010#\u001a\u0004\u0018\u00010\f2\b\u0010%\u001a\u0004\u0018\u00010$H\u0001¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0015H\u0001¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\u0017H\u0001¢\u0006\u0004\b4\u00105J-\u00108\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u000eH\u0002¢\u0006\u0004\b8\u0010\u0012J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u0013\u0010=\u001a\u00020\f*\u00020<H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R$\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\f0Bj\b\u0012\u0004\u0012\u00020\f`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010DR$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\f0Bj\b\u0012\u0004\u0012\u00020\f`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010DR$\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\f0Bj\b\u0012\u0004\u0012\u00020\f`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010D¨\u0006H"}, m122960d2 = {"Ljg2/d;", "Ljg2/c;", "<init>", "()V", "Ltz2/v;", "tracking", "Lvc2/b;", HotelExtras.GALLERY_ANALYTICS_DATA, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lvc2/b;)V", "d", "", "campaignId", "", "Lvt/j;", "adaptExEvents", "b", "(Ltz2/v;Ljava/lang/String;Ljava/util/List;)V", "Loy/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvc2/b$a;", "interaction", "Ljg2/b;", "e", "(Lvc2/b$a;)Ljg2/b;", "analyticsType", "propertyGalleryAnalyticsData", "l", "(Ltz2/v;Ljg2/b;Lvc2/b;)V", "", "Lkotlin/Pair;", "customUisPrimeMessageList", "m", "(Ltz2/v;Lvc2/b;Ljava/util/List;Ljg2/b;)V", "productId", "Lnq1/a;", "imageData", "Lul2/d$i;", "k", "(Ljava/lang/String;Lnq1/a;)Lul2/d$i;", "Lul2/d$e;", "i", "(Ljg2/b;Lvc2/b;)Lul2/d$e;", "interactionType", "h", "(Lvc2/b$a;)Ljava/lang/String;", "Ljg2/a;", "g", "(Lvc2/b;)Ljg2/a;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lmd0/vr0;", PhoneLaunchActivity.TAG, "(Ljg2/b;)Lmd0/vr0;", "Lul2/d$h;", Key.EVENTS, "n", "Lul2/d$a;", "j", "()Lul2/d$a;", "", "o", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/google/gson/e;", "Lcom/google/gson/e;", "gson", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "itemClickHotelIdList", "impressionHotelIdList", "galleryImpressionHotelIdList", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jg2.d */
/* loaded from: classes19.dex */
public final class C36606d implements InterfaceC36605c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C19427e gson = new C19427e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<String> itemClickHotelIdList = new ArrayList<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<String> impressionHotelIdList = new ArrayList<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<String> galleryImpressionHotelIdList = new ArrayList<>();

    /* compiled from: RoomGalleryAnalyticsHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg2.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f140523a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f140524b;

        static {
            int[] iArr = new int[PropertyGalleryAnalyticsData.a.values().length];
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316602d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316608j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316606h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316612n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316607i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316603e.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316605g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316618t.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316610l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316609k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316604f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316615q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316613o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316616r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316617s.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316611m.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316614p.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            f140523a = iArr;
            int[] iArr2 = new int[EnumC36604b.values().length];
            try {
                iArr2[EnumC36604b.f140510e.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[EnumC36604b.f140515j.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[EnumC36604b.f140509d.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[EnumC36604b.f140511f.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[EnumC36604b.f140512g.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[EnumC36604b.f140513h.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[EnumC36604b.f140514i.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[EnumC36604b.f140516k.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            f140524b = iArr2;
        }
    }

    @Override // jg2.InterfaceC36605c
    /* renamed from: a */
    public void mo109388a(@NotNull InterfaceC74590v tracking, @NotNull PropertyGalleryAnalyticsData galleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(galleryAnalyticsData, "galleryAnalyticsData");
        EnumC36604b enumC36604bM109392e = m109392e(galleryAnalyticsData.getInteraction());
        String propertyId = galleryAnalyticsData.getPropertyId();
        if (propertyId != null) {
            int i14 = a.f140523a[galleryAnalyticsData.getInteraction().ordinal()];
            if (i14 == 1) {
                if (this.impressionHotelIdList.contains(propertyId)) {
                    return;
                }
                m109399l(tracking, enumC36604bM109392e, galleryAnalyticsData);
                this.impressionHotelIdList.add(propertyId);
                return;
            }
            if (i14 == 2) {
                if (this.itemClickHotelIdList.contains(propertyId + FlightsConstants.MINUS_OPERATOR + galleryAnalyticsData.getImageIndex())) {
                    return;
                }
                m109399l(tracking, enumC36604bM109392e, galleryAnalyticsData);
                this.itemClickHotelIdList.add(propertyId + FlightsConstants.MINUS_OPERATOR + galleryAnalyticsData.getImageIndex());
                return;
            }
            if (i14 == 3) {
                m109399l(tracking, enumC36604bM109392e, galleryAnalyticsData);
                return;
            }
            if (i14 != 4) {
                m109399l(tracking, enumC36604bM109392e, galleryAnalyticsData);
                return;
            }
            ArrayList<String> arrayList = this.galleryImpressionHotelIdList;
            CarouselImageTrackingData carouselImageAnalyticsData = galleryAnalyticsData.getCarouselImageAnalyticsData();
            if (arrayList.contains(propertyId + FlightsConstants.MINUS_OPERATOR + (carouselImageAnalyticsData != null ? carouselImageAnalyticsData.getImageId() : null))) {
                return;
            }
            m109399l(tracking, enumC36604bM109392e, galleryAnalyticsData);
            ArrayList<String> arrayList2 = this.galleryImpressionHotelIdList;
            CarouselImageTrackingData carouselImageAnalyticsData2 = galleryAnalyticsData.getCarouselImageAnalyticsData();
            arrayList2.add(propertyId + FlightsConstants.MINUS_OPERATOR + (carouselImageAnalyticsData2 != null ? carouselImageAnalyticsData2.getImageId() : null));
        }
    }

    @Override // jg2.InterfaceC36605c
    /* renamed from: b */
    public void mo109389b(@NotNull InterfaceC74590v tracking, @NotNull String campaignId, @NotNull List<ShoppingAdaptExEvent> adaptExEvents) {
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
            if (eventType == null) {
                eventType = "";
            }
            String eventTarget = shoppingAdaptExEvent.getEventTarget();
            String str = eventTarget != null ? eventTarget : "";
            Boolean banditDisplayed = shoppingAdaptExEvent.getBanditDisplayed();
            arrayList.add(new AbstractC75960d.ProductUISPrimeAdaptExEventData(payloadId, eventType, str, banditDisplayed != null ? banditDisplayed.booleanValue() : false, null, 16, null));
        }
        m109401n(tracking, campaignId, arrayList);
    }

    @Override // jg2.InterfaceC36605c
    /* renamed from: c */
    public void mo109390c(@NotNull InterfaceC74590v tracking, @NotNull String campaignId, @NotNull List<LodgingAdaptExEvent> adaptExEvents) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(adaptExEvents, "adaptExEvents");
        if (adaptExEvents.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (LodgingAdaptExEvent lodgingAdaptExEvent : adaptExEvents) {
            arrayList.add(new AbstractC75960d.ProductUISPrimeAdaptExEventData(lodgingAdaptExEvent.getPayloadId(), lodgingAdaptExEvent.getEventType(), lodgingAdaptExEvent.getEventTarget(), lodgingAdaptExEvent.getBanditDisplayed(), null, 16, null));
        }
        m109401n(tracking, campaignId, arrayList);
    }

    @Override // jg2.InterfaceC36605c
    /* renamed from: d */
    public void mo109391d() {
        this.itemClickHotelIdList.clear();
        this.impressionHotelIdList.clear();
        this.galleryImpressionHotelIdList.clear();
    }

    @NotNull
    /* renamed from: e */
    public final EnumC36604b m109392e(@NotNull PropertyGalleryAnalyticsData.a interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        switch (a.f140523a[interaction.ordinal()]) {
            case 1:
            case 4:
            case 10:
            case 11:
                return EnumC36604b.f140509d;
            case 2:
            case 14:
            case 15:
            case 16:
            case 17:
                return EnumC36604b.f140510e;
            case 3:
            case 6:
            case 7:
            case 8:
            case 9:
                return EnumC36604b.f140515j;
            case 5:
                return EnumC36604b.f140514i;
            case 12:
                return EnumC36604b.f140513h;
            case 13:
                return EnumC36604b.f140512g;
            default:
                return EnumC36604b.f140516k;
        }
    }

    @NotNull
    /* renamed from: f */
    public final vr0 m109393f(@NotNull EnumC36604b eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        switch (a.f140524b[eventType.ordinal()]) {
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

    @NotNull
    /* renamed from: g */
    public final EnumC36603a m109394g(@NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        return propertyGalleryAnalyticsData.getIsFullScreenGalleryAnalytics() ? EnumC36603a.f140502f : propertyGalleryAnalyticsData.getIsMainGalleryAnalytics() ? EnumC36603a.f140503g : propertyGalleryAnalyticsData.getIsRoomsAndRatesAnalytics() ? EnumC36603a.f140504h : propertyGalleryAnalyticsData.getIsRoomDialogGalleryAnalytics() ? EnumC36603a.f140505i : EnumC36603a.f140501e;
    }

    @NotNull
    /* renamed from: h */
    public final String m109395h(@NotNull PropertyGalleryAnalyticsData.a interactionType) {
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        int i14 = a.f140523a[interactionType.ordinal()];
        return (i14 == 9 || i14 == 10) ? HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_REPEATED_VALUE : HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_SINGLE_VALUE;
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC75960d.ProductImageTracking m109396i(@NotNull EnumC36604b analyticsType, @NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        String value = m109394g(propertyGalleryAnalyticsData).getValue();
        String strM109395h = m109395h(propertyGalleryAnalyticsData.getInteraction());
        Integer imageListSize = propertyGalleryAnalyticsData.getImageListSize();
        List listM123516c = C41062e.m123516c();
        listM123516c.add(new AbstractC75960d.ProductImageGalleryMetaTags(String.valueOf(System.currentTimeMillis()), HotelDetailConstants.DEVICE_TIME_STAMP));
        if (analyticsType == EnumC36604b.f140511f) {
            listM123516c.add(new AbstractC75960d.ProductImageGalleryMetaTags(propertyGalleryAnalyticsData.getFilterSelection(), HotelDetailConstants.GALLERY_FILTER));
        }
        Unit unit = Unit.f159932a;
        return new AbstractC75960d.ProductImageTracking(value, strM109395h, imageListSize, C41062e.m123514a(listM123516c), propertyGalleryAnalyticsData.getImageIndex(), null);
    }

    /* renamed from: j */
    public final AbstractC75960d.PageIdentity m109397j() {
        return new AbstractC75960d.PageIdentity(30, "H", HotelDetailConstants.PDP_PAGE_IDENTITY_PAGE_IDENTIFIER_VALUE);
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC75960d.ProductUISPrimeHotelProducts m109398k(String productId, CarouselImageTrackingData imageData) {
        String imageId;
        return new AbstractC75960d.ProductUISPrimeHotelProducts(null, C41062e.m123518e(new AbstractC75960d.ProductUISHotelProduct(productId != null ? StringsKt.toIntOrNull(productId) : null, (imageData == null || (imageId = imageData.getImageId()) == null) ? null : StringsKt.toIntOrNull(imageId), imageData != null ? imageData.getTrackingId() : null, new AbstractC75960d.ProductImageGalleryAlgorithm(HotelDetailConstants.PDP_ANALYTICS_IMAGE_GALLERY_ALGOTHIM_CHANGE), null, null, 48, null)), 1, null);
    }

    /* renamed from: l */
    public final void m109399l(@NotNull InterfaceC74590v tracking, @NotNull EnumC36604b analyticsType, @NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        int i14 = a.f140524b[analyticsType.ordinal()];
        Pair pair = (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) ? new Pair(m109398k(propertyGalleryAnalyticsData.getPropertyId(), propertyGalleryAnalyticsData.getCarouselImageAnalyticsData()), m109396i(analyticsType, propertyGalleryAnalyticsData)) : new Pair(null, null);
        AbstractC75960d.ProductUISPrimeHotelProducts productUISPrimeHotelProducts = (AbstractC75960d.ProductUISPrimeHotelProducts) pair.m122967a();
        AbstractC75960d.ProductImageTracking productImageTracking = (AbstractC75960d.ProductImageTracking) pair.m122968b();
        AbstractC75960d.PageIdentity pageIdentityM109397j = m109397j();
        m109400m(tracking, propertyGalleryAnalyticsData, CollectionsKt.m123358t1(C41063f.m123532s(productUISPrimeHotelProducts != null ? TuplesKt.m122991a(productUISPrimeHotelProducts.m237999a(), m109402o(productUISPrimeHotelProducts)) : null, productImageTracking != null ? TuplesKt.m122991a(productImageTracking.m237991a(), m109402o(productImageTracking)) : null, TuplesKt.m122991a(pageIdentityM109397j.m237989a(), m109402o(pageIdentityM109397j)))), analyticsType);
    }

    /* renamed from: m */
    public final void m109400m(@NotNull InterfaceC74590v tracking, @NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData, @NotNull List<Pair<String, String>> customUisPrimeMessageList, @NotNull EnumC36604b analyticsType) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        Intrinsics.checkNotNullParameter(customUisPrimeMessageList, "customUisPrimeMessageList");
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        String linkName = propertyGalleryAnalyticsData.getLinkName();
        String referrerId = propertyGalleryAnalyticsData.getReferrerId();
        if (referrerId == null) {
            referrerId = "";
        }
        String strName = m109393f(analyticsType).name();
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

    /* renamed from: n */
    public final void m109401n(InterfaceC74590v tracking, String campaignId, List<AbstractC75960d.ProductUISPrimeAdaptExEventData> events) {
        AbstractC75960d.ProductUISPrimeAdaptExEvent productUISPrimeAdaptExEvent = new AbstractC75960d.ProductUISPrimeAdaptExEvent(campaignId, events, null, 4, null);
        List<Pair> listW0 = CollectionsKt.m123320W0(C41062e.m123518e(TuplesKt.m122991a(productUISPrimeAdaptExEvent.m237998a(), m109402o(productUISPrimeAdaptExEvent))), TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listW0, 10)), 16));
        for (Pair pair : listW0) {
            Pair pairM122991a = TuplesKt.m122991a(pair.m122970e(), pair.m122971f());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        InterfaceC74590v.a.m234672f(tracking, "", null, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, linkedHashMap, 2, null);
    }

    /* renamed from: o */
    public final String m109402o(Object obj) {
        try {
            return this.gson.m53917x(obj);
        } catch (Exception unused) {
            return "";
        }
    }
}
