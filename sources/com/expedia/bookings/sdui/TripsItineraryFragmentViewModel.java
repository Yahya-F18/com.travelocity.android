package com.expedia.bookings.sdui;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.Event;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItineraryFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsItineraryFragmentViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "stack", "", "handleDeepLinkStack", "(Ljava/util/List;)V", "onCreateView", "onResume", "", "isOnCreateViewCalled", "()Z", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "getLaunchDeeplink", "()Landroidx/lifecycle/e0;", "launchDeeplink", "getForceRefreshItinScreen", "forceRefreshItinScreen", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsItineraryFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    public abstract AbstractC4088e0<Event<Unit>> getForceRefreshItinScreen();

    @NotNull
    public abstract AbstractC4088e0<Event<TripsAction>> getLaunchDeeplink();

    public abstract void handleDeepLinkStack(@NotNull List<? extends TripsViewArgs> stack);

    /* renamed from: isOnCreateViewCalled */
    public abstract boolean getIsOnCreateViewCalled();

    public abstract void onCreateView();

    public abstract void onResume();
}
