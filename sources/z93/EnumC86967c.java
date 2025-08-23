package z93;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSCardAttributesCheckout.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lz93/c;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/foundation/j;", "b", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "borderStroke", "d", "e", PhoneLaunchActivity.TAG, "g", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z93.c */
/* loaded from: classes7.dex */
public final class EnumC86967c {

    /* renamed from: d */
    public static final EnumC86967c f359239d = new EnumC86967c(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC86967c f359240e = new EnumC86967c(OneKeyLoyaltyFragment.DEFAULT, 1);

    /* renamed from: f */
    public static final EnumC86967c f359241f = new EnumC86967c("PLACEHOLDER", 2);

    /* renamed from: g */
    public static final EnumC86967c f359242g = new EnumC86967c("SELECTED", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC86967c[] f359243h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f359244i;

    /* compiled from: EGDSCardAttributesCheckout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: z93.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f359245a;

        static {
            int[] iArr = new int[EnumC86967c.values().length];
            try {
                iArr[EnumC86967c.f359239d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC86967c.f359241f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC86967c.f359240e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC86967c.f359242g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f359245a = iArr;
        }
    }

    static {
        EnumC86967c[] enumC86967cArrM272957a = m272957a();
        f359243h = enumC86967cArrM272957a;
        f359244i = EnumEntriesKt.m123683a(enumC86967cArrM272957a);
    }

    public EnumC86967c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86967c[] m272957a() {
        return new EnumC86967c[]{f359239d, f359240e, f359241f, f359242g};
    }

    public static EnumC86967c valueOf(String str) {
        return (EnumC86967c) Enum.valueOf(EnumC86967c.class, str);
    }

    public static EnumC86967c[] values() {
        return (EnumC86967c[]) f359243h.clone();
    }

    @JvmName
    /* renamed from: b */
    public final BorderStroke m272958b(InterfaceC3048a interfaceC3048a, int i14) {
        BorderStroke borderStrokeM7183a;
        interfaceC3048a.mo12271u(138730067);
        if (C3049b.m12463J()) {
            C3049b.m12472S(138730067, i14, -1, "com.expediagroup.egds.components.checkout.models.card.EGDSCardBorderCheckout.<get-borderStroke> (EGDSCardAttributesCheckout.kt:151)");
        }
        int i15 = a.f359245a[ordinal()];
        if (i15 == 1 || i15 == 2) {
            interfaceC3048a.mo12271u(715946595);
            interfaceC3048a.mo12262r();
            borderStrokeM7183a = null;
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(716144716);
            borderStrokeM7183a = C1962k.m7183a(C18518c.f60317a.m48107A0(interfaceC3048a, C18518c.f60318b), C86968d.f359246a.m272960b(interfaceC3048a, 6));
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4) {
                interfaceC3048a.mo12271u(-392765647);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(716365963);
            borderStrokeM7183a = C1962k.m7183a(C18518c.f60317a.m48155G0(interfaceC3048a, C18518c.f60318b), C86968d.f359246a.m272962d(interfaceC3048a, 6));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }
}
