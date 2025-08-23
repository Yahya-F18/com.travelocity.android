package vb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSBadgeType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lvb3/i;", "", "Lvb3/c;", "theme", "<init>", "(Ljava/lang/String;ILvb3/c;)V", "d", "Lvb3/c;", "b", "()Lvb3/c;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vb3.i */
/* loaded from: classes7.dex */
public final class EnumC77615i {

    /* renamed from: e */
    public static final EnumC77615i f316544e = new EnumC77615i("Standard", 0, EnumC77609c.f316475g);

    /* renamed from: f */
    public static final EnumC77615i f316545f = new EnumC77615i("Emphasis", 1, EnumC77609c.f316476h);

    /* renamed from: g */
    public static final EnumC77615i f316546g = new EnumC77615i("Info", 2, EnumC77609c.f316477i);

    /* renamed from: h */
    public static final EnumC77615i f316547h = new EnumC77615i("Featured", 3, EnumC77609c.f316478j);

    /* renamed from: i */
    public static final EnumC77615i f316548i = new EnumC77615i("Brand", 4, EnumC77609c.f316479k);

    /* renamed from: j */
    public static final EnumC77615i f316549j = new EnumC77615i("Warning", 5, EnumC77609c.f316480l);

    /* renamed from: k */
    public static final EnumC77615i f316550k = new EnumC77615i("Positive", 6, EnumC77609c.f316481m);

    /* renamed from: l */
    public static final /* synthetic */ EnumC77615i[] f316551l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f316552m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC77609c theme;

    static {
        EnumC77615i[] enumC77615iArrM243490a = m243490a();
        f316551l = enumC77615iArrM243490a;
        f316552m = EnumEntriesKt.m123683a(enumC77615iArrM243490a);
    }

    public EnumC77615i(String str, int i14, EnumC77609c enumC77609c) {
        this.theme = enumC77609c;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77615i[] m243490a() {
        return new EnumC77615i[]{f316544e, f316545f, f316546g, f316547h, f316548i, f316549j, f316550k};
    }

    public static EnumC77615i valueOf(String str) {
        return (EnumC77615i) Enum.valueOf(EnumC77615i.class, str);
    }

    public static EnumC77615i[] values() {
        return (EnumC77615i[]) f316551l.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC77609c getTheme() {
        return this.theme;
    }
}
