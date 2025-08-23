package hp1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lhp1/c;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp1.c */
/* loaded from: classes18.dex */
public final class EnumC32698c {

    /* renamed from: e */
    public static final EnumC32698c f122947e = new EnumC32698c("SELECT_TRAVELER", 0, "select traveler");

    /* renamed from: f */
    public static final EnumC32698c f122948f = new EnumC32698c("SPECIAL_REQUEST", 1, "special request");

    /* renamed from: g */
    public static final EnumC32698c f122949g = new EnumC32698c("FORM_SHEET", 2, "location-form-sheet");

    /* renamed from: h */
    public static final /* synthetic */ EnumC32698c[] f122950h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f122951i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC32698c[] enumC32698cArrM96857a = m96857a();
        f122950h = enumC32698cArrM96857a;
        f122951i = EnumEntriesKt.m123683a(enumC32698cArrM96857a);
    }

    public EnumC32698c(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32698c[] m96857a() {
        return new EnumC32698c[]{f122947e, f122948f, f122949g};
    }

    public static EnumC32698c valueOf(String str) {
        return (EnumC32698c) Enum.valueOf(EnumC32698c.class, str);
    }

    public static EnumC32698c[] values() {
        return (EnumC32698c[]) f122950h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
