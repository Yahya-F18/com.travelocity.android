package com.appsflyer.internal;

import android.media.AudioTrack;
import android.view.View;
import com.appsflyer.AFLogger;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u0018\u0010\u001eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\""}, m122960d2 = {"Lcom/appsflyer/internal/AFf1wSDK;", "Lcom/appsflyer/internal/AFf1uSDK;", "Lcom/appsflyer/internal/AFi1fSDK;", "p0", "Lcom/appsflyer/internal/AFc1pSDK;", "p1", "Lcom/appsflyer/internal/AFc1dSDK;", "p2", "Lcom/appsflyer/internal/AFh1eSDK;", "p3", "<init>", "(Lcom/appsflyer/internal/AFi1fSDK;Lcom/appsflyer/internal/AFc1pSDK;Lcom/appsflyer/internal/AFc1dSDK;Lcom/appsflyer/internal/AFh1eSDK;)V", "Lcom/appsflyer/internal/AFh1rSDK;", "", "areAllFieldsValid", "(Lcom/appsflyer/internal/AFh1rSDK;)V", "", "getMonetizationNetwork", "()J", "", "", "", "copy", "()Ljava/util/Map;", "AFAdRevenueData", "", "copydefault", "()Z", "getMediationNetwork", "", "(I)V", "equals", "Lcom/appsflyer/internal/AFc1pSDK;", "hashCode", "Lcom/appsflyer/internal/AFi1fSDK;", "getRevenue"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class AFf1wSDK extends AFf1uSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFKeystoreWrapper = 1;
    private static int registerClient;

    /* renamed from: equals, reason: from kotlin metadata */
    @NotNull
    private final AFc1pSDK getMonetizationNetwork;

    /* renamed from: hashCode, reason: from kotlin metadata */
    @NotNull
    private final AFi1fSDK getRevenue;
    private static char[] AFInAppEventParameterName = {10791, 10809, 10763, 10805, 10784, 10788, 10801, 10813, 10802};
    private static char AFLogger = 8141;

    public /* synthetic */ AFf1wSDK(AFi1fSDK aFi1fSDK, AFc1pSDK aFc1pSDK, AFc1dSDK aFc1dSDK, AFh1eSDK aFh1eSDK, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFi1fSDK, aFc1pSDK, aFc1dSDK, (i14 & 8) != 0 ? new AFh1eSDK() : aFh1eSDK);
    }

    /* renamed from: a */
    private static void m35061a(byte b14, String str, int i14, Object[] objArr) {
        int i15;
        char[] charArray = str != null ? str.toCharArray() : str;
        AFk1mSDK aFk1mSDK = new AFk1mSDK();
        char[] cArr = AFInAppEventParameterName;
        if (cArr != null) {
            $11 = ($10 + 121) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i16 = 0; i16 < length; i16++) {
                cArr2[i16] = (char) (cArr[i16] ^ (-374623853307093042L));
            }
            cArr = cArr2;
        }
        char c14 = (char) ((-374623853307093042L) ^ AFLogger);
        char[] cArr3 = new char[i14];
        if (i14 % 2 != 0) {
            $10 = ($11 + 109) % 128;
            i15 = i14 - 1;
            cArr3[i15] = (char) (charArray[i15] - b14);
        } else {
            i15 = i14;
        }
        if (i15 > 1) {
            int i17 = $11 + 67;
            $10 = i17 % 128;
            int i18 = i17 % 2;
            aFk1mSDK.AFAdRevenueData = 0;
            while (true) {
                int i19 = aFk1mSDK.AFAdRevenueData;
                if (i19 >= i15) {
                    break;
                }
                int i24 = $11;
                int i25 = (i24 + 57) % 128;
                $10 = i25;
                char c15 = charArray[i19];
                aFk1mSDK.getMonetizationNetwork = c15;
                char c16 = charArray[i19 + 1];
                aFk1mSDK.getCurrencyIso4217Code = c16;
                if (c15 == c16) {
                    int i26 = i24 + 81;
                    $10 = i26 % 128;
                    if (i26 % 2 != 0) {
                        cArr3[i19] = (char) (c15 >>> b14);
                        cArr3[i19 >> 1] = (char) (c16 << b14);
                    } else {
                        cArr3[i19] = (char) (c15 - b14);
                        cArr3[i19 + 1] = (char) (c16 - b14);
                    }
                } else {
                    int i27 = c15 / c14;
                    aFk1mSDK.getMediationNetwork = i27;
                    int i28 = c15 % c14;
                    aFk1mSDK.component1 = i28;
                    int i29 = c16 / c14;
                    aFk1mSDK.getRevenue = i29;
                    int i34 = c16 % c14;
                    aFk1mSDK.component2 = i34;
                    if (i28 == i34) {
                        int i35 = (i25 + 3) % 128;
                        $11 = i35;
                        int i36 = ((i27 + c14) - 1) % c14;
                        aFk1mSDK.getMediationNetwork = i36;
                        int i37 = ((i29 + c14) - 1) % c14;
                        aFk1mSDK.getRevenue = i37;
                        cArr3[i19] = cArr[(i36 * c14) + i28];
                        cArr3[i19 + 1] = cArr[(i37 * c14) + i34];
                        $10 = (i35 + 19) % 128;
                    } else if (i27 == i29) {
                        int i38 = ((i28 + c14) - 1) % c14;
                        aFk1mSDK.component1 = i38;
                        int i39 = ((i34 + c14) - 1) % c14;
                        aFk1mSDK.component2 = i39;
                        cArr3[i19] = cArr[(i27 * c14) + i38];
                        cArr3[i19 + 1] = cArr[(i29 * c14) + i39];
                    } else {
                        cArr3[i19] = cArr[(i27 * c14) + i34];
                        cArr3[i19 + 1] = cArr[(i29 * c14) + i28];
                    }
                }
                aFk1mSDK.AFAdRevenueData = i19 + 2;
            }
        }
        for (int i44 = 0; i44 < i14; i44++) {
            cArr3[i44] = (char) (cArr3[i44] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    private final void areAllFieldsValid(AFh1rSDK p04) {
        try {
            Map<String, ?> map = (Map) getRevenue(new Object[]{this}, -846475554, 846475554, System.identityHashCode(this));
            if (map != null) {
                int i14 = AFKeystoreWrapper + 97;
                registerClient = i14 % 128;
                if (i14 % 2 != 0) {
                    p04.getMediationNetwork(map);
                    throw null;
                }
                p04.getMediationNetwork(map);
            }
            if (this.getRevenue.AFAdRevenueData()) {
                return;
            }
            registerClient = (AFKeystoreWrapper + 3) % 128;
            Map<String, Object> mapComponent1 = AFf1rSDK.component1(p04);
            Intrinsics.checkNotNullExpressionValue(mapComponent1, "");
            mapComponent1.put("pia_disabled", Boolean.TRUE);
        } catch (Throwable th4) {
            AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.PLAY_INTEGRITY_API, "Error while adding PIA data to payload", th4, true, false, false, false, 96, null);
        }
    }

    private final Map<String, Object> copy() {
        return (Map) getRevenue(new Object[]{this}, -846475554, 846475554, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFf1wSDK aFf1wSDK = (AFf1wSDK) objArr[0];
        registerClient = (AFKeystoreWrapper + 75) % 128;
        AFi1hSDK currencyIso4217Code = aFf1wSDK.getRevenue.getCurrencyIso4217Code();
        if (currencyIso4217Code == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("pia_timestamp", Long.valueOf(currencyIso4217Code.AFAdRevenueData));
        linkedHashMap2.put("ttr_millis", Long.valueOf(currencyIso4217Code.getRevenue));
        String str = currencyIso4217Code.getCurrencyIso4217Code;
        if (str != null) {
            int i14 = AFKeystoreWrapper + 117;
            registerClient = i14 % 128;
            if (i14 % 2 != 0) {
                linkedHashMap2.put("pia_token", str);
                throw null;
            }
            linkedHashMap2.put("pia_token", str);
        }
        String str2 = currencyIso4217Code.getMonetizationNetwork;
        if (str2 != null) {
            registerClient = (AFKeystoreWrapper + 55) % 128;
            linkedHashMap2.put("error_code", str2);
            registerClient = (AFKeystoreWrapper + 19) % 128;
        }
        linkedHashMap.put("pia", linkedHashMap2);
        return linkedHashMap;
    }

    public static /* synthetic */ Object getRevenue(Object[] objArr, int i14, int i15, int i16) {
        return getCurrencyIso4217Code(objArr);
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void AFAdRevenueData(int p04) {
        int i14 = registerClient + 69;
        AFKeystoreWrapper = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        int i14 = (registerClient + 31) % 128;
        AFKeystoreWrapper = i14;
        registerClient = (i14 + 67) % 128;
        return false;
    }

    @Override // com.appsflyer.internal.AFf1uSDK, com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getMediationNetwork() {
        registerClient = (AFKeystoreWrapper + 97) % 128;
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        AFKeystoreWrapper = (registerClient + 63) % 128;
        long millis = TimeUnit.MINUTES.toMillis(1L);
        AFKeystoreWrapper = (registerClient + 85) % 128;
        return millis;
    }

    @Override // com.appsflyer.internal.AFf1uSDK, com.appsflyer.internal.AFf1rSDK
    public final void AFAdRevenueData(@NotNull AFh1rSDK p04) {
        Intrinsics.checkNotNullParameter(p04, "");
        Map<String, Object> map = p04.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map, "");
        Object[] objArr = new Object[1];
        m35061a((byte) (View.resolveSize(0, 0) + 107), "\u0005\u0006\u0001\u0005\u0001\u0004\u0000\u0003\u0005\u0004\u0002\u0004", 13 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr);
        map.put(((String) objArr[0]).intern(), String.valueOf(new Date().getTime()));
        super.AFAdRevenueData(p04);
        areAllFieldsValid(p04);
        AFg1qSDK aFg1qSDK = this.toString;
        Map<String, Object> map2 = p04.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map2, "");
        aFg1qSDK.getRevenue(map2, this.getMonetizationNetwork.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0), this.getMonetizationNetwork.getMonetizationNetwork.AFAdRevenueData("appsFlyerInAppEventCount", 0));
        int i14 = registerClient + OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
        AFKeystoreWrapper = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    private AFf1wSDK(@NotNull AFi1fSDK aFi1fSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1dSDK aFc1dSDK, @NotNull AFh1eSDK aFh1eSDK) {
        super(aFh1eSDK, aFc1dSDK);
        Intrinsics.checkNotNullParameter(aFi1fSDK, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFc1dSDK, "");
        Intrinsics.checkNotNullParameter(aFh1eSDK, "");
        this.getRevenue = aFi1fSDK;
        this.getMonetizationNetwork = aFc1pSDK;
        this.getCurrencyIso4217Code.add(AFe1mSDK.CONVERSION);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AFf1wSDK(@NotNull AFi1fSDK aFi1fSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1dSDK aFc1dSDK) {
        this(aFi1fSDK, aFc1pSDK, aFc1dSDK, null, 8, null);
        Intrinsics.checkNotNullParameter(aFi1fSDK, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFc1dSDK, "");
    }
}
