package va3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import db3.C21585p;
import kotlin.AbstractC72524h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSLayoutSpacing.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m122960d2 = {"Lva3/e;", "", "<init>", "(Ljava/lang/String;I)V", "Ll2/h;", "b", "(Landroidx/compose/runtime/a;I)F", "value", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: va3.e */
/* loaded from: classes7.dex */
public final class EnumC77522e {

    /* renamed from: d */
    public static final EnumC77522e f316088d = new EnumC77522e("MEDIUM", 0);

    /* renamed from: e */
    public static final EnumC77522e f316089e = new EnumC77522e("LARGE", 1);

    /* renamed from: f */
    public static final EnumC77522e f316090f = new EnumC77522e(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC77522e[] f316091g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f316092h;

    /* compiled from: EGDSLayoutSpacing.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: va3.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f316093a;

        static {
            int[] iArr = new int[EnumC77522e.values().length];
            try {
                iArr[EnumC77522e.f316088d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77522e.f316089e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC77522e.f316090f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f316093a = iArr;
        }
    }

    static {
        EnumC77522e[] enumC77522eArrM243257a = m243257a();
        f316091g = enumC77522eArrM243257a;
        f316092h = EnumEntriesKt.m123683a(enumC77522eArrM243257a);
    }

    public EnumC77522e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77522e[] m243257a() {
        return new EnumC77522e[]{f316088d, f316089e, f316090f};
    }

    public static EnumC77522e valueOf(String str) {
        return (EnumC77522e) Enum.valueOf(EnumC77522e.class, str);
    }

    public static EnumC77522e[] values() {
        return (EnumC77522e[]) f316091g.clone();
    }

    @JvmName
    /* renamed from: b */
    public final float m243258b(InterfaceC3048a interfaceC3048a, int i14) {
        float fMo228546f;
        interfaceC3048a.mo12271u(-197842979);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-197842979, i14, -1, "com.expediagroup.egds.components.core.composables.layout.EGDSLayoutSpacing.Vertical.<get-value> (EGDSLayoutSpacing.kt:14)");
        }
        int i15 = a.f316093a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-1896514685);
            fMo228546f = ((AbstractC72524h) interfaceC3048a.mo12231e(C21585p.m63425f())).mo228546f(interfaceC3048a, AbstractC72524h.f292899a);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-1896511902);
            fMo228546f = ((AbstractC72524h) interfaceC3048a.mo12231e(C21585p.m63425f())).mo228545e(interfaceC3048a, AbstractC72524h.f292899a);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(-1896530868);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-1896510354);
            interfaceC3048a.mo12262r();
            fMo228546f = C42759h.m134762p(0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo228546f;
    }
}
