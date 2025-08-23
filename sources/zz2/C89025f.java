package zz2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: TelemetryCompose.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\f\u0010\b\u001aA\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000b\u001aE\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"", "componentName", "", "key1", "", "additionalData", "", "n", "(Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Landroidx/compose/runtime/a;II)V", "reason", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Landroidx/compose/runtime/a;II)V", "l", "errorMessage", PhoneLaunchActivity.TAG, "Luz2/d$a;", "resultError", "g", "(Ljava/lang/String;Luz2/d$a;Ljava/lang/Object;Ljava/util/Map;Landroidx/compose/runtime/a;II)V", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zz2.f */
/* loaded from: classes2.dex */
public final class C89025f {

    /* compiled from: TelemetryCompose.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.telemetry.TelemetryComposeKt$LogErrorStateEffect$1$1", m123675f = "TelemetryCompose.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zz2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f368133d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f368134e;

        /* renamed from: f */
        public final /* synthetic */ String f368135f;

        /* renamed from: g */
        public final /* synthetic */ String f368136g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, String> f368137h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74589u interfaceC74589u, String str, String str2, Map<String, String> map, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f368134e = interfaceC74589u;
            this.f368135f = str;
            this.f368136g = str2;
            this.f368137h = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f368134e, this.f368135f, this.f368136g, this.f368137h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f368133d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C89027h.m279697d(this.f368134e, this.f368135f, this.f368136g, this.f368137h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TelemetryCompose.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.telemetry.TelemetryComposeKt$LogErrorStateEffect$3$1", m123675f = "TelemetryCompose.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zz2.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f368138d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f368139e;

        /* renamed from: f */
        public final /* synthetic */ String f368140f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC76863d.Error<?> f368141g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, String> f368142h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74589u interfaceC74589u, String str, AbstractC76863d.Error<?> error, Map<String, String> map, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f368139e = interfaceC74589u;
            this.f368140f = str;
            this.f368141g = error;
            this.f368142h = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f368139e, this.f368140f, this.f368141g, this.f368142h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f368138d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C89027h.m279698e(this.f368139e, this.f368140f, this.f368141g, this.f368142h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TelemetryCompose.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.telemetry.TelemetryComposeKt$LogHiddenStateEffect$1$1", m123675f = "TelemetryCompose.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zz2.f$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f368143d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f368144e;

        /* renamed from: f */
        public final /* synthetic */ String f368145f;

        /* renamed from: g */
        public final /* synthetic */ String f368146g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, String> f368147h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74589u interfaceC74589u, String str, String str2, Map<String, String> map, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f368144e = interfaceC74589u;
            this.f368145f = str;
            this.f368146g = str2;
            this.f368147h = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f368144e, this.f368145f, this.f368146g, this.f368147h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f368143d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C89027h.m279701h(this.f368144e, this.f368145f, this.f368146g, this.f368147h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TelemetryCompose.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.telemetry.TelemetryComposeKt$LogLoadingStateEffect$1$1", m123675f = "TelemetryCompose.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zz2.f$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f368148d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f368149e;

        /* renamed from: f */
        public final /* synthetic */ String f368150f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, String> f368151g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC74589u interfaceC74589u, String str, Map<String, String> map, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f368149e = interfaceC74589u;
            this.f368150f = str;
            this.f368151g = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f368149e, this.f368150f, this.f368151g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f368148d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C89027h.m279702i(this.f368149e, this.f368150f, this.f368151g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TelemetryCompose.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.telemetry.TelemetryComposeKt$LogVisibleStateEffect$1$1", m123675f = "TelemetryCompose.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zz2.f$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f368152d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f368153e;

        /* renamed from: f */
        public final /* synthetic */ String f368154f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, String> f368155g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC74589u interfaceC74589u, String str, Map<String, String> map, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f368153e = interfaceC74589u;
            this.f368154f = str;
            this.f368155g = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f368153e, this.f368154f, this.f368155g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f368152d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C89027h.m279703j(this.f368153e, this.f368154f, this.f368155g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279683f(@org.jetbrains.annotations.NotNull final java.lang.String r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, java.lang.Object r16, java.util.Map<java.lang.String, java.lang.String> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zz2.C89025f.m279683f(java.lang.String, java.lang.String, java.lang.Object, java.util.Map, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final void m279684g(@NotNull final String componentName, @NotNull final AbstractC76863d.Error<?> resultError, Object obj, Map<String, String> map, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Map<String, String> map2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(resultError, "resultError");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(914735346);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(componentName) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(resultError) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(map) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            map2 = map;
        } else {
            if (i17 != 0) {
                obj = Boolean.TRUE;
            }
            Map<String, String> mapM123590j = i18 != 0 ? C41077t.m123590j() : map;
            if (C3049b.m12463J()) {
                C3049b.m12472S(914735346, i16, -1, "com.eg.shareduicore.telemetry.LogErrorStateEffect (TelemetryCompose.kt:57)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(-112252723);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(resultError) | interfaceC3048aMo12172C.mo12203Q(mapM123590j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                b bVar = new b(interfaceC74589u, componentName, resultError, mapM123590j, null);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O = bVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(obj, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 6) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            map2 = mapM123590j;
        }
        final Object obj2 = obj;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C89025f.m279686i(componentName, resultError, obj2, map2, i14, i15, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m279685h(String str, String str2, Object obj, Map map, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279683f(str, str2, obj, map, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m279686i(String str, AbstractC76863d.Error error, Object obj, Map map, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279684g(str, error, obj, map, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279687j(@org.jetbrains.annotations.NotNull final java.lang.String r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, java.lang.Object r16, java.util.Map<java.lang.String, java.lang.String> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zz2.C89025f.m279687j(java.lang.String, java.lang.String, java.lang.Object, java.util.Map, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m279688k(String str, String str2, Object obj, Map map, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279687j(str, str2, obj, map, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m279689l(@NotNull final String componentName, Object obj, Map<String, String> map, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1804593622);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(componentName) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(map) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                obj = Boolean.TRUE;
            }
            if (i18 != 0) {
                map = C41077t.m123590j();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1804593622, i16, -1, "com.eg.shareduicore.telemetry.LogLoadingStateEffect (TelemetryCompose.kt:33)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(369062978);
            boolean zMo12203Q = ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | interfaceC3048aMo12172C.mo12203Q(map);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(interfaceC74589u, componentName, map, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(obj, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Object obj2 = obj;
        final Map<String, String> map2 = map;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C89025f.m279690m(componentName, obj2, map2, i14, i15, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m279690m(String str, Object obj, Map map, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279689l(str, obj, map, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m279691n(@NotNull final String componentName, Object obj, Map<String, String> map, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1072512480);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(componentName) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(map) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                obj = Boolean.TRUE;
            }
            if (i18 != 0) {
                map = C41077t.m123590j();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1072512480, i16, -1, "com.eg.shareduicore.telemetry.LogVisibleStateEffect (TelemetryCompose.kt:12)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(326565900);
            boolean zMo12203Q = ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | interfaceC3048aMo12172C.mo12203Q(map);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(interfaceC74589u, componentName, map, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(obj, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Object obj2 = obj;
        final Map<String, String> map2 = map;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C89025f.m279692o(componentName, obj2, map2, i14, i15, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m279692o(String str, Object obj, Map map, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279691n(str, obj, map, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
