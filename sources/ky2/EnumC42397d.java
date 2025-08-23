package ky2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatBubble.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lky2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ky2.d */
/* loaded from: classes2.dex */
public final class EnumC42397d {

    /* renamed from: d */
    public static final EnumC42397d f168169d = new EnumC42397d("INCOMING", 0);

    /* renamed from: e */
    public static final EnumC42397d f168170e = new EnumC42397d("OUTGOING", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC42397d[] f168171f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f168172g;

    static {
        EnumC42397d[] enumC42397dArrM133537a = m133537a();
        f168171f = enumC42397dArrM133537a;
        f168172g = EnumEntriesKt.m123683a(enumC42397dArrM133537a);
    }

    public EnumC42397d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42397d[] m133537a() {
        return new EnumC42397d[]{f168169d, f168170e};
    }

    public static EnumC42397d valueOf(String str) {
        return (EnumC42397d) Enum.valueOf(EnumC42397d.class, str);
    }

    public static EnumC42397d[] values() {
        return (EnumC42397d[]) f168171f.clone();
    }
}
