package fe3;

import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamThemedRateTemplate.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfe3/a;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/graphics/f2;", "b", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", "backgroundShape", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fe3.a */
/* loaded from: classes8.dex */
public final class EnumC27055a {

    /* renamed from: e */
    public static final EnumC27055a f99191e = new EnumC27055a("ROUNDED", 0);

    /* renamed from: f */
    public static final EnumC27055a f99192f = new EnumC27055a("CIRCLE", 1);

    /* renamed from: g */
    public static final EnumC27055a f99193g = new EnumC27055a("FLAT", 2);

    /* renamed from: h */
    public static final /* synthetic */ EnumC27055a[] f99194h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f99195i;

    /* compiled from: EGDSTeamThemedRateTemplate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fe3.a$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99196a;

        static {
            int[] iArr = new int[EnumC27055a.values().length];
            try {
                iArr[EnumC27055a.f99191e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC27055a.f99192f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC27055a.f99193g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f99196a = iArr;
        }
    }

    static {
        EnumC27055a[] enumC27055aArrM80311a = m80311a();
        f99194h = enumC27055aArrM80311a;
        f99195i = EnumEntriesKt.m123683a(enumC27055aArrM80311a);
        INSTANCE = new Companion(null);
    }

    public EnumC27055a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27055a[] m80311a() {
        return new EnumC27055a[]{f99191e, f99192f, f99193g};
    }

    public static EnumC27055a valueOf(String str) {
        return (EnumC27055a) Enum.valueOf(EnumC27055a.class, str);
    }

    public static EnumC27055a[] values() {
        return (EnumC27055a[]) f99194h.clone();
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final InterfaceC3172f2 m80312b(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3172f2 interfaceC3172f2M8718b;
        interfaceC3048a.mo12271u(2137010459);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2137010459, i14, -1, "com.expediagroup.egds.components.lodging.model.attributes.EGDSTeamRateTemplateBackgroundShape.<get-backgroundShape> (EGDSTeamThemedRateTemplate.kt:57)");
        }
        int i15 = b.f99196a[ordinal()];
        if (i15 == 1) {
            interfaceC3172f2M8718b = C2329e.m8718b(15);
        } else if (i15 == 2) {
            interfaceC3172f2M8718b = C2329e.m8723g();
        } else {
            if (i15 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3172f2M8718b = C3220s1.m13574a();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC3172f2M8718b;
    }
}
