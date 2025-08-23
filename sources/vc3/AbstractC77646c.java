package vc3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.TextStyle;

/* compiled from: EGDSMapPinType.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\b8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u00020\b8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u001a\u0010\u0011\u001a\u00020\u000e8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\b8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0015\u001a\u00020\b8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0017\u001a\u00020\b8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u001a\u0010\u0019\u001a\u00020\b8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u001b\u001a\u00020\u000e8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\u000e8QX\u0090\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0014\u0010!\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0014\u0010%\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0014\u0010'\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0014\u0010)\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010 \u0082\u0001\u0003*+,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, m122960d2 = {"Lvc3/c;", "", "<init>", "()V", "Lx1/v0;", "k", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "labelFont", "Landroidx/compose/ui/graphics/Color;", "l", "(Landroidx/compose/runtime/a;I)J", "labelTextColor", "r", "selectedLabelTextColor", "Ll2/h;", "p", "(Landroidx/compose/runtime/a;I)F", "pinSizing", PhoneLaunchActivity.TAG, "backgroundColor", "q", "selectedBackgroundColor", "m", "mapPinBorderColor", "s", "selectedMapPinBorderColor", "n", "mapPinBorderWidth", "t", "selectedMapPinBorderWidth", "", "j", "()Z", "hasTail", "o", "needsSavedIconPadding", "g", "canBeSaved", "h", "hasLabel", "i", "hasSubLabel", "Lvc3/f;", "Lvc3/l;", "Lvc3/n;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vc3.c */
/* loaded from: classes7.dex */
public abstract class AbstractC77646c {
    public /* synthetic */ AbstractC77646c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmName
    /* renamed from: f */
    public abstract long mo243577f(InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: g */
    public boolean mo243578g() {
        return true;
    }

    /* renamed from: h */
    public boolean mo243579h() {
        return false;
    }

    /* renamed from: i */
    public boolean mo243580i() {
        return false;
    }

    /* renamed from: j */
    public boolean getHasTail() {
        return true;
    }

    @JvmName
    @NotNull
    /* renamed from: k */
    public TextStyle mo243582k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1505501495);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1505501495, i14, -1, "com.expediagroup.egds.components.core.model.mappin.EGDSMapPinType.<get-labelFont> (EGDSMapPinType.kt:16)");
        }
        TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228501i0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM32277c;
    }

    @JvmName
    /* renamed from: l */
    public long mo243583l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1374811492);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1374811492, i14, -1, "com.expediagroup.egds.components.core.model.mappin.EGDSMapPinType.<get-labelTextColor> (EGDSMapPinType.kt:17)");
        }
        long jM47038Lh = C18516a.f60310a.m47038Lh(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47038Lh;
    }

    @JvmName
    /* renamed from: m */
    public abstract long mo243584m(InterfaceC3048a interfaceC3048a, int i14);

    @JvmName
    /* renamed from: n */
    public abstract float mo243585n(InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: o */
    public boolean mo243586o() {
        return false;
    }

    @JvmName
    /* renamed from: p */
    public abstract float mo243587p(InterfaceC3048a interfaceC3048a, int i14);

    @JvmName
    /* renamed from: q */
    public abstract long mo243588q(InterfaceC3048a interfaceC3048a, int i14);

    @JvmName
    /* renamed from: r */
    public long mo243589r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1763561412);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1763561412, i14, -1, "com.expediagroup.egds.components.core.model.mappin.EGDSMapPinType.<get-selectedLabelTextColor> (EGDSMapPinType.kt:18)");
        }
        long jM47038Lh = C18516a.f60310a.m47038Lh(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47038Lh;
    }

    @JvmName
    /* renamed from: s */
    public abstract long mo243590s(InterfaceC3048a interfaceC3048a, int i14);

    @JvmName
    /* renamed from: t */
    public abstract float mo243591t(InterfaceC3048a interfaceC3048a, int i14);

    public AbstractC77646c() {
    }
}
