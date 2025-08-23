package sc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MosaicImageData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lsc2/m;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sc2.m */
/* loaded from: classes19.dex */
public final class EnumC68229m {

    /* renamed from: d */
    public static final EnumC68229m f273032d = new EnumC68229m("IMAGE", 0);

    /* renamed from: e */
    public static final EnumC68229m f273033e = new EnumC68229m("SPACER", 1);

    /* renamed from: f */
    public static final EnumC68229m f273034f = new EnumC68229m("LOADING", 2);

    /* renamed from: g */
    public static final EnumC68229m f273035g = new EnumC68229m("VIDEO", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC68229m[] f273036h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f273037i;

    static {
        EnumC68229m[] enumC68229mArrM214121a = m214121a();
        f273036h = enumC68229mArrM214121a;
        f273037i = EnumEntriesKt.m123683a(enumC68229mArrM214121a);
    }

    public EnumC68229m(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68229m[] m214121a() {
        return new EnumC68229m[]{f273032d, f273033e, f273034f, f273035g};
    }

    public static EnumC68229m valueOf(String str) {
        return (EnumC68229m) Enum.valueOf(EnumC68229m.class, str);
    }

    public static EnumC68229m[] values() {
        return (EnumC68229m[]) f273036h.clone();
    }
}
