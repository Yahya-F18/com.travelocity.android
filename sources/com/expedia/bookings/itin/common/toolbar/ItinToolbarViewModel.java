package com.expedia.bookings.itin.common.toolbar;

import com.expedia.bookings.itin.common.ItinShareTextTemplates;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ItinToolbarViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "", "Lvt3/b;", "", "getToolbarTitleSubject", "()Lvt3/b;", "toolbarTitleSubject", "getToolbarSubTitleSubject", "toolbarSubTitleSubject", "", "getShareIconVisibleSubject", "shareIconVisibleSubject", "", "getNavigationBackPressedSubject", "navigationBackPressedSubject", "getFolderContentDescriptionSubject", "folderContentDescriptionSubject", "getShareIconClickedSubject", "shareIconClickedSubject", "Lcom/expedia/bookings/itin/common/ItinShareTextTemplates;", "getShowShareDialogSubject", "showShareDialogSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinToolbarViewModel {
    @NotNull
    C78332b<String> getFolderContentDescriptionSubject();

    @NotNull
    C78332b<Unit> getNavigationBackPressedSubject();

    @NotNull
    C78332b<Unit> getShareIconClickedSubject();

    @NotNull
    C78332b<Boolean> getShareIconVisibleSubject();

    @NotNull
    C78332b<ItinShareTextTemplates> getShowShareDialogSubject();

    @NotNull
    C78332b<String> getToolbarSubTitleSubject();

    @NotNull
    C78332b<String> getToolbarTitleSubject();
}
