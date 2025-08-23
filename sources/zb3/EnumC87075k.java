package zb3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSCalendarSelectionHandleRounding.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m122960d2 = {"Lzb3/k;", "", "<init>", "(Ljava/lang/String;I)V", "Ll2/h;", "b", "(Landroidx/compose/runtime/a;I)F", "handleCornerRadius", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.k */
/* loaded from: classes7.dex */
public final class EnumC87075k {

    /* renamed from: d */
    public static final EnumC87075k f360009d = new EnumC87075k("ROUNDED", 0);

    /* renamed from: e */
    public static final EnumC87075k f360010e = new EnumC87075k("CIRCLE", 1);

    /* renamed from: f */
    public static final EnumC87075k f360011f = new EnumC87075k("FLAT", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC87075k[] f360012g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f360013h;

    /* compiled from: EGDSCalendarSelectionHandleRounding.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: zb3.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f360014a;

        static {
            int[] iArr = new int[EnumC87075k.values().length];
            try {
                iArr[EnumC87075k.f360009d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC87075k.f360010e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC87075k.f360011f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f360014a = iArr;
        }
    }

    static {
        EnumC87075k[] enumC87075kArrM273309a = m273309a();
        f360012g = enumC87075kArrM273309a;
        f360013h = EnumEntriesKt.m123683a(enumC87075kArrM273309a);
    }

    public EnumC87075k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87075k[] m273309a() {
        return new EnumC87075k[]{f360009d, f360010e, f360011f};
    }

    public static EnumC87075k valueOf(String str) {
        return (EnumC87075k) Enum.valueOf(EnumC87075k.class, str);
    }

    public static EnumC87075k[] values() {
        return (EnumC87075k[]) f360012g.clone();
    }

    @JvmName
    /* renamed from: b */
    public final float m273310b(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48512z0;
        interfaceC3048a.mo12271u(1502416695);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1502416695, i14, -1, "com.expediagroup.egds.components.core.model.calendar.attributes.EGDSCalendarSelectionHandleRounding.<get-handleCornerRadius> (EGDSCalendarSelectionHandleRounding.kt:13)");
        }
        int i15 = a.f360014a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1671219813);
            fM48512z0 = C18518c.f60317a.m48512z0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(1671222244);
            fM48512z0 = C18518c.f60317a.m48504y0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(1671205243);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1671224553);
            fM48512z0 = C18518c.f60317a.m48321b1(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48512z0;
    }
}
