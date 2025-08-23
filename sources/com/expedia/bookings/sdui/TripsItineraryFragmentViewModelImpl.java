package com.expedia.bookings.sdui;

import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.Event;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.zy4;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItineraryFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R&\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00120\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsItineraryFragmentViewModelImpl;", "Lcom/expedia/bookings/sdui/TripsItineraryFragmentViewModel;", "<init>", "()V", "", "onCreateView", "onResume", "", "isOnCreateViewCalled", "()Z", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "stack", "handleDeepLinkStack", "(Ljava/util/List;)V", "Z", "deepLinkStackHandled", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "_launchDeeplink", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "launchDeeplink", "Landroidx/lifecycle/e0;", "getLaunchDeeplink", "()Landroidx/lifecycle/e0;", "_forceRefreshItinScreen", "forceRefreshItinScreen", "getForceRefreshItinScreen", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsItineraryFragmentViewModelImpl extends TripsItineraryFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<Event<Unit>> _forceRefreshItinScreen;

    @NotNull
    private final C4103j0<Event<TripsAction>> _launchDeeplink;
    private boolean deepLinkStackHandled;

    @NotNull
    private final AbstractC4088e0<Event<Unit>> forceRefreshItinScreen;
    private boolean isOnCreateViewCalled;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> launchDeeplink;

    public TripsItineraryFragmentViewModelImpl() {
        C4103j0<Event<TripsAction>> c4103j0 = new C4103j0<>();
        this._launchDeeplink = c4103j0;
        this.launchDeeplink = c4103j0;
        C4103j0<Event<Unit>> c4103j02 = new C4103j0<>();
        this._forceRefreshItinScreen = c4103j02;
        this.forceRefreshItinScreen = c4103j02;
    }

    @Override // com.expedia.bookings.sdui.TripsItineraryFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<Unit>> getForceRefreshItinScreen() {
        return this.forceRefreshItinScreen;
    }

    @Override // com.expedia.bookings.sdui.TripsItineraryFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<TripsAction>> getLaunchDeeplink() {
        return this.launchDeeplink;
    }

    @Override // com.expedia.bookings.sdui.TripsItineraryFragmentViewModel
    public void handleDeepLinkStack(@NotNull List<? extends TripsViewArgs> stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        if (this.deepLinkStackHandled || stack.isEmpty()) {
            return;
        }
        this.deepLinkStackHandled = true;
        this._launchDeeplink.mo18675p(new Event<>(new TripsAction.TripsViewAction((TripsViewArgs) CollectionsKt.m123361v0(stack), stack.size() > 1 ? stack.subList(1, stack.size()) : C41063f.m123527n(), false, zy4.f207977h)));
    }

    @Override // com.expedia.bookings.sdui.TripsItineraryFragmentViewModel
    /* renamed from: isOnCreateViewCalled, reason: from getter */
    public boolean getIsOnCreateViewCalled() {
        return this.isOnCreateViewCalled;
    }

    @Override // com.expedia.bookings.sdui.TripsItineraryFragmentViewModel
    public void onCreateView() {
        this.isOnCreateViewCalled = true;
    }

    @Override // com.expedia.bookings.sdui.TripsItineraryFragmentViewModel
    public void onResume() {
        if (this.isOnCreateViewCalled) {
            this.isOnCreateViewCalled = false;
        } else {
            this._forceRefreshItinScreen.mo18675p(new Event<>(Unit.f159932a));
        }
    }
}
