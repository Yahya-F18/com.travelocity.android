package com.expedia.bookings.launch.p080vm;

import aw3.C5608k;
import aw3.InterfaceC5625s0;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: LaunchCommunicationCenterTabViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/launch/vm/LaunchCommunicationCenterTabViewModel;", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "tabText", "", "tabIcon", "", "communicationCenterRepo", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "bucketingUtil", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Ljava/lang/String;ILcom/expedia/communications/inbox/CommunicationCenterRepo;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lkotlin/coroutines/CoroutineContext;)V", "getCommunicationCenterRepo", "()Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchCommunicationCenterTabViewModel extends LaunchTabViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterRepo communicationCenterRepo;

    /* compiled from: LaunchCommunicationCenterTabViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.vm.LaunchCommunicationCenterTabViewModel$1", m123675f = "LaunchCommunicationCenterTabViewModel.kt", m123676l = {20}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.vm.LaunchCommunicationCenterTabViewModel$1 */
    public static final class C118991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommunicationCenterBucketingUtil $bucketingUtil;
        int label;

        /* compiled from: LaunchCommunicationCenterTabViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "newActivity", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.vm.LaunchCommunicationCenterTabViewModel$1$1", m123675f = "LaunchCommunicationCenterTabViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.vm.LaunchCommunicationCenterTabViewModel$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            final /* synthetic */ CommunicationCenterBucketingUtil $bucketingUtil;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ LaunchCommunicationCenterTabViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CommunicationCenterBucketingUtil communicationCenterBucketingUtil, LaunchCommunicationCenterTabViewModel launchCommunicationCenterTabViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$bucketingUtil = communicationCenterBucketingUtil;
                this.this$0 = launchCommunicationCenterTabViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bucketingUtil, this.this$0, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (this.Z$0 && this.$bucketingUtil.isCommunicationCenterEnabled(true)) {
                    this.this$0.getCommunicationCenterRepo().trackImpression();
                }
                return Unit.f159932a;
            }

            public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C118991(CommunicationCenterBucketingUtil communicationCenterBucketingUtil, Continuation<? super C118991> continuation) {
            super(2, continuation);
            this.$bucketingUtil = communicationCenterBucketingUtil;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LaunchCommunicationCenterTabViewModel.this.new C118991(this.$bucketingUtil, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> newActivity = LaunchCommunicationCenterTabViewModel.this.getCommunicationCenterRepo().getNewActivity();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bucketingUtil, LaunchCommunicationCenterTabViewModel.this, null);
                this.label = 1;
                if (C5608k.m25696k(newActivity, anonymousClass1, this) == objM68194g) {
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
            return ((C118991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchCommunicationCenterTabViewModel(@NotNull String tabText, int i14, @NotNull CommunicationCenterRepo communicationCenterRepo, @NotNull CommunicationCenterBucketingUtil bucketingUtil, @NotNull CoroutineContext dispatcher) {
        super(tabText, i14);
        Intrinsics.checkNotNullParameter(tabText, "tabText");
        Intrinsics.checkNotNullParameter(communicationCenterRepo, "communicationCenterRepo");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.communicationCenterRepo = communicationCenterRepo;
        C84086k.m264625d(C84107p0.m264714a(dispatcher), null, null, new C118991(bucketingUtil, null), 3, null);
    }

    @NotNull
    public final CommunicationCenterRepo getCommunicationCenterRepo() {
        return this.communicationCenterRepo;
    }
}
