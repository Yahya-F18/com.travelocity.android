package sc3;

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
/* compiled from: EGDSLayoutBackground.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nj\u0002\b\fj\u0002\b\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, m122960d2 = {"Lsc3/a;", "", "", "resId", "<init>", "(Ljava/lang/String;II)V", "d", "I", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "color", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sc3.a */
/* loaded from: classes7.dex */
public final class EnumC68243a {

    /* renamed from: e */
    public static final EnumC68243a f273105e = new EnumC68243a("PRIMARY", 0, C18376R.color.view__primary__background_color);

    /* renamed from: f */
    public static final EnumC68243a f273106f = new EnumC68243a("SECONDARY", 1, C18376R.color.view__secondary__background_color);

    /* renamed from: g */
    public static final /* synthetic */ EnumC68243a[] f273107g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f273108h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int resId;

    /* compiled from: EGDSLayoutBackground.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sc3.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f273110a;

        static {
            int[] iArr = new int[EnumC68243a.values().length];
            try {
                iArr[EnumC68243a.f273105e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68243a.f273106f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f273110a = iArr;
        }
    }

    static {
        EnumC68243a[] enumC68243aArrM214128a = m214128a();
        f273107g = enumC68243aArrM214128a;
        f273108h = EnumEntriesKt.m123683a(enumC68243aArrM214128a);
    }

    public EnumC68243a(String str, int i14, int i15) {
        this.resId = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68243a[] m214128a() {
        return new EnumC68243a[]{f273105e, f273106f};
    }

    public static EnumC68243a valueOf(String str) {
        return (EnumC68243a) Enum.valueOf(EnumC68243a.class, str);
    }

    public static EnumC68243a[] values() {
        return (EnumC68243a[]) f273107g.clone();
    }

    @JvmName
    /* renamed from: b */
    public final long m214129b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1289148377);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1289148377, i14, -1, "com.expediagroup.egds.components.core.model.layout.EGDSLayoutBackground.<get-color> (EGDSLayoutBackground.kt:15)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f273110a[ordinal()];
        Color colorM13116j = null;
        if (i15 != 1) {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (eGDSColorTheme != null) {
                colorM13116j = Color.m13116j(eGDSColorTheme.getSurfaceContainerVariant());
            }
        } else if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(eGDSColorTheme.getSurface());
        }
        long jM108770a = colorM13116j == null ? C36377f.m108770a(this.resId, interfaceC3048a, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }
}
