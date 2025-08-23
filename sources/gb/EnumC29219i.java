package gb;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WsProtocol.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lgb/i;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gb.i */
/* loaded from: classes12.dex */
public final class EnumC29219i {

    /* renamed from: d */
    public static final EnumC29219i f108515d = new EnumC29219i("Text", 0);

    /* renamed from: e */
    public static final EnumC29219i f108516e = new EnumC29219i("Binary", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC29219i[] f108517f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f108518g;

    static {
        EnumC29219i[] enumC29219iArrM86947a = m86947a();
        f108517f = enumC29219iArrM86947a;
        f108518g = EnumEntriesKt.m123683a(enumC29219iArrM86947a);
    }

    public EnumC29219i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29219i[] m86947a() {
        return new EnumC29219i[]{f108515d, f108516e};
    }

    public static EnumC29219i valueOf(String str) {
        return (EnumC29219i) Enum.valueOf(EnumC29219i.class, str);
    }

    public static EnumC29219i[] values() {
        return (EnumC29219i[]) f108517f.clone();
    }
}
