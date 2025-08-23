package com.expedia.bookings.storefront.globalnav;

import com.expedia.bookings.androidcommon.uilistitem.AbandonedCheckoutItem;
import kotlin.Metadata;
import ss.AbandonedCheckoutPriceDetailsQuery;
import u62.PrepareCheckoutState;
import us.HomeCard;

/* compiled from: AbandonedCheckoutItemFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Js\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "", "", "isErrorState", "Lu62/j0;", "prepareCheckoutState", "Lss/a$a;", "abandonedCheckoutPriceDetails", "", "heading", "Lus/f;", "homeCard", "abandonedCheckoutId", "isFinishedBookingV1", "isFinishedBookingV2", "isFnFVersion", "shouldAddBottomPadding", "Lcom/expedia/bookings/androidcommon/uilistitem/AbandonedCheckoutItem;", "createAbandonedCheckoutItem", "(ZLu62/j0;Lss/a$a;Ljava/lang/String;Lus/f;Ljava/lang/String;ZZZZ)Lcom/expedia/bookings/androidcommon/uilistitem/AbandonedCheckoutItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AbandonedCheckoutItemFactory {

    /* compiled from: AbandonedCheckoutItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbandonedCheckoutItem createAbandonedCheckoutItem$default(AbandonedCheckoutItemFactory abandonedCheckoutItemFactory, boolean z14, PrepareCheckoutState c74888j0, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails aVar, String str, HomeCard c76344f, String str2, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAbandonedCheckoutItem");
            }
            if ((i14 & 64) != 0) {
                z15 = false;
            }
            if ((i14 & 128) != 0) {
                z16 = false;
            }
            if ((i14 & 256) != 0) {
                z17 = false;
            }
            if ((i14 & 512) != 0) {
                z18 = false;
            }
            return abandonedCheckoutItemFactory.createAbandonedCheckoutItem(z14, c74888j0, aVar, str, c76344f, str2, z15, z16, z17, z18);
        }
    }

    AbandonedCheckoutItem createAbandonedCheckoutItem(boolean isErrorState, PrepareCheckoutState prepareCheckoutState, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails, String heading, HomeCard homeCard, String abandonedCheckoutId, boolean isFinishedBookingV1, boolean isFinishedBookingV2, boolean isFnFVersion, boolean shouldAddBottomPadding);
}
