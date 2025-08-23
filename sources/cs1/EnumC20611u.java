package cs1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InboxTabType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcs1/u;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cs1.u */
/* loaded from: classes18.dex */
public final class EnumC20611u {

    /* renamed from: d */
    public static final EnumC20611u f71112d = new EnumC20611u("Notifications", 0);

    /* renamed from: e */
    public static final EnumC20611u f71113e = new EnumC20611u("Messages", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC20611u[] f71114f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f71115g;

    static {
        EnumC20611u[] enumC20611uArrM60433a = m60433a();
        f71114f = enumC20611uArrM60433a;
        f71115g = EnumEntriesKt.m123683a(enumC20611uArrM60433a);
    }

    public EnumC20611u(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC20611u[] m60433a() {
        return new EnumC20611u[]{f71112d, f71113e};
    }

    public static EnumC20611u valueOf(String str) {
        return (EnumC20611u) Enum.valueOf(EnumC20611u.class, str);
    }

    public static EnumC20611u[] values() {
        return (EnumC20611u[]) f71114f.clone();
    }
}
