package va;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.exception.CacheMissException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import du3.C23268a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43328f;
import ma.C46466c0;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46484l0;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import p175db.C21455a;
import p616ta.C71937b;
import sa.C68106g;
import sa.C68114o;
import sa.InterfaceC68100a;
import sa.InterfaceC68101b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ApolloCacheInterceptor.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001(B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010JF\u0010\u0016\u001a\u00020\u0013\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017JN\u0010\u001e\u001a\u00020\u0013\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ;\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\b*\u00020 2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u0010J;\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\b*\u00020\"2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\u0010J5\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\b*\u00020\"2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%JC\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R%\u0010\u001a\u001a\u00020\u0019\"\b\b\u0000\u0010\b*\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\t8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lva/a;", "Lbb/a;", "Lsa/b;", "Lsa/a;", PlaceTypes.STORE, "<init>", "(Lsa/a;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "block", "h", "(Lma/d;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ReqResponseLog.KEY_RESPONSE, "Lma/c0;", "customScalarAdapters", "", "", "extraKeys", "i", "(Lma/d;Lma/e;Lma/c0;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", PhoneLaunchActivity.TAG, "Lma/y0$a;", "g", "k", "(Lma/d;Lma/c0;)Lma/e;", "l", "(Lma/d;Lbb/b;Lma/c0;)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsa/a;", "e", "()Lsa/a;", "d", "(Lma/d;)Lma/c0;", "b", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: va.a */
/* loaded from: classes12.dex */
public final class C77498a implements InterfaceC6282a, InterfaceC68101b {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68100a store;

    /* compiled from: ApolloCacheInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lva/a$a;", "", "<init>", "()V", "Lta/b;", "b", "()Lta/b;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: va.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final C71937b m243209b() {
            return new C71937b.a().m224526a("apollo-date", String.valueOf(C21455a.m63002a() / 1000)).m224528c();
        }

        public Companion() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: ApolloCacheInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/q0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$interceptMutation$1", m123675f = "ApolloCacheInterceptor.kt", m123676l = {144, 165, 182, 187}, m123677m = "invokeSuspend")
    /* renamed from: va.a$b */
    public static final class b<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f315911d;

        /* renamed from: e */
        public Object f315912e;

        /* renamed from: f */
        public int f315913f;

        /* renamed from: g */
        public /* synthetic */ Object f315914g;

        /* renamed from: h */
        public final /* synthetic */ C46467d<D> f315915h;

        /* renamed from: i */
        public final /* synthetic */ C77498a f315916i;

        /* renamed from: j */
        public final /* synthetic */ C46466c0 f315917j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC6283b f315918k;

        /* compiled from: ApolloCacheInterceptor.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: va.a$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC46494q0.a f315919d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef<C46469e<D>> f315920e;

            /* renamed from: f */
            public final /* synthetic */ Ref.ObjectRef<Set<String>> f315921f;

            /* renamed from: g */
            public final /* synthetic */ C77498a f315922g;

            /* renamed from: h */
            public final /* synthetic */ C46467d<D> f315923h;

            /* renamed from: i */
            public final /* synthetic */ C46466c0 f315924i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC5606j<C46469e<D>> f315925j;

            /* compiled from: ApolloCacheInterceptor.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$interceptMutation$1$1", m123675f = "ApolloCacheInterceptor.kt", m123676l = {171, 176, 177}, m123677m = "emit")
            /* renamed from: va.a$b$a$a, reason: collision with other inner class name */
            public static final class C90231a extends ContinuationImpl {

                /* renamed from: d */
                public Object f315926d;

                /* renamed from: e */
                public Object f315927e;

                /* renamed from: f */
                public Object f315928f;

                /* renamed from: g */
                public /* synthetic */ Object f315929g;

                /* renamed from: h */
                public final /* synthetic */ a<T> f315930h;

                /* renamed from: i */
                public int f315931i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90231a(a<? super T> aVar, Continuation<? super C90231a> continuation) {
                    super(continuation);
                    this.f315930h = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f315929g = obj;
                    this.f315931i |= Integer.MIN_VALUE;
                    return this.f315930h.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC46494q0.a aVar, Ref.ObjectRef<C46469e<D>> objectRef, Ref.ObjectRef<Set<String>> objectRef2, C77498a c77498a, C46467d<D> c46467d, C46466c0 c46466c0, InterfaceC5606j<? super C46469e<D>> interfaceC5606j) {
                this.f315919d = aVar;
                this.f315920e = objectRef;
                this.f315921f = objectRef2;
                this.f315922g = c77498a;
                this.f315923h = c46467d;
                this.f315924i = c46466c0;
                this.f315925j = interfaceC5606j;
            }

            /* JADX WARN: Code restructure failed: missing block: B:41:0x00d3, code lost:
            
                if (r11.emit(r10, r6) != r0) goto L43;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(ma.C46469e<D> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
                /*
                    Method dump skipped, instructions count: 217
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: va.C77498a.b.a.emit(ma.e, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* compiled from: ApolloCacheInterceptor.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/q0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$interceptMutation$1$networkResponses$1", m123675f = "ApolloCacheInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: va.a$b$b, reason: collision with other inner class name */
        public static final class C90232b extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f315932d;

            /* renamed from: e */
            public /* synthetic */ Object f315933e;

            /* renamed from: f */
            public final /* synthetic */ Ref.ObjectRef<ApolloException> f315934f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90232b(Ref.ObjectRef<ApolloException> objectRef, Continuation<? super C90232b> continuation) {
                super(2, continuation);
                this.f315934f = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C90232b c90232b = new C90232b(this.f315934f, continuation);
                c90232b.f315933e = obj;
                return c90232b;
            }

            /* JADX WARN: Type inference failed for: r2v4, types: [T, com.apollographql.apollo.exception.ApolloException] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f315932d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C46469e c46469e = (C46469e) this.f315933e;
                this.f315934f.f160328d = c46469e.exception;
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
                return ((C90232b) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C46467d<D> c46467d, C77498a c77498a, C46466c0 c46466c0, InterfaceC6283b interfaceC6283b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f315915h = c46467d;
            this.f315916i = c77498a;
            this.f315917j = c46466c0;
            this.f315918k = interfaceC6283b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f315915h, this.f315916i, this.f315917j, this.f315918k, continuation);
            bVar.f315914g = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x011d, code lost:
        
            if (r1.mo213755f((java.util.Set) r0, r20) != r7) goto L41;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00d6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 291
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: va.C77498a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: ApolloCacheInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/y0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$interceptQuery$1", m123675f = "ApolloCacheInterceptor.kt", m123676l = {198, 200}, m123677m = "invokeSuspend")
    /* renamed from: va.a$c */
    public static final class c<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f315935d;

        /* renamed from: e */
        public /* synthetic */ Object f315936e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315937f;

        /* renamed from: g */
        public final /* synthetic */ C77498a f315938g;

        /* renamed from: h */
        public final /* synthetic */ C46467d<D> f315939h;

        /* renamed from: i */
        public final /* synthetic */ C46466c0 f315940i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC6283b f315941j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, C77498a c77498a, C46467d<D> c46467d, C46466c0 c46466c0, InterfaceC6283b interfaceC6283b, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f315937f = z14;
            this.f315938g = c77498a;
            this.f315939h = c46467d;
            this.f315940i = c46466c0;
            this.f315941j = interfaceC6283b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f315937f, this.f315938g, this.f315939h, this.f315940i, this.f315941j, continuation);
            cVar.f315936e = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
        
            if (aw3.C5608k.m25712y(r7, r1, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f315935d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.m122984b(r7)
                goto L4e
            L1b:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f315936e
                aw3.j r7 = (aw3.InterfaceC5606j) r7
                boolean r1 = r6.f315937f
                if (r1 == 0) goto L39
                va.a r1 = r6.f315938g
                ma.d<D> r2 = r6.f315939h
                ma.c0 r4 = r6.f315940i
                ma.e r1 = va.C77498a.m243197b(r1, r2, r4)
                r6.f315935d = r3
                java.lang.Object r6 = r7.emit(r1, r6)
                if (r6 != r0) goto L4e
                goto L4d
            L39:
                va.a r1 = r6.f315938g
                ma.d<D> r3 = r6.f315939h
                bb.b r4 = r6.f315941j
                ma.c0 r5 = r6.f315940i
                aw3.i r1 = va.C77498a.m243198c(r1, r3, r4, r5)
                r6.f315935d = r2
                java.lang.Object r6 = aw3.C5608k.m25712y(r7, r1, r6)
                if (r6 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: va.C77498a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: ApolloCacheInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$maybeAsync$2", m123675f = "ApolloCacheInterceptor.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: va.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f315942d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f315943e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f315943e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f315943e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f315942d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.f315943e;
                    this.f315942d = 1;
                    if (function1.invoke(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
            } catch (Throwable th4) {
                kotlin.Function1.m1231c().invoke(new Exception("An exception occurred while writing to the cache asynchronously", th4));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ApolloCacheInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$maybeWriteToCache$2", m123675f = "ApolloCacheInterceptor.kt", m123676l = {85, 89}, m123677m = "invokeSuspend")
    /* renamed from: va.a$e */
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f315944d;

        /* renamed from: e */
        public final /* synthetic */ C46469e<D> f315945e;

        /* renamed from: f */
        public final /* synthetic */ C46467d<D> f315946f;

        /* renamed from: g */
        public final /* synthetic */ C77498a f315947g;

        /* renamed from: h */
        public final /* synthetic */ C46466c0 f315948h;

        /* renamed from: i */
        public final /* synthetic */ Set<String> f315949i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C46469e<D> c46469e, C46467d<D> c46467d, C77498a c77498a, C46466c0 c46466c0, Set<String> set, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f315945e = c46469e;
            this.f315946f = c46467d;
            this.f315947g = c77498a;
            this.f315948h = c46466c0;
            this.f315949i = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f315945e, this.f315946f, this.f315947g, this.f315948h, this.f315949i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
        
            if (r12 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
        
            if (r11.mo213755f(r12, r10) != r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00a7, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f315944d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r12)
                goto La8
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1b:
                kotlin.ResultKt.m122984b(r12)
                r10 = r11
                goto L89
            L20:
                kotlin.ResultKt.m122984b(r12)
                ma.e<D> r12 = r11.f315945e
                D extends ma.u0$a r12 = r12.data
                if (r12 == 0) goto L8c
                ma.d<D> r12 = r11.f315946f
                ta.b r12 = sa.C68114o.m213795h(r12)
                ma.e<D> r1 = r11.f315945e
                ta.b r1 = sa.C68114o.m213796i(r1)
                ta.b r12 = r12.m224525d(r1)
                ma.d<D> r1 = r11.f315946f
                boolean r1 = sa.C68114o.m213804q(r1)
                if (r1 == 0) goto L4b
                va.a$a r1 = va.C77498a.INSTANCE
                ta.b r1 = va.C77498a.Companion.m243208a(r1)
                ta.b r12 = r12.m224525d(r1)
            L4b:
                ma.d<D> r1 = r11.f315946f
                boolean r1 = sa.C68114o.m213801n(r1)
                if (r1 == 0) goto L68
                ta.b$a r1 = new ta.b$a
                r1.<init>()
                java.lang.String r4 = "memory-cache-only"
                java.lang.String r5 = "true"
                ta.b$a r1 = r1.m224526a(r4, r5)
                ta.b r1 = r1.m224528c()
                ta.b r12 = r12.m224525d(r1)
            L68:
                r8 = r12
                va.a r12 = r11.f315947g
                sa.a r4 = r12.getStore()
                ma.d<D> r12 = r11.f315946f
                ma.u0 r5 = r12.m146376g()
                ma.e<D> r12 = r11.f315945e
                D extends ma.u0$a r6 = r12.data
                kotlin.jvm.internal.Intrinsics.m123812g(r6)
                ma.c0 r7 = r11.f315948h
                r11.f315944d = r3
                r9 = 0
                r10 = r11
                java.lang.Object r12 = r4.mo213752c(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L89
                goto La7
            L89:
                java.util.Set r12 = (java.util.Set) r12
                goto L91
            L8c:
                r10 = r11
                java.util.Set r12 = kotlin.collections.C41081x.m123629e()
            L91:
                va.a r11 = r10.f315947g
                sa.a r11 = r11.getStore()
                java.util.Set<java.lang.String> r1 = r10.f315949i
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Set r12 = kotlin.collections.C41082y.m123637m(r12, r1)
                r10.f315944d = r2
                java.lang.Object r11 = r11.mo213755f(r12, r10)
                if (r11 != r0) goto La8
            La7:
                return r0
            La8:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: va.C77498a.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((e) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: va.a$f */
    public static final class f<D> implements InterfaceC5604i<C46469e<D>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f315950d;

        /* renamed from: e */
        public final /* synthetic */ long f315951e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: va.a$f$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f315952d;

            /* renamed from: e */
            public final /* synthetic */ long f315953e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$readFromNetwork$$inlined$map$1$2", m123675f = "ApolloCacheInterceptor.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: va.a$f$a$a, reason: collision with other inner class name */
            public static final class C90233a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f315954d;

                /* renamed from: e */
                public int f315955e;

                public C90233a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f315954d = obj;
                    this.f315955e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, long j14) {
                this.f315952d = interfaceC5606j;
                this.f315953e = j14;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof va.C77498a.f.a.C90233a
                    if (r0 == 0) goto L13
                    r0 = r9
                    va.a$f$a$a r0 = (va.C77498a.f.a.C90233a) r0
                    int r1 = r0.f315955e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f315955e = r1
                    goto L18
                L13:
                    va.a$f$a$a r0 = new va.a$f$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f315954d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f315955e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r9)
                    goto L6a
                L29:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L31:
                    kotlin.ResultKt.m122984b(r9)
                    aw3.j r9 = r7.f315952d
                    ma.e r8 = (ma.C46469e) r8
                    ma.e$a r2 = r8.m146409b()
                    sa.g$a r4 = new sa.g$a
                    r4.<init>()
                    long r5 = r7.f315953e
                    sa.g$a r7 = r4.m213776h(r5)
                    long r4 = p175db.C21455a.m63002a()
                    sa.g$a r7 = r7.m213774f(r4)
                    com.apollographql.apollo.exception.ApolloException r8 = r8.exception
                    sa.g$a r7 = r7.m213775g(r8)
                    sa.g r7 = r7.m213769a()
                    ma.e$a r7 = sa.C68114o.m213789b(r2, r7)
                    ma.e r7 = r7.m146411b()
                    r0.f315955e = r3
                    java.lang.Object r7 = r9.emit(r7, r0)
                    if (r7 != r1) goto L6a
                    return r1
                L6a:
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: va.C77498a.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public f(InterfaceC5604i interfaceC5604i, long j14) {
            this.f315950d = interfaceC5604i;
            this.f315951e = j14;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f315950d.collect(new a(interfaceC5606j, this.f315951e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: ApolloCacheInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor$readFromNetwork$1", m123675f = "ApolloCacheInterceptor.kt", m123676l = {265}, m123677m = "invokeSuspend")
    /* renamed from: va.a$g */
    public static final class g<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f315957d;

        /* renamed from: e */
        public /* synthetic */ Object f315958e;

        /* renamed from: g */
        public final /* synthetic */ C46467d<D> f315960g;

        /* renamed from: h */
        public final /* synthetic */ C46466c0 f315961h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C46467d<D> c46467d, C46466c0 c46466c0, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f315960g = c46467d;
            this.f315961h = c46466c0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = C77498a.this.new g(this.f315960g, this.f315961h, continuation);
            gVar.f315958e = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f315957d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C46469e c46469e = (C46469e) this.f315958e;
                C77498a c77498a = C77498a.this;
                C46467d<D> c46467d = this.f315960g;
                C46466c0 c46466c0 = this.f315961h;
                this.f315957d = 1;
                if (C77498a.m243199j(c77498a, c46467d, c46469e, c46466c0, null, this, 8, null) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((g) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C77498a(@NotNull InterfaceC68100a store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m243199j(C77498a c77498a, C46467d c46467d, C46469e c46469e, C46466c0 c46466c0, Set set, Continuation continuation, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            set = C41081x.m123629e();
        }
        return c77498a.m243205i(c46467d, c46469e, c46466c0, set, continuation);
    }

    @NotNull
    /* renamed from: d */
    public final <D extends InterfaceC46502u0.a> C46466c0 m243200d(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        InterfaceC46484l0.b bVarMo146420b = c46467d.getExecutionContext().mo146420b(C46466c0.INSTANCE);
        Intrinsics.m123812g(bVarMo146420b);
        return (C46466c0) bVarMo146420b;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final InterfaceC68100a getStore() {
        return this.store;
    }

    /* renamed from: f */
    public final <D extends InterfaceC46494q0.a> InterfaceC5604i<C46469e<D>> m243202f(C46467d<D> request, InterfaceC6283b chain) {
        return C5608k.m25659J(new b(request, this, m243200d(request), chain, null));
    }

    /* renamed from: g */
    public final <D extends InterfaceC46510y0.a> InterfaceC5604i<C46469e<D>> m243203g(C46467d<D> request, InterfaceC6283b chain) {
        return C5608k.m25659J(new c(C68114o.m213799l(request), this, request, m243200d(request), chain, null));
    }

    /* renamed from: h */
    public final <D extends InterfaceC46502u0.a> Object m243204h(C46467d<D> c46467d, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        if (!C68114o.m213806s(c46467d)) {
            Object objInvoke = function1.invoke(continuation);
            return objInvoke == C23268a.m68194g() ? objInvoke : Unit.f159932a;
        }
        InterfaceC46484l0.b bVarMo146420b = c46467d.getExecutionContext().mo146420b(C43328f.INSTANCE);
        Intrinsics.m123812g(bVarMo146420b);
        C84086k.m264625d(((C43328f) bVarMo146420b).getCoroutineScope(), null, null, new d(function1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public final <D extends InterfaceC46502u0.a> Object m243205i(C46467d<D> c46467d, C46469e<D> c46469e, C46466c0 c46466c0, Set<String> set, Continuation<? super Unit> continuation) {
        if (C68114o.m213798k(c46467d)) {
            return Unit.f159932a;
        }
        if (c46469e.data == null) {
            return Unit.f159932a;
        }
        if (c46469e.m146408a() && !C68114o.m213803p(c46467d)) {
            return Unit.f159932a;
        }
        Object objM243204h = m243204h(c46467d, new e(c46469e, c46467d, this, c46466c0, set, null), continuation);
        return objM243204h == C23268a.m68194g() ? objM243204h : Unit.f159932a;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC46502u0<D> interfaceC46502u0M146376g = request.m146376g();
        if (interfaceC46502u0M146376g instanceof InterfaceC46494q0) {
            InterfaceC5604i<C46469e<D>> interfaceC5604iM243202f = m243202f(request, chain);
            Intrinsics.m123813h(interfaceC5604iM243202f, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<com.apollographql.apollo.api.ApolloResponse<D of com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor.intercept>>");
            return interfaceC5604iM243202f;
        }
        if (interfaceC46502u0M146376g instanceof InterfaceC46510y0) {
            InterfaceC5604i<C46469e<D>> interfaceC5604iM243203g = m243203g(request, chain);
            Intrinsics.m123813h(interfaceC5604iM243203g, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<com.apollographql.apollo.api.ApolloResponse<D of com.apollographql.apollo.cache.normalized.internal.ApolloCacheInterceptor.intercept>>");
            return interfaceC5604iM243203g;
        }
        throw new IllegalStateException(("Unknown operation " + request.m146376g()).toString());
    }

    /* renamed from: k */
    public final <D extends InterfaceC46510y0.a> C46469e<D> m243206k(C46467d<D> request, C46466c0 customScalarAdapters) {
        InterfaceC46502u0<D> interfaceC46502u0M146376g = request.m146376g();
        long jM63002a = C21455a.m63002a();
        try {
            C71937b c71937bM213795h = C68114o.m213795h(request);
            if (C68114o.m213801n(request)) {
                c71937bM213795h = c71937bM213795h.m224525d(new C71937b.a().m224526a("memory-cache-only", InterfaceC20301b.a.f69438p).m224528c());
            }
            return C68114o.m213789b(new C46469e.a(interfaceC46502u0M146376g, request.getRequestUuid()).m146412c((InterfaceC46510y0.a) this.store.mo213754e(interfaceC46502u0M146376g, customScalarAdapters, c71937bM213795h)).m146410a(request.getExecutionContext()), new C68106g.a().m213773e(jM63002a).m213770b(C21455a.m63002a()).m213771c(true).m213769a()).m146416g(true).m146411b();
        } catch (CacheMissException e14) {
            return C68114o.m213789b(new C46469e.a(interfaceC46502u0M146376g, request.getRequestUuid()).m146414e(e14).m146410a(request.getExecutionContext()), new C68106g.a().m213773e(jM63002a).m213770b(C21455a.m63002a()).m213771c(false).m213772d(e14).m213769a()).m146416g(true).m146411b();
        }
    }

    /* renamed from: l */
    public final <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> m243207l(C46467d<D> request, InterfaceC6283b chain, C46466c0 customScalarAdapters) {
        return new f(C5608k.m25669T(chain.mo27580a(request), new g(request, customScalarAdapters, null)), C21455a.m63002a());
    }
}
