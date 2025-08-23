package a03;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.quantummetric.instrument.BuildConfig;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46504v0;
import ma.InterfaceC46510y0;
import ma.InterfaceC46510y0.a;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import qa.C62141c;
import uz2.AbstractC76863d;
import uz2.C76869j;
import uz2.EnumC76865f;
import uz2.InterfaceC76873n;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0018\u001a\u00020\u00172\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001a\u001a\u00020\u00172\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R&\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$0#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"La03/r;", "Lma/y0$a;", "D", "La03/n;", "Landroidx/lifecycle/d1;", "Luz2/n;", "sharedUIRepo", "Lvz2/e;", "batching", "", "allowPartialSuccess", "enableAutoPersistedQueries", "<init>", "(Luz2/n;Lvz2/e;ZZ)V", "Lma/y0;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "isForced", "Lbk0/d;", "viewMetaData", "", "w", "(Lma/y0;Lwz2/a;Luz2/f;ZLbk0/d;)V", "L2", "(Lma/y0;Lwz2/a;Luz2/f;Z)V", "d", "Luz2/n;", "e", "Lvz2/e;", PhoneLaunchActivity.TAG, "Z", "g", "Law3/e0;", "Luz2/d;", "h", "Law3/e0;", "t3", "()Law3/e0;", "state", "Lxv3/b2;", "i", "Lxv3/b2;", "fetchingJob", "j", "Lma/y0;", "savedQuery", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a03.r */
/* loaded from: classes2.dex */
public final class C0091r<D extends InterfaceC46510y0.a> extends AbstractC4086d1 implements InterfaceC0087n<D> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC78634e batching;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean allowPartialSuccess;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean enableAutoPersistedQueries;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<D>> state;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC84046b2 fetchingJob;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC46510y0<D> savedQuery;

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.viewmodels.SharedUIViewModelImpl$getData$1", m123675f = "SharedUIViewModel.kt", m123676l = {133, BuildConfig.VERSION_CODE}, m123677m = "invokeSuspend")
    /* renamed from: a03.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f386d;

        /* renamed from: e */
        public final /* synthetic */ C0091r<D> f387e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<D> f388f;

        /* renamed from: g */
        public final /* synthetic */ C76869j f389g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<D>> f390h;

        /* compiled from: SharedUIViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: a03.r$a$a, reason: collision with other inner class name */
        public static final class C89034a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<D>> f391d;

            public C89034a(InterfaceC5597e0<AbstractC76863d<D>> interfaceC5597e0) {
                this.f391d = interfaceC5597e0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends D> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f391d.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0091r<D> c0091r, InterfaceC46510y0<D> interfaceC46510y0, C76869j c76869j, InterfaceC5597e0<AbstractC76863d<D>> interfaceC5597e0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f387e = c0091r;
            this.f388f = interfaceC46510y0;
            this.f389g = c76869j;
            this.f390h = interfaceC5597e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f387e, this.f388f, this.f389g, this.f390h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f386d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L4a
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L34
            L1e:
                kotlin.ResultKt.m122984b(r6)
                a03.r<D extends ma.y0$a> r6 = r5.f387e
                uz2.n r6 = a03.C0091r.m253s3(r6)
                ma.y0<D extends ma.y0$a> r1 = r5.f388f
                uz2.j r4 = r5.f389g
                r5.f386d = r3
                java.lang.Object r6 = r6.mo240795a(r1, r4, r5)
                if (r6 != r0) goto L34
                goto L49
            L34:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                aw3.i r6 = aw3.C5608k.m25686f(r6)
                a03.r$a$a r1 = new a03.r$a$a
                aw3.e0<uz2.d<D extends ma.y0$a>> r3 = r5.f390h
                r1.<init>(r3)
                r5.f386d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: a03.C0091r.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.viewmodels.SharedUIViewModelImpl$getData$2", m123675f = "SharedUIViewModel.kt", m123676l = {DateTimeConstants.HOURS_PER_WEEK, 175}, m123677m = "invokeSuspend")
    /* renamed from: a03.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f392d;

        /* renamed from: e */
        public final /* synthetic */ C0091r<D> f393e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<D> f394f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f395g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f396h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<D>> f397i;

        /* compiled from: SharedUIViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: a03.r$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<D>> f398d;

            public a(InterfaceC5597e0<AbstractC76863d<D>> interfaceC5597e0) {
                this.f398d = interfaceC5597e0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends D> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f398d.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0091r<D> c0091r, InterfaceC46510y0<D> interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC5597e0<AbstractC76863d<D>> interfaceC5597e0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f393e = c0091r;
            this.f394f = interfaceC46510y0;
            this.f395g = enumC81214a;
            this.f396h = enumC76865f;
            this.f397i = interfaceC5597e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f393e, this.f394f, this.f395g, this.f396h, this.f397i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
        
            if (r12.collect(r13, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f392d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r13)
                goto L60
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                kotlin.ResultKt.m122984b(r13)
                r11 = r12
                goto L4a
            L1f:
                kotlin.ResultKt.m122984b(r13)
                a03.r<D extends ma.y0$a> r13 = r12.f393e
                uz2.n r4 = a03.C0091r.m253s3(r13)
                ma.y0<D extends ma.y0$a> r5 = r12.f394f
                a03.r<D extends ma.y0$a> r13 = r12.f393e
                vz2.e r6 = a03.C0091r.m250p3(r13)
                wz2.a r7 = r12.f395g
                uz2.f r8 = r12.f396h
                a03.r<D extends ma.y0$a> r13 = r12.f393e
                boolean r9 = a03.C0091r.m249o3(r13)
                a03.r<D extends ma.y0$a> r13 = r12.f393e
                boolean r10 = a03.C0091r.m251q3(r13)
                r12.f392d = r3
                r11 = r12
                java.lang.Object r13 = r4.mo240798d(r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L4a
                goto L5f
            L4a:
                aw3.i r13 = (aw3.InterfaceC5604i) r13
                aw3.i r12 = aw3.C5608k.m25686f(r13)
                a03.r$b$a r13 = new a03.r$b$a
                aw3.e0<uz2.d<D extends ma.y0$a>> r1 = r11.f397i
                r13.<init>(r1)
                r11.f392d = r2
                java.lang.Object r12 = r12.collect(r13, r11)
                if (r12 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: a03.C0091r.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C0091r(InterfaceC76873n interfaceC76873n, AbstractC78634e abstractC78634e, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC76873n, (i14 & 2) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? true : z15);
    }

    @Override // a03.InterfaceC0087n
    @Deprecated
    /* renamed from: L2 */
    public void mo241L2(@NotNull InterfaceC46510y0<D> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced) throws IOException {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Buffer buffer = new Buffer();
        C62141c c62141c = new C62141c(buffer, null);
        InterfaceC46510y0 interfaceC46510y0 = this.savedQuery;
        if (interfaceC46510y0 != null) {
            C46504v0.m146504b(interfaceC46510y0, c62141c, null, 2, null);
        }
        String utf8 = buffer.readUtf8();
        Buffer buffer2 = new Buffer();
        C46504v0.m146504b(query, new C62141c(buffer2, null), null, 2, null);
        String utf82 = buffer2.readUtf8();
        if (isForced || !Intrinsics.m123810e(utf8, utf82)) {
            this.savedQuery = query;
            InterfaceC84046b2 interfaceC84046b2 = this.fetchingJob;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            getState().setValue(new AbstractC76863d.Loading(null, null, 2, null));
            this.fetchingJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(this, query, cacheStrategy, fetchStrategy, getState(), null), 3, null);
        }
    }

    @Override // a03.InterfaceC0087n
    @NotNull
    /* renamed from: t3, reason: merged with bridge method [inline-methods] */
    public InterfaceC5597e0<AbstractC76863d<D>> getState() {
        return this.state;
    }

    @Override // a03.InterfaceC0087n
    /* renamed from: w */
    public void mo242w(@NotNull InterfaceC46510y0<D> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced, ViewMetadata viewMetaData) throws IOException {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Buffer buffer = new Buffer();
        C62141c c62141c = new C62141c(buffer, null);
        InterfaceC46510y0 interfaceC46510y0 = this.savedQuery;
        if (interfaceC46510y0 != null) {
            C46504v0.m146504b(interfaceC46510y0, c62141c, null, 2, null);
        }
        String utf8 = buffer.readUtf8();
        Buffer buffer2 = new Buffer();
        C46504v0.m146504b(query, new C62141c(buffer2, null), null, 2, null);
        String utf82 = buffer2.readUtf8();
        if (isForced || !Intrinsics.m123810e(utf8, utf82)) {
            this.savedQuery = query;
            InterfaceC84046b2 interfaceC84046b2 = this.fetchingJob;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            getState().setValue(new AbstractC76863d.Loading(null, null, 2, null));
            InterfaceC5597e0<AbstractC76863d<D>> state = getState();
            this.fetchingJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(this, query, new C76869j.a().m240780b(this.batching).m240782d(cacheStrategy).m240784f(fetchStrategy).m240779a(this.allowPartialSuccess).m240783e(this.enableAutoPersistedQueries).m240785g(viewMetaData).m240781c(), state, null), 3, null);
        }
    }

    public C0091r(@NotNull InterfaceC76873n sharedUIRepo, @NotNull AbstractC78634e batching, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(batching, "batching");
        this.sharedUIRepo = sharedUIRepo;
        this.batching = batching;
        this.allowPartialSuccess = z14;
        this.enableAutoPersistedQueries = z15;
        this.state = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }
}
