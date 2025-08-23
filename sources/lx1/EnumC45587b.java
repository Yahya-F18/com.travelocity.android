package lx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeaheadIcons.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Llx1/b;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "d", "I", "i", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lx1.b */
/* loaded from: classes18.dex */
public final class EnumC45587b {

    /* renamed from: e */
    public static final EnumC45587b f183071e = new EnumC45587b("HOTEL", 0, C18515R.drawable.icon__lob_hotels);

    /* renamed from: f */
    public static final EnumC45587b f183072f = new EnumC45587b("CITY", 1, C18515R.drawable.icon__place);

    /* renamed from: g */
    public static final EnumC45587b f183073g = new EnumC45587b("MULTICITY", 2, C18515R.drawable.icon__place);

    /* renamed from: h */
    public static final EnumC45587b f183074h = new EnumC45587b("NEIGHBORHOOD", 3, C18515R.drawable.icon__place);

    /* renamed from: i */
    public static final EnumC45587b f183075i = new EnumC45587b("MULTIREGION", 4, C18515R.drawable.icon__place);

    /* renamed from: j */
    public static final EnumC45587b f183076j = new EnumC45587b("POI", 5, C18515R.drawable.icon__place);

    /* renamed from: k */
    public static final EnumC45587b f183077k = new EnumC45587b("AIRPORT", 6, C18515R.drawable.icon__lob_flights);

    /* renamed from: l */
    public static final EnumC45587b f183078l = new EnumC45587b("TRAINSTATION", 7, C18515R.drawable.icon__train);

    /* renamed from: m */
    public static final EnumC45587b f183079m = new EnumC45587b("METROCODE", 8, C18515R.drawable.icon__train);

    /* renamed from: n */
    public static final EnumC45587b f183080n = new EnumC45587b("CRUISE", 9, C18515R.drawable.icon__lob_cruise);

    /* renamed from: o */
    public static final /* synthetic */ EnumC45587b[] f183081o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f183082p;

    /* renamed from: d, reason: from kotlin metadata */
    public final int id;

    static {
        EnumC45587b[] enumC45587bArrM143549a = m143549a();
        f183081o = enumC45587bArrM143549a;
        f183082p = EnumEntriesKt.m123683a(enumC45587bArrM143549a);
    }

    public EnumC45587b(String str, int i14, int i15) {
        this.id = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45587b[] m143549a() {
        return new EnumC45587b[]{f183071e, f183072f, f183073g, f183074h, f183075i, f183076j, f183077k, f183078l, f183079m, f183080n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC45587b> m143550b() {
        return f183082p;
    }

    public static EnumC45587b valueOf(String str) {
        return (EnumC45587b) Enum.valueOf(EnumC45587b.class, str);
    }

    public static EnumC45587b[] values() {
        return (EnumC45587b[]) f183081o.clone();
    }

    /* renamed from: i, reason: from getter */
    public final int getId() {
        return this.id;
    }
}
