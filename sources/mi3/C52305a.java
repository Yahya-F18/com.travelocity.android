package mi3;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import bq3.C6900b;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.google.zxing.WriterException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import oi3.EnumC57563h0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import ti3.C72602a;
import yp3.C85886d;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: DeviceRequestsHelper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0016\u0010\fJ\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0015R\u001c\u0010\u001a\u001a\n \u0018*\u0004\u0018\u00010\u00050\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R4\u0010\u001f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001c0\u001bj\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e¨\u0006 "}, m122960d2 = {"Lmi3/a;", "", "<init>", "()V", "", "", "deviceInfo", "d", "(Ljava/util/Map;)Ljava/lang/String;", "userCode", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Z", "e", "()Z", "url", "Landroid/graphics/Bitmap;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "g", "b", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Ljava/util/HashMap;", "Landroid/net/nsd/NsdManager$RegistrationListener;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "deviceRequestsListeners", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: mi3.a */
/* loaded from: classes7.dex */
public final class C52305a {

    /* renamed from: a */
    @NotNull
    public static final C52305a f209427a = new C52305a();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C52305a.class.getCanonicalName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<String, NsdManager.RegistrationListener> deviceRequestsListeners = new HashMap<>();

    /* compiled from: DeviceRequestsHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m122960d2 = {"mi3/a$a", "Landroid/net/nsd/NsdManager$RegistrationListener;", "Landroid/net/nsd/NsdServiceInfo;", "NsdServiceInfo", "", "onServiceRegistered", "(Landroid/net/nsd/NsdServiceInfo;)V", "serviceInfo", "onServiceUnregistered", "", "errorCode", "onRegistrationFailed", "(Landroid/net/nsd/NsdServiceInfo;I)V", "onUnregistrationFailed", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: mi3.a$a */
    public static final class a implements NsdManager.RegistrationListener {

        /* renamed from: a */
        public final /* synthetic */ String f209430a;

        /* renamed from: b */
        public final /* synthetic */ String f209431b;

        public a(String str, String str2) {
            this.f209430a = str;
            this.f209431b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(@NotNull NsdServiceInfo serviceInfo, int errorCode) {
            Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
            C52305a c52305a = C52305a.f209427a;
            C52305a.m164482a(this.f209431b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(@NotNull NsdServiceInfo NsdServiceInfo) {
            Intrinsics.checkNotNullParameter(NsdServiceInfo, "NsdServiceInfo");
            if (Intrinsics.m123810e(this.f209430a, NsdServiceInfo.getServiceName())) {
                return;
            }
            C52305a c52305a = C52305a.f209427a;
            C52305a.m164482a(this.f209431b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(@NotNull NsdServiceInfo serviceInfo) {
            Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(@NotNull NsdServiceInfo serviceInfo, int errorCode) {
            Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m164482a(String userCode) {
        if (C72602a.m228783d(C52305a.class)) {
            return;
        }
        try {
            f209427a.m164487b(userCode);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C52305a.class);
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final Bitmap m164483c(String url) {
        if (C72602a.m228783d(C52305a.class)) {
            return null;
        }
        try {
            EnumMap enumMap = new EnumMap(EnumC85885c.class);
            enumMap.put((EnumMap) EnumC85885c.MARGIN, (EnumC85885c) 2);
            try {
                C6900b c6900bMo67327a = new C85886d().mo67327a(url, EnumC85883a.QR_CODE, 200, 200, enumMap);
                int iM29662f = c6900bMo67327a.m29662f();
                int iM29663g = c6900bMo67327a.m29663g();
                int[] iArr = new int[iM29662f * iM29663g];
                if (iM29662f > 0) {
                    int i14 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        int i16 = i14 * iM29663g;
                        if (iM29663g > 0) {
                            int i17 = 0;
                            while (true) {
                                int i18 = i17 + 1;
                                iArr[i16 + i17] = c6900bMo67327a.m29661e(i17, i14) ? DefaultPolylineConfiguration.color : -1;
                                if (i18 >= iM29663g) {
                                    break;
                                }
                                i17 = i18;
                            }
                        }
                        if (i15 >= iM29662f) {
                            break;
                        }
                        i14 = i15;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM29663g, iM29662f, Bitmap.Config.ARGB_8888);
                try {
                    bitmapCreateBitmap.setPixels(iArr, 0, iM29663g, 0, 0, iM29663g, iM29662f);
                    return bitmapCreateBitmap;
                } catch (WriterException unused) {
                    return bitmapCreateBitmap;
                }
            } catch (WriterException unused2) {
                return null;
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C52305a.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final String m164484d(Map<String, String> deviceInfo) {
        if (C72602a.m228783d(C52305a.class)) {
            return null;
        }
        if (deviceInfo == null) {
            try {
                deviceInfo = new HashMap<>();
            } catch (Throwable th4) {
                C72602a.m228781b(th4, C52305a.class);
                return null;
            }
        }
        String DEVICE = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        deviceInfo.put("device", DEVICE);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        deviceInfo.put("model", MODEL);
        String string = new JSONObject(deviceInfo).toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(deviceInfo as Map<*, *>).toString()");
        return string;
    }

    @JvmStatic
    /* renamed from: e */
    public static final boolean m164485e() {
        if (C72602a.m228783d(C52305a.class)) {
            return false;
        }
        try {
            C57583t c57583t = C57583t.f228915a;
            C57578p c57578pM180037f = C57583t.m180037f(C18749v.m49443m());
            if (c57578pM180037f != null) {
                if (c57578pM180037f.m180026j().contains(EnumC57563h0.Enabled)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C52305a.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m164486f(String userCode) {
        if (C72602a.m228783d(C52305a.class)) {
            return false;
        }
        try {
            if (m164485e()) {
                return f209427a.m164488g(userCode);
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C52305a.class);
            return false;
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    public final void m164487b(String userCode) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            NsdManager.RegistrationListener registrationListener = deviceRequestsListeners.get(userCode);
            if (registrationListener != null) {
                Object systemService = C18749v.m49442l().getSystemService("servicediscovery");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
                }
                try {
                    ((NsdManager) systemService).unregisterService(registrationListener);
                } catch (IllegalArgumentException e14) {
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    C57569k0.m179926d0(TAG, e14);
                }
                deviceRequestsListeners.remove(userCode);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    @TargetApi(16)
    /* renamed from: g */
    public final boolean m164488g(String userCode) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            HashMap<String, NsdManager.RegistrationListener> map = deviceRequestsListeners;
            if (map.containsKey(userCode)) {
                return true;
            }
            String str = "fbsdk_" + Intrinsics.m123821p("android-", C41405k.m130406I(C18749v.m49410B(), '.', '|', false, 4, null)) + '_' + ((Object) userCode);
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str);
            nsdServiceInfo.setPort(80);
            Object systemService = C18749v.m49442l().getSystemService("servicediscovery");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
            }
            a aVar = new a(str, userCode);
            map.put(userCode, aVar);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, aVar);
            return true;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
