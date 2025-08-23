package gz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WishlistComponents.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lgz1/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gz1.b */
/* loaded from: classes18.dex */
public final class EnumC31115b {

    /* renamed from: d */
    public static final EnumC31115b f116550d = new EnumC31115b("PHONE", 0);

    /* renamed from: e */
    public static final EnumC31115b f116551e = new EnumC31115b("TABLET", 1);

    /* renamed from: f */
    public static final EnumC31115b f116552f = new EnumC31115b("SMALL_PHONE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC31115b[] f116553g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f116554h;

    static {
        EnumC31115b[] enumC31115bArrM92782a = m92782a();
        f116553g = enumC31115bArrM92782a;
        f116554h = EnumEntriesKt.m123683a(enumC31115bArrM92782a);
    }

    public EnumC31115b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31115b[] m92782a() {
        return new EnumC31115b[]{f116550d, f116551e, f116552f};
    }

    public static EnumC31115b valueOf(String str) {
        return (EnumC31115b) Enum.valueOf(EnumC31115b.class, str);
    }

    public static EnumC31115b[] values() {
        return (EnumC31115b[]) f116553g.clone();
    }
}
