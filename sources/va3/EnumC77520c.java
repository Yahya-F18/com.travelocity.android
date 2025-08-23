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
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m122960d2 = {"Lva3/c;", "", "<init>", "(Ljava/lang/String;I)V", "Ll2/h;", "b", "(Landroidx/compose/runtime/a;I)F", "value", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: va3.c */
/* loaded from: classes7.dex */
public final class EnumC77520c {

    /* renamed from: d */
    public static final EnumC77520c f316076d = new EnumC77520c("MEDIUM", 0);

    /* renamed from: e */
    public static final EnumC77520c f316077e = new EnumC77520c("LARGE", 1);

    /* renamed from: f */
    public static final EnumC77520c f316078f = new EnumC77520c(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC77520c[] f316079g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f316080h;

    /* compiled from: EGDSLayoutSpacing.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: va3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f316081a;

        static {
            int[] iArr = new int[EnumC77520c.values().length];
            try {
                iArr[EnumC77520c.f316076d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77520c.f316077e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC77520c.f316078f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f316081a = iArr;
        }
    }

    static {
        EnumC77520c[] enumC77520cArrM243253a = m243253a();
        f316079g = enumC77520cArrM243253a;
        f316080h = EnumEntriesKt.m123683a(enumC77520cArrM243253a);
    }

    public EnumC77520c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77520c[] m243253a() {
        return new EnumC77520c[]{f316076d, f316077e, f316078f};
    }

    public static EnumC77520c valueOf(String str) {
        return (EnumC77520c) Enum.valueOf(EnumC77520c.class, str);
    }

    public static EnumC77520c[] values() {
        return (EnumC77520c[]) f316079g.clone();
    }

    @JvmName
    /* renamed from: b */
    public final float m243254b(InterfaceC3048a interfaceC3048a, int i14) {
        float fMo228542b;
        interfaceC3048a.mo12271u(1543256047);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1543256047, i14, -1, "com.expediagroup.egds.components.core.composables.layout.EGDSLayoutSpacing.Horizontal.<get-value> (EGDSLayoutSpacing.kt:27)");
        }
        int i15 = a.f316081a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(799505522);
            fMo228542b = ((AbstractC72524h) interfaceC3048a.mo12231e(C21585p.m63425f())).mo228542b(interfaceC3048a, AbstractC72524h.f292899a);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(799508337);
            fMo228542b = ((AbstractC72524h) interfaceC3048a.mo12231e(C21585p.m63425f())).mo228541a(interfaceC3048a, AbstractC72524h.f292899a);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(799477626);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(799509916);
            interfaceC3048a.mo12262r();
            fMo228542b = C42759h.m134762p(0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo228542b;
    }
}
