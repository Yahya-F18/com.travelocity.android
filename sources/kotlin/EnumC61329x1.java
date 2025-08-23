package kotlin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ErrorBanner.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lpw1/x1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.x1 */
/* loaded from: classes18.dex */
public final class EnumC61329x1 {

    /* renamed from: d */
    public static final EnumC61329x1 f243884d = new EnumC61329x1("PERMISSION_DENIED_CAMERA", 0);

    /* renamed from: e */
    public static final EnumC61329x1 f243885e = new EnumC61329x1("PERMISSION_DENIED_GALLERY", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC61329x1[] f243886f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f243887g;

    static {
        EnumC61329x1[] enumC61329x1ArrM191513a = m191513a();
        f243886f = enumC61329x1ArrM191513a;
        f243887g = EnumEntriesKt.m123683a(enumC61329x1ArrM191513a);
    }

    public EnumC61329x1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61329x1[] m191513a() {
        return new EnumC61329x1[]{f243884d, f243885e};
    }

    public static EnumC61329x1 valueOf(String str) {
        return (EnumC61329x1) Enum.valueOf(EnumC61329x1.class, str);
    }

    public static EnumC61329x1[] values() {
        return (EnumC61329x1[]) f243886f.clone();
    }
}
