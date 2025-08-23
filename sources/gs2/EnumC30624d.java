package gs2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SponsoredContentSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lgs2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gs2.d */
/* loaded from: classes2.dex */
public final class EnumC30624d {

    /* renamed from: d */
    public static final EnumC30624d f114461d = new EnumC30624d("Pause", 0);

    /* renamed from: e */
    public static final EnumC30624d f114462e = new EnumC30624d("Resume", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC30624d[] f114463f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f114464g;

    static {
        EnumC30624d[] enumC30624dArrM91461a = m91461a();
        f114463f = enumC30624dArrM91461a;
        f114464g = EnumEntriesKt.m123683a(enumC30624dArrM91461a);
    }

    public EnumC30624d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30624d[] m91461a() {
        return new EnumC30624d[]{f114461d, f114462e};
    }

    public static EnumC30624d valueOf(String str) {
        return (EnumC30624d) Enum.valueOf(EnumC30624d.class, str);
    }

    public static EnumC30624d[] values() {
        return (EnumC30624d[]) f114463f.clone();
    }
}
