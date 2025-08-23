package com.expedia.bookings.launch.displaylogic;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DiscoverTabAnimationStateHolder.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00198\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001d¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;", "", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lxv3/o0;", "mainScope", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lxv3/o0;)V", "", "isAnimationEnabled", "()Z", "shouldPlay", "", "updatePlaybackState", "(Z)V", "isSelected", "updateAnimationSelectedState", "updateAnimationPlaybackState", "()V", "animationComplete", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lxv3/o0;", "Law3/e0;", "_selectedState", "Law3/e0;", "Law3/s0;", "selectedState", "Law3/s0;", "getSelectedState", "()Law3/s0;", "_playbackState", "playbackState", "getPlaybackState", "Companion", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DiscoverTabAnimationStateHolder {

    @NotNull
    public static final String DISCOVER_TAB_ANIMATION_VIEWED = "DISCOVER_TAB_ANIMATION_VIEWED";

    @NotNull
    private final InterfaceC5597e0<Boolean> _playbackState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _selectedState;

    @NotNull
    private final InterfaceC84103o0 mainScope;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    @NotNull
    private final InterfaceC5625s0<Boolean> playbackState;

    @NotNull
    private final InterfaceC5625s0<Boolean> selectedState;
    public static final int $stable = 8;

    /* compiled from: DiscoverTabAnimationStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder$updateAnimationSelectedState$1", m123675f = "DiscoverTabAnimationStateHolder.kt", m123676l = {27}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder$updateAnimationSelectedState$1 */
    public static final class C117281 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isSelected;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117281(boolean z14, Continuation<? super C117281> continuation) {
            super(2, continuation);
            this.$isSelected = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiscoverTabAnimationStateHolder.this.new C117281(this.$isSelected, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = DiscoverTabAnimationStateHolder.this._selectedState;
                Boolean boolM123669a = Boxing.m123669a(this.$isSelected);
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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
            return ((C117281) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DiscoverTabAnimationStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder$updatePlaybackState$1", m123675f = "DiscoverTabAnimationStateHolder.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder$updatePlaybackState$1 */
    public static final class C117291 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldPlay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117291(boolean z14, Continuation<? super C117291> continuation) {
            super(2, continuation);
            this.$shouldPlay = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiscoverTabAnimationStateHolder.this.new C117291(this.$shouldPlay, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = DiscoverTabAnimationStateHolder.this._playbackState;
                Boolean boolM123669a = Boxing.m123669a(this.$shouldPlay);
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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
            return ((C117291) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DiscoverTabAnimationStateHolder(@NotNull PersistenceProvider persistenceProvider, @NotNull InterfaceC84103o0 mainScope) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        this.persistenceProvider = persistenceProvider;
        this.mainScope = mainScope;
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._selectedState = interfaceC5597e0M25784a;
        this.selectedState = interfaceC5597e0M25784a;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._playbackState = interfaceC5597e0M25784a2;
        this.playbackState = interfaceC5597e0M25784a2;
    }

    private final boolean isAnimationEnabled() {
        return !this.persistenceProvider.getBoolean(DISCOVER_TAB_ANIMATION_VIEWED, false);
    }

    private final void updatePlaybackState(boolean shouldPlay) {
        C84086k.m264625d(this.mainScope, null, null, new C117291(shouldPlay, null), 3, null);
    }

    public final void animationComplete() {
        this.persistenceProvider.putBoolean(DISCOVER_TAB_ANIMATION_VIEWED, true);
        updatePlaybackState(false);
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getPlaybackState() {
        return this.playbackState;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getSelectedState() {
        return this.selectedState;
    }

    public final void updateAnimationPlaybackState() {
        updatePlaybackState(isAnimationEnabled());
    }

    public final void updateAnimationSelectedState(boolean isSelected) {
        C84086k.m264625d(this.mainScope, null, null, new C117281(isSelected, null), 3, null);
    }
}
