package com.expedia.account.signin;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MFAExit.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/account/signin/MFAExit;", "", "resultCode", "", "data", "Landroid/content/Intent;", "<init>", "(ILandroid/content/Intent;)V", "getResultCode", "()I", "getData", "()Landroid/content/Intent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MFAExit {
    public static final int $stable = 8;

    @NotNull
    private final Intent data;
    private final int resultCode;

    public MFAExit(int i14, @NotNull Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.resultCode = i14;
        this.data = data;
    }

    public static /* synthetic */ MFAExit copy$default(MFAExit mFAExit, int i14, Intent intent, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = mFAExit.resultCode;
        }
        if ((i15 & 2) != 0) {
            intent = mFAExit.data;
        }
        return mFAExit.copy(i14, intent);
    }

    /* renamed from: component1, reason: from getter */
    public final int getResultCode() {
        return this.resultCode;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Intent getData() {
        return this.data;
    }

    @NotNull
    public final MFAExit copy(int resultCode, @NotNull Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new MFAExit(resultCode, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MFAExit)) {
            return false;
        }
        MFAExit mFAExit = (MFAExit) other;
        return this.resultCode == mFAExit.resultCode && Intrinsics.m123810e(this.data, mFAExit.data);
    }

    @NotNull
    public final Intent getData() {
        return this.data;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public int hashCode() {
        return (Integer.hashCode(this.resultCode) * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "MFAExit(resultCode=" + this.resultCode + ", data=" + this.data + ")";
    }
}
