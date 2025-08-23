package fd3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSSpacing.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, m122960d2 = {"Lfd3/d;", "", "<init>", "(Ljava/lang/String;I)V", "Lfd3/e;", "theme", "Ll2/h;", "b", "(Lfd3/e;Landroidx/compose/runtime/a;I)F", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fd3.d */
/* loaded from: classes7.dex */
public final class EnumC27033d {

    /* renamed from: d */
    public static final EnumC27033d f99109d = new EnumC27033d("EXTRA_SMALL", 0);

    /* renamed from: e */
    public static final EnumC27033d f99110e = new EnumC27033d("SMALL", 1);

    /* renamed from: f */
    public static final EnumC27033d f99111f = new EnumC27033d("MEDIUM", 2);

    /* renamed from: g */
    public static final EnumC27033d f99112g = new EnumC27033d("LARGE", 3);

    /* renamed from: h */
    public static final EnumC27033d f99113h = new EnumC27033d("EXTRA_LARGE", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC27033d[] f99114i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f99115j;

    /* compiled from: EGDSSpacing.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: fd3.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99116a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f99117b;

        static {
            int[] iArr = new int[EnumC27034e.values().length];
            try {
                iArr[EnumC27034e.f99118d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC27034e.f99119e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC27034e.f99120f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f99116a = iArr;
            int[] iArr2 = new int[EnumC27033d.values().length];
            try {
                iArr2[EnumC27033d.f99109d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC27033d.f99110e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC27033d.f99111f.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC27033d.f99112g.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC27033d.f99113h.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            f99117b = iArr2;
        }
    }

    static {
        EnumC27033d[] enumC27033dArrM80226a = m80226a();
        f99114i = enumC27033dArrM80226a;
        f99115j = EnumEntriesKt.m123683a(enumC27033dArrM80226a);
    }

    public EnumC27033d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27033d[] m80226a() {
        return new EnumC27033d[]{f99109d, f99110e, f99111f, f99112g, f99113h};
    }

    public static EnumC27033d valueOf(String str) {
        return (EnumC27033d) Enum.valueOf(EnumC27033d.class, str);
    }

    public static EnumC27033d[] values() {
        return (EnumC27033d[]) f99114i.clone();
    }

    /* renamed from: b */
    public final float m80227b(@NotNull EnumC27034e theme, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48176I5;
        Intrinsics.checkNotNullParameter(theme, "theme");
        interfaceC3048a.mo12271u(240137846);
        if (C3049b.m12463J()) {
            C3049b.m12472S(240137846, i14, -1, "com.expediagroup.egds.components.core.model.spacing.EGDSSpacing.Standard.dp (EGDSSpacing.kt:185)");
        }
        int i15 = a.f99117b[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(941990871);
            int i16 = a.f99116a[theme.ordinal()];
            if (i16 == 1) {
                interfaceC3048a.mo12271u(861673676);
                fM48176I5 = C18518c.f60317a.m48176I5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048a.mo12271u(861676524);
                fM48176I5 = C18518c.f60317a.m48176I5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048a.mo12271u(861439891);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(861679404);
                fM48176I5 = C18518c.f60317a.m48176I5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(942358438);
            int i17 = a.f99116a[theme.ordinal()];
            if (i17 == 1) {
                interfaceC3048a.mo12271u(861685543);
                fM48176I5 = C18518c.f60317a.m48264T5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i17 == 2) {
                interfaceC3048a.mo12271u(861688231);
                fM48176I5 = C18518c.f60317a.m48264T5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i17 != 3) {
                    interfaceC3048a.mo12271u(861439891);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(861690951);
                fM48176I5 = C18518c.f60317a.m48264T5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(942712675);
            int i18 = a.f99116a[theme.ordinal()];
            if (i18 == 1) {
                interfaceC3048a.mo12271u(861696968);
                fM48176I5 = C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i18 == 2) {
                interfaceC3048a.mo12271u(861699688);
                fM48176I5 = C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i18 != 3) {
                    interfaceC3048a.mo12271u(861439891);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(861702440);
                fM48176I5 = C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (i15 == 4) {
            interfaceC3048a.mo12271u(943068710);
            int i19 = a.f99116a[theme.ordinal()];
            if (i19 == 1) {
                interfaceC3048a.mo12271u(861708455);
                fM48176I5 = C18518c.f60317a.m48184J5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i19 == 2) {
                interfaceC3048a.mo12271u(861711143);
                fM48176I5 = C18518c.f60317a.m48184J5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i19 != 3) {
                    interfaceC3048a.mo12271u(861439891);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(861713863);
                fM48176I5 = C18518c.f60317a.m48184J5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 5) {
                interfaceC3048a.mo12271u(861439891);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(943428279);
            int i24 = a.f99116a[theme.ordinal()];
            if (i24 == 1) {
                interfaceC3048a.mo12271u(861720044);
                fM48176I5 = C18518c.f60317a.m48168H5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i24 == 2) {
                interfaceC3048a.mo12271u(861722892);
                fM48176I5 = C18518c.f60317a.m48168H5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i24 != 3) {
                    interfaceC3048a.mo12271u(861439891);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(861725772);
                fM48176I5 = C18518c.f60317a.m48168H5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48176I5;
    }
}
