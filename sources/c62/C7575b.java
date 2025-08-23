package c62;

import a62.AbstractC0304i;
import a62.InterfaceC0303h;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import h62.FlightListingsQueryInputs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetLoadingQueryUseCase.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086B¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lc62/b;", "", "La62/h;", "loadingRepo", "<init>", "(La62/h;)V", "Lh62/c;", "queryInputs", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Law3/i;", "La62/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh62/c;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La62/h;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c62.b */
/* loaded from: classes19.dex */
public final class C7575b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0303h loadingRepo;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c62.b$a */
    public static final class a implements InterfaceC5604i<AbstractC0304i> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f39002d;

        /* renamed from: e */
        public final /* synthetic */ FlightListingsQueryInputs f39003e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: c62.b$a$a, reason: collision with other inner class name */
        public static final class C89347a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f39004d;

            /* renamed from: e */
            public final /* synthetic */ FlightListingsQueryInputs f39005e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.domain.usecases.GetLoadingQueryUseCase$invoke$$inlined$map$1$2", m123675f = "GetLoadingQueryUseCase.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: c62.b$a$a$a, reason: collision with other inner class name */
            public static final class C89348a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f39006d;

                /* renamed from: e */
                public int f39007e;

                public C89348a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f39006d = obj;
                    this.f39007e |= Integer.MIN_VALUE;
                    return C89347a.this.emit(null, this);
                }
            }

            public C89347a(InterfaceC5606j interfaceC5606j, FlightListingsQueryInputs flightListingsQueryInputs) {
                this.f39004d = interfaceC5606j;
                this.f39005e = flightListingsQueryInputs;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof c62.C7575b.a.C89347a.C89348a
                    if (r0 == 0) goto L13
                    r0 = r8
                    c62.b$a$a$a r0 = (c62.C7575b.a.C89347a.C89348a) r0
                    int r1 = r0.f39007e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f39007e = r1
                    goto L18
                L13:
                    c62.b$a$a$a r0 = new c62.b$a$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f39006d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f39007e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r8)
                    goto L8e
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.m122984b(r8)
                    aw3.j r8 = r6.f39004d
                    uz2.d r7 = (uz2.AbstractC76863d) r7
                    boolean r2 = r7 instanceof uz2.AbstractC76863d.Loading
                    if (r2 == 0) goto L48
                    a62.i$b r7 = new a62.i$b
                    h62.c r6 = r6.f39005e
                    int r6 = r6.getLegNumber()
                    r7.<init>(r6)
                    goto L85
                L48:
                    boolean r2 = r7 instanceof uz2.AbstractC76863d.Success
                    if (r2 == 0) goto L65
                    a62.i$c r2 = new a62.i$c
                    h62.c r6 = r6.f39005e
                    int r6 = r6.getLegNumber()
                    uz2.d$c r7 = (uz2.AbstractC76863d.Success) r7
                    java.lang.Object r4 = r7.mo240752a()
                    rr.b$b r4 = (p584rr.FlightListingsLoadingQuery.Data) r4
                    java.util.Map r7 = r7.mo240753b()
                    r2.<init>(r6, r4, r7)
                    r7 = r2
                    goto L85
                L65:
                    boolean r2 = r7 instanceof uz2.AbstractC76863d.Error
                    if (r2 == 0) goto L91
                    h62.c r6 = r6.f39005e
                    int r6 = r6.getLegNumber()
                    uz2.d$a r7 = (uz2.AbstractC76863d.Error) r7
                    java.util.Map r2 = r7.mo240753b()
                    java.lang.Object r4 = r7.mo240752a()
                    rr.b$b r4 = (p584rr.FlightListingsLoadingQuery.Data) r4
                    java.util.List r7 = r7.m240754c()
                    a62.i$a r5 = new a62.i$a
                    r5.<init>(r6, r4, r2, r7)
                    r7 = r5
                L85:
                    r0.f39007e = r3
                    java.lang.Object r6 = r8.emit(r7, r0)
                    if (r6 != r1) goto L8e
                    return r1
                L8e:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                L91:
                    kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                    r6.<init>()
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: c62.C7575b.a.C89347a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, FlightListingsQueryInputs flightListingsQueryInputs) {
            this.f39002d = interfaceC5604i;
            this.f39003e = flightListingsQueryInputs;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC0304i> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f39002d.collect(new C89347a(interfaceC5606j, this.f39003e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: GetLoadingQueryUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.domain.usecases.GetLoadingQueryUseCase", m123675f = "GetLoadingQueryUseCase.kt", m123676l = {ConnectionResult.API_DISABLED}, m123677m = "invoke")
    /* renamed from: c62.b$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f39009d;

        /* renamed from: e */
        public /* synthetic */ Object f39010e;

        /* renamed from: g */
        public int f39012g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39010e = obj;
            this.f39012g |= Integer.MIN_VALUE;
            return C7575b.this.m31597a(null, null, null, this);
        }
    }

    public C7575b(@NotNull InterfaceC0303h loadingRepo) {
        Intrinsics.checkNotNullParameter(loadingRepo, "loadingRepo");
        this.loadingRepo = loadingRepo;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m31597a(@org.jetbrains.annotations.NotNull h62.FlightListingsQueryInputs r5, @org.jetbrains.annotations.NotNull wz2.EnumC81214a r6, @org.jetbrains.annotations.NotNull uz2.EnumC76865f r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends a62.AbstractC0304i>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof c62.C7575b.b
            if (r0 == 0) goto L13
            r0 = r8
            c62.b$b r0 = (c62.C7575b.b) r0
            int r1 = r0.f39012g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39012g = r1
            goto L18
        L13:
            c62.b$b r0 = new c62.b$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f39010e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f39012g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f39009d
            r5 = r4
            h62.c r5 = (h62.FlightListingsQueryInputs) r5
            kotlin.ResultKt.m122984b(r8)
            goto L46
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.m122984b(r8)
            a62.h r4 = r4.loadingRepo
            r0.f39009d = r5
            r0.f39012g = r3
            java.lang.Object r8 = r4.mo872a(r5, r6, r7, r0)
            if (r8 != r1) goto L46
            return r1
        L46:
            aw3.i r8 = (aw3.InterfaceC5604i) r8
            c62.b$a r4 = new c62.b$a
            r4.<init>(r8, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c62.C7575b.m31597a(h62.c, wz2.a, uz2.f, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
