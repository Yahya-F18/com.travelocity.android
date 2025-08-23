package gt2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import du3.C23268a;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p40.TripsAttachSavingsBannerQuery;
import rr1.AbstractC65899b;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import xv3.InterfaceC84103o0;

/* compiled from: TripSavingsBannerComponent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\f\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0016\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lp40/a$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "j", "(Ln0/d3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "data", "Lwt2/b;", "navigator", "g", "(Lp40/a$c;Landroidx/compose/ui/Modifier;Lwt2/b;Landroidx/compose/runtime/a;II)V", "", "heading", GrowthMobileProviderImpl.MESSAGE, "Lrr1/b;", "graphic", "linkText", "Lkotlin/Function0;", "primaryLinkAction", "e", "(Ljava/lang/String;Ljava/lang/String;Lrr1/b;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gt2.h */
/* loaded from: classes2.dex */
public final class C30653h {

    /* compiled from: TripSavingsBannerComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.banner.TripSavingsBannerComponentKt$TripSavingsBanner$2$1", m123675f = "TripSavingsBannerComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gt2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f114557d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f114558e;

        /* renamed from: f */
        public final /* synthetic */ TripsAttachSavingsBannerQuery.Data f114559f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, TripsAttachSavingsBannerQuery.Data data, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f114558e = interfaceC74590v;
            this.f114559f = data;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f114558e, this.f114559f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f114557d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f114558e;
            TripsAttachSavingsBannerQuery.Data data = this.f114559f;
            C68042r.m213549l(interfaceC74590v, data != null ? C30654i.m91502a(data) : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m91495e(final String str, final String str2, final AbstractC65899b abstractC65899b, final Modifier modifier, final String str3, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1418139283);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC65899b) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1418139283, i15, -1, "com.eg.shareduicomponents.trips.banner.SharedUICard (TripSavingsBannerComponent.kt:63)");
            }
            int i16 = i15 << 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C20486m1.m59757z(modifier, str, str2, abstractC65899b, null, false, str3, null, null, function0, null, null, null, null, null, null, null, null, false, interfaceC3048a2, ((i15 >> 9) & 14) | 24576 | (i16 & 112) | (i16 & 896) | (i16 & 7168) | (3670016 & (i15 << 6)) | ((i15 << 12) & 1879048192), 0, 523680);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gt2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30653h.m91496f(str, str2, abstractC65899b, modifier, str3, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m91496f(String str, String str2, AbstractC65899b abstractC65899b, Modifier modifier, String str3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91495e(str, str2, abstractC65899b, modifier, str3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91497g(final p40.TripsAttachSavingsBannerQuery.Data r18, androidx.compose.p019ui.Modifier r19, wt2.InterfaceC80867b r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gt2.C30653h.m91497g(p40.a$c, androidx.compose.ui.Modifier, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m91498h(TripsAttachSavingsBannerQuery.Data data, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b) {
        String strM91507f = C30654i.m91507f(data);
        if (strM91507f != null) {
            C68042r.m213549l(interfaceC74590v, C30654i.m91503b(data));
            interfaceC80867b.navigate(new InterfaceC80868c.e(strM91507f, true, false, false, false, 28, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m91499i(TripsAttachSavingsBannerQuery.Data data, Modifier modifier, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91497g(data, modifier, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m91500j(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<TripsAttachSavingsBannerQuery.Data>> state, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1939455226);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1939455226, i16, -1, "com.eg.shareduicomponents.trips.banner.TripSavingsBannerComponent (TripSavingsBannerComponent.kt:23)");
            }
            if (state.getValue() instanceof AbstractC76863d.Success) {
                m91497g(state.getValue().mo240752a(), modifier2, null, interfaceC3048aMo12172C, i16 & 112, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gt2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30653h.m91501k(state, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m91501k(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91500j(interfaceC53426d3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
