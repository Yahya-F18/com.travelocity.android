package pc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSIconSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lpc3/a;", "", "", "size", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: pc3.a */
/* loaded from: classes7.dex */
public final class EnumC59867a {

    /* renamed from: e */
    @Deprecated
    public static final EnumC59867a f237974e = new EnumC59867a("XXS", 0, C18376R.dimen.icon__xxs__sizing);

    /* renamed from: f */
    public static final EnumC59867a f237975f = new EnumC59867a("XS", 1, C18376R.dimen.icon__xs__sizing);

    /* renamed from: g */
    public static final EnumC59867a f237976g = new EnumC59867a("S", 2, C18376R.dimen.icon__s__sizing);

    /* renamed from: h */
    public static final EnumC59867a f237977h = new EnumC59867a("M", 3, C18376R.dimen.icon__m__sizing);

    /* renamed from: i */
    @Deprecated
    public static final EnumC59867a f237978i = new EnumC59867a("ML", 4, C18376R.dimen.icon__ml__sizing);

    /* renamed from: j */
    public static final EnumC59867a f237979j = new EnumC59867a("L", 5, C18376R.dimen.icon__l__sizing);

    /* renamed from: k */
    public static final EnumC59867a f237980k = new EnumC59867a("XL", 6, C18376R.dimen.icon__xl__sizing);

    /* renamed from: l */
    public static final /* synthetic */ EnumC59867a[] f237981l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f237982m;

    /* renamed from: d, reason: from kotlin metadata */
    public final int size;

    static {
        EnumC59867a[] enumC59867aArrM187171a = m187171a();
        f237981l = enumC59867aArrM187171a;
        f237982m = EnumEntriesKt.m123683a(enumC59867aArrM187171a);
    }

    public EnumC59867a(String str, int i14, int i15) {
        this.size = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59867a[] m187171a() {
        return new EnumC59867a[]{f237974e, f237975f, f237976g, f237977h, f237978i, f237979j, f237980k};
    }

    public static EnumC59867a valueOf(String str) {
        return (EnumC59867a) Enum.valueOf(EnumC59867a.class, str);
    }

    public static EnumC59867a[] values() {
        return (EnumC59867a[]) f237981l.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getSize() {
        return this.size;
    }
}
