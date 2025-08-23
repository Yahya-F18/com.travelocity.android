package a12;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Shares.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"La12/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "eg-share-sheet_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a12.d */
/* loaded from: classes19.dex */
public final class EnumC0110d {

    /* renamed from: d */
    public static final EnumC0110d f523d = new EnumC0110d("COPY", 0);

    /* renamed from: e */
    public static final EnumC0110d f524e = new EnumC0110d("WHATSAPP", 1);

    /* renamed from: f */
    public static final EnumC0110d f525f = new EnumC0110d("FACEBOOK_MESSENGER", 2);

    /* renamed from: g */
    public static final EnumC0110d f526g = new EnumC0110d(MFADialogViewModel.EMAIL, 3);

    /* renamed from: h */
    public static final EnumC0110d f527h = new EnumC0110d("SMS", 4);

    /* renamed from: i */
    public static final EnumC0110d f528i = new EnumC0110d("MORE", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC0110d[] f529j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f530k;

    static {
        EnumC0110d[] enumC0110dArrM325a = m325a();
        f529j = enumC0110dArrM325a;
        f530k = EnumEntriesKt.m123683a(enumC0110dArrM325a);
    }

    public EnumC0110d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0110d[] m325a() {
        return new EnumC0110d[]{f523d, f524e, f525f, f526g, f527h, f528i};
    }

    public static EnumC0110d valueOf(String str) {
        return (EnumC0110d) Enum.valueOf(EnumC0110d.class, str);
    }

    public static EnumC0110d[] values() {
        return (EnumC0110d[]) f529j.clone();
    }
}
