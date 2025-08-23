package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeaheadIcons.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lfp2/n2;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "d", "I", "i", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.n2 */
/* loaded from: classes2.dex */
public final class EnumC27775n2 {

    /* renamed from: e */
    public static final EnumC27775n2 f102704e = new EnumC27775n2("HOTEL", 0, C18515R.drawable.icon__lob_hotels);

    /* renamed from: f */
    public static final EnumC27775n2 f102705f = new EnumC27775n2("CITY", 1, C18515R.drawable.icon__place);

    /* renamed from: g */
    public static final EnumC27775n2 f102706g = new EnumC27775n2("MULTICITY", 2, C18515R.drawable.icon__place);

    /* renamed from: h */
    public static final EnumC27775n2 f102707h = new EnumC27775n2("NEIGHBORHOOD", 3, C18515R.drawable.icon__place);

    /* renamed from: i */
    public static final EnumC27775n2 f102708i = new EnumC27775n2("MULTIREGION", 4, C18515R.drawable.icon__place);

    /* renamed from: j */
    public static final EnumC27775n2 f102709j = new EnumC27775n2("POI", 5, C18515R.drawable.icon__place);

    /* renamed from: k */
    public static final EnumC27775n2 f102710k = new EnumC27775n2("AIRPORT", 6, C18515R.drawable.icon__lob_flights);

    /* renamed from: l */
    public static final EnumC27775n2 f102711l = new EnumC27775n2("TRAINSTATION", 7, C18515R.drawable.icon__train);

    /* renamed from: m */
    public static final EnumC27775n2 f102712m = new EnumC27775n2("METROCODE", 8, C18515R.drawable.icon__train);

    /* renamed from: n */
    public static final EnumC27775n2 f102713n = new EnumC27775n2("CRUISE", 9, C18515R.drawable.icon__lob_cruise);

    /* renamed from: o */
    public static final /* synthetic */ EnumC27775n2[] f102714o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f102715p;

    /* renamed from: d, reason: from kotlin metadata */
    public final int id;

    static {
        EnumC27775n2[] enumC27775n2ArrM82746a = m82746a();
        f102714o = enumC27775n2ArrM82746a;
        f102715p = EnumEntriesKt.m123683a(enumC27775n2ArrM82746a);
    }

    public EnumC27775n2(String str, int i14, int i15) {
        this.id = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27775n2[] m82746a() {
        return new EnumC27775n2[]{f102704e, f102705f, f102706g, f102707h, f102708i, f102709j, f102710k, f102711l, f102712m, f102713n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC27775n2> m82747b() {
        return f102715p;
    }

    public static EnumC27775n2 valueOf(String str) {
        return (EnumC27775n2) Enum.valueOf(EnumC27775n2.class, str);
    }

    public static EnumC27775n2[] values() {
        return (EnumC27775n2[]) f102714o.clone();
    }

    /* renamed from: i, reason: from getter */
    public final int getId() {
        return this.id;
    }
}
