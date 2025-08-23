package yk0;

import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.util.Map;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: CheckoutTelemetryProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aA\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"", "", "data", "Lyz2/a;", "event", "", "isAuthenticated", "", "e", "(Ljava/util/Map;Lyz2/a;Z)Ljava/util/Map;", "Lyz2/b;", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "g", "(Lyz2/b;)Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "Ln0/u1;", "Lyk0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", PhoneLaunchActivity.TAG, "()Ln0/u1;", "LocalCheckoutLogger", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk0.h */
/* loaded from: classes17.dex */
public final class C85668h {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<C85666f> f353410a = C53482q.m167588d(null, new Function0() { // from class: yk0.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C85668h.m269097b();
        }
    }, 1, null);

    /* compiled from: CheckoutTelemetryProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yk0.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353411a;

        static {
            int[] iArr = new int[EnumC86408b.values().length];
            try {
                iArr[EnumC86408b.f356599d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC86408b.f356600e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC86408b.f356601f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC86408b.f356602g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f353411a = iArr;
        }
    }

    /* renamed from: b */
    public static final C85666f m269097b() {
        throw new IllegalStateException("no logger provider available");
    }

    /* renamed from: e */
    public static final Map<String, String> m269100e(Map<String, String> map, SystemEvent systemEvent, boolean z14) {
        Map<String, String> mapM123589B = C41077t.m123589B(map);
        mapM123589B.put(Key.EVENT_NAME, systemEvent.getName());
        mapM123589B.put("isUserAuthenticated", String.valueOf(z14));
        return mapM123589B;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<C85666f> m269101f() {
        return f353410a;
    }

    /* renamed from: g */
    public static final Log.Level m269102g(EnumC86408b enumC86408b) {
        int i14 = a.f353411a[enumC86408b.ordinal()];
        if (i14 == 1) {
            return Log.Level.DEBUG;
        }
        if (i14 == 2) {
            return Log.Level.INFO;
        }
        if (i14 == 3) {
            return Log.Level.WARN;
        }
        if (i14 == 4) {
            return Log.Level.ERROR;
        }
        throw new NoWhenBranchMatchedException();
    }
}
