package yi2;

import aj2.InterfaceC1111s1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicCheckBox;
import jc3.C36494c;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xi2.C83023b;

/* compiled from: BasicCheckbox.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u0000H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0018*\u00020\u0000H\u0001¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lge/u;", "egdsBasicCheckBox", "Laj2/s1;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Ltz2/v;", "tracking", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lge/u;Laj2/s1;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lmd0/kl0;", "Ln0/i1;", "Lw1/a;", "j", "(Lmd0/kl0;Landroidx/compose/runtime/a;I)Ln0/i1;", "", "i", "(Ljava/lang/Boolean;Landroidx/compose/runtime/a;I)Ln0/i1;", "h", "(Lw1/a;)Ljava/lang/Boolean;", "isChecked", "k", "(Ltz2/v;Ljava/lang/Boolean;Lge/u;)V", "Lke/l;", PhoneLaunchActivity.TAG, "(Lge/u;)Lke/l;", "g", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yi2.c */
/* loaded from: classes2.dex */
public final class C85516c {

    /* compiled from: BasicCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yi2.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f352895a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f352896b;

        static {
            int[] iArr = new int[kl0.values().length];
            try {
                iArr[kl0.f194392g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kl0.f194394i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f352895a = iArr;
            int[] iArr2 = new int[EnumC78664a.values().length];
            try {
                iArr2[EnumC78664a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC78664a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f352896b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b3  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268725c(@org.jetbrains.annotations.NotNull final ge.EgdsBasicCheckBox r21, @org.jetbrains.annotations.NotNull final aj2.InterfaceC1111s1 r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yi2.C85516c.m268725c(ge.u, aj2.s1, androidx.compose.ui.Modifier, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m268726d(InterfaceC53449i1 interfaceC53449i1, C83023b c83023b, InterfaceC74590v interfaceC74590v, EgdsBasicCheckBox egdsBasicCheckBox, InterfaceC1111s1 interfaceC1111s1, String str, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        Boolean boolM268730h = m268730h(it);
        if (c83023b != null) {
            c83023b.m262121m(boolM268730h);
        }
        m268733k(interfaceC74590v, boolM268730h, egdsBasicCheckBox);
        interfaceC1111s1.mo3569l1(str, c83023b);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m268727e(EgdsBasicCheckBox egdsBasicCheckBox, InterfaceC1111s1 interfaceC1111s1, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268725c(egdsBasicCheckBox, interfaceC1111s1, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final ClientSideAnalytics m268728f(@NotNull EgdsBasicCheckBox egdsBasicCheckBox) {
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;
        Intrinsics.checkNotNullParameter(egdsBasicCheckBox, "<this>");
        EgdsBasicCheckBox.CheckedAnalytics checkedAnalytics = egdsBasicCheckBox.getCheckedAnalytics();
        if (checkedAnalytics == null || (clientSideIncludeURLsAnalytics = checkedAnalytics.getClientSideIncludeURLsAnalytics()) == null) {
            return null;
        }
        return clientSideIncludeURLsAnalytics.getClientSideAnalytics();
    }

    /* renamed from: g */
    public static final ClientSideAnalytics m268729g(@NotNull EgdsBasicCheckBox egdsBasicCheckBox) {
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;
        Intrinsics.checkNotNullParameter(egdsBasicCheckBox, "<this>");
        EgdsBasicCheckBox.UncheckedAnalytics uncheckedAnalytics = egdsBasicCheckBox.getUncheckedAnalytics();
        if (uncheckedAnalytics == null || (clientSideIncludeURLsAnalytics = uncheckedAnalytics.getClientSideIncludeURLsAnalytics()) == null) {
            return null;
        }
        return clientSideIncludeURLsAnalytics.getClientSideAnalytics();
    }

    /* renamed from: h */
    public static final Boolean m268730h(EnumC78664a enumC78664a) {
        int i14 = a.f352896b[enumC78664a.ordinal()];
        if (i14 == 1) {
            return Boolean.TRUE;
        }
        if (i14 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    /* renamed from: i */
    public static final InterfaceC53449i1<EnumC78664a> m268731i(Boolean bool, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1487026732);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1487026732, i14, -1, "com.eg.shareduicomponents.offersinquiry.components.toToggleableState (BasicCheckbox.kt:74)");
        }
        InterfaceC53449i1<EnumC78664a> interfaceC53449i1M109052c = Intrinsics.m123810e(bool, Boolean.TRUE) ? C36494c.m109052c() : Intrinsics.m123810e(bool, Boolean.FALSE) ? C36494c.m109051b() : C36494c.m109050a();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1M109052c;
    }

    /* renamed from: j */
    public static final InterfaceC53449i1<EnumC78664a> m268732j(kl0 kl0Var, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1660354217);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1660354217, i14, -1, "com.eg.shareduicomponents.offersinquiry.components.toToggleableState (BasicCheckbox.kt:65)");
        }
        int i15 = kl0Var != null ? a.f352895a[kl0Var.ordinal()] : -1;
        InterfaceC53449i1<EnumC78664a> interfaceC53449i1M109050a = i15 != 1 ? i15 != 2 ? C36494c.m109050a() : C36494c.m109051b() : C36494c.m109052c();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1M109050a;
    }

    /* renamed from: k */
    public static final void m268733k(InterfaceC74590v interfaceC74590v, Boolean bool, EgdsBasicCheckBox egdsBasicCheckBox) {
        C68042r.m213549l(interfaceC74590v, Intrinsics.m123810e(bool, Boolean.TRUE) ? m268728f(egdsBasicCheckBox) : m268729g(egdsBasicCheckBox));
    }
}
