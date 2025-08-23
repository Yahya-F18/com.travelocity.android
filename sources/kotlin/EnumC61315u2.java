package kotlin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lpw1/u2;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.u2 */
/* loaded from: classes18.dex */
public final class EnumC61315u2 {

    /* renamed from: d */
    public static final EnumC61315u2 f243844d = new EnumC61315u2("AVATAR_SCREEN", 0);

    /* renamed from: e */
    public static final EnumC61315u2 f243845e = new EnumC61315u2("CROPPER_SCREEN", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC61315u2[] f243846f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f243847g;

    static {
        EnumC61315u2[] enumC61315u2ArrM191476a = m191476a();
        f243846f = enumC61315u2ArrM191476a;
        f243847g = EnumEntriesKt.m123683a(enumC61315u2ArrM191476a);
    }

    public EnumC61315u2(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61315u2[] m191476a() {
        return new EnumC61315u2[]{f243844d, f243845e};
    }

    public static EnumC61315u2 valueOf(String str) {
        return (EnumC61315u2) Enum.valueOf(EnumC61315u2.class, str);
    }

    public static EnumC61315u2[] values() {
        return (EnumC61315u2[]) f243846f.clone();
    }
}
