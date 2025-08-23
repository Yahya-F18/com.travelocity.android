package fd3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSSpacing.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Lfd3/c;", "", "<init>", "(Ljava/lang/String;I)V", "Lfd3/e;", "theme", "Ll2/h;", "b", "(Lfd3/e;Landroidx/compose/runtime/a;I)F", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fd3.c */
/* loaded from: classes7.dex */
public final class EnumC27032c {

    /* renamed from: d */
    public static final EnumC27032c f99103d = new EnumC27032c("MEDIUM", 0);

    /* renamed from: e */
    public static final EnumC27032c f99104e = new EnumC27032c("LARGE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC27032c[] f99105f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f99106g;

    /* compiled from: EGDSSpacing.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: fd3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99107a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f99108b;

        static {
            int[] iArr = new int[EnumC27034e.values().length];
            try {
                iArr[EnumC27034e.f99118d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC27034e.f99119e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC27034e.f99120f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f99107a = iArr;
            int[] iArr2 = new int[EnumC27032c.values().length];
            try {
                iArr2[EnumC27032c.f99103d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC27032c.f99104e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f99108b = iArr2;
        }
    }

    static {
        EnumC27032c[] enumC27032cArrM80224a = m80224a();
        f99105f = enumC27032cArrM80224a;
        f99106g = EnumEntriesKt.m123683a(enumC27032cArrM80224a);
    }

    public EnumC27032c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27032c[] m80224a() {
        return new EnumC27032c[]{f99103d, f99104e};
    }

    public static EnumC27032c valueOf(String str) {
        return (EnumC27032c) Enum.valueOf(EnumC27032c.class, str);
    }

    public static EnumC27032c[] values() {
        return (EnumC27032c[]) f99105f.clone();
    }

    @Deprecated
    /* renamed from: b */
    public final float m80225b(@NotNull EnumC27034e theme, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48232P5;
        Intrinsics.checkNotNullParameter(theme, "theme");
        interfaceC3048a.mo12271u(-1943787831);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1943787831, i14, -1, "com.expediagroup.egds.components.core.model.spacing.EGDSSpacing.Layout.Vertical.dp (EGDSSpacing.kt:40)");
        }
        int i15 = a.f99108b[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(160047254);
            int i16 = a.f99107a[theme.ordinal()];
            if (i16 == 1) {
                interfaceC3048a.mo12271u(1529186569);
                fM48232P5 = C18518c.f60317a.m48232P5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048a.mo12271u(1529189737);
                fM48232P5 = C18518c.f60317a.m48232P5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048a.mo12271u(1529134762);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1529192937);
                fM48232P5 = C18518c.f60317a.m48232P5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1529134762);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(160460825);
            int i17 = a.f99107a[theme.ordinal()];
            if (i17 == 1) {
                interfaceC3048a.mo12271u(1529199912);
                fM48232P5 = C18518c.f60317a.m48224O5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i17 == 2) {
                interfaceC3048a.mo12271u(1529203048);
                fM48232P5 = C18518c.f60317a.m48224O5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i17 != 3) {
                    interfaceC3048a.mo12271u(1529134762);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1529206216);
                fM48232P5 = C18518c.f60317a.m48224O5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48232P5;
    }
}
