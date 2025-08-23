package vq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CompareProcessorM1.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lvq2/i;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq2.i */
/* loaded from: classes2.dex */
public final class EnumC78247i {

    /* renamed from: e */
    public static final EnumC78247i f320541e = new EnumC78247i("HEADER", 0, "HEADER");

    /* renamed from: f */
    public static final EnumC78247i f320542f = new EnumC78247i("BODY", 1, "BODY");

    /* renamed from: g */
    public static final EnumC78247i f320543g = new EnumC78247i("FOOTER", 2, "FOOTER");

    /* renamed from: h */
    public static final /* synthetic */ EnumC78247i[] f320544h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f320545i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC78247i[] enumC78247iArrM245790a = m245790a();
        f320544h = enumC78247iArrM245790a;
        f320545i = EnumEntriesKt.m123683a(enumC78247iArrM245790a);
    }

    public EnumC78247i(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78247i[] m245790a() {
        return new EnumC78247i[]{f320541e, f320542f, f320543g};
    }

    public static EnumC78247i valueOf(String str) {
        return (EnumC78247i) Enum.valueOf(EnumC78247i.class, str);
    }

    public static EnumC78247i[] values() {
        return (EnumC78247i[]) f320544h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
