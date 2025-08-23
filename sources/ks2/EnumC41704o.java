package ks2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoadingShimmer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lks2/o;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ks2.o */
/* loaded from: classes2.dex */
public final class EnumC41704o {

    /* renamed from: d */
    public static final EnumC41704o f165735d = new EnumC41704o("MARQUEE", 0);

    /* renamed from: e */
    public static final EnumC41704o f165736e = new EnumC41704o("PG", 1);

    /* renamed from: f */
    public static final EnumC41704o f165737f = new EnumC41704o("CAROUSEL", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC41704o[] f165738g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f165739h;

    static {
        EnumC41704o[] enumC41704oArrM131447a = m131447a();
        f165738g = enumC41704oArrM131447a;
        f165739h = EnumEntriesKt.m123683a(enumC41704oArrM131447a);
    }

    public EnumC41704o(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC41704o[] m131447a() {
        return new EnumC41704o[]{f165735d, f165736e, f165737f};
    }

    public static EnumC41704o valueOf(String str) {
        return (EnumC41704o) Enum.valueOf(EnumC41704o.class, str);
    }

    public static EnumC41704o[] values() {
        return (EnumC41704o[]) f165738g.clone();
    }
}
