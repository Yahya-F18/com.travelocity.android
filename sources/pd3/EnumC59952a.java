package pd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSVideoAspectRatio.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lpd3/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "", "b", "()F", "d", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: pd3.a */
/* loaded from: classes7.dex */
public final class EnumC59952a {

    /* renamed from: e */
    public static final EnumC59952a f238312e = new EnumC59952a("RATIO21x9", 0, "21:9");

    /* renamed from: f */
    public static final EnumC59952a f238313f = new EnumC59952a("RATIO16x9", 1, "16:9");

    /* renamed from: g */
    public static final EnumC59952a f238314g = new EnumC59952a("RATIO3x2", 2, "3:2");

    /* renamed from: h */
    public static final EnumC59952a f238315h = new EnumC59952a("RATIO4x3", 3, "4:3");

    /* renamed from: i */
    public static final EnumC59952a f238316i = new EnumC59952a("RATIO1x1", 4, "1:1");

    /* renamed from: j */
    public static final EnumC59952a f238317j = new EnumC59952a("RATIO3x4", 5, "3:4");

    /* renamed from: k */
    public static final /* synthetic */ EnumC59952a[] f238318k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f238319l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC59952a[] enumC59952aArrM187325a = m187325a();
        f238318k = enumC59952aArrM187325a;
        f238319l = EnumEntriesKt.m123683a(enumC59952aArrM187325a);
    }

    public EnumC59952a(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59952a[] m187325a() {
        return new EnumC59952a[]{f238312e, f238313f, f238314g, f238315h, f238316i, f238317j};
    }

    public static EnumC59952a valueOf(String str) {
        return (EnumC59952a) Enum.valueOf(EnumC59952a.class, str);
    }

    public static EnumC59952a[] values() {
        return (EnumC59952a[]) f238318k.clone();
    }

    /* renamed from: b */
    public final float m187326b() {
        List listSplit$default = StringsKt.split$default(this.value, new String[]{":"}, false, 0, 6, null);
        return Float.parseFloat((String) listSplit$default.get(0)) / Float.parseFloat((String) listSplit$default.get(1));
    }
}
