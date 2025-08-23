package com.onetrust.otpublishers.headless.Internal.Event;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.PinConfig;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTEventListener;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Event.a */
/* loaded from: classes11.dex */
public class C19541a {

    /* renamed from: a */
    public HashSet<OTEventListener> f64775a = new HashSet<>();

    /* renamed from: a */
    public void m55080a(@NonNull C19542b c19542b) {
        int size = this.f64775a.size();
        if (size <= 0) {
            OTLogger.m55341a(3, "EventListenerSetter", "Empty callback set. No oneTrustEventListener callback.");
            return;
        }
        OTLogger.m55341a(4, "EventListenerSetter", "Sending oneTrustDataEventListener callback. oneTrustEventListener size = " + size);
        Iterator<OTEventListener> it = this.f64775a.iterator();
        while (it.hasNext()) {
            OTEventListener next = it.next();
            String str = c19542b.f64779d;
            switch (c19542b.f64776a) {
                case 1:
                    next.onShowBanner(c19542b.f64781f);
                    break;
                case 2:
                    next.onHideBanner();
                    break;
                case 3:
                    next.onBannerClickedAcceptAll();
                    break;
                case 4:
                    next.onBannerClickedRejectAll();
                    break;
                case 5:
                    next.onShowPreferenceCenter(c19542b.f64781f);
                    break;
                case 6:
                    next.onHidePreferenceCenter();
                    break;
                case 7:
                    next.onPreferenceCenterPurposeConsentChanged(c19542b.f64777b, c19542b.f64778c);
                    break;
                case 8:
                    next.onPreferenceCenterAcceptAll();
                    break;
                case 9:
                    next.onPreferenceCenterRejectAll();
                    break;
                case 10:
                    next.onPreferenceCenterConfirmChoices();
                    break;
                case 11:
                    next.onPreferenceCenterPurposeLegitimateInterestChanged(c19542b.f64777b, c19542b.f64778c);
                    break;
                case 12:
                    next.onShowVendorList();
                    break;
                case 13:
                    next.onHideVendorList();
                    break;
                case 14:
                    next.onVendorConfirmChoices();
                    break;
                case 15:
                    if (!C19598b.m55455u(c19542b.f64780e)) {
                        next.onVendorListVendorConsentChanged(c19542b.f64780e, c19542b.f64777b, c19542b.f64778c);
                        break;
                    } else {
                        next.onVendorListVendorConsentChanged(c19542b.f64777b, c19542b.f64778c);
                        break;
                    }
                case 16:
                    next.onVendorListVendorLegitimateInterestChanged(c19542b.f64777b, c19542b.f64778c);
                    break;
                case 17:
                    next.allSDKViewsDismissed(str);
                    break;
                case 18:
                    next.onSDKNoAction(str);
                    break;
                case 19:
                    next.onVendorListAcceptAll();
                    break;
                case 20:
                    next.onVendorListRejectAll();
                    break;
                case 24:
                    next.onSdkListSdkConsentChanged(c19542b.f64777b, c19542b.f64778c);
                    break;
                case 25:
                    next.onShowSdkList();
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    next.onHideSdkList();
                    break;
            }
        }
    }
}
