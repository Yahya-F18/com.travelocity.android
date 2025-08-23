package uz2;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46466c0;
import ma.C46469e;
import ma.C46480j0;
import ma.InterfaceC46478i0;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import zz2.C89027h;

/* compiled from: SharedUIRepo.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a]\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016\"\b\b\u0000\u0010\u0012*\u00020\u0011*\b\u0012\u0004\u0012\u00028\u00000\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lma/u0$a;", "T", "Law3/i;", "Lma/e;", "Ltz2/u;", "telemetryProvider", "", "componentName", "", "allowPartialSuccess", "", "loadingStart", "Ltz2/o;", "experimentProvider", "Luz2/d;", "b", "(Law3/i;Ltz2/u;Ljava/lang/String;ZJLtz2/o;)Law3/i;", "Lma/i0$a;", "D", "Lma/i0;", "Lma/c0;", "customScalarAdapters", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/i0;Lma/c0;)Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uz2.q */
/* loaded from: classes2.dex */
public final class C76876q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uz2.q$a */
    public static final class a<T> implements InterfaceC5604i<AbstractC76863d<? extends T>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f312013d;

        /* renamed from: e */
        public final /* synthetic */ boolean f312014e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f312015f;

        /* renamed from: g */
        public final /* synthetic */ String f312016g;

        /* renamed from: h */
        public final /* synthetic */ long f312017h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC74583o f312018i;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: uz2.q$a$a, reason: collision with other inner class name */
        public static final class C90205a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f312019d;

            /* renamed from: e */
            public final /* synthetic */ boolean f312020e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74589u f312021f;

            /* renamed from: g */
            public final /* synthetic */ String f312022g;

            /* renamed from: h */
            public final /* synthetic */ long f312023h;

            /* renamed from: i */
            public final /* synthetic */ AbstractC74583o f312024i;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoKt$successOrError$$inlined$mapNotNull$1$2", m123675f = "SharedUIRepo.kt", m123676l = {98}, m123677m = "emit")
            /* renamed from: uz2.q$a$a$a, reason: collision with other inner class name */
            public static final class C90206a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f312025d;

                /* renamed from: e */
                public int f312026e;

                public C90206a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f312025d = obj;
                    this.f312026e |= Integer.MIN_VALUE;
                    return C90205a.this.emit(null, this);
                }
            }

            public C90205a(InterfaceC5606j interfaceC5606j, boolean z14, InterfaceC74589u interfaceC74589u, String str, long j14, AbstractC74583o abstractC74583o) {
                this.f312019d = interfaceC5606j;
                this.f312020e = z14;
                this.f312021f = interfaceC74589u;
                this.f312022g = str;
                this.f312023h = j14;
                this.f312024i = abstractC74583o;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            /* JADX WARN: Type inference failed for: r1v2, types: [aw3.j] */
            /* JADX WARN: Type inference failed for: r6v9, types: [uz2.d$c] */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r21, kotlin.coroutines.Continuation r22) {
                /*
                    Method dump skipped, instructions count: 215
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: uz2.C76876q.a.C90205a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, boolean z14, InterfaceC74589u interfaceC74589u, String str, long j14, AbstractC74583o abstractC74583o) {
            this.f312013d = interfaceC5604i;
            this.f312014e = z14;
            this.f312015f = interfaceC74589u;
            this.f312016g = str;
            this.f312017h = j14;
            this.f312018i = abstractC74583o;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f312013d.collect(new C90205a(interfaceC5606j, this.f312014e, this.f312015f, this.f312016g, this.f312017h, this.f312018i), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lma/u0$a;", "T", "Law3/j;", "Luz2/d;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoKt$successOrError$2", m123675f = "SharedUIRepo.kt", m123676l = {309}, m123677m = "invokeSuspend")
    /* renamed from: uz2.q$b */
    public static final class b<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends T>>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f312028d;

        /* renamed from: e */
        public /* synthetic */ Object f312029e;

        /* renamed from: f */
        public /* synthetic */ Object f312030f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f312031g;

        /* renamed from: h */
        public final /* synthetic */ String f312032h;

        /* renamed from: i */
        public final /* synthetic */ long f312033i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC74583o f312034j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74589u interfaceC74589u, String str, long j14, AbstractC74583o abstractC74583o, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f312031g = interfaceC74589u;
            this.f312032h = str;
            this.f312033i = j14;
            this.f312034j = abstractC74583o;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f312031g, this.f312032h, this.f312033i, this.f312034j, continuation);
            bVar.f312029e = interfaceC5606j;
            bVar.f312030f = th4;
            return bVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f312028d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f312029e;
                Throwable th4 = (Throwable) this.f312030f;
                InterfaceC74589u interfaceC74589u = this.f312031g;
                String str = this.f312032h;
                long j14 = this.f312033i;
                String message = th4.getMessage();
                if (message == null) {
                    message = "";
                }
                C89027h.m279696c(interfaceC74589u, str, j14, message, this.f312034j);
                AbstractC76863d.Error error = new AbstractC76863d.Error(null, th4, null, null, 12, null);
                this.f312029e = null;
                this.f312028d = 1;
                if (interfaceC5606j.emit(error, this) == objM68194g) {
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
    }

    /* renamed from: b */
    public static final <T extends InterfaceC46502u0.a> InterfaceC5604i<AbstractC76863d<T>> m240806b(InterfaceC5604i<C46469e<T>> interfaceC5604i, InterfaceC74589u interfaceC74589u, String str, boolean z14, long j14, AbstractC74583o abstractC74583o) {
        return C5608k.m25688g(new a(interfaceC5604i, z14, interfaceC74589u, str, j14, abstractC74583o), new b(interfaceC74589u, str, j14, abstractC74583o, null));
    }

    @NotNull
    /* renamed from: c */
    public static final <D extends InterfaceC46478i0.a> Map<String, Object> m240807c(@NotNull InterfaceC46478i0<D> interfaceC46478i0, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(interfaceC46478i0, "<this>");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        return C46480j0.m146434c(interfaceC46478i0, customScalarAdapters).m146431a();
    }

    /* renamed from: d */
    public static /* synthetic */ Map m240808d(InterfaceC46478i0 interfaceC46478i0, C46466c0 c46466c0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c46466c0 = C46466c0.f186428i;
        }
        return m240807c(interfaceC46478i0, c46466c0);
    }
}
