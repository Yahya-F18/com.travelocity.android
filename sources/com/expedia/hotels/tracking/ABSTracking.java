package com.expedia.hotels.tracking;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sy.LodgingForm;
import sy.LodgingTextInput;
import sy.Offer;
import sy.RatePlan;

/* compiled from: ABSTracking.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/hotels/tracking/ABSTracking;", "", "", "rffr", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "trackABSLink", "(Ljava/lang/String;Ljava/lang/String;)V", "Lsy/ca$m;", "offerButton", "trackEtpUpsell", "(Lsy/ca$m;)V", "Lsy/qt;", "ratePlan", "trackABSUpsell", "(Lsy/qt;)V", "", "Lsy/o6$d;", "inputs", "getUpsellProducts", "(Ljava/util/List;)Ljava/lang/String;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ABSTracking {

    /* compiled from: ABSTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class DefaultImpls {
        public static String getUpsellProducts(@NotNull ABSTracking aBSTracking, List<LodgingForm.Input> list) {
            ArrayList<LodgingTextInput> arrayList;
            String name;
            Map mapM123595o = C41077t.m123595o(TuplesKt.m122991a("hotelID", null), TuplesKt.m122991a("roomTypeCode", null), TuplesKt.m122991a("ratePlanCode", null), TuplesKt.m122991a("rateUpsell", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE), TuplesKt.m122991a("additionalAmount", "0"), TuplesKt.m122991a("roomUpsell", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE), TuplesKt.m122991a("propertyUpsellAmount", "0"), TuplesKt.m122991a("recommended", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE));
            if (list != null) {
                List<LodgingForm.Input> list2 = list;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LodgingForm.Input) it.next()).getLodgingTextInput());
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (LodgingTextInput lodgingTextInput : arrayList) {
                    if (lodgingTextInput != null && (name = lodgingTextInput.getName()) != null) {
                        mapM123595o.put(name, lodgingTextInput.getValue());
                    }
                }
            }
            if (mapM123595o.get("hotelID") == null || mapM123595o.get("roomTypeCode") == null || mapM123595o.get("ratePlanCode ") == null) {
                return null;
            }
            return ";Hotel:" + mapM123595o.get("hotelID") + ";;;;eVar97=" + mapM123595o.get("rateUpsell") + ":" + mapM123595o.get("additionalAmount") + "|eVar98=" + mapM123595o.get("roomTypeCode") + ":" + mapM123595o.get("ratePlanCode") + ":|eVar101=" + mapM123595o.get("roomUpsell") + ":" + mapM123595o.get("propertyUpsellAmount") + "|eVar103=" + mapM123595o.get("recommended");
        }
    }

    String getUpsellProducts(List<LodgingForm.Input> inputs);

    void trackABSLink(@NotNull String rffr, String linkName);

    void trackABSUpsell(RatePlan ratePlan);

    void trackEtpUpsell(Offer.OfferBookButton offerButton);
}
