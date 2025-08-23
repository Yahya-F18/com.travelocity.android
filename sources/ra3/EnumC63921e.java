package ra3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.tokens.C18516a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DayTemplateParameters.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Lra3/e;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", OTUXParamsKeys.OT_UX_TEXT_COLOR, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ra3.e */
/* loaded from: classes7.dex */
public final class EnumC63921e {

    /* renamed from: d */
    public static final EnumC63921e f254905d = new EnumC63921e(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC63921e f254906e = new EnumC63921e("EMPHASIS", 1);

    /* renamed from: f */
    public static final EnumC63921e f254907f = new EnumC63921e("MUTED", 2);

    /* renamed from: g */
    public static final EnumC63921e f254908g = new EnumC63921e("ACTION", 3);

    /* renamed from: h */
    public static final EnumC63921e f254909h = new EnumC63921e("INVERSE", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC63921e[] f254910i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f254911j;

    /* compiled from: DayTemplateParameters.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ra3.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f254912a;

        static {
            int[] iArr = new int[EnumC63921e.values().length];
            try {
                iArr[EnumC63921e.f254905d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63921e.f254906e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC63921e.f254907f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC63921e.f254908g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC63921e.f254909h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f254912a = iArr;
        }
    }

    static {
        EnumC63921e[] enumC63921eArrM198802a = m198802a();
        f254910i = enumC63921eArrM198802a;
        f254911j = EnumEntriesKt.m123683a(enumC63921eArrM198802a);
    }

    public EnumC63921e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63921e[] m198802a() {
        return new EnumC63921e[]{f254905d, f254906e, f254907f, f254908g, f254909h};
    }

    public static EnumC63921e valueOf(String str) {
        return (EnumC63921e) Enum.valueOf(EnumC63921e.class, str);
    }

    public static EnumC63921e[] values() {
        return (EnumC63921e[]) f254910i.clone();
    }

    @JvmName
    /* renamed from: b */
    public final long m198803b(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46993Jo;
        interfaceC3048a.mo12271u(1227382285);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1227382285, i14, -1, "com.expediagroup.egds.components.core.composables.dayTemplates.EGDSDayTemplateTheme.<get-textColor> (DayTemplateParameters.kt:18)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f254912a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-201339237);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-201267813);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(-201199458);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46915Go(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 4) {
            interfaceC3048a.mo12271u(-201132746);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46759Ao(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 5) {
                interfaceC3048a.mo12271u(1240411004);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-201057478);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSecondary()) : null;
            jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46837Do(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46993Jo;
    }
}
