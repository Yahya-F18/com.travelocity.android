package b22;

import a03.InterfaceC0087n;
import a22.C0146a;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import e22.C23884e;
import f22.C26299c;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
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
import md0.ContextInput;
import md0.ProductIdentifierInput;
import mo.RandomAccessOneQuery;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import y12.RandomAccessAPIData;
import z12.C86517n;

/* compiled from: FastTrack.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aA\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a]\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a]\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060 2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "loadingContent", "Ln0/d3;", "Luz2/d;", "Lmo/a$b;", "state", "Lb22/c;", "fastTrackActionHandler", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Ln0/d3;Lb22/c;Landroidx/compose/runtime/a;II)V", "result", "d", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Luz2/d;Lb22/c;Landroidx/compose/runtime/a;II)V", "", "featureId", "Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lvz2/e;", "batching", "", "forceRefresh", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "h", "(Ljava/lang/String;Lmd0/u40;Lmd0/jx2;Lvz2/e;ZLwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)Ln0/d3;", "Law3/s0;", "g", "(Ljava/lang/String;Lmd0/u40;Lmd0/jx2;Lvz2/e;ZLwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)Law3/s0;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b22.h */
/* loaded from: classes19.dex */
public final class C5886h {

    /* compiled from: FastTrack.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.fastTrack.ui.FastTrackKt$fetchRandomAccessOneData$1$1", m123675f = "FastTrack.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: b22.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31069d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<RandomAccessOneQuery.Data> f31070e;

        /* renamed from: f */
        public final /* synthetic */ RandomAccessOneQuery f31071f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f31072g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f31073h;

        /* renamed from: i */
        public final /* synthetic */ boolean f31074i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<RandomAccessOneQuery.Data> interfaceC0087n, RandomAccessOneQuery randomAccessOneQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31070e = interfaceC0087n;
            this.f31071f = randomAccessOneQuery;
            this.f31072g = enumC81214a;
            this.f31073h = enumC76865f;
            this.f31074i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f31070e, this.f31071f, this.f31072g, this.f31073h, this.f31074i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31069d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f31070e.mo241L2(this.f31071f, this.f31072g, this.f31073h, this.f31074i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final void m26539c(@NotNull final Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> state, InterfaceC5881c interfaceC5881c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC5881c interfaceC5881c2;
        InterfaceC5881c interfaceC5881c3 = interfaceC5881c;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-745554945);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC5881c) : interfaceC3048aMo12172C.mo12203Q(interfaceC5881c) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function22 = function2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC5881c2 = interfaceC5881c3;
        } else {
            Function2<? super InterfaceC3048a, ? super Integer, Unit> function2M26524a = i17 != 0 ? C5879a.f31038a.m26524a() : function2;
            if (i18 != 0) {
                interfaceC5881c3 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-745554945, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.RandomAccessOne (FastTrack.kt:40)");
            }
            AbstractC76863d<RandomAccessOneQuery.Data> value = state.getValue();
            int i19 = (i16 & 7168) | (i16 & WebSocketProtocol.PAYLOAD_SHORT) | (AbstractC76863d.f311893d << 6);
            InterfaceC5881c interfaceC5881c4 = interfaceC5881c3;
            Function2<? super InterfaceC3048a, ? super Integer, Unit> function23 = function2M26524a;
            m26540d(modifier, function23, value, interfaceC5881c4, interfaceC3048aMo12172C, i19, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function22 = function23;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC5881c2 = interfaceC5881c4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b22.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5886h.m26541e(modifier, function22, state, interfaceC5881c2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final void m26540d(@NotNull final Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, @NotNull final AbstractC76863d<RandomAccessOneQuery.Data> result, InterfaceC5881c interfaceC5881c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(961582323);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC5881c) : interfaceC3048aMo12172C.mo12203Q(interfaceC5881c) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                function2 = C5879a.f31038a.m26525b();
            }
            if (i18 != 0) {
                interfaceC5881c = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(961582323, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.RandomAccessOne (FastTrack.kt:60)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (result instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(196354656);
                RandomAccessOneQuery.Data dataMo240752a = result.mo240752a();
                RandomAccessAPIData randomAccessAPIDataM271520b = dataMo240752a != null ? C86517n.m271520b(dataMo240752a) : null;
                if (randomAccessAPIDataM271520b != null) {
                    interfaceC3048aMo12172C.mo12271u(402101185);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new C26299c(tracking, randomAccessAPIDataM271520b, interfaceC77835d, interfaceC5881c);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C23884e.m70235c((C26299c) objMo12199O, modifier, interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (result instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(196912470);
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 14));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(196968828);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22 = function2;
        final InterfaceC5881c interfaceC5881c2 = interfaceC5881c;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b22.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5886h.m26542f(modifier, function22, result, interfaceC5881c2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m26541e(Modifier modifier, Function2 function2, InterfaceC53426d3 interfaceC53426d3, InterfaceC5881c interfaceC5881c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26539c(modifier, function2, interfaceC53426d3, interfaceC5881c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m26542f(Modifier modifier, Function2 function2, AbstractC76863d abstractC76863d, InterfaceC5881c interfaceC5881c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26540d(modifier, function2, abstractC76863d, interfaceC5881c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> m26543g(@NotNull String featureId, ContextInput contextInput, @NotNull ProductIdentifierInput productIdentifier, AbstractC78634e abstractC78634e, boolean z14, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        interfaceC3048a.mo12271u(34523088);
        ContextInput contextInputM209675E = (i15 & 2) != 0 ? C66892f0.m209675E(interfaceC3048a, 0) : contextInput;
        AbstractC78634e abstractC78634e2 = (i15 & 8) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        boolean z15 = (i15 & 16) != 0 ? false : z14;
        EnumC81214a enumC81214a2 = (i15 & 32) != 0 ? EnumC81214a.f335354d : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 64) != 0 ? EnumC76865f.f311913e : enumC76865f;
        if (C3049b.m12463J()) {
            C3049b.m12472S(34523088, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.fetchRandomAccessOneData (FastTrack.kt:126)");
        }
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        interfaceC3048a.mo12271u(1057938619);
        int i16 = (i14 & 14) ^ 6;
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInputM209675E) | ((i16 > 4 && interfaceC3048a.mo12268t(featureId)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(productIdentifier);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C0146a(featureId, interfaceC74589u);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C0146a c0146a = (C0146a) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1057947298);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(contextInputM209675E) | ((i16 > 4 && interfaceC3048a.mo12268t(featureId)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(productIdentifier);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new RandomAccessOneQuery(contextInputM209675E, featureId, productIdentifier);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        RandomAccessOneQuery randomAccessOneQuery = (RandomAccessOneQuery) objMo12199O2;
        interfaceC3048a.mo12262r();
        InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x(randomAccessOneQuery, abstractC78634e2, false, true, interfaceC3048a, (AbstractC78634e.f322198a << 3) | 3456 | ((i14 >> 6) & 112), 0);
        Boolean boolValueOf = Boolean.valueOf(z15);
        interfaceC3048a.mo12271u(1057963902);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209699x) | interfaceC3048a.mo12203Q(randomAccessOneQuery) | ((((458752 & i14) ^ 196608) > 131072 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 196608) == 131072) | ((((3670016 & i14) ^ 1572864) > 1048576 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 1572864) == 1048576) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12274v(z15)) || (i14 & 24576) == 16384);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new a(interfaceC0087nM209699x, randomAccessOneQuery, enumC81214a2, enumC76865f2, z15, null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167426f(boolValueOf, randomAccessOneQuery, (Function2) objMo12199O3, interfaceC3048a, (i14 >> 12) & 14);
        c0146a.m377d((AbstractC76863d) C77246a.m242495c(interfaceC0087nM209699x.getState(), null, null, null, interfaceC3048a, 0, 7).getValue());
        InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> state = interfaceC0087nM209699x.getState();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return state;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> m26544h(@NotNull String featureId, ContextInput contextInput, @NotNull ProductIdentifierInput productIdentifier, AbstractC78634e abstractC78634e, boolean z14, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        interfaceC3048a.mo12271u(677037818);
        if ((i15 & 2) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 8) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        boolean z15 = (i15 & 16) != 0 ? false : z14;
        EnumC81214a enumC81214a2 = (i15 & 32) != 0 ? EnumC81214a.f335354d : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 64) != 0 ? EnumC76865f.f311913e : enumC76865f;
        if (C3049b.m12463J()) {
            C3049b.m12472S(677037818, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.getRandomAccessOneData (FastTrack.kt:96)");
        }
        InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3M242495c = C77246a.m242495c(m26543g(featureId, contextInput, productIdentifier, abstractC78634e, z15, enumC81214a2, enumC76865f2, interfaceC3048a, (i14 & 1022) | (AbstractC78634e.f322198a << 9) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (i14 & 3670016), 0), null, null, null, interfaceC3048a, 0, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }
}
