package fd3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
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
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Lfd3/a;", "", "<init>", "(Ljava/lang/String;I)V", "Lfd3/e;", "theme", "Ll2/h;", "b", "(Lfd3/e;Landroidx/compose/runtime/a;I)F", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fd3.a */
/* loaded from: classes7.dex */
public final class EnumC27030a {

    /* renamed from: d */
    public static final EnumC27030a f99091d = new EnumC27030a("MEDIUM", 0);

    /* renamed from: e */
    public static final EnumC27030a f99092e = new EnumC27030a("LARGE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC27030a[] f99093f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f99094g;

    /* compiled from: EGDSSpacing.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: fd3.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99095a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f99096b;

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
            f99095a = iArr;
            int[] iArr2 = new int[EnumC27030a.values().length];
            try {
                iArr2[EnumC27030a.f99091d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            f99096b = iArr2;
        }
    }

    static {
        EnumC27030a[] enumC27030aArrM80220a = m80220a();
        f99093f = enumC27030aArrM80220a;
        f99094g = EnumEntriesKt.m123683a(enumC27030aArrM80220a);
    }

    public EnumC27030a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27030a[] m80220a() {
        return new EnumC27030a[]{f99091d, f99092e};
    }

    public static EnumC27030a valueOf(String str) {
        return (EnumC27030a) Enum.valueOf(EnumC27030a.class, str);
    }

    public static EnumC27030a[] values() {
        return (EnumC27030a[]) f99093f.clone();
    }

    /* renamed from: b */
    public final float m80221b(@NotNull EnumC27034e theme, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48192K5;
        Intrinsics.checkNotNullParameter(theme, "theme");
        interfaceC3048a.mo12271u(1565298267);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1565298267, i14, -1, "com.expediagroup.egds.components.core.model.spacing.EGDSSpacing.Layout.Horizontal.dp (EGDSSpacing.kt:75)");
        }
        if (a.f99096b[ordinal()] == 1) {
            interfaceC3048a.mo12271u(-608260319);
            int i15 = a.f99095a[theme.ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(1781497116);
                fM48192K5 = C18518c.f60317a.m48200L5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(1781500316);
                fM48192K5 = C18518c.f60317a.m48200L5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 3) {
                    interfaceC3048a.mo12271u(1781398844);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1781503548);
                fM48192K5 = C18518c.f60317a.m48200L5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-607844764);
            int i16 = a.f99095a[theme.ordinal()];
            if (i16 == 1) {
                interfaceC3048a.mo12271u(1781510523);
                fM48192K5 = C18518c.f60317a.m48192K5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048a.mo12271u(1781513691);
                fM48192K5 = C18518c.f60317a.m48192K5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048a.mo12271u(1781398844);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1781516891);
                fM48192K5 = C18518c.f60317a.m48192K5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48192K5;
    }
}
