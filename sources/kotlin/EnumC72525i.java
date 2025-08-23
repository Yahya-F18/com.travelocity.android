package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Font.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Ltf3/i;", "", "", "style", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "egds-tokens-android-travelocity_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tf3.i */
/* loaded from: classes6.dex */
public final class EnumC72525i {

    /* renamed from: e */
    public static final EnumC72525i f292902e = new EnumC72525i("NORMAL", 0, 0);

    /* renamed from: f */
    public static final EnumC72525i f292903f = new EnumC72525i("BOLD", 1, 1);

    /* renamed from: g */
    public static final EnumC72525i f292904g = new EnumC72525i("ITALIC", 2, 2);

    /* renamed from: h */
    public static final EnumC72525i f292905h = new EnumC72525i("BLACK", 3, 8);

    /* renamed from: i */
    public static final EnumC72525i f292906i = new EnumC72525i("LIGHT", 4, 32);

    /* renamed from: j */
    public static final EnumC72525i f292907j = new EnumC72525i("MEDIUM", 5, 64);

    /* renamed from: k */
    public static final EnumC72525i f292908k = new EnumC72525i("THIN", 6, 128);

    /* renamed from: l */
    public static final /* synthetic */ EnumC72525i[] f292909l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f292910m;

    /* renamed from: d, reason: from kotlin metadata */
    public final int style;

    static {
        EnumC72525i[] enumC72525iArrM228547a = m228547a();
        f292909l = enumC72525iArrM228547a;
        f292910m = EnumEntriesKt.m123683a(enumC72525iArrM228547a);
    }

    public EnumC72525i(String str, int i14, int i15) {
        this.style = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72525i[] m228547a() {
        return new EnumC72525i[]{f292902e, f292903f, f292904g, f292905h, f292906i, f292907j, f292908k};
    }

    public static EnumC72525i valueOf(String str) {
        return (EnumC72525i) Enum.valueOf(EnumC72525i.class, str);
    }

    public static EnumC72525i[] values() {
        return (EnumC72525i[]) f292909l.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getStyle() {
        return this.style;
    }
}
