package com.expedia.profile.rewards.hub.composables;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.profile.rewards.emailcompletenessexperiment.EmailPromptPosition;
import com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel;
import com.expedia.profile.rewards.hub.RewardsHubAction;
import com.expedia.profile.rewards.hub.RewardsHubScreenViewModel;
import com.expedia.profile.rewards.hub.ViewState;
import com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt;
import du3.C23268a;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90451d1;
import kotlin.C90452f1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.af2;
import p274h0.C31127c;
import p274h0.C31129e;
import p274h0.C31131g;
import p274h0.C31132h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: RewardsHubScreen.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aQ\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001ac\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u001b²\u0006\f\u0010\u0018\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "shouldShowCloseIcon", "Lmd0/af2;", "inlineNotificationPosition", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/profile/rewards/hub/RewardsHubScreenViewModel;", "viewModel", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModel;", "emailPromptViewModel", "Lkotlin/Function0;", "", "emailPromptContent", "RewardsHubScreen", "(ZLmd0/af2;Landroidx/compose/ui/Modifier;Lcom/expedia/profile/rewards/hub/RewardsHubScreenViewModel;Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModel;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;", "emailPromptPosition", "hasSentImpression", "onImpressionSent", "ScreenComponents", "(Landroidx/compose/ui/Modifier;Lcom/expedia/profile/rewards/hub/RewardsHubScreenViewModel;Lmd0/af2;ZLkotlin/jvm/functions/Function2;Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "EmailPromptComponent", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/profile/rewards/hub/ViewState;", "uiState", "", "brandFilter", "profile_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RewardsHubScreenKt {

    /* compiled from: RewardsHubScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1", m123675f = "RewardsHubScreen.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1 */
    public static final class C177621 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<EmailPromptPosition> $emailPromptPosition;
        final /* synthetic */ RewardsEmailPromptViewModel $emailPromptViewModel;
        final /* synthetic */ AbstractC4126q $lifecycle;
        final /* synthetic */ C2831w2 $scaffoldState;
        int label;

        /* compiled from: RewardsHubScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1", m123675f = "RewardsHubScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<EmailPromptPosition> $emailPromptPosition;
            final /* synthetic */ RewardsEmailPromptViewModel $emailPromptViewModel;
            final /* synthetic */ C2831w2 $scaffoldState;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: RewardsHubScreen.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1", m123675f = "RewardsHubScreen.kt", m123676l = {89, 92}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C895581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.ObjectRef<EmailPromptPosition> $emailPromptPosition;
                final /* synthetic */ RewardsEmailPromptViewModel $emailPromptViewModel;
                final /* synthetic */ C2831w2 $scaffoldState;
                int label;

                /* compiled from: RewardsHubScreen.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", GrowthMobileProviderImpl.MESSAGE, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$1", m123675f = "RewardsHubScreen.kt", m123676l = {90}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C895591 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                    final /* synthetic */ C2831w2 $scaffoldState;
                    /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C895591(C2831w2 c2831w2, Continuation<? super C895591> continuation) {
                        super(2, continuation);
                        this.$scaffoldState = c2831w2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C895591 c895591 = new C895591(this.$scaffoldState, continuation);
                        c895591.L$0 = obj;
                        return c895591;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.label;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            String str = (String) this.L$0;
                            C2749h3 c2749h3M11258b = this.$scaffoldState.getSnackbarHostState();
                            this.label = 1;
                            if (C2749h3.m10859e(c2749h3M11258b, str, null, null, this, 6, null) == objM68194g) {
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
                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return ((C895591) create(str, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: RewardsHubScreen.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$2", m123675f = "RewardsHubScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$2, reason: invalid class name */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<EmailPromptPosition, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Ref.ObjectRef<EmailPromptPosition> $emailPromptPosition;
                    /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(Ref.ObjectRef<EmailPromptPosition> objectRef, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$emailPromptPosition = objectRef;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$emailPromptPosition, continuation);
                        anonymousClass2.L$0 = obj;
                        return anonymousClass2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(EmailPromptPosition emailPromptPosition, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass2) create(emailPromptPosition, continuation)).invokeSuspend(Unit.f159932a);
                    }

                    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.expedia.profile.rewards.emailcompletenessexperiment.EmailPromptPosition] */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        C23268a.m68194g();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        this.$emailPromptPosition.f160328d = (EmailPromptPosition) this.L$0;
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C895581(RewardsEmailPromptViewModel rewardsEmailPromptViewModel, C2831w2 c2831w2, Ref.ObjectRef<EmailPromptPosition> objectRef, Continuation<? super C895581> continuation) {
                    super(2, continuation);
                    this.$emailPromptViewModel = rewardsEmailPromptViewModel;
                    this.$scaffoldState = c2831w2;
                    this.$emailPromptPosition = objectRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C895581(this.$emailPromptViewModel, this.$scaffoldState, this.$emailPromptPosition, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
                
                    if (aw3.C5608k.m25696k(r7, r1, r6) == r0) goto L23;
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
                        int r1 = r6.label
                        r2 = 0
                        r3 = 2
                        r4 = 1
                        if (r1 == 0) goto L1f
                        if (r1 == r4) goto L1b
                        if (r1 != r3) goto L13
                        kotlin.ResultKt.m122984b(r7)
                        goto L56
                    L13:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L1b:
                        kotlin.ResultKt.m122984b(r7)
                        goto L3c
                    L1f:
                        kotlin.ResultKt.m122984b(r7)
                        com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel r7 = r6.$emailPromptViewModel
                        if (r7 == 0) goto L3c
                        aw3.i0 r7 = r7.getEmailPromptToastMessages()
                        if (r7 == 0) goto L3c
                        com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$1 r1 = new com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$1
                        androidx.compose.material.w2 r5 = r6.$scaffoldState
                        r1.<init>(r5, r2)
                        r6.label = r4
                        java.lang.Object r7 = aw3.C5608k.m25696k(r7, r1, r6)
                        if (r7 != r0) goto L3c
                        goto L55
                    L3c:
                        com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel r7 = r6.$emailPromptViewModel
                        if (r7 == 0) goto L56
                        aw3.s0 r7 = r7.getEmailPromptPosition()
                        if (r7 == 0) goto L56
                        com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$2 r1 = new com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$1$1$1$2
                        kotlin.jvm.internal.Ref$ObjectRef<com.expedia.profile.rewards.emailcompletenessexperiment.EmailPromptPosition> r4 = r6.$emailPromptPosition
                        r1.<init>(r4, r2)
                        r6.label = r3
                        java.lang.Object r6 = aw3.C5608k.m25696k(r7, r1, r6)
                        if (r6 != r0) goto L56
                    L55:
                        return r0
                    L56:
                        kotlin.Unit r6 = kotlin.Unit.f159932a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt.C177621.AnonymousClass1.C895581.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C895581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RewardsEmailPromptViewModel rewardsEmailPromptViewModel, C2831w2 c2831w2, Ref.ObjectRef<EmailPromptPosition> objectRef, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$emailPromptViewModel = rewardsEmailPromptViewModel;
                this.$scaffoldState = c2831w2;
                this.$emailPromptPosition = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$emailPromptViewModel, this.$scaffoldState, this.$emailPromptPosition, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C84086k.m264625d((InterfaceC84103o0) this.L$0, null, null, new C895581(this.$emailPromptViewModel, this.$scaffoldState, this.$emailPromptPosition, null), 3, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C177621(AbstractC4126q abstractC4126q, RewardsEmailPromptViewModel rewardsEmailPromptViewModel, C2831w2 c2831w2, Ref.ObjectRef<EmailPromptPosition> objectRef, Continuation<? super C177621> continuation) {
            super(2, continuation);
            this.$lifecycle = abstractC4126q;
            this.$emailPromptViewModel = rewardsEmailPromptViewModel;
            this.$scaffoldState = c2831w2;
            this.$emailPromptPosition = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C177621(this.$lifecycle, this.$emailPromptViewModel, this.$scaffoldState, this.$emailPromptPosition, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q abstractC4126q = this.$lifecycle;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$emailPromptViewModel, this.$scaffoldState, this.$emailPromptPosition, null);
                this.label = 1;
                if (C4124p0.m18741a(abstractC4126q, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C177621) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RewardsHubScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$RewardsHubScreen$2 */
    public static final class C177632 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> $emailPromptContent;
        final /* synthetic */ Ref.ObjectRef<EmailPromptPosition> $emailPromptPosition;
        final /* synthetic */ InterfaceC53449i1<Boolean> $hasSentImpression$delegate;
        final /* synthetic */ af2 $inlineNotificationPosition;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ boolean $shouldShowCloseIcon;
        final /* synthetic */ InterfaceC53426d3<ViewState> $uiState$delegate;
        final /* synthetic */ RewardsHubScreenViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C177632(Modifier modifier, InterfaceC53426d3<? extends ViewState> interfaceC53426d3, RewardsHubScreenViewModel rewardsHubScreenViewModel, InterfaceC53449i1<Boolean> interfaceC53449i1, Context context, af2 af2Var, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Ref.ObjectRef<EmailPromptPosition> objectRef) {
            this.$modifier = modifier;
            this.$uiState$delegate = interfaceC53426d3;
            this.$viewModel = rewardsHubScreenViewModel;
            this.$hasSentImpression$delegate = interfaceC53449i1;
            this.$context = context;
            this.$inlineNotificationPosition = af2Var;
            this.$shouldShowCloseIcon = z14;
            this.$emailPromptContent = function2;
            this.$emailPromptPosition = objectRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(RewardsHubScreenViewModel rewardsHubScreenViewModel, InterfaceC53449i1 interfaceC53449i1) {
            rewardsHubScreenViewModel.onAction(RewardsHubAction.Reload.INSTANCE);
            RewardsHubScreenKt.RewardsHubScreen$lambda$4(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context) {
            rewardsHubScreenViewModel.onAction(new RewardsHubAction.NavigateBack(context));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(InterfaceC53449i1 interfaceC53449i1) {
            RewardsHubScreenKt.RewardsHubScreen$lambda$4(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            C2024l c2024l;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(451434096, i15, -1, "com.expedia.profile.rewards.hub.composables.RewardsHubScreen.<anonymous> (RewardsHubScreen.kt:99)");
            }
            boolean z14 = RewardsHubScreenKt.RewardsHubScreen$lambda$0(this.$uiState$delegate) instanceof ViewState.Loading;
            interfaceC3048a.mo12271u(-2021941041);
            final RewardsHubScreenViewModel rewardsHubScreenViewModel = this.$viewModel;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$hasSentImpression$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.profile.rewards.hub.composables.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RewardsHubScreenKt.C177632.invoke$lambda$1$lambda$0(rewardsHubScreenViewModel, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            C31131g c31131gM92864a = C31132h.m92864a(z14, function0, 0.0f, 0.0f, interfaceC3048a, 48, 12);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C31129e.m92833d(C2043r1.m7571f(this.$modifier, 0.0f, 1, null), c31131gM92864a, false, 2, null), padding), "RewardsHubScreen");
            final RewardsHubScreenViewModel rewardsHubScreenViewModel2 = this.$viewModel;
            final Context context = this.$context;
            af2 af2Var = this.$inlineNotificationPosition;
            boolean z15 = this.$shouldShowCloseIcon;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.$emailPromptContent;
            Ref.ObjectRef<EmailPromptPosition> objectRef = this.$emailPromptPosition;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$hasSentImpression$delegate;
            InterfaceC53426d3<ViewState> interfaceC53426d3 = this.$uiState$delegate;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l2 = C2024l.f10204a;
            if (RewardsHubScreenKt.RewardsHubScreen$lambda$0(interfaceC53426d3) instanceof ViewState.Error) {
                interfaceC3048a.mo12271u(1807231337);
                ViewState viewStateRewardsHubScreen$lambda$0 = RewardsHubScreenKt.RewardsHubScreen$lambda$0(interfaceC53426d3);
                ViewState.Error error = viewStateRewardsHubScreen$lambda$0 instanceof ViewState.Error ? (ViewState.Error) viewStateRewardsHubScreen$lambda$0 : null;
                if (error == null || !error.getShowNetworkError()) {
                    interfaceC3048a.mo12271u(1807582629);
                    C90452f1.m232953b(function0, interfaceC3048a, 6);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1807342689);
                    interfaceC3048a.mo12271u(58305552);
                    boolean zMo12268t = interfaceC3048a.mo12268t(rewardsHubScreenViewModel2) | interfaceC3048a.mo12203Q(context);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: com.expedia.profile.rewards.hub.composables.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RewardsHubScreenKt.C177632.invoke$lambda$6$lambda$3$lambda$2(rewardsHubScreenViewModel2, context);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C90451d1.m232945b(function0, (Function0) objMo12199O2, interfaceC3048a, 6);
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
                c2024l = c2024l2;
            } else {
                interfaceC3048a.mo12271u(1807753067);
                EmailPromptPosition emailPromptPosition = objectRef.f160328d;
                if (emailPromptPosition == null) {
                    emailPromptPosition = EmailPromptPosition.ABOVE_BENEFITS_DROPDOWN;
                }
                EmailPromptPosition emailPromptPosition2 = emailPromptPosition;
                boolean zRewardsHubScreen$lambda$3 = RewardsHubScreenKt.RewardsHubScreen$lambda$3(interfaceC53449i12);
                interfaceC3048a.mo12271u(58329710);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC53449i12);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.profile.rewards.hub.composables.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RewardsHubScreenKt.C177632.invoke$lambda$6$lambda$5$lambda$4(interfaceC53449i12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                c2024l = c2024l2;
                RewardsHubScreenKt.ScreenComponents(null, rewardsHubScreenViewModel2, af2Var, z15, function2, emailPromptPosition2, zRewardsHubScreen$lambda$3, (Function0) objMo12199O3, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
            }
            C31127c.m92818d(z14, c31131gM92864a, c2024l.mo7508d(Modifier.INSTANCE, companion2.m12810m()), 0L, 0L, false, interfaceC3048a, C31131g.f116626j << 3, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: RewardsHubScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt$ScreenComponents$3 */
    public static final class C177643 implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> $emailPromptContent;
        final /* synthetic */ EmailPromptPosition $emailPromptPosition;
        final /* synthetic */ boolean $hasSentImpression;
        final /* synthetic */ af2 $inlineNotificationPosition;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function0<Unit> $onImpressionSent;
        final /* synthetic */ RewardsHubScreenViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C177643(Modifier modifier, af2 af2Var, RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, EmailPromptPosition emailPromptPosition, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14, Function0<Unit> function0) {
            this.$modifier = modifier;
            this.$inlineNotificationPosition = af2Var;
            this.$viewModel = rewardsHubScreenViewModel;
            this.$context = context;
            this.$emailPromptPosition = emailPromptPosition;
            this.$emailPromptContent = function2;
            this.$hasSentImpression = z14;
            this.$onImpressionSent = function0;
        }

        private static final String invoke$lambda$26$lambda$1(InterfaceC53449i1<String> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$10$lambda$9(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenWebView(context, it));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$12$lambda$11(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenDeepLink(context, it, false, 4, null));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$14$lambda$13(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenWebView(context, url));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$16$lambda$15(InterfaceC53449i1 interfaceC53449i1, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            interfaceC53449i1.setValue(value);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$19$lambda$18(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, UiLinkAction uiLinkAction) {
            String value;
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
            if (httpURI != null && (value = httpURI.getValue()) != null) {
                rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenWebView(context, value));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$22$lambda$21(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, UiLinkAction uiLinkAction) {
            UiLinkAction.Resource resource;
            Uri uri;
            HttpURI httpURI;
            String value;
            if (uiLinkAction != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null && (httpURI = uri.getHttpURI()) != null && (value = httpURI.getValue()) != null) {
                rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenDeepLink(context, value, false, 4, null));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$25$lambda$24(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, UiLinkAction uiLinkAction) {
            String value;
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
            if (httpURI != null && (value = httpURI.getValue()) != null) {
                rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenDeepLink(context, value, false, 4, null));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$4$lambda$3(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenWebView(context, it));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$6$lambda$5(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenWebView(context, url));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$8$lambda$7(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenWebView(context, it));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
            */
        public final void invoke(androidx.compose.foundation.layout.InterfaceC2039q r68, androidx.compose.runtime.InterfaceC3048a r69, int r70) {
            /*
                Method dump skipped, instructions count: 1399
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt.C177643.invoke(androidx.compose.foundation.layout.q, androidx.compose.runtime.a, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmailPromptComponent(final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(899531570);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                function2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(899531570, i16, -1, "com.expedia.profile.rewards.hub.composables.EmailPromptComponent (RewardsHubScreen.kt:289)");
            }
            if (function2 != null) {
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i16 & 14));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.rewards.hub.composables.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardsHubScreenKt.EmailPromptComponent$lambda$11(function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmailPromptComponent$lambda$11(Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        EmailPromptComponent(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014c  */
    /* JADX WARN: Type inference failed for: r13v3, types: [androidx.compose.material.h3, androidx.compose.material.z0] */
    /* JADX WARN: Type inference failed for: r8v13, types: [kotlin.jvm.functions.Function2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RewardsHubScreen(final boolean r40, @org.jetbrains.annotations.NotNull final md0.af2 r41, androidx.compose.p019ui.Modifier r42, com.expedia.profile.rewards.hub.RewardsHubScreenViewModel r43, com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt.RewardsHubScreen(boolean, md0.af2, androidx.compose.ui.Modifier, com.expedia.profile.rewards.hub.RewardsHubScreenViewModel, com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewState RewardsHubScreen$lambda$0(InterfaceC53426d3<? extends ViewState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 RewardsHubScreen$lambda$2$lambda$1() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RewardsHubScreen$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RewardsHubScreen$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RewardsHubScreen$lambda$5(boolean z14, af2 af2Var, Modifier modifier, RewardsHubScreenViewModel rewardsHubScreenViewModel, RewardsEmailPromptViewModel rewardsEmailPromptViewModel, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        RewardsHubScreen(z14, af2Var, modifier, rewardsHubScreenViewModel, rewardsEmailPromptViewModel, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010f  */
    @com.expedia.profile.jacoco.NoTestCoverageGenerated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ScreenComponents(androidx.compose.p019ui.Modifier r29, final com.expedia.profile.rewards.hub.RewardsHubScreenViewModel r30, final md0.af2 r31, final boolean r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, final com.expedia.profile.rewards.emailcompletenessexperiment.EmailPromptPosition r34, final boolean r35, final kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt.ScreenComponents(androidx.compose.ui.Modifier, com.expedia.profile.rewards.hub.RewardsHubScreenViewModel, md0.af2, boolean, kotlin.jvm.functions.Function2, com.expedia.profile.rewards.emailcompletenessexperiment.EmailPromptPosition, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenComponents$lambda$10(Modifier modifier, RewardsHubScreenViewModel rewardsHubScreenViewModel, af2 af2Var, boolean z14, Function2 function2, EmailPromptPosition emailPromptPosition, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ScreenComponents(modifier, rewardsHubScreenViewModel, af2Var, z14, function2, emailPromptPosition, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenComponents$lambda$7$lambda$6(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context) {
        rewardsHubScreenViewModel.onAction(new RewardsHubAction.NavigateBack(context));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenComponents$lambda$9$lambda$8(RewardsHubScreenViewModel rewardsHubScreenViewModel, Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        rewardsHubScreenViewModel.onAction(new RewardsHubAction.OpenWebView(context, url));
        return Unit.f159932a;
    }

    public static final /* synthetic */ void access$EmailPromptComponent(Function2 function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        EmailPromptComponent(function2, interfaceC3048a, i14, i15);
    }
}
