package com.expedia.performance.rum.validation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.InitialLoadTimeout;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewStart;
import tj0.ViewStop;
import tj0.ViewUnload;

/* compiled from: RumPerformanceStateMachine.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ!\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/performance/rum/validation/RumPerformanceStateMachine;", "", "<init>", "()V", "Ltj0/x;", "event", "Lcom/expedia/performance/rum/validation/RumPerformanceState;", "handlePreLoad", "(Ltj0/x;)Lcom/expedia/performance/rum/validation/RumPerformanceState;", "handleInitialLoad", "handlePostLoad", "currentState", "transition$PerformanceTracker_release", "(Lcom/expedia/performance/rum/validation/RumPerformanceState;Ltj0/x;)Lcom/expedia/performance/rum/validation/RumPerformanceState;", "transition", "", "handleEvent", "(Ltj0/x;)V", "value", "oldState", "Lcom/expedia/performance/rum/validation/RumPerformanceState;", "getOldState", "()Lcom/expedia/performance/rum/validation/RumPerformanceState;", "getCurrentState", "", "lastTransitionValid", "Z", "getLastTransitionValid", "()Z", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RumPerformanceStateMachine {

    @NotNull
    private volatile RumPerformanceState currentState;
    private volatile boolean lastTransitionValid;

    @NotNull
    private volatile RumPerformanceState oldState;

    /* compiled from: RumPerformanceStateMachine.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RumPerformanceState.values().length];
            try {
                iArr[RumPerformanceState.PRE_LOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RumPerformanceState.INITIAL_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RumPerformanceState.POST_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RumPerformanceStateMachine() {
        RumPerformanceState rumPerformanceState = RumPerformanceState.PRE_LOAD;
        this.oldState = rumPerformanceState;
        this.currentState = rumPerformanceState;
    }

    private final RumPerformanceState handleInitialLoad(InterfaceC72669x event) {
        if ((event instanceof ComponentStart) || (event instanceof ComponentReadyForInteraction)) {
            return RumPerformanceState.INITIAL_LOAD;
        }
        if (event instanceof InitialLoadTimeout) {
            return RumPerformanceState.POST_LOAD;
        }
        if ((event instanceof ViewStop) || (event instanceof ViewUnload)) {
            return RumPerformanceState.END;
        }
        return null;
    }

    private final RumPerformanceState handlePostLoad(InterfaceC72669x event) {
        if ((event instanceof ComponentStart) || (event instanceof ComponentReadyForInteraction)) {
            return RumPerformanceState.POST_LOAD;
        }
        if ((event instanceof ViewStop) || (event instanceof ViewUnload)) {
            return RumPerformanceState.END;
        }
        return null;
    }

    private final RumPerformanceState handlePreLoad(InterfaceC72669x event) {
        if ((event instanceof ViewInit) || (event instanceof ViewStart)) {
            return RumPerformanceState.INITIAL_LOAD;
        }
        return null;
    }

    @NotNull
    public final RumPerformanceState getCurrentState() {
        return this.currentState;
    }

    public final boolean getLastTransitionValid() {
        return this.lastTransitionValid;
    }

    @NotNull
    public final RumPerformanceState getOldState() {
        return this.oldState;
    }

    public final synchronized void handleEvent(@NotNull InterfaceC72669x event) {
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            RumPerformanceState rumPerformanceStateTransition$PerformanceTracker_release = transition$PerformanceTracker_release(this.currentState, event);
            if (rumPerformanceStateTransition$PerformanceTracker_release != null) {
                this.oldState = this.currentState;
                this.currentState = rumPerformanceStateTransition$PerformanceTracker_release;
                this.lastTransitionValid = true;
            } else {
                this.lastTransitionValid = false;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final RumPerformanceState transition$PerformanceTracker_release(@NotNull RumPerformanceState currentState, @NotNull InterfaceC72669x event) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof ViewInit) || (event instanceof ViewStart)) {
            return RumPerformanceState.INITIAL_LOAD;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[currentState.ordinal()];
        if (i14 == 1) {
            return handlePreLoad(event);
        }
        if (i14 == 2) {
            return handleInitialLoad(event);
        }
        if (i14 != 3) {
            return null;
        }
        return handlePostLoad(event);
    }
}
