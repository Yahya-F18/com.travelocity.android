package com.expedia.bookings.itin.common;

import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ItinPricingAdditionalInfoView.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\tR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\tR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/PricingAdditionalInfoToolbarViewModel;", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "<init>", "()V", "Lvt3/b;", "", "toolbarTitleSubject", "Lvt3/b;", "getToolbarTitleSubject", "()Lvt3/b;", "toolbarSubTitleSubject", "getToolbarSubTitleSubject", "", "shareIconVisibleSubject", "getShareIconVisibleSubject", "", "navigationBackPressedSubject", "getNavigationBackPressedSubject", "shareIconClickedSubject", "getShareIconClickedSubject", "Lcom/expedia/bookings/itin/common/ItinShareTextTemplates;", "showShareDialogSubject", "getShowShareDialogSubject", "folderContentDescriptionSubject", "getFolderContentDescriptionSubject", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PricingAdditionalInfoToolbarViewModel implements ItinToolbarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> folderContentDescriptionSubject;

    @NotNull
    private final C78332b<Unit> navigationBackPressedSubject;

    @NotNull
    private final C78332b<Unit> shareIconClickedSubject;

    @NotNull
    private final C78332b<Boolean> shareIconVisibleSubject;

    @NotNull
    private final C78332b<ItinShareTextTemplates> showShareDialogSubject;

    @NotNull
    private final C78332b<String> toolbarSubTitleSubject;

    @NotNull
    private final C78332b<String> toolbarTitleSubject;

    public PricingAdditionalInfoToolbarViewModel() {
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.toolbarTitleSubject = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.toolbarSubTitleSubject = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.shareIconVisibleSubject = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.navigationBackPressedSubject = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.shareIconClickedSubject = c78332bM246056c5;
        C78332b<ItinShareTextTemplates> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showShareDialogSubject = c78332bM246056c6;
        C78332b<String> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.folderContentDescriptionSubject = c78332bM246056c7;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<String> getFolderContentDescriptionSubject() {
        return this.folderContentDescriptionSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<Unit> getNavigationBackPressedSubject() {
        return this.navigationBackPressedSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<Unit> getShareIconClickedSubject() {
        return this.shareIconClickedSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<Boolean> getShareIconVisibleSubject() {
        return this.shareIconVisibleSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<ItinShareTextTemplates> getShowShareDialogSubject() {
        return this.showShareDialogSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<String> getToolbarSubTitleSubject() {
        return this.toolbarSubTitleSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<String> getToolbarTitleSubject() {
        return this.toolbarTitleSubject;
    }
}
