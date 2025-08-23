package iv2;

import a03.InterfaceC0087n;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripsPreloadQuery.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Liv2/e;", Condition.JSON_PROPERTY_ARGUMENTS, "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "Lkotlin/Function1;", "Luz2/d;", "", "onResult", "Liv2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Liv2/e;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function1;)Liv2/f;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iv2.g */
/* loaded from: classes2.dex */
public final class C35664g {

    /* compiled from: TripsPreloadQuery.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0003\u0010\u0004R\u001b\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00058\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"iv2/g$a", "Liv2/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/y0;", "Lma/y0;", "getQuery", "()Lma/y0;", "query", "La03/n;", "Lma/y0$a;", "b", "La03/n;", "getViewModel", "()La03/n;", "viewModel", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv2.g$a */
    public static final class a implements InterfaceC35663f {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC46510y0<?> query;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC0087n<InterfaceC46510y0.a> viewModel;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f136557c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f136558d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC76863d<?>, Unit> f136559e;

        /* compiled from: TripsPreloadQuery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.offline.TripsPreloadQueryKt$preloadQuery$1", m123675f = "TripsPreloadQuery.kt", m123676l = {30}, m123677m = "load")
        /* renamed from: iv2.g$a$a, reason: collision with other inner class name */
        public static final class C89817a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f136560d;

            /* renamed from: f */
            public int f136562f;

            public C89817a(Continuation<? super C89817a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f136560d = obj;
                this.f136562f |= Integer.MIN_VALUE;
                return a.this.mo106710a(this);
            }
        }

        /* compiled from: TripsPreloadQuery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iv2.g$a$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<AbstractC76863d<?>, Unit> f136563d;

            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super AbstractC76863d<?>, Unit> function1) {
                this.f136563d = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends InterfaceC46510y0.a> abstractC76863d, Continuation<? super Unit> continuation) {
                if (!(abstractC76863d instanceof AbstractC76863d.Error) && (!(abstractC76863d instanceof AbstractC76863d.Success) || ((AbstractC76863d.Success) abstractC76863d).getCached())) {
                    return Unit.f159932a;
                }
                this.f136563d.invoke(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsOfflineQueryArguments tripsOfflineQueryArguments, AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Function1<? super AbstractC76863d<?>, Unit> function1) {
            this.f136557c = enumC81214a;
            this.f136558d = enumC76865f;
            this.f136559e = function1;
            this.query = C35660c.m106707a(tripsOfflineQueryArguments, C66892f0.m209689n().contextInput());
            this.viewModel = C66892f0.m209688m(abstractC78634e, false, false, 6, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // iv2.InterfaceC35663f
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo106710a(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r7 = this;
                boolean r0 = r8 instanceof iv2.C35664g.a.C89817a
                if (r0 == 0) goto L13
                r0 = r8
                iv2.g$a$a r0 = (iv2.C35664g.a.C89817a) r0
                int r1 = r0.f136562f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f136562f = r1
                goto L18
            L13:
                iv2.g$a$a r0 = new iv2.g$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f136560d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f136562f
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 == r3) goto L2d
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L2d:
                kotlin.ResultKt.m122984b(r8)
                goto L5b
            L31:
                kotlin.ResultKt.m122984b(r8)
                a03.n<ma.y0$a> r8 = r7.viewModel
                ma.y0<?> r2 = r7.query
                java.lang.String r4 = "null cannot be cast to non-null type com.apollographql.apollo.api.Query<com.apollographql.apollo.api.Query.Data>"
                kotlin.jvm.internal.Intrinsics.m123813h(r2, r4)
                wz2.a r4 = r7.f136557c
                uz2.f r5 = r7.f136558d
                r6 = 0
                r8.mo241L2(r2, r4, r5, r6)
                a03.n<ma.y0$a> r8 = r7.viewModel
                aw3.s0 r8 = r8.getState()
                iv2.g$a$b r2 = new iv2.g$a$b
                kotlin.jvm.functions.Function1<uz2.d<?>, kotlin.Unit> r7 = r7.f136559e
                r2.<init>(r7)
                r0.f136562f = r3
                java.lang.Object r7 = r8.collect(r2, r0)
                if (r7 != r1) goto L5b
                return r1
            L5b:
                kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
                r7.<init>()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: iv2.C35664g.a.mo106710a(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC35663f m106711a(@NotNull TripsOfflineQueryArguments arguments, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching, @NotNull Function1<? super AbstractC76863d<?>, Unit> onResult) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        return new a(arguments, batching, cacheStrategy, fetchStrategy, onResult);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC35663f m106712b(TripsOfflineQueryArguments tripsOfflineQueryArguments, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 4) != 0) {
            enumC76865f = EnumC76865f.f311916h;
        }
        if ((i14 & 8) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        return m106711a(tripsOfflineQueryArguments, enumC81214a, enumC76865f, abstractC78634e, function1);
    }
}
