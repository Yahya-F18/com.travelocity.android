package o82;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Buttons.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lo82/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o82.a */
/* loaded from: classes19.dex */
public final class EnumC57125a {

    /* renamed from: d */
    public static final EnumC57125a f226392d = new EnumC57125a("Skip", 0);

    /* renamed from: e */
    public static final EnumC57125a f226393e = new EnumC57125a("SendCode", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC57125a[] f226394f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f226395g;

    static {
        EnumC57125a[] enumC57125aArrM178049a = m178049a();
        f226394f = enumC57125aArrM178049a;
        f226395g = EnumEntriesKt.m123683a(enumC57125aArrM178049a);
    }

    public EnumC57125a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC57125a[] m178049a() {
        return new EnumC57125a[]{f226392d, f226393e};
    }

    public static EnumC57125a valueOf(String str) {
        return (EnumC57125a) Enum.valueOf(EnumC57125a.class, str);
    }

    public static EnumC57125a[] values() {
        return (EnumC57125a[]) f226394f.clone();
    }
}
