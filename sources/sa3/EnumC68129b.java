package sa3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSFlexBox.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lsa3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sa3.b */
/* loaded from: classes7.dex */
public final class EnumC68129b {

    /* renamed from: d */
    public static final EnumC68129b f272511d = new EnumC68129b("Center", 0);

    /* renamed from: e */
    public static final EnumC68129b f272512e = new EnumC68129b("Start", 1);

    /* renamed from: f */
    public static final EnumC68129b f272513f = new EnumC68129b("End", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC68129b[] f272514g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f272515h;

    static {
        EnumC68129b[] enumC68129bArrM213827a = m213827a();
        f272514g = enumC68129bArrM213827a;
        f272515h = EnumEntriesKt.m123683a(enumC68129bArrM213827a);
    }

    public EnumC68129b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68129b[] m213827a() {
        return new EnumC68129b[]{f272511d, f272512e, f272513f};
    }

    public static EnumC68129b valueOf(String str) {
        return (EnumC68129b) Enum.valueOf(EnumC68129b.class, str);
    }

    public static EnumC68129b[] values() {
        return (EnumC68129b[]) f272514g.clone();
    }
}
