package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeaheadConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lfp2/i;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.i */
/* loaded from: classes2.dex */
public final class EnumC27752i {

    /* renamed from: e */
    public static final EnumC27752i f102607e = new EnumC27752i("ORIGIN", 0, "origin");

    /* renamed from: f */
    public static final EnumC27752i f102608f = new EnumC27752i("DESTINATION", 1, "destination");

    /* renamed from: g */
    public static final /* synthetic */ EnumC27752i[] f102609g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f102610h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String type;

    static {
        EnumC27752i[] enumC27752iArrM82687a = m82687a();
        f102609g = enumC27752iArrM82687a;
        f102610h = EnumEntriesKt.m123683a(enumC27752iArrM82687a);
    }

    public EnumC27752i(String str, int i14, String str2) {
        this.type = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27752i[] m82687a() {
        return new EnumC27752i[]{f102607e, f102608f};
    }

    public static EnumC27752i valueOf(String str) {
        return (EnumC27752i) Enum.valueOf(EnumC27752i.class, str);
    }

    public static EnumC27752i[] values() {
        return (EnumC27752i[]) f102609g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }
}
