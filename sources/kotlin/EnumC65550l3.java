package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AffiliateUploadVideoBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lrj1/l3;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rj1.l3 */
/* loaded from: classes18.dex */
public final class EnumC65550l3 {

    /* renamed from: d */
    public static final EnumC65550l3 f262635d = new EnumC65550l3("HOME_SCREEN", 0);

    /* renamed from: e */
    public static final EnumC65550l3 f262636e = new EnumC65550l3("UPLOAD_SCREEN", 1);

    /* renamed from: f */
    public static final EnumC65550l3 f262637f = new EnumC65550l3("UPLOADING_SCREEN", 2);

    /* renamed from: g */
    public static final EnumC65550l3 f262638g = new EnumC65550l3("SUCCESS_SCREEN", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC65550l3[] f262639h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f262640i;

    static {
        EnumC65550l3[] enumC65550l3ArrM205072a = m205072a();
        f262639h = enumC65550l3ArrM205072a;
        f262640i = EnumEntriesKt.m123683a(enumC65550l3ArrM205072a);
    }

    public EnumC65550l3(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65550l3[] m205072a() {
        return new EnumC65550l3[]{f262635d, f262636e, f262637f, f262638g};
    }

    public static EnumC65550l3 valueOf(String str) {
        return (EnumC65550l3) Enum.valueOf(EnumC65550l3.class, str);
    }

    public static EnumC65550l3[] values() {
        return (EnumC65550l3[]) f262639h.clone();
    }
}
