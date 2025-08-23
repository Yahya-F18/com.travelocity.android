package kotlin.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Regex.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lkotlin/text/RegexOption;", "", "Lkotlin/text/b;", "", "value", "mask", "<init>", "(Ljava/lang/String;III)V", "d", "I", "getValue", "()I", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class RegexOption implements InterfaceC41396b {

    /* renamed from: f */
    public static final RegexOption f164490f = new RegexOption("IGNORE_CASE", 0, 2, 0, 2, null);

    /* renamed from: g */
    public static final RegexOption f164491g = new RegexOption("MULTILINE", 1, 8, 0, 2, null);

    /* renamed from: h */
    public static final RegexOption f164492h = new RegexOption("LITERAL", 2, 16, 0, 2, null);

    /* renamed from: i */
    public static final RegexOption f164493i = new RegexOption("UNIX_LINES", 3, 1, 0, 2, null);

    /* renamed from: j */
    public static final RegexOption f164494j = new RegexOption("COMMENTS", 4, 4, 0, 2, null);

    /* renamed from: k */
    public static final RegexOption f164495k = new RegexOption("DOT_MATCHES_ALL", 5, 32, 0, 2, null);

    /* renamed from: l */
    public static final RegexOption f164496l = new RegexOption("CANON_EQ", 6, 128, 0, 2, null);

    /* renamed from: m */
    public static final /* synthetic */ RegexOption[] f164497m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f164498n;

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    /* renamed from: e, reason: from kotlin metadata */
    public final int mask;

    static {
        RegexOption[] regexOptionArrM130271b = m130271b();
        f164497m = regexOptionArrM130271b;
        f164498n = EnumEntriesKt.m123683a(regexOptionArrM130271b);
    }

    public RegexOption(String str, int i14, int i15, int i16) {
        this.value = i15;
        this.mask = i16;
    }

    /* renamed from: b */
    public static final /* synthetic */ RegexOption[] m130271b() {
        return new RegexOption[]{f164490f, f164491g, f164492h, f164493i, f164494j, f164495k, f164496l};
    }

    public static RegexOption valueOf(String str) {
        return (RegexOption) Enum.valueOf(RegexOption.class, str);
    }

    public static RegexOption[] values() {
        return (RegexOption[]) f164497m.clone();
    }

    @Override // kotlin.text.InterfaceC41396b
    /* renamed from: a, reason: from getter */
    public int getMask() {
        return this.mask;
    }

    @Override // kotlin.text.InterfaceC41396b
    public int getValue() {
        return this.value;
    }

    public /* synthetic */ RegexOption(String str, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, i15, (i17 & 2) != 0 ? i15 : i16);
    }
}
