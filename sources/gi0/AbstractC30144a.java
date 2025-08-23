package gi0;

import cf0.DeviceInfo;
import cf0.EnumC8118c;
import cf0.NetworkInfo;
import cf0.UserInfo;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ki0.SpanEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseSpanEventMapper.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lgi0/a;", "T", "Lgi0/c;", "Lki0/a;", "<init>", "()V", "Lcf0/g;", "userInfo", "Lki0/a$o;", "g", "(Lcf0/g;)Lki0/a$o;", "Lcf0/b;", "deviceInfo", "Lki0/a$e;", "b", "(Lcf0/b;)Lki0/a$e;", "Lcf0/d;", "networkInfo", "Lki0/a$h;", "d", "(Lcf0/d;)Lki0/a$h;", "Lki0/a$i;", "e", "(Lcf0/b;)Lki0/a$i;", "Lki0/a$k;", PhoneLaunchActivity.TAG, "(Lcf0/d;)Lki0/a$k;", "Lcf0/c;", "deviceType", "Lki0/a$n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcf0/c;)Lki0/a$n;", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gi0.a */
/* loaded from: classes17.dex */
public abstract class AbstractC30144a<T> implements InterfaceC30146c<T, SpanEvent> {

    /* compiled from: BaseSpanEventMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gi0.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f112612a;

        static {
            int[] iArr = new int[EnumC8118c.values().length];
            try {
                iArr[EnumC8118c.MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8118c.TABLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8118c.TV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC8118c.DESKTOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC8118c.GAMING_CONSOLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC8118c.BOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC8118c.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f112612a = iArr;
        }
    }

    @NotNull
    /* renamed from: b */
    public final SpanEvent.Device m89936b(@NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return new SpanEvent.Device(m89937c(deviceInfo.getDeviceType()), deviceInfo.getDeviceName(), deviceInfo.getDeviceModel(), deviceInfo.getDeviceBrand(), deviceInfo.getArchitecture());
    }

    /* renamed from: c */
    public final SpanEvent.n m89937c(EnumC8118c deviceType) {
        switch (a.f112612a[deviceType.ordinal()]) {
            case 1:
                return SpanEvent.n.MOBILE;
            case 2:
                return SpanEvent.n.TABLET;
            case 3:
                return SpanEvent.n.TV;
            case 4:
                return SpanEvent.n.DESKTOP;
            case 5:
                return SpanEvent.n.GAMING_CONSOLE;
            case 6:
                return SpanEvent.n.BOT;
            case 7:
                return SpanEvent.n.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: d */
    public final SpanEvent.Network m89938d(@NotNull NetworkInfo networkInfo) {
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        SpanEvent.SimCarrier simCarrierM89940f = m89940f(networkInfo);
        Long strength = networkInfo.getStrength();
        String string = strength != null ? strength.toString() : null;
        Long downKbps = networkInfo.getDownKbps();
        String string2 = downKbps != null ? downKbps.toString() : null;
        Long upKbps = networkInfo.getUpKbps();
        return new SpanEvent.Network(new SpanEvent.Client(simCarrierM89940f, string, string2, upKbps != null ? upKbps.toString() : null, networkInfo.getConnectivity().toString()));
    }

    @NotNull
    /* renamed from: e */
    public final SpanEvent.Os m89939e(@NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return new SpanEvent.Os(deviceInfo.getOsName(), deviceInfo.getOsVersion(), null, deviceInfo.getOsMajorVersion(), 4, null);
    }

    /* renamed from: f */
    public final SpanEvent.SimCarrier m89940f(NetworkInfo networkInfo) {
        if (networkInfo.getCarrierId() == null && networkInfo.getCarrierName() == null) {
            return null;
        }
        Long carrierId = networkInfo.getCarrierId();
        return new SpanEvent.SimCarrier(carrierId != null ? carrierId.toString() : null, networkInfo.getCarrierName());
    }

    @NotNull
    /* renamed from: g */
    public final SpanEvent.Usr m89941g(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        return new SpanEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), C41077t.m123589B(userInfo.m33384d()));
    }
}
