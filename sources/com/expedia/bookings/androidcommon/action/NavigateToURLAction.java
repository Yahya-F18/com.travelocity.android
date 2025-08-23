package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToURLAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToURLAction;", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "url", "", "<init>", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Ljava/lang/String;)V", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToURLAction implements LobAction {
    public static final int $stable = 0;

    @NotNull
    private final LineOfBusiness lob;

    @NotNull
    private final String url;

    public NavigateToURLAction(@NotNull LineOfBusiness lob, @NotNull String url) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(url, "url");
        this.lob = lob;
        this.url = url;
    }

    public static /* synthetic */ NavigateToURLAction copy$default(NavigateToURLAction navigateToURLAction, LineOfBusiness lineOfBusiness, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            lineOfBusiness = navigateToURLAction.lob;
        }
        if ((i14 & 2) != 0) {
            str = navigateToURLAction.url;
        }
        return navigateToURLAction.copy(lineOfBusiness, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LineOfBusiness getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final NavigateToURLAction copy(@NotNull LineOfBusiness lob, @NotNull String url) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(url, "url");
        return new NavigateToURLAction(lob, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToURLAction)) {
            return false;
        }
        NavigateToURLAction navigateToURLAction = (NavigateToURLAction) other;
        return this.lob == navigateToURLAction.lob && Intrinsics.m123810e(this.url, navigateToURLAction.url);
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction, com.expedia.bookings.androidcommon.action.EGAction
    @NotNull
    public String getActionTypeId() {
        return LobAction.DefaultImpls.getActionTypeId(this);
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction
    @NotNull
    public LineOfBusiness getLob() {
        return this.lob;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.lob.hashCode() * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToURLAction(lob=" + this.lob + ", url=" + this.url + ")";
    }
}
