package kotlin.reflect;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: KVariance.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/reflect/KVariance;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class KVariance {

    /* renamed from: d */
    public static final KVariance f160434d = new KVariance("INVARIANT", 0);

    /* renamed from: e */
    public static final KVariance f160435e = new KVariance("IN", 1);

    /* renamed from: f */
    public static final KVariance f160436f = new KVariance("OUT", 2);

    /* renamed from: g */
    public static final /* synthetic */ KVariance[] f160437g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f160438h;

    static {
        KVariance[] kVarianceArrM124003a = m124003a();
        f160437g = kVarianceArrM124003a;
        f160438h = EnumEntriesKt.m123683a(kVarianceArrM124003a);
    }

    public KVariance(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ KVariance[] m124003a() {
        return new KVariance[]{f160434d, f160435e, f160436f};
    }

    public static KVariance valueOf(String str) {
        return (KVariance) Enum.valueOf(KVariance.class, str);
    }

    public static KVariance[] values() {
        return (KVariance[]) f160437g.clone();
    }
}
