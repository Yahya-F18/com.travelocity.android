package z22;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollState;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pa1;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import xv3.InterfaceC84103o0;

/* compiled from: SeatMapModifierExtension.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"", "seatMapHorizontalPadding", "offset", "Landroidx/compose/foundation/ScrollState;", "hScroll", "", "b", "(FFLandroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/a;I)V", "", "isConfirmed", "checked", "Lmd0/pa1;", "theme", "Ldb3/c;", "d", "(ZZLmd0/pa1;Landroidx/compose/runtime/a;I)Ldb3/c;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z22.q0 */
/* loaded from: classes19.dex */
public final class C86678q0 {

    /* compiled from: SeatMapModifierExtension.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.SeatMapModifierExtensionKt$ScrollSeatMapToCenter$1$1", m123675f = "SeatMapModifierExtension.kt", m123676l = {22}, m123677m = "invokeSuspend")
    /* renamed from: z22.q0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f357695d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f357696e;

        /* renamed from: f */
        public final /* synthetic */ int f357697f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ScrollState scrollState, int i14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f357696e = scrollState;
            this.f357697f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f357696e, this.f357697f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f357695d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ScrollState scrollState = this.f357696e;
                int i15 = this.f357697f;
                this.f357695d = 1;
                if (scrollState.m6679k(i15, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m272096b(final float f14, final float f15, @NotNull final ScrollState hScroll, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(hScroll, "hScroll");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(762567292);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(hScroll) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(762567292, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.ScrollSeatMapToCenter (SeatMapModifierExtension.kt:15)");
            }
            int iMo6765w1 = (int) ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(f14 - f15));
            interfaceC3048aMo12172C.mo12271u(824929522);
            boolean zMo12283y = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12283y(iMo6765w1);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(hScroll, iMo6765w1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(hScroll, (Function2) objMo12199O, interfaceC3048aMo12172C, (i15 >> 6) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z22.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86678q0.m272097c(f14, f15, hScroll, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m272097c(float f14, float f15, ScrollState scrollState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272096b(f14, f15, scrollState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final EGDSColorTheme m272098d(boolean z14, boolean z15, pa1 pa1Var, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47018Kn;
        long jM46992Jn;
        EGDSColorTheme eGDSColorThemeM63345b;
        long jM47018Kn2;
        long jM46992Jn2;
        interfaceC3048a.mo12271u(-1218652170);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1218652170, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.getSeatMapTheme (SeatMapModifierExtension.kt:26)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(-1921454383);
            EGDSColorTheme eGDSColorThemeM63344a = C21571b.m63344a(interfaceC3048a, 0);
            if (pa1Var == pa1.f197611g) {
                interfaceC3048a.mo12271u(-1921365227);
                jM47018Kn2 = C18516a.f60310a.m47684k5(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1921295167);
                jM47018Kn2 = C18516a.f60310a.m47018Kn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            long j14 = jM47018Kn2;
            if (z14) {
                interfaceC3048a.mo12271u(-1921163944);
                jM46992Jn2 = C18516a.f60310a.m46992Jn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else if (z15) {
                interfaceC3048a.mo12271u(-1921053212);
                jM46992Jn2 = C18516a.f60310a.m47070Mn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1920966536);
                jM46992Jn2 = C18516a.f60310a.m46992Jn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            long j15 = jM46992Jn2;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            long jM47044Ln = c18516a.m47044Ln(interfaceC3048a, i15);
            eGDSColorThemeM63345b = EGDSColorTheme.m63345b(eGDSColorThemeM63344a, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a.m47096Nn(interfaceC3048a, i15), c18516a.m47391Z6(interfaceC3048a, i15), 0L, 0L, 0L, j14, 0L, 0L, j15, c18516a.m46837Do(interfaceC3048a, i15), jM47044Ln, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -119734273, 67108863, null);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1920588584);
            EGDSColorTheme eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a, 0);
            if (pa1Var == pa1.f197611g) {
                interfaceC3048a.mo12271u(-1920497568);
                jM47018Kn = C18516a.f60310a.m47464c(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1920438079);
                jM47018Kn = C18516a.f60310a.m47018Kn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            long j16 = jM47018Kn;
            if (z14) {
                interfaceC3048a.mo12271u(-1920307786);
                jM46992Jn = C18516a.f60310a.m46751Ag(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else if (z15) {
                interfaceC3048a.mo12271u(-1920225884);
                jM46992Jn = C18516a.f60310a.m47070Mn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1920139208);
                jM46992Jn = C18516a.f60310a.m46992Jn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            long j17 = jM46992Jn;
            C18516a c18516a2 = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            long jM47044Ln2 = c18516a2.m47044Ln(interfaceC3048a, i16);
            eGDSColorThemeM63345b = EGDSColorTheme.m63345b(eGDSColorThemeM63419a, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a2.m47096Nn(interfaceC3048a, i16), c18516a2.m46993Jo(interfaceC3048a, i16), 0L, 0L, 0L, j16, 0L, 0L, j17, c18516a2.m46837Do(interfaceC3048a, i16), jM47044Ln2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -119734273, 67108863, null);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM63345b;
    }
}
