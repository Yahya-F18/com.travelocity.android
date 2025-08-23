package e43;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceTableRowType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Le43/o0;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.o0 */
/* loaded from: classes3.dex */
public final class EnumC23973o0 {

    /* renamed from: e */
    public static final EnumC23973o0 f84205e = new EnumC23973o0("HEADER", 0, 1);

    /* renamed from: f */
    public static final EnumC23973o0 f84206f = new EnumC23973o0("SECTION_HEADER", 1, 2);

    /* renamed from: g */
    public static final EnumC23973o0 f84207g = new EnumC23973o0("SUBSECTION_HEADER", 2, 3);

    /* renamed from: h */
    public static final EnumC23973o0 f84208h = new EnumC23973o0("LINE_ITEM", 3, 4);

    /* renamed from: i */
    public static final EnumC23973o0 f84209i = new EnumC23973o0("DIVIDER", 4, 5);

    /* renamed from: j */
    public static final EnumC23973o0 f84210j = new EnumC23973o0("FOOTER", 5, 6);

    /* renamed from: k */
    public static final EnumC23973o0 f84211k = new EnumC23973o0("SPACING", 6, 7);

    /* renamed from: l */
    public static final /* synthetic */ EnumC23973o0[] f84212l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f84213m;

    /* renamed from: d, reason: from kotlin metadata */
    public final int id;

    static {
        EnumC23973o0[] enumC23973o0ArrM70471a = m70471a();
        f84212l = enumC23973o0ArrM70471a;
        f84213m = EnumEntriesKt.m123683a(enumC23973o0ArrM70471a);
    }

    public EnumC23973o0(String str, int i14, int i15) {
        this.id = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23973o0[] m70471a() {
        return new EnumC23973o0[]{f84205e, f84206f, f84207g, f84208h, f84209i, f84210j, f84211k};
    }

    public static EnumC23973o0 valueOf(String str) {
        return (EnumC23973o0) Enum.valueOf(EnumC23973o0.class, str);
    }

    public static EnumC23973o0[] values() {
        return (EnumC23973o0[]) f84212l.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getId() {
        return this.id;
    }
}
