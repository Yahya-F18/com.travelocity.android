package na;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Http.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lna/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: na.h */
/* loaded from: classes12.dex */
public final class EnumC53886h {

    /* renamed from: d */
    public static final EnumC53886h f215976d = new EnumC53886h("Get", 0);

    /* renamed from: e */
    public static final EnumC53886h f215977e = new EnumC53886h("Post", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC53886h[] f215978f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f215979g;

    static {
        EnumC53886h[] enumC53886hArrM168842a = m168842a();
        f215978f = enumC53886hArrM168842a;
        f215979g = EnumEntriesKt.m123683a(enumC53886hArrM168842a);
    }

    public EnumC53886h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53886h[] m168842a() {
        return new EnumC53886h[]{f215976d, f215977e};
    }

    public static EnumC53886h valueOf(String str) {
        return (EnumC53886h) Enum.valueOf(EnumC53886h.class, str);
    }

    public static EnumC53886h[] values() {
        return (EnumC53886h[]) f215978f.clone();
    }
}
