package com.expedia.bookings.androidcommon.socialshare;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StateShareParams.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "", "shareParams", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "uri", "Landroid/net/Uri;", "<init>", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;Ljava/lang/Exception;Landroid/net/Uri;)V", "getShareParams", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "getError", "()Ljava/lang/Exception;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StateShareParams {
    public static final int $stable = 8;
    private final Exception error;
    private final ShareParams shareParams;
    private final Uri uri;

    public StateShareParams() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ StateShareParams copy$default(StateShareParams stateShareParams, ShareParams shareParams, Exception exc, Uri uri, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shareParams = stateShareParams.shareParams;
        }
        if ((i14 & 2) != 0) {
            exc = stateShareParams.error;
        }
        if ((i14 & 4) != 0) {
            uri = stateShareParams.uri;
        }
        return stateShareParams.copy(shareParams, exc, uri);
    }

    /* renamed from: component1, reason: from getter */
    public final ShareParams getShareParams() {
        return this.shareParams;
    }

    /* renamed from: component2, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    /* renamed from: component3, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    @NotNull
    public final StateShareParams copy(ShareParams shareParams, Exception error, Uri uri) {
        return new StateShareParams(shareParams, error, uri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateShareParams)) {
            return false;
        }
        StateShareParams stateShareParams = (StateShareParams) other;
        return Intrinsics.m123810e(this.shareParams, stateShareParams.shareParams) && Intrinsics.m123810e(this.error, stateShareParams.error) && Intrinsics.m123810e(this.uri, stateShareParams.uri);
    }

    public final Exception getError() {
        return this.error;
    }

    public final ShareParams getShareParams() {
        return this.shareParams;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        ShareParams shareParams = this.shareParams;
        int iHashCode = (shareParams == null ? 0 : shareParams.hashCode()) * 31;
        Exception exc = this.error;
        int iHashCode2 = (iHashCode + (exc == null ? 0 : exc.hashCode())) * 31;
        Uri uri = this.uri;
        return iHashCode2 + (uri != null ? uri.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StateShareParams(shareParams=" + this.shareParams + ", error=" + this.error + ", uri=" + this.uri + ")";
    }

    public StateShareParams(ShareParams shareParams, Exception exc, Uri uri) {
        this.shareParams = shareParams;
        this.error = exc;
        this.uri = uri;
    }

    public /* synthetic */ StateShareParams(ShareParams shareParams, Exception exc, Uri uri, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : shareParams, (i14 & 2) != 0 ? null : exc, (i14 & 4) != 0 ? null : uri);
    }
}
