package p396l2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.SourceDebugExtension;
import p437n2.C53612b;

/* compiled from: TextUnit.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\"\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a*\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u001e\u0010\u001a\u001a\u00020\u0016*\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018\"\u001e\u0010\u001f\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c\"\u001e\u0010\u001f\u001a\u00020\u0004*\u00020 8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010#\u001a\u0004\b!\u0010\"\"\u001e\u0010\u001f\u001a\u00020\u0004*\u00020$8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010'\u001a\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m122960d2 = {"", "value", "Ll2/x;", "type", "Ll2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FJ)J", "", "unitType", Defaults.ABLY_VERSION_PARAM, "i", "(JF)J", "", "b", "(J)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JJ)V", "start", "stop", "fraction", "h", "(JJF)J", "", "g", "(J)Z", "isUnspecified--R2X_6o$annotations", "isUnspecified", "e", "(F)J", "getSp$annotations", "(F)V", "sp", "", "d", "(D)J", "(D)V", "", PhoneLaunchActivity.TAG, "(I)J", "(I)V", "ui-unit_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l2.w */
/* loaded from: classes.dex */
public final class C42774w {
    /* renamed from: a */
    public static final long m134871a(float f14, long j14) {
        return m134879i(j14, f14);
    }

    @PublishedApi
    /* renamed from: b */
    public static final void m134872b(long j14) {
        if (m134877g(j14)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    @PublishedApi
    /* renamed from: c */
    public static final void m134873c(long j14, long j15) {
        if (m134877g(j14) || m134877g(j15)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (C42775x.m134886g(C42773v.m134865g(j14), C42773v.m134865g(j15))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) C42775x.m134888i(C42773v.m134865g(j14))) + " and " + ((Object) C42775x.m134888i(C42773v.m134865g(j15)))).toString());
    }

    /* renamed from: d */
    public static final long m134874d(double d14) {
        return m134879i(4294967296L, (float) d14);
    }

    /* renamed from: e */
    public static final long m134875e(float f14) {
        return m134879i(4294967296L, f14);
    }

    /* renamed from: f */
    public static final long m134876f(int i14) {
        return m134879i(4294967296L, i14);
    }

    /* renamed from: g */
    public static final boolean m134877g(long j14) {
        return C42773v.m134864f(j14) == 0;
    }

    /* renamed from: h */
    public static final long m134878h(long j14, long j15, float f14) {
        m134873c(j14, j15);
        return m134879i(C42773v.m134864f(j14), C53612b.m168073b(C42773v.m134866h(j14), C42773v.m134866h(j15), f14));
    }

    @PublishedApi
    /* renamed from: i */
    public static final long m134879i(long j14, float f14) {
        return C42773v.m134861c(j14 | (Float.floatToIntBits(f14) & 4294967295L));
    }
}
