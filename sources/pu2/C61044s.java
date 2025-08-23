package pu2;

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
import m70.TripsUIBookingSummaryFailureResponse;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsBookingSummaryComponent.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aa\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lk70/a$b;", "state", "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "", "isRequiredComponent", "", "onError", "g", "(Ln0/d3;Liz2/c;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lm70/a0;", "tripsUIBookingSummaryFailureResponse", "throwable", "d", "(ZLm70/a0;Lkotlin/jvm/functions/Function3;Liz2/c;Ljava/lang/Throwable;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pu2.s */
/* loaded from: classes2.dex */
public final class C61044s {
    /* renamed from: d */
    public static final void m190693d(final boolean z14, final TripsUIBookingSummaryFailureResponse tripsUIBookingSummaryFailureResponse, @NotNull final Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> onError, @NotNull final InterfaceC35841c forceRefresh, Throwable th4, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Throwable th5;
        final Throwable th6;
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1253589860);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripsUIBookingSummaryFailureResponse) ? 32 : 16;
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
        int i17 = i15 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(th4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            th6 = th4;
        } else {
            Throwable th7 = i17 != 0 ? null : th4;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1253589860, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.HandleErrorComponent (TripsBookingSummaryComponent.kt:75)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(721947170);
                if (th7 == null) {
                    th5 = new Throwable(tripsUIBookingSummaryFailureResponse != null ? tripsUIBookingSummaryFailureResponse.getText() : null, null);
                } else {
                    th5 = th7;
                }
                onError.invoke(th5, interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(721743128);
                interfaceC3048aMo12172C.mo12271u(1824402577);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(forceRefresh);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pu2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61044s.m190694e(forceRefresh);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C61054x.m190709b(tripsUIBookingSummaryFailureResponse, (Function0) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            th6 = th7;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61044s.m190695f(z14, tripsUIBookingSummaryFailureResponse, onError, forceRefresh, th6, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m190694e(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m190695f(boolean z14, TripsUIBookingSummaryFailureResponse tripsUIBookingSummaryFailureResponse, Function3 function3, InterfaceC35841c interfaceC35841c, Throwable th4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190693d(z14, tripsUIBookingSummaryFailureResponse, function3, interfaceC35841c, th4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0174  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190696g(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<k70.AndroidSharedUI_TripBookingSummaryQuery.Data>> r15, iz2.InterfaceC35841c r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r17, boolean r18, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pu2.C61044s.m190696g(n0.d3, iz2.c, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m190697h(InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, Function1 function1, boolean z14, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190696g(interfaceC53426d3, interfaceC35841c, function1, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
