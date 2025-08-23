package com.expedia.bookings.home;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockInfoFactory;
import com.expedia.bookings.androidcommon.template.block.BlockSource;
import com.expedia.bookings.data.template.BlockInfo;
import com.expedia.bookings.data.template.BlockType;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.template.TemplateRepo;
import du3.C23268a;
import fw3.C28469j;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: HomeScreenViewModel.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BF\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001b\u0010\n\u001a\u0017\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0006¢\u0006\u0002\b\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R)\u0010\n\u001a\u0017\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0006¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR0\u0010!\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u00020\u001e0 0\u001d0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001cR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001d0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001cR \u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/home/HomeScreenViewModelImpl;", "Lcom/expedia/bookings/home/HomeScreenViewModel;", "Lcom/expedia/bookings/services/template/TemplateRepo;", "templateRepo", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "", "Lcom/expedia/bookings/data/template/BlockType;", "Lcom/expedia/bookings/androidcommon/template/block/BlockSource;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactory;", "blockInfoFactory", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "<init>", "(Lcom/expedia/bookings/services/template/TemplateRepo;Lcom/expedia/bookings/platformfeatures/user/UserState;Ljava/util/Map;Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactory;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/bookings/services/template/TemplateRepo;", "Ljava/util/Map;", "Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactory;", "Law3/e0;", "", "userId", "Law3/e0;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/template/Template;", "templateResult", "Law3/i;", "", "Lcom/expedia/bookings/data/template/BlockInfo;", "blockInfoList", "Lkotlin/Pair;", "blockSources", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "blocks", "Law3/s0;", "Lcom/expedia/bookings/home/HomeScreenState;", "state", "Law3/s0;", "getState", "()Law3/s0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HomeScreenViewModelImpl extends HomeScreenViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BlockInfoFactory blockInfoFactory;

    @NotNull
    private final InterfaceC5604i<List<BlockInfo>> blockInfoList;

    @NotNull
    private final InterfaceC5604i<List<Pair<BlockSource<?>, BlockInfo>>> blockSources;

    @NotNull
    private final InterfaceC5604i<List<Block>> blocks;

    @NotNull
    private final Map<BlockType, BlockSource<?>> map;

    @NotNull
    private final InterfaceC5625s0<HomeScreenState> state;

    @NotNull
    private final TemplateRepo templateRepo;

    @NotNull
    private final InterfaceC5604i<EGResult<Template>> templateResult;

    @NotNull
    private final InterfaceC5597e0<String> userId;

    /* compiled from: HomeScreenViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$1", m123675f = "HomeScreenViewModel.kt", m123676l = {81}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$1 */
    public static final class C113151 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserLoginStateChangeListener $userLoginStateChangeListener;
        final /* synthetic */ UserState $userState;
        int label;
        final /* synthetic */ HomeScreenViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113151(UserLoginStateChangeListener userLoginStateChangeListener, HomeScreenViewModelImpl homeScreenViewModelImpl, UserState userState, Continuation<? super C113151> continuation) {
            super(2, continuation);
            this.$userLoginStateChangeListener = userLoginStateChangeListener;
            this.this$0 = homeScreenViewModelImpl;
            this.$userState = userState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C113151(this.$userLoginStateChangeListener, this.this$0, this.$userState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(this.$userLoginStateChangeListener.getUserLoginStateChanged()));
                final HomeScreenViewModelImpl homeScreenViewModelImpl = this.this$0;
                final UserState userState = this.$userState;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        InterfaceC5597e0 interfaceC5597e0 = homeScreenViewModelImpl.userId;
                        String expediaUserId = userState.getExpediaUserId();
                        if (expediaUserId == null) {
                            expediaUserId = "";
                        }
                        interfaceC5597e0.setValue(expediaUserId);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C113151) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public HomeScreenViewModelImpl(@NotNull TemplateRepo templateRepo, @NotNull UserState userState, @NotNull Map<BlockType, BlockSource<?>> map, @NotNull BlockInfoFactory blockInfoFactory, @NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(templateRepo, "templateRepo");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(blockInfoFactory, "blockInfoFactory");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        this.templateRepo = templateRepo;
        this.map = map;
        this.blockInfoFactory = blockInfoFactory;
        String expediaUserId = userState.getExpediaUserId();
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(expediaUserId == null ? "" : expediaUserId);
        this.userId = interfaceC5597e0M25784a;
        final InterfaceC5604i<EGResult<Template>> interfaceC5604iM25697k0 = C5608k.m25697k0(interfaceC5597e0M25784a, new HomeScreenViewModelImpl$special$$inlined$flatMapLatest$1(null, this));
        this.templateResult = interfaceC5604iM25697k0;
        final InterfaceC5604i interfaceC5604i = new InterfaceC5604i<List<? extends BlockInfo>>() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1$2 */
            public static final class C113102<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ HomeScreenViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1$2", m123675f = "HomeScreenViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C113102.this.emit(null, this);
                    }
                }

                public C113102(InterfaceC5606j interfaceC5606j, HomeScreenViewModelImpl homeScreenViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = homeScreenViewModelImpl;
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
                        boolean r0 = r7 instanceof com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1.C113102.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1$2$1 r0 = (com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1.C113102.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1$2$1 r0 = new com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L7b
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r6 = (com.expedia.bookings.platformfeatures.result.EGResult) r6
                        java.lang.Object r6 = r6.getData()
                        com.expedia.bookings.data.template.Template r6 = (com.expedia.bookings.data.template.Template) r6
                        if (r6 == 0) goto L6b
                        java.util.List r6 = r6.getComponents()
                        if (r6 == 0) goto L6b
                        java.lang.Iterable r6 = (java.lang.Iterable) r6
                        com.expedia.bookings.home.HomeScreenViewModelImpl r5 = r5.this$0
                        com.expedia.bookings.androidcommon.template.block.BlockInfoFactory r5 = com.expedia.bookings.home.HomeScreenViewModelImpl.access$getBlockInfoFactory$p(r5)
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r2.<init>()
                        java.util.Iterator r6 = r6.iterator()
                    L57:
                        boolean r4 = r6.hasNext()
                        if (r4 == 0) goto L6c
                        java.lang.Object r4 = r6.next()
                        java.util.List r4 = r5.createBlocks(r4)
                        java.lang.Iterable r4 = (java.lang.Iterable) r4
                        kotlin.collections.C41068k.m123544E(r2, r4)
                        goto L57
                    L6b:
                        r2 = 0
                    L6c:
                        if (r2 != 0) goto L72
                        java.util.List r2 = kotlin.collections.C41063f.m123527n()
                    L72:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r2, r0)
                        if (r5 != r1) goto L7b
                        return r1
                    L7b:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$1.C113102.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends BlockInfo>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25697k0.collect(new C113102(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
        this.blockInfoList = interfaceC5604i;
        final InterfaceC5604i interfaceC5604i2 = new InterfaceC5604i<List<? extends Pair<? extends BlockSource<?>, ? extends BlockInfo>>>() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2$2 */
            public static final class C113112<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ HomeScreenViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2$2", m123675f = "HomeScreenViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C113112.this.emit(null, this);
                    }
                }

                public C113112(InterfaceC5606j interfaceC5606j, HomeScreenViewModelImpl homeScreenViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = homeScreenViewModelImpl;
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
                        boolean r0 = r9 instanceof com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2.C113112.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2$2$1 r0 = (com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2.C113112.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2$2$1 r0 = new com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2$2$1
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r9)
                        goto L76
                    L29:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L31:
                        kotlin.ResultKt.m122984b(r9)
                        aw3.j r9 = r7.$this_unsafeFlow
                        java.util.List r8 = (java.util.List) r8
                        java.lang.Iterable r8 = (java.lang.Iterable) r8
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r2.<init>()
                        java.util.Iterator r8 = r8.iterator()
                    L43:
                        boolean r4 = r8.hasNext()
                        if (r4 == 0) goto L6d
                        java.lang.Object r4 = r8.next()
                        com.expedia.bookings.data.template.BlockInfo r4 = (com.expedia.bookings.data.template.BlockInfo) r4
                        com.expedia.bookings.home.HomeScreenViewModelImpl r5 = r7.this$0
                        java.util.Map r5 = com.expedia.bookings.home.HomeScreenViewModelImpl.access$getMap$p(r5)
                        com.expedia.bookings.data.template.BlockType r6 = r4.getType()
                        java.lang.Object r5 = r5.get(r6)
                        com.expedia.bookings.androidcommon.template.block.BlockSource r5 = (com.expedia.bookings.androidcommon.template.block.BlockSource) r5
                        if (r5 == 0) goto L66
                        kotlin.Pair r4 = kotlin.TuplesKt.m122991a(r5, r4)
                        goto L67
                    L66:
                        r4 = 0
                    L67:
                        if (r4 == 0) goto L43
                        r2.add(r4)
                        goto L43
                    L6d:
                        r0.label = r3
                        java.lang.Object r7 = r9.emit(r2, r0)
                        if (r7 != r1) goto L76
                        return r1
                    L76:
                        kotlin.Unit r7 = kotlin.Unit.f159932a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$2.C113112.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends Pair<? extends BlockSource<?>, ? extends BlockInfo>>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604i.collect(new C113112(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
        this.blockSources = interfaceC5604i2;
        final InterfaceC5604i interfaceC5604iM25697k02 = C5608k.m25697k0(new InterfaceC5604i<List<? extends InterfaceC5604i<? extends EGResult<? extends Block>>>>() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3$2 */
            public static final class C113122<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3$2", m123675f = "HomeScreenViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C113122.this.emit(null, this);
                    }
                }

                public C113122(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3.C113122.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3$2$1 r0 = (com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3.C113122.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3$2$1 r0 = new com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r13)
                        goto L78
                    L29:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L31:
                        kotlin.ResultKt.m122984b(r13)
                        aw3.j r11 = r11.$this_unsafeFlow
                        java.util.List r12 = (java.util.List) r12
                        java.lang.Iterable r12 = (java.lang.Iterable) r12
                        java.util.ArrayList r13 = new java.util.ArrayList
                        r2 = 10
                        int r2 = kotlin.collections.C41064g.m123540y(r12, r2)
                        r13.<init>(r2)
                        java.util.Iterator r12 = r12.iterator()
                    L49:
                        boolean r2 = r12.hasNext()
                        if (r2 == 0) goto L6f
                        java.lang.Object r2 = r12.next()
                        kotlin.Pair r2 = (kotlin.Pair) r2
                        java.lang.Object r4 = r2.m122967a()
                        r5 = r4
                        com.expedia.bookings.androidcommon.template.block.BlockSource r5 = (com.expedia.bookings.androidcommon.template.block.BlockSource) r5
                        java.lang.Object r2 = r2.m122968b()
                        r6 = r2
                        com.expedia.bookings.data.template.BlockInfo r6 = (com.expedia.bookings.data.template.BlockInfo) r6
                        r9 = 6
                        r10 = 0
                        r7 = 0
                        r8 = 0
                        aw3.i r2 = com.expedia.bookings.androidcommon.template.block.BlockSource.DefaultImpls.load$default(r5, r6, r7, r8, r9, r10)
                        r13.add(r2)
                        goto L49
                    L6f:
                        r0.label = r3
                        java.lang.Object r11 = r11.emit(r13, r0)
                        if (r11 != r1) goto L78
                        return r1
                    L78:
                        kotlin.Unit r11 = kotlin.Unit.f159932a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$3.C113122.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends InterfaceC5604i<? extends EGResult<? extends Block>>>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604i2.collect(new C113122(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new HomeScreenViewModelImpl$special$$inlined$flattenLatest$1(null));
        final InterfaceC5604i<List<Block>> interfaceC5604iM25707t = C5608k.m25707t(new InterfaceC5604i<List<? extends Block>>() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4$2 */
            public static final class C113132<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4$2", m123675f = "HomeScreenViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C113132.this.emit(null, this);
                    }
                }

                public C113132(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4.C113132.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4$2$1 r0 = (com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4.C113132.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4$2$1 r0 = new com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L64
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        java.util.List r5 = (java.util.List) r5
                        java.lang.Iterable r5 = (java.lang.Iterable) r5
                        java.util.ArrayList r6 = new java.util.ArrayList
                        r6.<init>()
                        java.util.Iterator r5 = r5.iterator()
                    L43:
                        boolean r2 = r5.hasNext()
                        if (r2 == 0) goto L5b
                        java.lang.Object r2 = r5.next()
                        com.expedia.bookings.platformfeatures.result.EGResult r2 = (com.expedia.bookings.platformfeatures.result.EGResult) r2
                        java.lang.Object r2 = r2.getData()
                        com.expedia.bookings.androidcommon.template.block.Block r2 = (com.expedia.bookings.androidcommon.template.block.Block) r2
                        if (r2 == 0) goto L43
                        r6.add(r2)
                        goto L43
                    L5b:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r6, r0)
                        if (r4 != r1) goto L64
                        return r1
                    L64:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$4.C113132.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends Block>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25697k02.collect(new C113132(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
        this.blocks = interfaceC5604iM25707t;
        this.state = C5608k.m25683d0(new InterfaceC5604i<HomeScreenState>() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5$2 */
            public static final class C113142<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5$2", m123675f = "HomeScreenViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C113142.this.emit(null, this);
                    }
                }

                public C113142(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5.C113142.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5$2$1 r0 = (com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5.C113142.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5$2$1 r0 = new com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L46
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        java.util.List r5 = (java.util.List) r5
                        com.expedia.bookings.home.HomeScreenState r6 = new com.expedia.bookings.home.HomeScreenState
                        r6.<init>(r5)
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r6, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$map$5.C113142.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super HomeScreenState> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25707t.collect(new C113142(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new HomeScreenState(C41063f.m123527n()));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C113151(userLoginStateChangeListener, this, userState, null), 3, null);
    }

    @Override // com.expedia.bookings.home.HomeScreenViewModel
    @NotNull
    public InterfaceC5625s0<HomeScreenState> getState() {
        return this.state;
    }
}
