package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchLocationIcons.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfp2/c0;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "d", "I", "i", "()I", "e", PhoneLaunchActivity.TAG, "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.c0 */
/* loaded from: classes2.dex */
public final class EnumC27729c0 {

    /* renamed from: e */
    public static final EnumC27729c0 f102514e = new EnumC27729c0("HISTORY", 0, C18515R.drawable.icon__history);

    /* renamed from: f */
    public static final EnumC27729c0 f102515f = new EnumC27729c0("SEARCH", 1, C18515R.drawable.icon__search);

    /* renamed from: g */
    public static final EnumC27729c0 f102516g = new EnumC27729c0("GLOBE", 2, C18515R.drawable.icon__globe);

    /* renamed from: h */
    public static final /* synthetic */ EnumC27729c0[] f102517h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f102518i;

    /* renamed from: d, reason: from kotlin metadata */
    public final int id;

    static {
        EnumC27729c0[] enumC27729c0ArrM82663a = m82663a();
        f102517h = enumC27729c0ArrM82663a;
        f102518i = EnumEntriesKt.m123683a(enumC27729c0ArrM82663a);
    }

    public EnumC27729c0(String str, int i14, int i15) {
        this.id = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27729c0[] m82663a() {
        return new EnumC27729c0[]{f102514e, f102515f, f102516g};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC27729c0> m82664b() {
        return f102518i;
    }

    public static EnumC27729c0 valueOf(String str) {
        return (EnumC27729c0) Enum.valueOf(EnumC27729c0.class, str);
    }

    public static EnumC27729c0[] values() {
        return (EnumC27729c0[]) f102517h.clone();
    }

    /* renamed from: i, reason: from getter */
    public final int getId() {
        return this.id;
    }
}
