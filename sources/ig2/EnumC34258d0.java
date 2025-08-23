package ig2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingPropertyUnitCategorization.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lig2/d0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.d0 */
/* loaded from: classes19.dex */
public final class EnumC34258d0 {

    /* renamed from: d */
    public static final EnumC34258d0 f130226d = new EnumC34258d0("DISPLAY_DETAIL_FIRST", 0);

    /* renamed from: e */
    public static final EnumC34258d0 f130227e = new EnumC34258d0("DISPLAY_ROOM", 1);

    /* renamed from: f */
    public static final EnumC34258d0 f130228f = new EnumC34258d0("SHOW_ADD_ONS", 2);

    /* renamed from: g */
    public static final EnumC34258d0 f130229g = new EnumC34258d0("HIDDEN", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC34258d0[] f130230h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f130231i;

    static {
        EnumC34258d0[] enumC34258d0ArrM101993a = m101993a();
        f130230h = enumC34258d0ArrM101993a;
        f130231i = EnumEntriesKt.m123683a(enumC34258d0ArrM101993a);
    }

    public EnumC34258d0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC34258d0[] m101993a() {
        return new EnumC34258d0[]{f130226d, f130227e, f130228f, f130229g};
    }

    public static EnumC34258d0 valueOf(String str) {
        return (EnumC34258d0) Enum.valueOf(EnumC34258d0.class, str);
    }

    public static EnumC34258d0[] values() {
        return (EnumC34258d0[]) f130230h.clone();
    }
}
