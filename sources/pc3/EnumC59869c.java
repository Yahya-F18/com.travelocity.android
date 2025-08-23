package pc3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSIconTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00048AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, m122960d2 = {"Lpc3/c;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "color", "i", "fillColor", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pc3.c */
/* loaded from: classes7.dex */
public final class EnumC59869c {

    /* renamed from: d */
    public static final EnumC59869c f237993d = new EnumC59869c(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC59869c f237994e = new EnumC59869c("EMPHASIS", 1);

    /* renamed from: f */
    public static final EnumC59869c f237995f = new EnumC59869c("POSITIVE", 2);

    /* renamed from: g */
    public static final EnumC59869c f237996g = new EnumC59869c("NEGATIVE", 3);

    /* renamed from: h */
    public static final EnumC59869c f237997h = new EnumC59869c("INVERSE", 4);

    /* renamed from: i */
    public static final EnumC59869c f237998i = new EnumC59869c("SECONDARY", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC59869c[] f237999j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f238000k;

    /* compiled from: EGDSIconTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pc3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f238001a;

        static {
            int[] iArr = new int[EnumC59869c.values().length];
            try {
                iArr[EnumC59869c.f237995f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC59869c.f237996g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC59869c.f237997h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC59869c.f237998i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f238001a = iArr;
        }
    }

    static {
        EnumC59869c[] enumC59869cArrM187178a = m187178a();
        f237999j = enumC59869cArrM187178a;
        f238000k = EnumEntriesKt.m123683a(enumC59869cArrM187178a);
    }

    public EnumC59869c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59869c[] m187178a() {
        return new EnumC59869c[]{f237993d, f237994e, f237995f, f237996g, f237997h, f237998i};
    }

    public static EnumC59869c valueOf(String str) {
        return (EnumC59869c) Enum.valueOf(EnumC59869c.class, str);
    }

    public static EnumC59869c[] values() {
        return (EnumC59869c[]) f237999j.clone();
    }

    @JvmName
    /* renamed from: b */
    public final long m187179b(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47525e7;
        interfaceC3048a.mo12271u(824291624);
        if (C3049b.m12463J()) {
            C3049b.m12472S(824291624, i14, -1, "com.expediagroup.egds.components.core.model.icon.EGDSIconTheme.<get-color> (EGDSIconTheme.kt:12)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f238001a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1407037163);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPositive()) : null;
            jM47525e7 = colorM13116j == null ? C18516a.f60310a.m47525e7(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(1407107595);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
            jM47525e7 = colorM13116j == null ? C18516a.f60310a.m47499d7(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(1407177252);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
            jM47525e7 = colorM13116j == null ? C18516a.f60310a.m47418a7(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 != 4) {
            interfaceC3048a.mo12271u(1407326827);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47525e7 = colorM13116j == null ? C18516a.f60310a.m47391Z6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1407255558);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
            jM47525e7 = colorM13116j == null ? C18516a.f60310a.m47472c7(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47525e7;
    }

    @JvmName
    /* renamed from: i */
    public final long m187180i(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM187179b;
        interfaceC3048a.mo12271u(-183130834);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-183130834, i14, -1, "com.expediagroup.egds.components.core.model.icon.EGDSIconTheme.<get-fillColor> (EGDSIconTheme.kt:25)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f238001a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1841371802);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPositive()) : null;
            jM187179b = colorM13116j == null ? m187179b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(1841424378);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
            jM187179b = colorM13116j == null ? m187179b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(1841476210);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
            jM187179b = colorM13116j == null ? m187179b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 != 4) {
            interfaceC3048a.mo12271u(1841594041);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM187179b = colorM13116j == null ? m187179b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1841537714);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
            jM187179b = colorM13116j == null ? m187179b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM187179b;
    }
}
