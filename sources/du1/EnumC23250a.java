package du1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TextFieldTypeName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Ldu1/a;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du1.a */
/* loaded from: classes18.dex */
public final class EnumC23250a {

    /* renamed from: e */
    public static final EnumC23250a f81071e = new EnumC23250a("EGDSPlainText", 0, "EGDSPlainText");

    /* renamed from: f */
    public static final EnumC23250a f81072f = new EnumC23250a("EGDSBulletedList", 1, "EGDSBulletedList");

    /* renamed from: g */
    public static final EnumC23250a f81073g = new EnumC23250a("EGDSSpannableText", 2, "EGDSSpannableText");

    /* renamed from: h */
    public static final EnumC23250a f81074h = new EnumC23250a("CreditCardSpannableText", 3, "CreditCardSpannableText");

    /* renamed from: i */
    public static final EnumC23250a f81075i = new EnumC23250a("EGDSStandardLink", 4, "EGDSStandardLink");

    /* renamed from: j */
    public static final EnumC23250a f81076j = new EnumC23250a("EGDSUnorderedList", 5, "EGDSUnorderedList");

    /* renamed from: k */
    public static final EnumC23250a f81077k = new EnumC23250a("EGDSOrderedList", 6, "EGDSOrderedList");

    /* renamed from: l */
    public static final EnumC23250a f81078l = new EnumC23250a("EGDSSpannableList", 7, "EGDSSpannableList");

    /* renamed from: m */
    public static final EnumC23250a f81079m = new EnumC23250a("EGDSStylizedText", 8, "EGDSStylizedText");

    /* renamed from: n */
    public static final EnumC23250a f81080n = new EnumC23250a("CreditCardNoWrapText", 9, "CreditCardNoWrapText");

    /* renamed from: o */
    public static final /* synthetic */ EnumC23250a[] f81081o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f81082p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC23250a[] enumC23250aArrM68145a = m68145a();
        f81081o = enumC23250aArrM68145a;
        f81082p = EnumEntriesKt.m123683a(enumC23250aArrM68145a);
    }

    public EnumC23250a(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23250a[] m68145a() {
        return new EnumC23250a[]{f81071e, f81072f, f81073g, f81074h, f81075i, f81076j, f81077k, f81078l, f81079m, f81080n};
    }

    public static EnumC23250a valueOf(String str) {
        return (EnumC23250a) Enum.valueOf(EnumC23250a.class, str);
    }

    public static EnumC23250a[] values() {
        return (EnumC23250a[]) f81081o.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
