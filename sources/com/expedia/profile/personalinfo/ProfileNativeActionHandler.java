package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.snackbar.SnackbarObserver;
import com.expedia.profile.utils.AnchoredViewsFlowProvider;
import com.expedia.profile.utils.PositionObserver;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNativeActionHandler.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/ProfileNativeActionHandler;", "Lcom/expedia/profile/personalinfo/NativeActionHandler;", "pageLoader", "Lcom/expedia/profile/personalinfo/PageLoader;", "snackbarObserver", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarObserver;", "positionObserver", "Lcom/expedia/profile/utils/PositionObserver;", "anchoredViewsFlowProvider", "Lcom/expedia/profile/utils/AnchoredViewsFlowProvider;", "<init>", "(Lcom/expedia/profile/personalinfo/PageLoader;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarObserver;Lcom/expedia/profile/utils/PositionObserver;Lcom/expedia/profile/utils/AnchoredViewsFlowProvider;)V", "handle", "", "action", "Lcom/expedia/profile/personalinfo/NativeAction;", "(Lcom/expedia/profile/personalinfo/NativeAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileNativeActionHandler implements NativeActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final AnchoredViewsFlowProvider anchoredViewsFlowProvider;

    @NotNull
    private final PageLoader pageLoader;

    @NotNull
    private final PositionObserver positionObserver;

    @NotNull
    private final SnackbarObserver snackbarObserver;

    public ProfileNativeActionHandler(@NotNull PageLoader pageLoader, @NotNull SnackbarObserver snackbarObserver, @NotNull PositionObserver positionObserver, @NotNull AnchoredViewsFlowProvider anchoredViewsFlowProvider) {
        Intrinsics.checkNotNullParameter(pageLoader, "pageLoader");
        Intrinsics.checkNotNullParameter(snackbarObserver, "snackbarObserver");
        Intrinsics.checkNotNullParameter(positionObserver, "positionObserver");
        Intrinsics.checkNotNullParameter(anchoredViewsFlowProvider, "anchoredViewsFlowProvider");
        this.pageLoader = pageLoader;
        this.snackbarObserver = snackbarObserver;
        this.positionObserver = positionObserver;
        this.anchoredViewsFlowProvider = anchoredViewsFlowProvider;
    }

    @Override // com.expedia.profile.personalinfo.NativeActionHandler
    public Object handle(@NotNull NativeAction nativeAction, @NotNull Continuation<? super Unit> continuation) {
        if (Intrinsics.m123810e(nativeAction, LoadAction.INSTANCE)) {
            this.pageLoader.load();
        } else if (nativeAction instanceof ToastAction) {
            this.snackbarObserver.onShowSnackbar(((ToastAction) nativeAction).getText());
        } else {
            if (!(nativeAction instanceof PositionAction)) {
                if (!(nativeAction instanceof DisplayAnchoredViewsAction)) {
                    throw new NoWhenBranchMatchedException();
                }
                Object objEmit = this.anchoredViewsFlowProvider.getFlow().emit(((DisplayAnchoredViewsAction) nativeAction).getViews(), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
            this.positionObserver.emit(((PositionAction) nativeAction).getPosition());
        }
        return Unit.f159932a;
    }
}
