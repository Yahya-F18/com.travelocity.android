package h72;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActionLocation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lh72/a;", "", "", "action", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h72.a */
/* loaded from: classes19.dex */
public final class EnumC31484a {

    /* renamed from: e */
    public static final EnumC31484a f118062e = new EnumC31484a("ARTICLE_DIALOG", 0, "article_dialog");

    /* renamed from: f */
    public static final EnumC31484a f118063f = new EnumC31484a("HOME_PAGE", 1, "home_page");

    /* renamed from: g */
    public static final EnumC31484a f118064g = new EnumC31484a("BOOKING_DETAILS", 2, "booking_details_page");

    /* renamed from: h */
    public static final EnumC31484a f118065h = new EnumC31484a("BOOKING_DETAILS_VA", 3, "booking_details_virtual_agent");

    /* renamed from: i */
    public static final /* synthetic */ EnumC31484a[] f118066i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f118067j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String action;

    static {
        EnumC31484a[] enumC31484aArrM93675a = m93675a();
        f118066i = enumC31484aArrM93675a;
        f118067j = EnumEntriesKt.m123683a(enumC31484aArrM93675a);
    }

    public EnumC31484a(String str, int i14, String str2) {
        this.action = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31484a[] m93675a() {
        return new EnumC31484a[]{f118062e, f118063f, f118064g, f118065h};
    }

    public static EnumC31484a valueOf(String str) {
        return (EnumC31484a) Enum.valueOf(EnumC31484a.class, str);
    }

    public static EnumC31484a[] values() {
        return (EnumC31484a[]) f118066i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAction() {
        return this.action;
    }
}
