package com.expedia.packages.shared;

import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSharedSessionInfoHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nJ \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ \u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "", "<init>", "()V", "sessionInfoArray", "", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "[Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getSessionInfo", "screen", "Lcom/expedia/packages/shared/PkgScreen;", "setSessionInfo", "", "session", "udpBackButtonEnable", "", "setSessionInfoForCurrentAndNextScreen", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSharedSessionInfoHandler {
    public static final int $stable = 8;

    @NotNull
    private final MultiItemSessionInfo[] sessionInfoArray;

    public PackagesSharedSessionInfoHandler() {
        MultiItemSessionInfo[] multiItemSessionInfoArr = new MultiItemSessionInfo[5];
        for (int i14 = 0; i14 < 5; i14++) {
            multiItemSessionInfoArr[i14] = null;
        }
        this.sessionInfoArray = multiItemSessionInfoArr;
    }

    public static /* synthetic */ void setSessionInfo$default(PackagesSharedSessionInfoHandler packagesSharedSessionInfoHandler, MultiItemSessionInfo multiItemSessionInfo, PkgScreen pkgScreen, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        packagesSharedSessionInfoHandler.setSessionInfo(multiItemSessionInfo, pkgScreen, z14);
    }

    public static /* synthetic */ void setSessionInfoForCurrentAndNextScreen$default(PackagesSharedSessionInfoHandler packagesSharedSessionInfoHandler, MultiItemSessionInfo multiItemSessionInfo, PkgScreen pkgScreen, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        packagesSharedSessionInfoHandler.setSessionInfoForCurrentAndNextScreen(multiItemSessionInfo, pkgScreen, z14);
    }

    public final MultiItemSessionInfo getSessionInfo(@NotNull PkgScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return this.sessionInfoArray[screen.ordinal()];
    }

    public final void setSessionInfo(@NotNull MultiItemSessionInfo session, @NotNull PkgScreen screen, boolean udpBackButtonEnable) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.sessionInfoArray[screen.ordinal()] = session;
        int iOrdinal = screen.ordinal();
        while (true) {
            iOrdinal++;
            if (iOrdinal >= 5) {
                return;
            } else {
                this.sessionInfoArray[iOrdinal] = udpBackButtonEnable ? session : null;
            }
        }
    }

    public final void setSessionInfoForCurrentAndNextScreen(@NotNull MultiItemSessionInfo session, @NotNull PkgScreen screen, boolean udpBackButtonEnable) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.sessionInfoArray[screen.ordinal()] = session;
        if (screen.ordinal() + 1 < 5) {
            this.sessionInfoArray[screen.ordinal() + 1] = session;
        }
        for (int iOrdinal = screen.ordinal() + 2; iOrdinal < 5; iOrdinal++) {
            this.sessionInfoArray[iOrdinal] = udpBackButtonEnable ? session : null;
        }
    }
}
