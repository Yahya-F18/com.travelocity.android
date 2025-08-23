package fh3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MerchandisingExtras.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfh3/d;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh3.d */
/* loaded from: classes6.dex */
public final class EnumC27296d {

    /* renamed from: e */
    public static final EnumC27296d f100337e = new EnumC27296d("SECTION", 0, "section");

    /* renamed from: f */
    public static final EnumC27296d f100338f = new EnumC27296d("LAZY_LOAD_SECTION", 1, "lazy-load-section");

    /* renamed from: g */
    public static final EnumC27296d f100339g = new EnumC27296d("SECTION_GRID", 2, "section-grid");

    /* renamed from: h */
    public static final /* synthetic */ EnumC27296d[] f100340h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f100341i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC27296d[] enumC27296dArrM81160a = m81160a();
        f100340h = enumC27296dArrM81160a;
        f100341i = EnumEntriesKt.m123683a(enumC27296dArrM81160a);
    }

    public EnumC27296d(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27296d[] m81160a() {
        return new EnumC27296d[]{f100337e, f100338f, f100339g};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC27296d> m81161b() {
        return f100341i;
    }

    public static EnumC27296d valueOf(String str) {
        return (EnumC27296d) Enum.valueOf(EnumC27296d.class, str);
    }

    public static EnumC27296d[] values() {
        return (EnumC27296d[]) f100340h.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
