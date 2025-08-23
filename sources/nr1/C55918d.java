package nr1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import db1.SaveYourWayHowItWorksClosed;
import eb1.SaveYourWayHowItWorksPresented;
import fb1.Checkout;
import fb1.Experience;
import fb1.SaveYourWayHowItWorksSelected;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yp1.LoyaltyDialogWithTriggerTrackingInfo;

/* compiled from: LoyaltySaveYourWayModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lnr1/c;", "eventName", "Lyp1/b;", Constants.TRACKING_INFO, "Lcom/eg/clickstream/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnr1/c;Lyp1/b;)Lcom/eg/clickstream/Event;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nr1.d */
/* loaded from: classes18.dex */
public final class C55918d {

    /* compiled from: LoyaltySaveYourWayModuleTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nr1.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f221891a;

        static {
            int[] iArr = new int[EnumC55917c.values().length];
            try {
                iArr[EnumC55917c.f221886d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC55917c.f221887e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC55917c.f221888f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f221891a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Event m174480a(@NotNull EnumC55917c eventName, @NotNull LoyaltyDialogWithTriggerTrackingInfo trackingInfo) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(trackingInfo, "trackingInfo");
        int i14 = a.f221891a[eventName.ordinal()];
        if (i14 == 1) {
            return new SaveYourWayHowItWorksSelected(new fb1.Event(null, trackingInfo.getEventCategory(), null, null, null, null, null, null, 253, null), new Experience(trackingInfo.getPageName().toString(), trackingInfo.getPageNameDetailed(), null, trackingInfo.getExperiencePlatform(), null, 20, null), new Checkout(trackingInfo.getCheckoutSessionId()));
        }
        if (i14 == 2) {
            return new SaveYourWayHowItWorksPresented(new eb1.Event(null, trackingInfo.getEventCategory(), null, null, null, null, null, null, 253, null), new eb1.Experience(trackingInfo.getPageName().toString(), trackingInfo.getPageNameDetailed(), null, trackingInfo.getExperiencePlatform(), null, 20, null), new eb1.Checkout(trackingInfo.getCheckoutSessionId()));
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return new SaveYourWayHowItWorksClosed(new db1.Event(null, trackingInfo.getEventCategory(), null, null, null, null, null, null, 253, null), new db1.Experience(trackingInfo.getPageName().toString(), trackingInfo.getPageNameDetailed(), null, trackingInfo.getExperiencePlatform(), null, 20, null), new db1.Checkout(trackingInfo.getCheckoutSessionId()));
    }
}
