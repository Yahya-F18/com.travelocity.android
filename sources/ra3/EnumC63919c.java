package ra3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import p724x1.TextStyle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DayTextStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lra3/c;", "", "<init>", "(Ljava/lang/String;I)V", "Lx1/v0;", "b", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "style", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ra3.c */
/* loaded from: classes7.dex */
public final class EnumC63919c {

    /* renamed from: d */
    public static final EnumC63919c f254868d = new EnumC63919c("REGULAR_300", 0);

    /* renamed from: e */
    public static final EnumC63919c f254869e = new EnumC63919c("REGULAR_UNDERLINE_300", 1);

    /* renamed from: f */
    public static final EnumC63919c f254870f = new EnumC63919c("BOLD_300", 2);

    /* renamed from: g */
    public static final EnumC63919c f254871g = new EnumC63919c("BOLD_UNDERLINE_300", 3);

    /* renamed from: h */
    public static final EnumC63919c f254872h = new EnumC63919c("REGULAR_400", 4);

    /* renamed from: i */
    public static final EnumC63919c f254873i = new EnumC63919c("REGULAR_UNDERLINE_400", 5);

    /* renamed from: j */
    public static final EnumC63919c f254874j = new EnumC63919c("BOLD_400", 6);

    /* renamed from: k */
    public static final EnumC63919c f254875k = new EnumC63919c("BOLD_UNDERLINE_400", 7);

    /* renamed from: l */
    public static final /* synthetic */ EnumC63919c[] f254876l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f254877m;

    /* compiled from: DayTextStyle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ra3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f254878a;

        static {
            int[] iArr = new int[EnumC63919c.values().length];
            try {
                iArr[EnumC63919c.f254868d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63919c.f254869e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC63919c.f254870f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC63919c.f254871g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC63919c.f254872h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC63919c.f254873i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC63919c.f254874j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC63919c.f254875k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f254878a = iArr;
        }
    }

    static {
        EnumC63919c[] enumC63919cArrM198796a = m198796a();
        f254876l = enumC63919cArrM198796a;
        f254877m = EnumEntriesKt.m123683a(enumC63919cArrM198796a);
    }

    public EnumC63919c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63919c[] m198796a() {
        return new EnumC63919c[]{f254868d, f254869e, f254870f, f254871g, f254872h, f254873i, f254874j, f254875k};
    }

    public static EnumC63919c valueOf(String str) {
        return (EnumC63919c) Enum.valueOf(EnumC63919c.class, str);
    }

    public static EnumC63919c[] values() {
        return (EnumC63919c[]) f254876l.clone();
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final TextStyle m198797b(InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228460K;
        interfaceC3048a.mo12271u(-722518330);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-722518330, i14, -1, "com.expediagroup.egds.components.core.composables.dayTemplates.DayTextStyle.<get-style> (DayTextStyle.kt:21)");
        }
        switch (a.f254878a[ordinal()]) {
            case 1:
                interfaceC3048a.mo12271u(-1354400237);
                textStyleM228460K = C72522f.f292892a.m228460K(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            case 2:
                interfaceC3048a.mo12271u(-1354398084);
                textStyleM228460K = C72522f.f292892a.m228462L(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            case 3:
                interfaceC3048a.mo12271u(-1354396080);
                textStyleM228460K = C72522f.f292892a.m228454H(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(-1354394119);
                textStyleM228460K = C72522f.f292892a.m228456I(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            case 5:
                interfaceC3048a.mo12271u(-1354392077);
                textStyleM228460K = C72522f.f292892a.m228470P(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            case 6:
                interfaceC3048a.mo12271u(-1354389924);
                textStyleM228460K = C72522f.f292892a.m228472Q(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            case 7:
                interfaceC3048a.mo12271u(-1354387920);
                textStyleM228460K = C72522f.f292892a.m228464M(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            case 8:
                interfaceC3048a.mo12271u(-1354385959);
                textStyleM228460K = C72522f.f292892a.m228466N(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
                break;
            default:
                interfaceC3048a.mo12271u(-1354418555);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228460K;
    }
}
