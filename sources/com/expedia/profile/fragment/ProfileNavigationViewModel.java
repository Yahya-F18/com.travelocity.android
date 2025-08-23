package com.expedia.profile.fragment;

import androidx.view.AbstractC4086d1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.profile.C17494R;
import com.expedia.profile.utils.ActivityEvent;
import com.expedia.profile.utils.ProfileBottomSheet;
import com.expedia.profile.utils.ProfileNavigation;
import com.expedia.profile.utils.ProfilePop;
import com.expedia.profile.utils.ProfilePush;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNavigationViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lcom/expedia/profile/utils/ProfileNavigation;", "navigation", "Li7/p;", "navController", "", "navigate", "(Lcom/expedia/profile/utils/ProfileNavigation;Li7/p;)V", "Law3/d0;", "Lcom/expedia/profile/utils/ActivityEvent;", "activityEventState", "Law3/d0;", "getActivityEventState", "()Law3/d0;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "_data", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "getData", "()Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "data", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileNavigationViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;
    private SDUIElement _data;

    @NotNull
    private final InterfaceC5595d0<ActivityEvent> activityEventState = C5609k0.m25715b(0, 0, null, 7, null);

    @NotNull
    public final InterfaceC5595d0<ActivityEvent> getActivityEventState() {
        return this.activityEventState;
    }

    public final SDUIElement getData() {
        SDUIElement sDUIElement = this._data;
        this._data = null;
        return sDUIElement;
    }

    public final void navigate(@NotNull ProfileNavigation navigation, @NotNull C33747p navController) {
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        Intrinsics.checkNotNullParameter(navController, "navController");
        this._data = navigation.getElement();
        if (navigation instanceof ProfilePush) {
            navController.m100267O(((ProfilePush) navigation).getAction().intValue());
        } else if (navigation instanceof ProfilePop) {
            navController.m100284g0(C17494R.id.profileRootFragment, false);
        } else {
            if (!(navigation instanceof ProfileBottomSheet)) {
                throw new NoWhenBranchMatchedException();
            }
            navController.m100267O(((ProfileBottomSheet) navigation).getAction().intValue());
        }
    }
}
