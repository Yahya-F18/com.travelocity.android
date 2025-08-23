package ko2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LayoutType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lko2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko2.d */
/* loaded from: classes2.dex */
public final class EnumC41023d {

    /* renamed from: d */
    public static final EnumC41023d f159815d = new EnumC41023d("PORTRAIT_PHONE", 0);

    /* renamed from: e */
    public static final EnumC41023d f159816e = new EnumC41023d("PORTRAIT_TABLET", 1);

    /* renamed from: f */
    public static final EnumC41023d f159817f = new EnumC41023d("LANDSCAPE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC41023d[] f159818g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f159819h;

    static {
        EnumC41023d[] enumC41023dArrM122891a = m122891a();
        f159818g = enumC41023dArrM122891a;
        f159819h = EnumEntriesKt.m123683a(enumC41023dArrM122891a);
    }

    public EnumC41023d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC41023d[] m122891a() {
        return new EnumC41023d[]{f159815d, f159816e, f159817f};
    }

    public static EnumC41023d valueOf(String str) {
        return (EnumC41023d) Enum.valueOf(EnumC41023d.class, str);
    }

    public static EnumC41023d[] values() {
        return (EnumC41023d[]) f159818g.clone();
    }
}
