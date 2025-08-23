package com.expedia.bookings.androidcommon.template.block.blocksource;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.androidcommon.signin.SignInPromptItemFactory;
import com.expedia.bookings.androidcommon.template.block.BlockSource;
import com.expedia.bookings.androidcommon.template.context.TemplateScreenContext;
import com.expedia.bookings.androidcommon.uilistitem.SignInPromptItem;
import com.expedia.bookings.data.template.BlockInfo;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import du3.C23268a;
import fw3.C28469j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInCardBlockSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/blocksource/SignInCardBlockSource;", "Lcom/expedia/bookings/androidcommon/template/block/BlockSource;", "Lcom/expedia/bookings/androidcommon/uilistitem/SignInPromptItem;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;", "signInPromptItemFactory", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;)V", "Lcom/expedia/bookings/data/template/BlockInfo;", "info", "Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;", "context", "", "forceFetch", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "load", "(Lcom/expedia/bookings/data/template/BlockInfo;Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;Z)Law3/i;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SignInCardBlockSource implements BlockSource<SignInPromptItem> {
    public static final int $stable = 8;

    @NotNull
    private final SignInPromptItemFactory signInPromptItemFactory;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final UserState userState;

    /* compiled from: SignInCardBlockSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$1", m123675f = "SignInCardBlockSource.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$1 */
    public static final class C106061 extends SuspendLambda implements Function2<InterfaceC5606j<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C106061(Continuation<? super C106061> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C106061 c106061 = SignInCardBlockSource.this.new C106061(continuation);
            c106061.L$0 = obj;
            return c106061;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C106061) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                Boolean boolM123669a = Boxing.m123669a(SignInCardBlockSource.this.userState.isUserAuthenticated());
                this.label = 1;
                if (interfaceC5606j.emit(boolM123669a, this) == objM68194g) {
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

    public SignInCardBlockSource(@NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserState userState, @NotNull SignInPromptItemFactory signInPromptItemFactory) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(signInPromptItemFactory, "signInPromptItemFactory");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userState = userState;
        this.signInPromptItemFactory = signInPromptItemFactory;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.BlockSource
    @NotNull
    public InterfaceC5604i<EGResult<SignInPromptItem>> load(@NotNull BlockInfo info, TemplateScreenContext context, boolean forceFetch) {
        Intrinsics.checkNotNullParameter(info, "info");
        final InterfaceC5604i interfaceC5604iM25671V = C5608k.m25671V(C5608k.m25707t(C28469j.m84800b(this.userLoginStateChangeListener.getUserLoginStateChanged())), new C106061(null));
        return new InterfaceC5604i<EGResult.Success<? extends SignInPromptItem>>() { // from class: com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1$2 */
            public static final class C106052<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SignInCardBlockSource this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1$2", m123675f = "SignInCardBlockSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C106052.this.emit(null, this);
                    }
                }

                public C106052(InterfaceC5606j interfaceC5606j, SignInCardBlockSource signInCardBlockSource) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = signInCardBlockSource;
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
                        boolean r0 = r6 instanceof com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1.C106052.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1$2$1 r0 = (com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1.C106052.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1$2$1 r0 = new com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L58
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.$this_unsafeFlow
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        boolean r5 = r5.booleanValue()
                        if (r5 == 0) goto L42
                        r4 = 0
                        goto L4c
                    L42:
                        com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource r4 = r4.this$0
                        com.expedia.bookings.androidcommon.signin.SignInPromptItemFactory r4 = com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource.access$getSignInPromptItemFactory$p(r4)
                        com.expedia.bookings.androidcommon.uilistitem.SignInPromptItem r4 = r4.signInPromptItem()
                    L4c:
                        r2.<init>(r4)
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r2, r0)
                        if (r4 != r1) goto L58
                        return r1
                    L58:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.template.block.blocksource.SignInCardBlockSource$load$$inlined$map$1.C106052.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult.Success<? extends SignInPromptItem>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25671V.collect(new C106052(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }
}
