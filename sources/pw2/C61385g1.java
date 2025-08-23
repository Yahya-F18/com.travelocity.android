package pw2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import sb3.AbstractC68185j;
import xv3.InterfaceC84103o0;

/* compiled from: TripItineraryLoadingComponent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\t2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lpw2/h1;", "list", "Landroidx/compose/ui/Modifier;", "modifier", "", "isFullScreen", "Lsb3/j;", "spinnerType", "", "e", "(Ljava/util/List;Landroidx/compose/ui/Modifier;ZLsb3/j;Landroidx/compose/runtime/a;II)V", "", "progressText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/j;Landroidx/compose/runtime/a;II)V", "loadingText", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.g1 */
/* loaded from: classes2.dex */
public final class C61385g1 {

    /* compiled from: TripItineraryLoadingComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryLoadingComponentKt$TripItineraryLoadingComponent$1$1$1", m123675f = "TripItineraryLoadingComponent.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: pw2.g1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f244144d;

        /* renamed from: e */
        public Object f244145e;

        /* renamed from: f */
        public int f244146f;

        /* renamed from: g */
        public final /* synthetic */ List<TripItineraryLoadingData> f244147g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f244148h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<TripItineraryLoadingData> list, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f244147g = list;
            this.f244148h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f244147g, this.f244148h, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0044 -> B:14:0x0047). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f244146f
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.f244145e
                pw2.h1 r1 = (pw2.TripItineraryLoadingData) r1
                java.lang.Object r3 = r6.f244144d
                java.util.Iterator r3 = (java.util.Iterator) r3
                kotlin.ResultKt.m122984b(r7)
                goto L47
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.m122984b(r7)
                java.util.List<pw2.h1> r7 = r6.f244147g
                java.util.Iterator r7 = r7.iterator()
                r3 = r7
            L29:
                boolean r7 = r3.hasNext()
                if (r7 == 0) goto L51
                java.lang.Object r7 = r3.next()
                r1 = r7
                pw2.h1 r1 = (pw2.TripItineraryLoadingData) r1
                long r4 = r1.getDelay()
                r6.f244144d = r3
                r6.f244145e = r1
                r6.f244146f = r2
                java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                if (r7 != r0) goto L47
                return r0
            L47:
                n0.i1<java.lang.String> r7 = r6.f244148h
                java.lang.String r1 = r1.getMessage()
                pw2.C61385g1.m191824i(r7, r1)
                goto L29
            L51:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: pw2.C61385g1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191818c(final java.lang.String r19, androidx.compose.p019ui.Modifier r20, final sb3.AbstractC68185j r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61385g1.m191818c(java.lang.String, androidx.compose.ui.Modifier, sb3.j, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m191819d(String str, Modifier modifier, AbstractC68185j abstractC68185j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191818c(str, modifier, abstractC68185j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x006d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191820e(final java.util.List<pw2.TripItineraryLoadingData> r13, androidx.compose.p019ui.Modifier r14, boolean r15, sb3.AbstractC68185j r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61385g1.m191820e(java.util.List, androidx.compose.ui.Modifier, boolean, sb3.j, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final String m191821f(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final void m191822g(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: h */
    public static final Unit m191823h(List list, Modifier modifier, boolean z14, AbstractC68185j abstractC68185j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191820e(list, modifier, z14, abstractC68185j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
