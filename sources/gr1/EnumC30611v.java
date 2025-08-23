package gr1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProximityState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lgr1/v;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gr1.v */
/* loaded from: classes18.dex */
public final class EnumC30611v {

    /* renamed from: d */
    public static final EnumC30611v f114399d = new EnumC30611v("WALKING", 0);

    /* renamed from: e */
    public static final EnumC30611v f114400e = new EnumC30611v("DRIVING", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC30611v[] f114401f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f114402g;

    static {
        EnumC30611v[] enumC30611vArrM91413a = m91413a();
        f114401f = enumC30611vArrM91413a;
        f114402g = EnumEntriesKt.m123683a(enumC30611vArrM91413a);
    }

    public EnumC30611v(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30611v[] m91413a() {
        return new EnumC30611v[]{f114399d, f114400e};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC30611v> m91414b() {
        return f114402g;
    }

    public static EnumC30611v valueOf(String str) {
        return (EnumC30611v) Enum.valueOf(EnumC30611v.class, str);
    }

    public static EnumC30611v[] values() {
        return (EnumC30611v[]) f114401f.clone();
    }
}
