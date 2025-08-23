package kotlin.reflect;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: KVisibility.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lkotlin/reflect/KVisibility;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class KVisibility {

    /* renamed from: d */
    public static final KVisibility f160439d = new KVisibility("PUBLIC", 0);

    /* renamed from: e */
    public static final KVisibility f160440e = new KVisibility("PROTECTED", 1);

    /* renamed from: f */
    public static final KVisibility f160441f = new KVisibility("INTERNAL", 2);

    /* renamed from: g */
    public static final KVisibility f160442g = new KVisibility("PRIVATE", 3);

    /* renamed from: h */
    public static final /* synthetic */ KVisibility[] f160443h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f160444i;

    static {
        KVisibility[] kVisibilityArrM124004a = m124004a();
        f160443h = kVisibilityArrM124004a;
        f160444i = EnumEntriesKt.m123683a(kVisibilityArrM124004a);
    }

    public KVisibility(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ KVisibility[] m124004a() {
        return new KVisibility[]{f160439d, f160440e, f160441f, f160442g};
    }

    public static KVisibility valueOf(String str) {
        return (KVisibility) Enum.valueOf(KVisibility.class, str);
    }

    public static KVisibility[] values() {
        return (KVisibility[]) f160443h.clone();
    }
}
