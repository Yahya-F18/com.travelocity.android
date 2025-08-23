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
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Lfd3/b;", "", "<init>", "(Ljava/lang/String;I)V", "Lfd3/e;", "theme", "Ll2/h;", "b", "(Lfd3/e;Landroidx/compose/runtime/a;I)F", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fd3.b */
/* loaded from: classes7.dex */
public final class EnumC27031b {

    /* renamed from: d */
    public static final EnumC27031b f99097d = new EnumC27031b("SMALL", 0);

    /* renamed from: e */
    public static final EnumC27031b f99098e = new EnumC27031b("LARGE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC27031b[] f99099f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f99100g;

    /* compiled from: EGDSSpacing.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: fd3.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99101a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f99102b;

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
            f99101a = iArr;
            int[] iArr2 = new int[EnumC27031b.values().length];
            try {
                iArr2[EnumC27031b.f99097d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            f99102b = iArr2;
        }
    }

    static {
        EnumC27031b[] enumC27031bArrM80222a = m80222a();
        f99099f = enumC27031bArrM80222a;
        f99100g = EnumEntriesKt.m123683a(enumC27031bArrM80222a);
    }

    public EnumC27031b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27031b[] m80222a() {
        return new EnumC27031b[]{f99097d, f99098e};
    }

    public static EnumC27031b valueOf(String str) {
        return (EnumC27031b) Enum.valueOf(EnumC27031b.class, str);
    }

    public static EnumC27031b[] values() {
        return (EnumC27031b[]) f99099f.clone();
    }

    /* renamed from: b */
    public final float m80223b(@NotNull EnumC27034e theme, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48208M5;
        Intrinsics.checkNotNullParameter(theme, "theme");
        interfaceC3048a.mo12271u(1484191096);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1484191096, i14, -1, "com.expediagroup.egds.components.core.model.spacing.EGDSSpacing.Layout.MinPageMargin.dp (EGDSSpacing.kt:110)");
        }
        if (a.f99102b[ordinal()] == 1) {
            interfaceC3048a.mo12271u(-403161981);
            int i15 = a.f99101a[theme.ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(264092524);
                fM48208M5 = C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(264095948);
                fM48208M5 = C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 3) {
                    interfaceC3048a.mo12271u(263947493);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(264099404);
                fM48208M5 = C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-402725501);
            int i16 = a.f99101a[theme.ordinal()];
            if (i16 == 1) {
                interfaceC3048a.mo12271u(264106604);
                fM48208M5 = C18518c.f60317a.m48208M5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048a.mo12271u(264110028);
                fM48208M5 = C18518c.f60317a.m48208M5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048a.mo12271u(263947493);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(264113484);
                fM48208M5 = C18518c.f60317a.m48208M5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48208M5;
    }
}
