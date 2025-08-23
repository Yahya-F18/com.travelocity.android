package ix2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VacAnalyticModels.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lix2/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.a */
/* loaded from: classes2.dex */
public final class EnumC35718a {

    /* renamed from: e */
    public static final EnumC35718a f136742e = new EnumC35718a("PHOTO", 0, "PHOTO_LIBRARY");

    /* renamed from: f */
    public static final EnumC35718a f136743f = new EnumC35718a("DOCUMENT", 1, "CHOOSE_FILES");

    /* renamed from: g */
    public static final /* synthetic */ EnumC35718a[] f136744g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f136745h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC35718a[] enumC35718aArrM106863a = m106863a();
        f136744g = enumC35718aArrM106863a;
        f136745h = EnumEntriesKt.m123683a(enumC35718aArrM106863a);
    }

    public EnumC35718a(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35718a[] m106863a() {
        return new EnumC35718a[]{f136742e, f136743f};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC35718a> m106864b() {
        return f136745h;
    }

    public static EnumC35718a valueOf(String str) {
        return (EnumC35718a) Enum.valueOf(EnumC35718a.class, str);
    }

    public static EnumC35718a[] values() {
        return (EnumC35718a[]) f136744g.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
