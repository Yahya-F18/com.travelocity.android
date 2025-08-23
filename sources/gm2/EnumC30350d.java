package gm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lgm2/d;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.d */
/* loaded from: classes2.dex */
public final class EnumC30350d {

    /* renamed from: e */
    public static final EnumC30350d f113549e = new EnumC30350d("GUEST_PHOTOS_ID", 0, "Guest photos");

    /* renamed from: f */
    public static final EnumC30350d f113550f = new EnumC30350d("ALL_PHOTOS_ID", 1, OTCCPAGeolocationConstants.ALL);

    /* renamed from: g */
    public static final /* synthetic */ EnumC30350d[] f113551g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f113552h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC30350d[] enumC30350dArrM90678a = m90678a();
        f113551g = enumC30350dArrM90678a;
        f113552h = EnumEntriesKt.m123683a(enumC30350dArrM90678a);
    }

    public EnumC30350d(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30350d[] m90678a() {
        return new EnumC30350d[]{f113549e, f113550f};
    }

    public static EnumC30350d valueOf(String str) {
        return (EnumC30350d) Enum.valueOf(EnumC30350d.class, str);
    }

    public static EnumC30350d[] values() {
        return (EnumC30350d[]) f113551g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
