package sb3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import db3.C21585p;
import db3.EGDSColorTheme;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSProgressBarType.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, m122960d2 = {"Lsb3/k;", "", "", "color", "<init>", "(Ljava/lang/String;II)V", "d", "I", "getColor", "()I", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "fillColor", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sb3.k */
/* loaded from: classes7.dex */
public final class EnumC68186k {

    /* renamed from: e */
    public static final EnumC68186k f272785e = new EnumC68186k("MUTED", 0, C18376R.color.progress_bar__fill__muted__background_color);

    /* renamed from: f */
    public static final EnumC68186k f272786f = new EnumC68186k("POSITIVE", 1, C18376R.color.progress_bar__fill__positive__background_color);

    /* renamed from: g */
    public static final EnumC68186k f272787g = new EnumC68186k("STANDARD", 2, C18376R.color.progress_bar__fill__standard__background_color);

    /* renamed from: h */
    public static final /* synthetic */ EnumC68186k[] f272788h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f272789i;

    /* renamed from: d, reason: from kotlin metadata */
    public final int color;

    /* compiled from: EGDSProgressBarType.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272791a;

        static {
            int[] iArr = new int[EnumC68186k.values().length];
            try {
                iArr[EnumC68186k.f272785e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68186k.f272786f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68186k.f272787g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f272791a = iArr;
        }
    }

    static {
        EnumC68186k[] enumC68186kArrM213958a = m213958a();
        f272788h = enumC68186kArrM213958a;
        f272789i = EnumEntriesKt.m123683a(enumC68186kArrM213958a);
    }

    public EnumC68186k(String str, int i14, int i15) {
        this.color = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68186k[] m213958a() {
        return new EnumC68186k[]{f272785e, f272786f, f272787g};
    }

    public static EnumC68186k valueOf(String str) {
        return (EnumC68186k) Enum.valueOf(EnumC68186k.class, str);
    }

    public static EnumC68186k[] values() {
        return (EnumC68186k[]) f272788h.clone();
    }

    @JvmName
    /* renamed from: b */
    public final long m213959b(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM108770a;
        interfaceC3048a.mo12271u(-1742032755);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1742032755, i14, -1, "com.expediagroup.egds.components.core.model.EGDSProgressBarType.<get-fillColor> (EGDSProgressBarType.kt:16)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f272791a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(193399782);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.color, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(193472942);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPositive()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.color, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(1530232815);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(193538445);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.color, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }
}
