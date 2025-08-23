package sp1;

import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.C20502s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42759h;
import p396l2.C42769r;

/* compiled from: CoachMarkUtils.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsp1/f;", "initialValue", "Lsp1/e;", "position", "Lkotlin/Function1;", "", "onStateChanged", "", "uniqueCoachMarkKey", "Lsp1/h;", "d", "(Lsp1/f;Lsp1/e;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lsp1/h;", "Ll2/r;", "Ld1/m;", PhoneLaunchActivity.TAG, "(JLandroidx/compose/runtime/a;I)J", "coachMarkSize", "Ld1/g;", "b", "(Lsp1/e;JLandroidx/compose/runtime/a;I)J", "Landroidx/compose/ui/Modifier;", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sp1.j */
/* loaded from: classes18.dex */
public final class C69532j {

    /* compiled from: CoachMarkUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sp1.j$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f278689a;

        static {
            int[] iArr = new int[EnumC69527e.values().length];
            try {
                iArr[EnumC69527e.f278677e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC69527e.f278676d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f278689a = iArr;
        }
    }

    /* renamed from: b */
    public static final long m217158b(@NotNull EnumC69527e calculateTriangleOffset, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(calculateTriangleOffset, "$this$calculateTriangleOffset");
        interfaceC3048a.mo12271u(-205631540);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-205631540, i14, -1, "com.eg.shareduicomponents.coachmark.calculateTriangleOffset (CoachMarkUtils.kt:36)");
        }
        float fMo217140b = ((AbstractC69523a) interfaceC3048a.mo12231e(C69525c.m217148c())).mo217140b(interfaceC3048a, 0);
        float fMo217145g = ((AbstractC69523a) interfaceC3048a.mo12231e(C69525c.m217148c())).mo217145g(interfaceC3048a, 0);
        float fM61966g = C21067m.m61966g(j14);
        int i15 = a.f278689a[calculateTriangleOffset.ordinal()];
        long jM61909a = i15 != 1 ? i15 != 2 ? C21062h.m61909a(0.0f, 0.0f) : C21062h.m61909a(fMo217140b, fM61966g) : C21062h.m61909a(fMo217140b, -fMo217145g);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM61909a;
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m217159c(@NotNull Modifier offset, long j14) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return offset.then(C2066z0.m7643d(Modifier.INSTANCE, C42759h.m134762p(C21061g.m61896m(j14)), C42759h.m134762p(C21061g.m61897n(j14))));
    }

    @NotNull
    /* renamed from: d */
    public static final C69530h m217160d(EnumC69528f enumC69528f, EnumC69527e enumC69527e, Function1<? super EnumC69528f, Unit> function1, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1077198663);
        if ((i15 & 1) != 0) {
            enumC69528f = EnumC69528f.f278680d;
        }
        EnumC69528f enumC69528f2 = enumC69528f;
        if ((i15 & 2) != 0) {
            enumC69527e = EnumC69527e.f278676d;
        }
        EnumC69527e enumC69527e2 = enumC69527e;
        if ((i15 & 4) != 0) {
            interfaceC3048a.mo12271u(-2004023887);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sp1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69532j.m217161e((EnumC69528f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        Function1<? super EnumC69528f, Unit> function12 = function1;
        if ((i15 & 8) != 0) {
            str = UUID.randomUUID().toString();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1077198663, i14, -1, "com.eg.shareduicomponents.coachmark.rememberCoachMarkController (CoachMarkUtils.kt:19)");
        }
        interfaceC3048a.mo12271u(-2004019947);
        boolean z14 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(str)) || (i14 & 3072) == 2048;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            C69530h c69530h = new C69530h(enumC69528f2, enumC69527e2, false, function12, 4, null);
            interfaceC3048a.mo12187I(c69530h);
            objMo12199O2 = c69530h;
        }
        C69530h c69530h2 = (C69530h) objMo12199O2;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c69530h2;
    }

    /* renamed from: e */
    public static final Unit m217161e(EnumC69528f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final long m217162f(long j14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1251409636);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1251409636, i14, -1, "com.eg.shareduicomponents.coachmark.toFloatSize (CoachMarkUtils.kt:31)");
        }
        long jM61976a = C21068n.m61976a(C20502s.m59796c(C42769r.m134846g(j14), null, interfaceC3048a, 0, 1), C20502s.m59796c(C42769r.m134845f(j14), null, interfaceC3048a, 0, 1));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM61976a;
    }
}
