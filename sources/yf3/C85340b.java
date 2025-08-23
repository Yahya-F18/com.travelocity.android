package yf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC48044go;
import md0.EnumC50124qp;
import md0.EnumC51969zo;
import org.jetbrains.annotations.NotNull;
import yf3.AbstractC85339a;

/* compiled from: BookingServicingScreen.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lmd0/zo;", "", "b", "(Lmd0/zo;)Ljava/lang/String;", "Lmd0/qp;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/qp;)Ljava/lang/String;", "Lmd0/go;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/go;)Ljava/lang/String;", "common_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yf3.b */
/* loaded from: classes6.dex */
public final class C85340b {

    /* compiled from: BookingServicingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yf3.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f352219a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f352220b;

        static {
            int[] iArr = new int[EnumC51969zo.values().length];
            try {
                iArr[EnumC51969zo.f207761i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC51969zo.f207759g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC51969zo.f207760h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f352219a = iArr;
            int[] iArr2 = new int[EnumC48044go.values().length];
            try {
                iArr2[EnumC48044go.f191811i.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC48044go.f191809g.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC48044go.f191810h.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f352220b = iArr2;
        }
    }

    /* renamed from: a */
    public static final String m268172a(@NotNull EnumC48044go enumC48044go) {
        Intrinsics.checkNotNullParameter(enumC48044go, "<this>");
        int i14 = a.f352220b[enumC48044go.ordinal()];
        if (i14 == 1) {
            return AbstractC85339a.d.f352214b.getRoute();
        }
        if (i14 == 2) {
            return AbstractC85339a.b.f352212b.getRoute();
        }
        if (i14 != 3) {
            return null;
        }
        return AbstractC85339a.c.f352213b.getRoute();
    }

    /* renamed from: b */
    public static final String m268173b(@NotNull EnumC51969zo enumC51969zo) {
        Intrinsics.checkNotNullParameter(enumC51969zo, "<this>");
        int i14 = a.f352219a[enumC51969zo.ordinal()];
        if (i14 == 1) {
            return AbstractC85339a.g.f352217b.getRoute();
        }
        if (i14 == 2) {
            return AbstractC85339a.e.f352215b.getRoute();
        }
        if (i14 != 3) {
            return null;
        }
        return AbstractC85339a.f.f352216b.getRoute();
    }

    /* renamed from: c */
    public static final String m268174c(@NotNull EnumC50124qp enumC50124qp) {
        Intrinsics.checkNotNullParameter(enumC50124qp, "<this>");
        if (enumC50124qp == EnumC50124qp.f198529g) {
            return AbstractC85339a.a.f352211b.getRoute();
        }
        return null;
    }
}
