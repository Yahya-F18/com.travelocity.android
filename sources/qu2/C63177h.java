package qu2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import r70.TripCancellationPolicyFailureResponse;

/* compiled from: TripsCancellationPolicyComponent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ai\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aK\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lp70/a$b;", "state", "", "isRequiredComponent", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "Liz2/c;", "forceRefresh", "", "onError", "g", "(Landroidx/compose/ui/Modifier;Ln0/d3;ZLkotlin/jvm/functions/Function1;Liz2/c;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lr70/a;", "tripsUICancellationPolicyFailureResponse", "throwable", "d", "(ZLr70/a;Lkotlin/jvm/functions/Function3;Liz2/c;Ljava/lang/Throwable;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu2.h */
/* loaded from: classes2.dex */
public final class C63177h {
    /* renamed from: d */
    public static final void m196533d(final boolean z14, TripCancellationPolicyFailureResponse tripCancellationPolicyFailureResponse, @NotNull final Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> onError, @NotNull final InterfaceC35841c forceRefresh, Throwable th4, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Throwable th5;
        final Throwable th6;
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2054909745);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripCancellationPolicyFailureResponse) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onError) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(forceRefresh) ? 2048 : 1024;
        }
        int i18 = i15 & 16;
        if (i18 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(th4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            th6 = th4;
        } else {
            if (i17 != 0) {
                tripCancellationPolicyFailureResponse = null;
            }
            Throwable th7 = i18 != 0 ? null : th4;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2054909745, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.HandleErrorComponent (TripsCancellationPolicyComponent.kt:77)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1242736250);
                if (th7 == null) {
                    th5 = new Throwable(tripCancellationPolicyFailureResponse != null ? tripCancellationPolicyFailureResponse.getText() : null, null);
                } else {
                    th5 = th7;
                }
                onError.invoke(th5, interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1242950987);
                interfaceC3048aMo12172C.mo12271u(-1979752279);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(forceRefresh);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: qu2.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63177h.m196534e(forceRefresh);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C63198s.m196604b(tripCancellationPolicyFailureResponse, (Function0) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            th6 = th7;
        }
        final TripCancellationPolicyFailureResponse tripCancellationPolicyFailureResponse2 = tripCancellationPolicyFailureResponse;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63177h.m196535f(z14, tripCancellationPolicyFailureResponse2, onError, forceRefresh, th6, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m196534e(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m196535f(boolean z14, TripCancellationPolicyFailureResponse tripCancellationPolicyFailureResponse, Function3 function3, InterfaceC35841c interfaceC35841c, Throwable th4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196533d(z14, tripCancellationPolicyFailureResponse, function3, interfaceC35841c, th4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m196536g(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p70.SharedUIAndroid_TripCancellationPolicyQuery.Data>> r17, boolean r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r19, iz2.InterfaceC35841c r20, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qu2.C63177h.m196536g(androidx.compose.ui.Modifier, n0.d3, boolean, kotlin.jvm.functions.Function1, iz2.c, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m196537h(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, boolean z14, Function1 function1, InterfaceC35841c interfaceC35841c, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196536g(modifier, interfaceC53426d3, z14, function1, interfaceC35841c, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
