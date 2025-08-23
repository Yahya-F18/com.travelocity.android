package ct2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelContentTextRichText.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lct2/d;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ct2.d */
/* loaded from: classes2.dex */
public final class EnumC20634d {

    /* renamed from: e */
    public static final EnumC20634d f71200e = new EnumC20634d("H1", 0, "h1");

    /* renamed from: f */
    public static final EnumC20634d f71201f = new EnumC20634d("H2", 1, "h2");

    /* renamed from: g */
    public static final EnumC20634d f71202g = new EnumC20634d("H3", 2, "h3");

    /* renamed from: h */
    public static final EnumC20634d f71203h = new EnumC20634d("H4", 3, "h4");

    /* renamed from: i */
    public static final EnumC20634d f71204i = new EnumC20634d("H5", 4, "h5");

    /* renamed from: j */
    public static final EnumC20634d f71205j = new EnumC20634d("H6", 5, "h6");

    /* renamed from: k */
    public static final /* synthetic */ EnumC20634d[] f71206k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f71207l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String type;

    static {
        EnumC20634d[] enumC20634dArrM60502a = m60502a();
        f71206k = enumC20634dArrM60502a;
        f71207l = EnumEntriesKt.m123683a(enumC20634dArrM60502a);
    }

    public EnumC20634d(String str, int i14, String str2) {
        this.type = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC20634d[] m60502a() {
        return new EnumC20634d[]{f71200e, f71201f, f71202g, f71203h, f71204i, f71205j};
    }

    public static EnumC20634d valueOf(String str) {
        return (EnumC20634d) Enum.valueOf(EnumC20634d.class, str);
    }

    public static EnumC20634d[] values() {
        return (EnumC20634d[]) f71206k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }
}
