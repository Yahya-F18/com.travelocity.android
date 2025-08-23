package eh3;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.core.template.models.TemplateState;
import du3.C23268a;
import fh3.C27300h;
import fh3.PageMetaData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xg3.C82922a;
import xg3.C82923b;
import xj0.InterfaceC83041d;
import yg3.InterfaceC85419a;
import zg3.MerchandisingNavigationArgs;

/* compiled from: GetMerchandisingComponentsUseCase.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00110\u0010*\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$¨\u0006%"}, m122960d2 = {"Leh3/d;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lxj0/d;", "templateDataProvider", "Lxg3/b;", "merchandisingURLMapper", "Lxg3/a;", "merchandisingComponentMapper", "Lfh3/h;", "logger", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lxj0/d;Lxg3/b;Lxg3/a;Lfh3/h;)V", "Lzg3/b;", "merchandisingNavigationArgs", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lyg3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzg3/b;)Law3/i;", "Lcom/eg/android/core/template/models/TemplateState;", "", "pageName", "e", "(Law3/i;Ljava/lang/String;)Law3/i;", "", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "b", "Lxj0/d;", "Lxg3/b;", "Lxg3/a;", "Lfh3/h;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eh3.d */
/* loaded from: classes6.dex */
public final class C24798d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnlEvaluator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC83041d templateDataProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C82923b merchandisingURLMapper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C82922a merchandisingComponentMapper;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C27300h logger;

    /* compiled from: GetMerchandisingComponentsUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lyg3/a;", "it", "", "<anonymous>", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.usecase.GetMerchandisingComponentsUseCase$invoke$1", m123675f = "GetMerchandisingComponentsUseCase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eh3.d$a */
    public static final class a extends SuspendLambda implements Function2<EGResult<? extends List<? extends InterfaceC85419a>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88905d;

        /* renamed from: e */
        public /* synthetic */ Object f88906e;

        /* renamed from: g */
        public final /* synthetic */ PageMetaData f88908g;

        /* renamed from: h */
        public final /* synthetic */ MerchandisingNavigationArgs f88909h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PageMetaData pageMetaData, MerchandisingNavigationArgs merchandisingNavigationArgs, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f88908g = pageMetaData;
            this.f88909h = merchandisingNavigationArgs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C24798d.this.new a(this.f88908g, this.f88909h, continuation);
            aVar.f88906e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EGResult<? extends List<? extends InterfaceC85419a>> eGResult, Continuation<? super Unit> continuation) {
            return ((a) create(eGResult, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88905d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C24798d.this.logger.m81171a(this.f88908g.getTemplateId(), this.f88909h.getDeeplinkURL(), (EGResult) this.f88906e);
            return Unit.f159932a;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eh3.d$b */
    public static final class b implements InterfaceC5604i<EGResult<? extends List<? extends InterfaceC85419a>>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f88910d;

        /* renamed from: e */
        public final /* synthetic */ C24798d f88911e;

        /* renamed from: f */
        public final /* synthetic */ String f88912f;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: eh3.d$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f88913d;

            /* renamed from: e */
            public final /* synthetic */ C24798d f88914e;

            /* renamed from: f */
            public final /* synthetic */ String f88915f;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.experiences.merchandising.usecase.GetMerchandisingComponentsUseCase$mapToComponents$$inlined$map$1$2", m123675f = "GetMerchandisingComponentsUseCase.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: eh3.d$b$a$a, reason: collision with other inner class name */
            public static final class C89662a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f88916d;

                /* renamed from: e */
                public int f88917e;

                public C89662a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f88916d = obj;
                    this.f88917e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C24798d c24798d, String str) {
                this.f88913d = interfaceC5606j;
                this.f88914e = c24798d;
                this.f88915f = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof eh3.C24798d.b.a.C89662a
                    if (r0 == 0) goto L13
                    r0 = r7
                    eh3.d$b$a$a r0 = (eh3.C24798d.b.a.C89662a) r0
                    int r1 = r0.f88917e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f88917e = r1
                    goto L18
                L13:
                    eh3.d$b$a$a r0 = new eh3.d$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f88916d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f88917e
                    r3 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r3) goto L2a
                    kotlin.ResultKt.m122984b(r7)
                    goto La2
                L2a:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L32:
                    kotlin.ResultKt.m122984b(r7)
                    aw3.j r7 = r5.f88913d
                    com.eg.android.core.template.models.TemplateState r6 = (com.p063eg.android.core.template.models.TemplateState) r6
                    boolean r2 = r6 instanceof com.p063eg.android.core.template.models.TemplateState.Loaded
                    r4 = 0
                    if (r2 == 0) goto L70
                    com.eg.android.core.template.models.TemplateState$Loaded r6 = (com.p063eg.android.core.template.models.TemplateState.Loaded) r6
                    com.eg.android.core.template.models.TemplateResponse r6 = r6.getResponse()
                    java.util.List r6 = r6.getComponents()
                    r2 = r6
                    java.util.Collection r2 = (java.util.Collection) r2
                    boolean r2 = r2.isEmpty()
                    if (r2 != 0) goto L63
                    eh3.d r2 = r5.f88914e
                    xg3.a r2 = eh3.C24798d.m73590b(r2)
                    java.lang.String r5 = r5.f88915f
                    java.util.List r5 = r2.m261766g(r5, r6)
                    com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                    r6.<init>(r5)
                    goto L99
                L63:
                    com.expedia.bookings.platformfeatures.result.EGResult$Error r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r2 = "No components found"
                    r5.<init>(r2)
                    r6.<init>(r4, r5)
                    goto L99
                L70:
                    boolean r5 = r6 instanceof com.eg.android.core.template.models.TemplateState.Loading
                    if (r5 == 0) goto L7a
                    com.expedia.bookings.platformfeatures.result.EGResult$Loading r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
                    r6.<init>(r4)
                    goto L99
                L7a:
                    boolean r5 = r6 instanceof com.p063eg.android.core.template.models.TemplateState.Error
                    if (r5 == 0) goto La5
                    com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                    com.eg.android.core.template.models.TemplateState$Error r6 = (com.p063eg.android.core.template.models.TemplateState.Error) r6
                    java.lang.Throwable r2 = r6.getThrowable()
                    if (r2 != 0) goto L95
                    java.lang.Error r2 = new java.lang.Error
                    com.eg.android.core.template.models.ErrorType r6 = r6.getType()
                    java.lang.String r6 = r6.toString()
                    r2.<init>(r6)
                L95:
                    r5.<init>(r4, r2)
                    r6 = r5
                L99:
                    r0.f88917e = r3
                    java.lang.Object r5 = r7.emit(r6, r0)
                    if (r5 != r1) goto La2
                    return r1
                La2:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                La5:
                    kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                    r5.<init>()
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: eh3.C24798d.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC5604i interfaceC5604i, C24798d c24798d, String str) {
            this.f88910d = interfaceC5604i;
            this.f88911e = c24798d;
            this.f88912f = str;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super EGResult<? extends List<? extends InterfaceC85419a>>> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f88910d.collect(new a(interfaceC5606j, this.f88911e, this.f88912f), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    public C24798d(@NotNull TnLEvaluator tnlEvaluator, @NotNull InterfaceC83041d templateDataProvider, @NotNull C82923b merchandisingURLMapper, @NotNull C82922a merchandisingComponentMapper, @NotNull C27300h logger) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(templateDataProvider, "templateDataProvider");
        Intrinsics.checkNotNullParameter(merchandisingURLMapper, "merchandisingURLMapper");
        Intrinsics.checkNotNullParameter(merchandisingComponentMapper, "merchandisingComponentMapper");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.tnlEvaluator = tnlEvaluator;
        this.templateDataProvider = templateDataProvider;
        this.merchandisingURLMapper = merchandisingURLMapper;
        this.merchandisingComponentMapper = merchandisingComponentMapper;
        this.logger = logger;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final aw3.InterfaceC5604i<com.expedia.bookings.platformfeatures.result.EGResult<java.util.List<yg3.InterfaceC85419a>>> m73591c(@org.jetbrains.annotations.NotNull zg3.MerchandisingNavigationArgs r13) {
        /*
            r12 = this;
            java.lang.String r0 = "merchandisingNavigationArgs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            xg3.b r0 = r12.merchandisingURLMapper
            fh3.c r0 = r0.m261769a(r13)
            boolean r1 = r12.m73592d()
            r2 = 0
            if (r1 == 0) goto L24
            java.lang.String r1 = r13.getDeeplinkURL()
            fh3.f r3 = fh3.EnumC27298f.f100353i
            java.lang.String r3 = r3.getValue()
            r4 = 2
            r5 = 0
            boolean r1 = kotlin.text.StringsKt.m130301U(r1, r3, r5, r4, r2)
            if (r1 != 0) goto L25
        L24:
            r5 = 1
        L25:
            xj0.d r6 = r12.templateDataProvider
            com.eg.android.core.template.models.TemplateRequestInput r8 = new com.eg.android.core.template.models.TemplateRequestInput
            if (r5 == 0) goto L30
            java.lang.String r1 = r0.getTemplateId()
            goto L31
        L30:
            r1 = r2
        L31:
            java.lang.String r3 = r0.getEgPlatformUrl()
            int r4 = com.experiences.merchandising.C18534R.raw.merchandising_nearby_holidays_template_fallback
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r8.<init>(r1, r3, r4)
            java.util.Map r9 = kotlin.collections.C41077t.m123590j()
            r10 = 1
            r11 = 0
            r7 = 0
            aw3.i r1 = xj0.InterfaceC83041d.a.m262182a(r6, r7, r8, r9, r10, r11)
            java.lang.String r3 = r0.getPageName()
            aw3.i r1 = r12.m73593e(r1, r3)
            eh3.d$a r3 = new eh3.d$a
            r3.<init>(r0, r13, r2)
            aw3.i r12 = aw3.C5608k.m25669T(r1, r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: eh3.C24798d.m73591c(zg3.b):aw3.i");
    }

    /* renamed from: d */
    public final boolean m73592d() {
        return this.tnlEvaluator.isVariant(TnLMVTValue.NATIVE_EXPERIENCE_ROUTING_FOR_DEALS_CAMPAIGN_PAGES, true);
    }

    /* renamed from: e */
    public final InterfaceC5604i<EGResult<List<InterfaceC85419a>>> m73593e(InterfaceC5604i<? extends TemplateState> interfaceC5604i, String str) {
        return new b(interfaceC5604i, this, str);
    }
}
