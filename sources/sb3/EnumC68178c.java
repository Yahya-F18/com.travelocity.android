package sb3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.tokens.C18518c;
import hc3.C31834a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSCardAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lsb3/c;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/foundation/j;", "b", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "borderStroke", "d", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.c */
/* loaded from: classes7.dex */
public final class EnumC68178c {

    /* renamed from: d */
    public static final EnumC68178c f272727d = new EnumC68178c(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC68178c f272728e = new EnumC68178c(OneKeyLoyaltyFragment.DEFAULT, 1);

    /* renamed from: f */
    public static final EnumC68178c f272729f = new EnumC68178c("PLACEHOLDER", 2);

    /* renamed from: g */
    public static final EnumC68178c f272730g = new EnumC68178c("SELECTED", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC68178c[] f272731h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f272732i;

    /* compiled from: EGDSCardAttributes.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272733a;

        static {
            int[] iArr = new int[EnumC68178c.values().length];
            try {
                iArr[EnumC68178c.f272727d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68178c.f272729f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68178c.f272728e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC68178c.f272730g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f272733a = iArr;
        }
    }

    static {
        EnumC68178c[] enumC68178cArrM213911a = m213911a();
        f272731h = enumC68178cArrM213911a;
        f272732i = EnumEntriesKt.m123683a(enumC68178cArrM213911a);
    }

    public EnumC68178c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68178c[] m213911a() {
        return new EnumC68178c[]{f272727d, f272728e, f272729f, f272730g};
    }

    public static EnumC68178c valueOf(String str) {
        return (EnumC68178c) Enum.valueOf(EnumC68178c.class, str);
    }

    public static EnumC68178c[] values() {
        return (EnumC68178c[]) f272731h.clone();
    }

    @JvmName
    /* renamed from: b */
    public final BorderStroke m213912b(InterfaceC3048a interfaceC3048a, int i14) {
        BorderStroke c1959jM7183a;
        interfaceC3048a.mo12271u(79207473);
        if (C3049b.m12463J()) {
            C3049b.m12472S(79207473, i14, -1, "com.expediagroup.egds.components.core.model.EGDSCardBorder.<get-borderStroke> (EGDSCardAttributes.kt:151)");
        }
        int i15 = a.f272733a[ordinal()];
        if (i15 == 1 || i15 == 2) {
            interfaceC3048a.mo12271u(-1973591505);
            interfaceC3048a.mo12262r();
            c1959jM7183a = null;
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(-1973393632);
            c1959jM7183a = C1962k.m7183a(C18518c.f60317a.m48107A0(interfaceC3048a, C18518c.f60318b), C31834a.f119640a.m94472b(interfaceC3048a, 6));
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4) {
                interfaceC3048a.mo12271u(1183049157);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-1973180321);
            c1959jM7183a = C1962k.m7183a(C18518c.f60317a.m48155G0(interfaceC3048a, C18518c.f60318b), C31834a.f119640a.m94475e(interfaceC3048a, 6));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c1959jM7183a;
    }
}
