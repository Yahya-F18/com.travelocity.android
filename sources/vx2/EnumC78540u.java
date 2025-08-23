package vx2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lvx2/u;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.u */
/* loaded from: classes2.dex */
public final class EnumC78540u {

    /* renamed from: d */
    public static final EnumC78540u f321798d = new EnumC78540u("ACTIVE", 0);

    /* renamed from: e */
    public static final EnumC78540u f321799e = new EnumC78540u("CLOSED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC78540u[] f321800f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f321801g;

    static {
        EnumC78540u[] enumC78540uArrM246623a = m246623a();
        f321800f = enumC78540uArrM246623a;
        f321801g = EnumEntriesKt.m123683a(enumC78540uArrM246623a);
    }

    public EnumC78540u(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78540u[] m246623a() {
        return new EnumC78540u[]{f321798d, f321799e};
    }

    public static EnumC78540u valueOf(String str) {
        return (EnumC78540u) Enum.valueOf(EnumC78540u.class, str);
    }

    public static EnumC78540u[] values() {
        return (EnumC78540u[]) f321800f.clone();
    }
}
