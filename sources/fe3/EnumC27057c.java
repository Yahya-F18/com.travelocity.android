package fe3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamThemedRateTemplate.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lfe3/c;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "i", "textColorEmphasis", "d", "e", PhoneLaunchActivity.TAG, "g", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fe3.c */
/* loaded from: classes8.dex */
public final class EnumC27057c {

    /* renamed from: d */
    public static final EnumC27057c f99202d = new EnumC27057c(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC27057c f99203e = new EnumC27057c("POSITIVE", 1);

    /* renamed from: f */
    public static final EnumC27057c f99204f = new EnumC27057c("NEGATIVE", 2);

    /* renamed from: g */
    public static final EnumC27057c f99205g = new EnumC27057c("NEUTRAL", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC27057c[] f99206h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f99207i;

    /* compiled from: EGDSTeamThemedRateTemplate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fe3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99208a;

        static {
            int[] iArr = new int[EnumC27057c.values().length];
            try {
                iArr[EnumC27057c.f99202d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC27057c.f99203e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC27057c.f99204f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC27057c.f99205g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f99208a = iArr;
        }
    }

    static {
        EnumC27057c[] enumC27057cArrM80314a = m80314a();
        f99206h = enumC27057cArrM80314a;
        f99207i = EnumEntriesKt.m123683a(enumC27057cArrM80314a);
    }

    public EnumC27057c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27057c[] m80314a() {
        return new EnumC27057c[]{f99202d, f99203e, f99204f, f99205g};
    }

    public static EnumC27057c valueOf(String str) {
        return (EnumC27057c) Enum.valueOf(EnumC27057c.class, str);
    }

    public static EnumC27057c[] values() {
        return (EnumC27057c[]) f99206h.clone();
    }

    @JvmName
    /* renamed from: b */
    public final long m80315b(InterfaceC3048a interfaceC3048a, int i14) {
        long jM80319c;
        interfaceC3048a.mo12271u(-2127187682);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2127187682, i14, -1, "com.expediagroup.egds.components.lodging.model.attributes.EGDSTeamRateTemplatePriceTheme.<get-backgroundColor> (EGDSTeamThemedRateTemplate.kt:32)");
        }
        int i15 = a.f99208a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(982553345);
            jM80319c = C27058d.f99209a.m80319c(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(982556034);
            jM80319c = C27058d.f99209a.m80325i(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(982558754);
            jM80319c = C27058d.f99209a.m80321e(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4) {
                interfaceC3048a.mo12271u(982551500);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(982561441);
            jM80319c = C27058d.f99209a.m80323g(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM80319c;
    }

    @JvmName
    /* renamed from: i */
    public final long m80316i(InterfaceC3048a interfaceC3048a, int i14) {
        long jM80320d;
        interfaceC3048a.mo12271u(-1817049320);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1817049320, i14, -1, "com.expediagroup.egds.components.lodging.model.attributes.EGDSTeamRateTemplatePriceTheme.<get-textColorEmphasis> (EGDSTeamThemedRateTemplate.kt:41)");
        }
        int i15 = a.f99208a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-1985121882);
            jM80320d = C27058d.f99209a.m80320d(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-1985119129);
            jM80320d = C27058d.f99209a.m80326j(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(-1985116345);
            jM80320d = C27058d.f99209a.m80322f(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4) {
                interfaceC3048a.mo12271u(-1985123721);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-1985113594);
            jM80320d = C27058d.f99209a.m80324h(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM80320d;
    }
}
