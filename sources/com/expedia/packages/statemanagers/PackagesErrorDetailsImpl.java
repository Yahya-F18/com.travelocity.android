package com.expedia.packages.statemanagers;

import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.packages.shared.PkgScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorDetailsImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\u0005H\u0016J.\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/statemanagers/PackagesErrorDetailsImpl;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "<init>", "()V", "screen", "Lcom/expedia/packages/shared/PkgScreen;", "errorToolbarTitle", "", "errorToolbarSubTitle", "errorData", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "getScreenName", "setErrorData", "", "toolbarTitle", "toolbarSubTitle", "getErrorData", "getToolbarTitle", "getToolbarSubTitle", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesErrorDetailsImpl implements PackagesErrorDetails {
    public static final int $stable = 8;
    private PackagesErrorData errorData;

    @NotNull
    private PkgScreen screen = PkgScreen.HSR;
    private String errorToolbarTitle = "";
    private String errorToolbarSubTitle = "";

    @Override // com.expedia.packages.statemanagers.PackagesErrorDetails
    public PackagesErrorData getErrorData() {
        return this.errorData;
    }

    @Override // com.expedia.packages.statemanagers.PackagesErrorDetails
    @NotNull
    /* renamed from: getScreenName, reason: from getter */
    public PkgScreen getScreen() {
        return this.screen;
    }

    @Override // com.expedia.packages.statemanagers.PackagesErrorDetails
    /* renamed from: getToolbarSubTitle, reason: from getter */
    public String getErrorToolbarSubTitle() {
        return this.errorToolbarSubTitle;
    }

    @Override // com.expedia.packages.statemanagers.PackagesErrorDetails
    /* renamed from: getToolbarTitle, reason: from getter */
    public String getErrorToolbarTitle() {
        return this.errorToolbarTitle;
    }

    @Override // com.expedia.packages.statemanagers.PackagesErrorDetails
    public void setErrorData(@NotNull PkgScreen screen, String toolbarTitle, String toolbarSubTitle, PackagesErrorData errorData) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
        this.errorToolbarTitle = toolbarTitle;
        this.errorToolbarSubTitle = toolbarSubTitle;
        this.errorData = errorData;
    }
}
