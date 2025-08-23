package xj0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TemplateDataProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lxj0/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xj0.a */
/* loaded from: classes17.dex */
public final class EnumC83038a {

    /* renamed from: d */
    public static final EnumC83038a f342674d = new EnumC83038a("CacheFirst", 0);

    /* renamed from: e */
    public static final EnumC83038a f342675e = new EnumC83038a("NetworkOnly", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC83038a[] f342676f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f342677g;

    static {
        EnumC83038a[] enumC83038aArrM262174a = m262174a();
        f342676f = enumC83038aArrM262174a;
        f342677g = EnumEntriesKt.m123683a(enumC83038aArrM262174a);
    }

    public EnumC83038a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC83038a[] m262174a() {
        return new EnumC83038a[]{f342674d, f342675e};
    }

    public static EnumC83038a valueOf(String str) {
        return (EnumC83038a) Enum.valueOf(EnumC83038a.class, str);
    }

    public static EnumC83038a[] values() {
        return (EnumC83038a[]) f342676f.clone();
    }
}
