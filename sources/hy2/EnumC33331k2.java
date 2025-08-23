package hy2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RomieCarousel.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lhy2/k2;", "", "", "nameType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hy2.k2 */
/* loaded from: classes2.dex */
public final class EnumC33331k2 {

    /* renamed from: e */
    public static final EnumC33331k2 f125575e = new EnumC33331k2("CARD", 0, "card");

    /* renamed from: f */
    public static final EnumC33331k2 f125576f = new EnumC33331k2("QUICK_REPLY", 1, "pills");

    /* renamed from: g */
    public static final EnumC33331k2 f125577g = new EnumC33331k2("INPUT_FIELD", 2, "disabledInput");

    /* renamed from: h */
    public static final /* synthetic */ EnumC33331k2[] f125578h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f125579i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String nameType;

    static {
        EnumC33331k2[] enumC33331k2ArrM98667a = m98667a();
        f125578h = enumC33331k2ArrM98667a;
        f125579i = EnumEntriesKt.m123683a(enumC33331k2ArrM98667a);
    }

    public EnumC33331k2(String str, int i14, String str2) {
        this.nameType = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33331k2[] m98667a() {
        return new EnumC33331k2[]{f125575e, f125576f, f125577g};
    }

    public static EnumC33331k2 valueOf(String str) {
        return (EnumC33331k2) Enum.valueOf(EnumC33331k2.class, str);
    }

    public static EnumC33331k2[] values() {
        return (EnumC33331k2[]) f125578h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getNameType() {
        return this.nameType;
    }
}
