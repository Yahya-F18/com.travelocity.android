package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WriteMode.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\f\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Ltw3/u0;", "", "", "begin", "end", "<init>", "(Ljava/lang/String;ICC)V", "d", "C", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.u0 */
/* loaded from: classes11.dex */
public final class EnumC74360u0 {

    /* renamed from: f */
    public static final EnumC74360u0 f300357f = new EnumC74360u0("OBJ", 0, '{', '}');

    /* renamed from: g */
    public static final EnumC74360u0 f300358g = new EnumC74360u0("LIST", 1, '[', ']');

    /* renamed from: h */
    public static final EnumC74360u0 f300359h = new EnumC74360u0("MAP", 2, '{', '}');

    /* renamed from: i */
    public static final EnumC74360u0 f300360i = new EnumC74360u0("POLY_OBJ", 3, '[', ']');

    /* renamed from: j */
    public static final /* synthetic */ EnumC74360u0[] f300361j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f300362k;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public final char begin;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final char end;

    static {
        EnumC74360u0[] enumC74360u0ArrM234307a = m234307a();
        f300361j = enumC74360u0ArrM234307a;
        f300362k = EnumEntriesKt.m123683a(enumC74360u0ArrM234307a);
    }

    public EnumC74360u0(String str, int i14, char c14, char c15) {
        this.begin = c14;
        this.end = c15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74360u0[] m234307a() {
        return new EnumC74360u0[]{f300357f, f300358g, f300359h, f300360i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC74360u0> m234308b() {
        return f300362k;
    }

    public static EnumC74360u0 valueOf(String str) {
        return (EnumC74360u0) Enum.valueOf(EnumC74360u0.class, str);
    }

    public static EnumC74360u0[] values() {
        return (EnumC74360u0[]) f300361j.clone();
    }
}
