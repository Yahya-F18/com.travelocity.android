package eu1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ButtonActionTypes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Leu1/b;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eu1.b */
/* loaded from: classes18.dex */
public final class EnumC25703b {

    /* renamed from: e */
    public static final EnumC25703b f92919e = new EnumC25703b("UILinkAction", 0, "UILinkAction");

    /* renamed from: f */
    public static final EnumC25703b f92920f = new EnumC25703b("DownloadExternalContentAction", 1, "CreditCardDownloadExternalContentAction");

    /* renamed from: g */
    public static final EnumC25703b f92921g = new EnumC25703b("PrefillRequestNewCodeAction", 2, "CreditCardApplicationPrefillRequestNewCodeAction");

    /* renamed from: h */
    public static final /* synthetic */ EnumC25703b[] f92922h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f92923i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC25703b[] enumC25703bArrM76328a = m76328a();
        f92922h = enumC25703bArrM76328a;
        f92923i = EnumEntriesKt.m123683a(enumC25703bArrM76328a);
    }

    public EnumC25703b(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC25703b[] m76328a() {
        return new EnumC25703b[]{f92919e, f92920f, f92921g};
    }

    public static EnumC25703b valueOf(String str) {
        return (EnumC25703b) Enum.valueOf(EnumC25703b.class, str);
    }

    public static EnumC25703b[] values() {
        return (EnumC25703b[]) f92922h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
