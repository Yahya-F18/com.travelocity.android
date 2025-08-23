package jf2;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.clickstream.Event;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sy.LodgingForm;
import sy.LodgingTextInput;
import sy.Offer;
import sy.RatePlan;
import tz2.InterfaceC74590v;

/* compiled from: HotelDetailsTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljf2/a;", "Ltz2/v;", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lsy/qt;", "roomRateDetail", "", "k", "(ILsy/qt;)Ljava/lang/String;", "ratePlan", "", "d", "(Lsy/qt;)Z", "b", "(Lsy/qt;)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/qt;)Ljava/util/Map;", "", "Lsy/k9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/qt;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jf2.a */
/* loaded from: classes19.dex */
public abstract class AbstractC36588a implements InterfaceC74590v {
    /* renamed from: a */
    public final List<LodgingTextInput> m109265a(RatePlan ratePlan) {
        RatePlan.ReserveCallToAction reserveCallToAction;
        LodgingForm lodgingForm;
        List<LodgingForm.Input> listM221275a;
        Offer offer;
        Offer.OfferBookButton offerBookButton;
        LodgingForm lodgingForm2;
        List<RatePlan.PriceDetail> listM221648q;
        ArrayList arrayList = null;
        RatePlan.PriceDetail priceDetail = (ratePlan == null || (listM221648q = ratePlan.m221648q()) == null) ? null : (RatePlan.PriceDetail) CollectionsKt.m123365x0(listM221648q, 0);
        List<LodgingForm.Input> listM221275a2 = (priceDetail == null || (offer = priceDetail.getOffer()) == null || (offerBookButton = offer.getOfferBookButton()) == null || (lodgingForm2 = offerBookButton.getLodgingForm()) == null) ? null : lodgingForm2.m221275a();
        if (listM221275a2 != null) {
            List<LodgingForm.Input> list = listM221275a2;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((LodgingForm.Input) it.next()).getLodgingTextInput());
            }
            return arrayList2;
        }
        if (ratePlan != null && (reserveCallToAction = ratePlan.getReserveCallToAction()) != null && (lodgingForm = reserveCallToAction.getLodgingForm()) != null && (listM221275a = lodgingForm.m221275a()) != null) {
            List<LodgingForm.Input> list2 = listM221275a;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList.add(((LodgingForm.Input) it4.next()).getLodgingTextInput());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: b */
    public final String m109266b(RatePlan ratePlan) {
        String value;
        String value2;
        String value3;
        String value4;
        String value5;
        String value6;
        List<LodgingTextInput> listM109265a = m109265a(ratePlan);
        String str = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
        String str2 = "0";
        if (listM109265a != null) {
            value = null;
            value2 = null;
            value3 = null;
            String value7 = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
            value4 = value7;
            value5 = value4;
            String value8 = "0";
            value6 = value8;
            for (LodgingTextInput lodgingTextInput : listM109265a) {
                String name = lodgingTextInput != null ? lodgingTextInput.getName() : null;
                if (name != null) {
                    switch (name.hashCode()) {
                        case -456958398:
                            if (name.equals("roomTypeCode")) {
                                value2 = lodgingTextInput.getValue();
                                break;
                            } else {
                                break;
                            }
                        case -226935969:
                            if (!name.equals("additionalAmount") || (value8 = lodgingTextInput.getValue()) != null) {
                                break;
                            } else {
                                value8 = "0";
                                break;
                            }
                            break;
                        case 271952282:
                            if (!name.equals("propertyUpsellAmount") || (value6 = lodgingTextInput.getValue()) != null) {
                                break;
                            } else {
                                value6 = "0";
                                break;
                            }
                            break;
                        case 980825384:
                            if (!name.equals("roomUpsell") || (value4 = lodgingTextInput.getValue()) != null) {
                                break;
                            } else {
                                value4 = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
                                break;
                            }
                            break;
                        case 1099181519:
                            if (name.equals("hotelID")) {
                                value = lodgingTextInput.getValue();
                                break;
                            } else {
                                break;
                            }
                        case 1437916763:
                            if (!name.equals("recommended") || (value5 = lodgingTextInput.getValue()) != null) {
                                break;
                            } else {
                                value5 = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
                                break;
                            }
                        case 2067644854:
                            if (name.equals("ratePlanCode")) {
                                value3 = lodgingTextInput.getValue();
                                break;
                            } else {
                                break;
                            }
                        case 2129406317:
                            if (!name.equals("rateUpsell") || (value7 = lodgingTextInput.getValue()) != null) {
                                break;
                            } else {
                                value7 = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
                                break;
                            }
                            break;
                    }
                }
            }
            str = value7;
            str2 = value8;
        } else {
            value = null;
            value2 = null;
            value3 = null;
            value4 = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
            value5 = value4;
            value6 = "0";
        }
        if (value == null || value2 == null || value3 == null) {
            return null;
        }
        return ";Hotel:" + ((Object) value) + ";;;;eVar97=" + ((Object) str) + ":" + ((Object) str2) + "|eVar98=" + ((Object) value2) + ":" + ((Object) value3) + ":|eVar101=" + ((Object) value4) + ":" + ((Object) value6) + "|eVar103=" + ((Object) value5);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: c */
    public final Map<String, String> m109267c(RatePlan ratePlan) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RewardsTrackingProviderFactoryKt.EVENTS, "upsell.event");
        List<LodgingTextInput> listM109265a = m109265a(ratePlan);
        if (listM109265a != null) {
            for (LodgingTextInput lodgingTextInput : listM109265a) {
                String name = lodgingTextInput != null ? lodgingTextInput.getName() : null;
                if (name != null) {
                    int iHashCode = name.hashCode();
                    String str = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
                    switch (iHashCode) {
                        case -456958398:
                            if (name.equals("roomTypeCode")) {
                                String value = lodgingTextInput.getValue();
                                linkedHashMap.put("ROOM_TYPE_CODE", value != null ? value : "");
                                break;
                            } else {
                                break;
                            }
                        case -226935969:
                            if (name.equals("additionalAmount")) {
                                String value2 = lodgingTextInput.getValue();
                                if (value2 == null) {
                                    value2 = "0";
                                }
                                linkedHashMap.put("ADDITIONAL_AMOUNT", value2);
                                break;
                            } else {
                                break;
                            }
                        case 127167251:
                            if (name.equals("rateUpgradeEligible")) {
                                String value3 = lodgingTextInput.getValue();
                                linkedHashMap.put("RATE_UPGRADE_ELIGIBLE", value3 != null ? value3 : "");
                                break;
                            } else {
                                break;
                            }
                        case 980825384:
                            if (name.equals("roomUpsell")) {
                                String value4 = lodgingTextInput.getValue();
                                if (value4 != null) {
                                    str = value4;
                                }
                                linkedHashMap.put("ROOM_UPSELL", str);
                                break;
                            } else {
                                break;
                            }
                        case 1087136184:
                            if (name.equals("roomUpgradeEligible")) {
                                String value5 = lodgingTextInput.getValue();
                                linkedHashMap.put("ROOM_UPGRADE_ELIGIBLE", value5 != null ? value5 : "");
                                break;
                            } else {
                                break;
                            }
                        case 1099181519:
                            if (name.equals("hotelID")) {
                                String value6 = lodgingTextInput.getValue();
                                linkedHashMap.put("HOTEL_ID", value6 != null ? value6 : "");
                                break;
                            } else {
                                break;
                            }
                        case 2067644854:
                            if (name.equals("ratePlanCode")) {
                                String value7 = lodgingTextInput.getValue();
                                linkedHashMap.put("RATE_PLAN_CODE", value7 != null ? value7 : "");
                                break;
                            } else {
                                break;
                            }
                        case 2129406317:
                            if (name.equals("rateUpsell")) {
                                String value8 = lodgingTextInput.getValue();
                                if (value8 != null) {
                                    str = value8;
                                }
                                linkedHashMap.put("RATE_UPSELL", str);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: d */
    public final boolean m109268d(RatePlan ratePlan) {
        Offer offer;
        Offer.OfferBookButton offerBookButton;
        LodgingForm lodgingForm;
        List<RatePlan.PriceDetail> listM221648q;
        List<LodgingForm.Input> listM221275a = null;
        RatePlan.PriceDetail priceDetail = (ratePlan == null || (listM221648q = ratePlan.m221648q()) == null) ? null : (RatePlan.PriceDetail) CollectionsKt.m123365x0(listM221648q, 0);
        if (priceDetail != null && (offer = priceDetail.getOffer()) != null && (offerBookButton = offer.getOfferBookButton()) != null && (lodgingForm = offerBookButton.getLodgingForm()) != null) {
            listM221275a = lodgingForm.m221275a();
        }
        return listM221275a != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String m109269k(int r9, sy.RatePlan r10) {
        /*
            r8 = this;
            boolean r1 = r8.m109268d(r10)
            r2 = 0
            if (r1 == 0) goto L33
            if (r10 == 0) goto L17
            java.util.List r1 = r10.m221648q()
            if (r1 == 0) goto L17
            r3 = 0
            java.lang.Object r1 = kotlin.collections.CollectionsKt.m123365x0(r1, r3)
            sy.qt$o r1 = (sy.RatePlan.PriceDetail) r1
            goto L18
        L17:
            r1 = r2
        L18:
            if (r1 == 0) goto L31
            sy.ca r1 = r1.getOffer()
            if (r1 == 0) goto L31
            sy.ca$m r1 = r1.getOfferBookButton()
            if (r1 == 0) goto L31
            sy.o6 r1 = r1.getLodgingForm()
            if (r1 == 0) goto L31
            sy.o6$f r1 = r1.getSubmit()
            goto L45
        L31:
            r1 = r2
            goto L45
        L33:
            if (r10 == 0) goto L31
            sy.qt$p r1 = r10.getReserveCallToAction()
            if (r1 == 0) goto L31
            sy.o6 r1 = r1.getLodgingForm()
            if (r1 == 0) goto L31
            sy.o6$f r1 = r1.getSubmit()
        L45:
            if (r1 == 0) goto La9
            sy.o6$c r3 = r1.getAnalytics()
            if (r3 == 0) goto La9
            ke.l r3 = r3.getClientSideAnalytics()
            if (r3 == 0) goto La9
            sy.o6$e r1 = r1.getLodgingRecommendationClickstreamEvent()
            if (r1 == 0) goto L5d
            java.lang.String r2 = r1.getRecommendationResponseId()
        L5d:
            if (r2 == 0) goto L98
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r1 = "&&events"
            java.lang.String r5 = "recommendations_module.selected"
            r4.put(r1, r5)
            java.lang.String r1 = "eg_recommendation_response_id"
            r4.put(r1, r2)
            if (r10 == 0) goto L78
            java.lang.String r1 = r10.getId()
            if (r1 != 0) goto L7a
        L78:
            java.lang.String r1 = ""
        L7a:
            java.lang.String r2 = "recommendation_id"
            r4.put(r2, r1)
            java.lang.String r1 = "recommendation_position"
            java.lang.String r2 = java.lang.String.valueOf(r9)
            r4.put(r1, r2)
            java.lang.String r1 = r3.getReferrerId()
            java.lang.String r2 = r3.getLinkName()
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            tz2.InterfaceC74590v.a.m234672f(r0, r1, r2, r3, r4, r5, r6)
            goto La9
        L98:
            java.lang.String r1 = r3.getReferrerId()
            java.lang.String r2 = r3.getLinkName()
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r8
            tz2.InterfaceC74590v.a.m234672f(r0, r1, r2, r3, r4, r5, r6)
        La9:
            java.util.Map r1 = r8.m109267c(r10)
            java.util.Map r4 = kotlin.collections.C41077t.m123589B(r1)
            java.lang.String r7 = r8.m109266b(r10)
            if (r7 == 0) goto Lbc
            java.lang.String r1 = "&&products"
            r4.put(r1, r7)
        Lbc:
            r5 = 4
            r6 = 0
            java.lang.String r1 = "HOT.HIS.RoomsAndRates.Upsell"
            java.lang.String r2 = "Tap on reserve button"
            r3 = 0
            r0 = r8
            tz2.InterfaceC74590v.a.m234672f(r0, r1, r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jf2.AbstractC36588a.m109269k(int, sy.qt):java.lang.String");
    }

    @Override // tz2.InterfaceC74590v
    public void track(@NotNull Event event, String str) {
        InterfaceC74590v.a.m234667a(this, event, str);
    }

    @Override // tz2.InterfaceC74590v
    @Deprecated
    public void trackEvent(@NotNull com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
        InterfaceC74590v.a.m234669c(this, event, str, str2);
    }

    @Override // tz2.InterfaceC74590v
    public void trackEvent(@NotNull String str, String str2, String str3, @NotNull Map<String, String> map) {
        InterfaceC74590v.a.m234670d(this, str, str2, str3, map);
    }
}
