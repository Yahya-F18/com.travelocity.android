package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.google.android.gms.maps.model.PinConfig;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ls1.C45144h;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterBanner.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/material/h3;", "snackBarHostState", "Lls1/h;", "signal", "Lxv3/o0;", "scope", "Lkotlin/Function0;", "", "actionPerformed", "b", "(Landroidx/compose/material/h3;Lls1/h;Lxv3/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.o0 */
/* loaded from: classes18.dex */
public final class C83802o0 {

    /* compiled from: CommunicationCenterBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterBannerKt$CommunicationCenterBanner$1$1", m123675f = "CommunicationCenterBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xr1.o0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f345696d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f345697e;

        /* renamed from: f */
        public final /* synthetic */ C45144h f345698f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f345699g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f345700h;

        /* renamed from: i */
        public final /* synthetic */ C2749h3 f345701i;

        /* renamed from: j */
        public final /* synthetic */ Resources f345702j;

        /* compiled from: CommunicationCenterBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xr1.o0$a$a, reason: collision with other inner class name */
        public static final class C90313a implements Function1<?, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f345703d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f345704e;

            /* renamed from: f */
            public final /* synthetic */ C2749h3 f345705f;

            /* renamed from: g */
            public final /* synthetic */ Resources f345706g;

            /* compiled from: CommunicationCenterBanner.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterBannerKt$CommunicationCenterBanner$1$1$1$1", m123675f = "CommunicationCenterBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: xr1.o0$a$a$a, reason: collision with other inner class name */
            public static final class C90314a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f345707d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC84103o0 f345708e;

                /* renamed from: f */
                public final /* synthetic */ C45144h f345709f;

                /* renamed from: g */
                public final /* synthetic */ Function0<Unit> f345710g;

                /* renamed from: h */
                public final /* synthetic */ C2749h3 f345711h;

                /* renamed from: i */
                public final /* synthetic */ Resources f345712i;

                /* compiled from: CommunicationCenterBanner.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterBannerKt$CommunicationCenterBanner$1$1$1$1$1", m123675f = "CommunicationCenterBanner.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP, 43}, m123677m = "invokeSuspend")
                /* renamed from: xr1.o0$a$a$a$a, reason: collision with other inner class name */
                public static final class C90315a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f345713d;

                    /* renamed from: e */
                    public /* synthetic */ Object f345714e;

                    /* renamed from: f */
                    public final /* synthetic */ C45144h f345715f;

                    /* renamed from: g */
                    public final /* synthetic */ Function0<Unit> f345716g;

                    /* renamed from: h */
                    public final /* synthetic */ C2749h3 f345717h;

                    /* renamed from: i */
                    public final /* synthetic */ Resources f345718i;

                    /* compiled from: CommunicationCenterBanner.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    /* renamed from: xr1.o0$a$a$a$a$a, reason: collision with other inner class name */
                    public /* synthetic */ class C90316a {

                        /* renamed from: a */
                        public static final /* synthetic */ int[] f345719a;

                        static {
                            int[] iArr = new int[EnumC2754i3.values().length];
                            try {
                                iArr[EnumC2754i3.ActionPerformed.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            f345719a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C90315a(C45144h c45144h, Function0<Unit> function0, C2749h3 c2749h3, Resources resources, Continuation<? super C90315a> continuation) {
                        super(2, continuation);
                        this.f345715f = c45144h;
                        this.f345716g = function0;
                        this.f345717h = c2749h3;
                        this.f345718i = resources;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C90315a c90315a = new C90315a(this.f345715f, this.f345716g, this.f345717h, this.f345718i, continuation);
                        c90315a.f345714e = obj;
                        return c90315a;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
                    
                        if (r8 == r0) goto L19;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
                    
                        if (r8 == null) goto L17;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
                    
                        if (r8 == r0) goto L19;
                     */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws android.content.res.Resources.NotFoundException {
                        /*
                            r7 = this;
                            java.lang.Object r0 = du3.C23268a.m68194g()
                            int r1 = r7.f345713d
                            r2 = 2
                            r3 = 1
                            if (r1 == 0) goto L22
                            if (r1 == r3) goto L1a
                            if (r1 != r2) goto L12
                            kotlin.ResultKt.m122984b(r8)
                            goto L6f
                        L12:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r8)
                            throw r7
                        L1a:
                            java.lang.Object r1 = r7.f345714e
                            xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                            kotlin.ResultKt.m122984b(r8)
                            goto L48
                        L22:
                            kotlin.ResultKt.m122984b(r8)
                            java.lang.Object r8 = r7.f345714e
                            xv3.o0 r8 = (xv3.InterfaceC84103o0) r8
                            ls1.h r1 = r7.f345715f
                            lg1.h r1 = r1.getPayload()
                            if (r1 == 0) goto L4c
                            androidx.compose.material.h3 r4 = r7.f345717h
                            java.lang.String r5 = r1.getTitle()
                            java.lang.String r1 = vr1.C78270g.m245888a(r1)
                            androidx.compose.material.f3 r6 = androidx.compose.material.EnumC2739f3.Indefinite
                            r7.f345714e = r8
                            r7.f345713d = r3
                            java.lang.Object r8 = r4.m10862d(r5, r1, r6, r7)
                            if (r8 != r0) goto L48
                            goto L6e
                        L48:
                            androidx.compose.material.i3 r8 = (androidx.compose.material.EnumC2754i3) r8
                            if (r8 != 0) goto L71
                        L4c:
                            androidx.compose.material.h3 r8 = r7.f345717h
                            android.content.res.Resources r1 = r7.f345718i
                            int r4 = com.p063eg.shareduicomponents.communicationcenter.C9130R.string.loom_error_view_message
                            java.lang.String r4 = r1.getString(r4)
                            java.lang.String r5 = "getString(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
                            int r5 = com.p063eg.shareduicomponents.communicationcenter.C9130R.string.try_again
                            java.lang.String r1 = r1.getString(r5)
                            androidx.compose.material.f3 r5 = androidx.compose.material.EnumC2739f3.Indefinite
                            r6 = 0
                            r7.f345714e = r6
                            r7.f345713d = r2
                            java.lang.Object r8 = r8.m10862d(r4, r1, r5, r7)
                            if (r8 != r0) goto L6f
                        L6e:
                            return r0
                        L6f:
                            androidx.compose.material.i3 r8 = (androidx.compose.material.EnumC2754i3) r8
                        L71:
                            int[] r0 = kotlin.C83802o0.a.C90313a.C90314a.C90315a.C90316a.f345719a
                            int r8 = r8.ordinal()
                            r8 = r0[r8]
                            if (r8 != r3) goto L80
                            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r7.f345716g
                            r7.invoke()
                        L80:
                            kotlin.Unit r7 = kotlin.Unit.f159932a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83802o0.a.C90313a.C90314a.C90315a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C90315a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90314a(InterfaceC84103o0 interfaceC84103o0, C45144h c45144h, Function0<Unit> function0, C2749h3 c2749h3, Resources resources, Continuation<? super C90314a> continuation) {
                    super(2, continuation);
                    this.f345708e = interfaceC84103o0;
                    this.f345709f = c45144h;
                    this.f345710g = function0;
                    this.f345711h = c2749h3;
                    this.f345712i = resources;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90314a(this.f345708e, this.f345709f, this.f345710g, this.f345711h, this.f345712i, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f345707d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    C84086k.m264625d(this.f345708e, null, null, new C90315a(this.f345709f, this.f345710g, this.f345711h, this.f345712i, null), 3, null);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C90314a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public C90313a(InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, C2749h3 c2749h3, Resources resources) {
                this.f345703d = interfaceC84103o0;
                this.f345704e = function0;
                this.f345705f = c2749h3;
                this.f345706g = resources;
            }

            /* renamed from: a */
            public final void m263845a(C45144h it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC84103o0 interfaceC84103o0 = this.f345703d;
                C84086k.m264625d(interfaceC84103o0, null, null, new C90314a(interfaceC84103o0, it, this.f345704e, this.f345705f, this.f345706g, null), 3, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                m263845a((C45144h) obj);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, C45144h c45144h, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, C2749h3 c2749h3, Resources resources, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f345697e = interfaceC77835d;
            this.f345698f = c45144h;
            this.f345699g = interfaceC84103o0;
            this.f345700h = function0;
            this.f345701i = c2749h3;
            this.f345702j = resources;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f345697e, this.f345698f, this.f345699g, this.f345700h, this.f345701i, this.f345702j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f345696d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f345697e;
            KClass kClassM123839c = Reflection.m123839c(this.f345698f.getClass());
            InterfaceC84103o0 interfaceC84103o0 = this.f345699g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new C90313a(interfaceC84103o0, this.f345700h, this.f345701i, this.f345702j), 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m263843b(@NotNull final C2749h3 snackBarHostState, @NotNull final C45144h signal, @NotNull final InterfaceC84103o0 scope, @NotNull final Function0<Unit> actionPerformed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(actionPerformed, "actionPerformed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-101602764);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(signal) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(scope) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionPerformed) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-101602764, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterBanner (CommunicationCenterBanner.kt:25)");
            }
            Resources resources = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-797599835);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(signal) | interfaceC3048aMo12172C.mo12203Q(scope) | interfaceC3048aMo12172C.mo12203Q(resources) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(interfaceC77835d, signal, scope, actionPerformed, snackBarHostState, resources, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83802o0.m263844c(snackBarHostState, signal, scope, actionPerformed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m263844c(C2749h3 c2749h3, C45144h c45144h, InterfaceC84103o0 interfaceC84103o0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263843b(c2749h3, c45144h, interfaceC84103o0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
