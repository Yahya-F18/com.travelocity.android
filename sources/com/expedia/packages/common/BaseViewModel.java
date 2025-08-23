package com.expedia.packages.common;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.packages.navigation.NavigationController;
import com.expedia.packages.navigation.routing.ScreenRoute;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J@\u0010\u0014\u001a\u00020\u000e\"\b\b\u0000\u0010\u0011*\u00020\n\"\b\b\u0001\u0010\u0012*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0084\u0001\u0010 \u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u000e2*\b\u0004\u0010\u001a\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001629\b\u0004\u0010\u001f\u001a3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001bH\u0084\bø\u0001\u0000¢\u0006\u0004\b \u0010!J3\u0010#\u001a\u00020\u00042\u001e\b\u0004\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0016H\u0084\bø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0014¢\u0006\u0004\b%\u0010\u0003J\u0011\u0010&\u001a\u0004\u0018\u00010\u0006H\u0004¢\u0006\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00060"}, m122960d2 = {"Lcom/expedia/packages/common/BaseViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "cancelRequests", "Lcom/expedia/packages/navigation/NavigationController;", "navigationController", "setNavigationController", "(Lcom/expedia/packages/navigation/NavigationController;)V", "Lcom/expedia/packages/navigation/routing/ScreenRoute;", "T", "Lcom/expedia/packages/navigation/routing/NavigableRoute;", "destinationRoute", "", "navigateTo", "(Lcom/expedia/packages/navigation/routing/NavigableRoute;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "PR", "parentRoute", "navigateBackTo", "(Lcom/expedia/packages/navigation/routing/NavigableRoute;Lcom/expedia/packages/navigation/routing/NavigableRoute;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "task", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "outFlow", "out", "addJob", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "block", "runOnMainDispatcher", "(Lkotlin/jvm/functions/Function1;)V", "onCleared", "getNavigationController", "()Lcom/expedia/packages/navigation/NavigationController;", "mNavigationController", "Lcom/expedia/packages/navigation/NavigationController;", "", "Lxv3/b2;", "routineJobs", "Ljava/util/List;", "getRoutineJobs", "()Ljava/util/List;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public abstract class BaseViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;
    private NavigationController mNavigationController;

    @NotNull
    private final List<InterfaceC84046b2> routineJobs = new ArrayList();

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1", m123675f = "BaseViewModel.kt", m123676l = {50}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.common.BaseViewModel$addJob$1 */
    public static final class C164621 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<NetworkResult<? extends T>, Continuation<? super Unit>, Object> $out;
        final /* synthetic */ Function1<Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>>, Object> $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: BaseViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$1", m123675f = "BaseViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.common.BaseViewModel$addJob$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends T>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th4;
                return anonymousClass1.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                ((Throwable) this.L$0).printStackTrace();
                return Unit.f159932a;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: BaseViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n"}, m122960d2 = {"<anonymous>", "", "T", "", "it", "Lcom/expedia/packages/utils/NetworkResult;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 176)
        @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$2", m123675f = "BaseViewModel.kt", m123676l = {59}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.common.BaseViewModel$addJob$1$2, reason: invalid class name */
        public static final class AnonymousClass2<T> extends SuspendLambda implements Function2<NetworkResult<? extends T>, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<NetworkResult<? extends T>, Continuation<? super Unit>, Object> $out;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(Function2<? super NetworkResult<? extends T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$out = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$out, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(NetworkResult<? extends T> networkResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    NetworkResult<? extends T> networkResult = (NetworkResult) this.L$0;
                    Function2<NetworkResult<? extends T>, Continuation<? super Unit>, Object> function2 = this.$out;
                    this.label = 1;
                    if (function2.invoke(networkResult, this) == objM68194g) {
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

            public final Object invokeSuspend$$forInline(Object obj) {
                this.$out.invoke((NetworkResult) this.L$0, this);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C164621(Function1<? super Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>>, ? extends Object> function1, Function2<? super NetworkResult<? extends T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C164621> continuation) {
            super(2, continuation);
            this.$task = function1;
            this.$out = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C164621 c164621 = new C164621(this.$task, this.$out, continuation);
            c164621.L$0 = obj;
            return c164621;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC84103o0 interfaceC84103o0;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o02 = (InterfaceC84103o0) this.L$0;
                AbstractC84087k0 abstractC84087k0M264495b = C84060e1.m264495b();
                BaseViewModel$addJob$1$flow$1 baseViewModel$addJob$1$flow$1 = new BaseViewModel$addJob$1$flow$1(this.$task, null);
                this.L$0 = interfaceC84103o02;
                this.label = 1;
                Object objM264606g = C84078i.m264606g(abstractC84087k0M264495b, baseViewModel$addJob$1$flow$1, this);
                if (objM264606g == objM68194g) {
                    return objM68194g;
                }
                interfaceC84103o0 = interfaceC84103o02;
                obj = objM264606g;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                ResultKt.m122984b(obj);
            }
            C5608k.m25664O(C5608k.m25669T(C5608k.m25688g(C5608k.m25686f((InterfaceC5604i) obj), new AnonymousClass1(null)), new AnonymousClass2(this.$out, null)), interfaceC84103o0);
            return Unit.f159932a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            AbstractC84087k0 abstractC84087k0M264495b = C84060e1.m264495b();
            BaseViewModel$addJob$1$flow$1 baseViewModel$addJob$1$flow$1 = new BaseViewModel$addJob$1$flow$1(this.$task, null);
            InlineMarker.m123805c(0);
            Object objM264606g = C84078i.m264606g(abstractC84087k0M264495b, baseViewModel$addJob$1$flow$1, this);
            InlineMarker.m123805c(1);
            C5608k.m25664O(C5608k.m25669T(C5608k.m25688g(C5608k.m25686f((InterfaceC5604i) objM264606g), new AnonymousClass1(null)), new AnonymousClass2(this.$out, null)), interfaceC84103o0);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C164621) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel", m123675f = "BaseViewModel.kt", m123676l = {38}, m123677m = "navigateBackTo")
    /* renamed from: com.expedia.packages.common.BaseViewModel$navigateBackTo$1 */
    public static final class C164631<R extends ScreenRoute, PR extends ScreenRoute> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C164631(Continuation<? super C164631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseViewModel.this.navigateBackTo(null, null, this);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel", m123675f = "BaseViewModel.kt", m123676l = {30}, m123677m = "navigateTo")
    /* renamed from: com.expedia.packages.common.BaseViewModel$navigateTo$1 */
    public static final class C164641<T extends ScreenRoute> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C164641(Continuation<? super C164641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseViewModel.this.navigateTo(null, this);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$runOnMainDispatcher$1", m123675f = "BaseViewModel.kt", m123676l = {67}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.common.BaseViewModel$runOnMainDispatcher$1 */
    public static final class C164651 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        int label;

        /* compiled from: BaseViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$runOnMainDispatcher$1$1", m123675f = "BaseViewModel.kt", m123676l = {68}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.common.BaseViewModel$runOnMainDispatcher$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$block = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$block, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                    this.label = 1;
                    if (function1.invoke(this) == objM68194g) {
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

            public final Object invokeSuspend$$forInline(Object obj) {
                this.$block.invoke(this);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C164651(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C164651> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C164651(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, null);
                this.label = 1;
                if (C84078i.m264606g(abstractC84089k2M264496c, anonymousClass1, this) == objM68194g) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, null);
            InlineMarker.m123805c(0);
            C84078i.m264606g(abstractC84089k2M264496c, anonymousClass1, this);
            InlineMarker.m123805c(1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C164651) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private final void cancelRequests() {
        Iterator<T> it = this.routineJobs.iterator();
        while (it.hasNext()) {
            InterfaceC84046b2.a.m264439a((InterfaceC84046b2) it.next(), null, 1, null);
        }
        this.routineJobs.clear();
    }

    public final <T> void addJob(@NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>>, ? extends Object> task, @NotNull Function2<? super NetworkResult<? extends T>, ? super Continuation<? super Unit>, ? extends Object> out) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(out, "out");
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C164621(task, out, null), 3, null));
    }

    /* renamed from: getNavigationController, reason: from getter */
    public final NavigationController getMNavigationController() {
        return this.mNavigationController;
    }

    @NotNull
    public final List<InterfaceC84046b2> getRoutineJobs() {
        return this.routineJobs;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <R extends com.expedia.packages.navigation.routing.ScreenRoute, PR extends com.expedia.packages.navigation.routing.ScreenRoute> java.lang.Object navigateBackTo(@org.jetbrains.annotations.NotNull com.expedia.packages.navigation.routing.NavigableRoute<R> r5, @org.jetbrains.annotations.NotNull com.expedia.packages.navigation.routing.NavigableRoute<PR> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.expedia.packages.common.BaseViewModel.C164631
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.packages.common.BaseViewModel$navigateBackTo$1 r0 = (com.expedia.packages.common.BaseViewModel.C164631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.packages.common.BaseViewModel$navigateBackTo$1 r0 = new com.expedia.packages.common.BaseViewModel$navigateBackTo$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.expedia.packages.navigation.routing.NavigableRoute r4 = (com.expedia.packages.navigation.routing.NavigableRoute) r4
            kotlin.ResultKt.m122984b(r7)
            goto L47
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.packages.navigation.NavigationController r4 = r4.mNavigationController
            if (r4 == 0) goto L4a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.navigateBackTo(r5, r6, r0)
            if (r4 != r1) goto L47
            return r1
        L47:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L4a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.getPath()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "NavigationController is not defined, impossible to navigate to "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.common.BaseViewModel.navigateBackTo(com.expedia.packages.navigation.routing.NavigableRoute, com.expedia.packages.navigation.routing.NavigableRoute, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends com.expedia.packages.navigation.routing.ScreenRoute> java.lang.Object navigateTo(@org.jetbrains.annotations.NotNull com.expedia.packages.navigation.routing.NavigableRoute<T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.packages.common.BaseViewModel.C164641
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.packages.common.BaseViewModel$navigateTo$1 r0 = (com.expedia.packages.common.BaseViewModel.C164641) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.packages.common.BaseViewModel$navigateTo$1 r0 = new com.expedia.packages.common.BaseViewModel$navigateTo$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.expedia.packages.navigation.routing.NavigableRoute r4 = (com.expedia.packages.navigation.routing.NavigableRoute) r4
            kotlin.ResultKt.m122984b(r6)
            goto L47
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.packages.navigation.NavigationController r4 = r4.mNavigationController
            if (r4 == 0) goto L4a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.navigateTo(r5, r0)
            if (r4 != r1) goto L47
            return r1
        L47:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L4a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.getPath()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "NavigationController is not defined, impossible to navigate to "
            r6.append(r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.common.BaseViewModel.navigateTo(com.expedia.packages.navigation.routing.NavigableRoute, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        cancelRequests();
    }

    public final void runOnMainDispatcher(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C164651(block, null), 3, null);
    }

    public final void setNavigationController(@NotNull NavigationController navigationController) {
        Intrinsics.checkNotNullParameter(navigationController, "navigationController");
        this.mNavigationController = navigationController;
    }
}
