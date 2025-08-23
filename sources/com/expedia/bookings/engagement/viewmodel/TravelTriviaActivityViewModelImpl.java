package com.expedia.bookings.engagement.viewmodel;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: TravelTriviaActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModelImpl;", "Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModel;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginClosedListener", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;)V", "", "onDestroy", "()V", "Lkotlin/Function0;", "completion", "finish", "onLoginAttemptComplete", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onLoginAttemptTerminated", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "", "isUserAuthenticated", "()Z", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelTriviaActivityViewModelImpl implements TravelTriviaActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final UserLoginClosedListener userLoginClosedListener;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    public TravelTriviaActivityViewModelImpl(@NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserLoginClosedListener userLoginClosedListener, @NotNull IBaseUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userLoginClosedListener, "userLoginClosedListener");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userLoginClosedListener = userLoginClosedListener;
        this.userStateManager = userStateManager;
        this.compositeDisposable = new C83961b();
    }

    @Override // com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel
    public boolean isUserAuthenticated() {
        return this.userStateManager.isUserAuthenticated();
    }

    @Override // com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel
    public void onDestroy() {
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel
    public void onLoginAttemptComplete(@NotNull final Function0<Unit> completion, @NotNull final Function0<Unit> finish) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        Intrinsics.checkNotNullParameter(finish, "finish");
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModelImpl.onLoginAttemptComplete.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isUserAuthenticated) {
                Intrinsics.checkNotNullParameter(isUserAuthenticated, "isUserAuthenticated");
                if (isUserAuthenticated.booleanValue()) {
                    completion.invoke();
                } else {
                    finish.invoke();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel
    public void onLoginAttemptTerminated(@NotNull final Function0<Unit> finish) {
        Intrinsics.checkNotNullParameter(finish, "finish");
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginClosedListener.getClosed().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModelImpl.onLoginAttemptTerminated.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                finish.invoke();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }
}
