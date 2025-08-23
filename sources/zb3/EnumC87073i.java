package zb3;

import androidx.compose.foundation.layout.C2008g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSMonthHeaderAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lzb3/i;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/foundation/layout/g$e;", "b", "()Landroidx/compose/foundation/layout/g$e;", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.i */
/* loaded from: classes7.dex */
public final class EnumC87073i {

    /* renamed from: d */
    public static final EnumC87073i f360000d = new EnumC87073i("LEADING", 0);

    /* renamed from: e */
    public static final EnumC87073i f360001e = new EnumC87073i("CENTER", 1);

    /* renamed from: f */
    public static final EnumC87073i f360002f = new EnumC87073i("TRAILING", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC87073i[] f360003g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f360004h;

    /* compiled from: EGDSMonthHeaderAttributes.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: zb3.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f360005a;

        static {
            int[] iArr = new int[EnumC87073i.values().length];
            try {
                iArr[EnumC87073i.f360000d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC87073i.f360001e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC87073i.f360002f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f360005a = iArr;
        }
    }

    static {
        EnumC87073i[] enumC87073iArrM273304a = m273304a();
        f360003g = enumC87073iArrM273304a;
        f360004h = EnumEntriesKt.m123683a(enumC87073iArrM273304a);
    }

    public EnumC87073i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87073i[] m273304a() {
        return new EnumC87073i[]{f360000d, f360001e, f360002f};
    }

    public static EnumC87073i valueOf(String str) {
        return (EnumC87073i) Enum.valueOf(EnumC87073i.class, str);
    }

    public static EnumC87073i[] values() {
        return (EnumC87073i[]) f360003g.clone();
    }

    @NotNull
    /* renamed from: b */
    public final C2008g.e m273305b() {
        int i14 = a.f360005a[ordinal()];
        if (i14 == 1) {
            return C2008g.f10113a.m7426g();
        }
        if (i14 == 2) {
            return C2008g.f10113a.m7421b();
        }
        if (i14 == 3) {
            return C2008g.f10113a.m7422c();
        }
        throw new NoWhenBranchMatchedException();
    }
}
