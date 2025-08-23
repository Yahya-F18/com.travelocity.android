package mn1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Constants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lmn1/a;", "", "", "messageId", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mn1.a */
/* loaded from: classes18.dex */
public final class EnumC52636a {

    /* renamed from: e */
    public static final EnumC52636a f210680e = new EnumC52636a("BOOK", 0, "checkout.book");

    /* renamed from: f */
    public static final EnumC52636a f210681f = new EnumC52636a("PAYMENT", 1, "checkout.payment");

    /* renamed from: g */
    public static final /* synthetic */ EnumC52636a[] f210682g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f210683h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String messageId;

    static {
        EnumC52636a[] enumC52636aArrM165370a = m165370a();
        f210682g = enumC52636aArrM165370a;
        f210683h = EnumEntriesKt.m123683a(enumC52636aArrM165370a);
    }

    public EnumC52636a(String str, int i14, String str2) {
        this.messageId = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52636a[] m165370a() {
        return new EnumC52636a[]{f210680e, f210681f};
    }

    public static EnumC52636a valueOf(String str) {
        return (EnumC52636a) Enum.valueOf(EnumC52636a.class, str);
    }

    public static EnumC52636a[] values() {
        return (EnumC52636a[]) f210682g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }
}
