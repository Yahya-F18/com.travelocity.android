package com.expedia.analytics.legacy.branch.data;

import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchSessionData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitData;", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "isInitOnNewIntent", "", "data", "Landroid/net/Uri;", "branchInitSuccessHandler", "Lkotlin/Function1;", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "", "branchInitErrorHandler", "Lkotlin/Function0;", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;ZLandroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "()Z", "getData", "()Landroid/net/Uri;", "getBranchInitSuccessHandler", "()Lkotlin/jvm/functions/Function1;", "getBranchInitErrorHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BranchSessionInitData {

    @NotNull
    private final AppCompatActivity activity;

    @NotNull
    private final Function0<Unit> branchInitErrorHandler;

    @NotNull
    private final Function1<BranchSessionInitResponseData, Unit> branchInitSuccessHandler;
    private final Uri data;
    private final boolean isInitOnNewIntent;

    /* JADX WARN: Multi-variable type inference failed */
    public BranchSessionInitData(@NotNull AppCompatActivity activity, boolean z14, Uri uri, @NotNull Function1<? super BranchSessionInitResponseData, Unit> branchInitSuccessHandler, @NotNull Function0<Unit> branchInitErrorHandler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(branchInitSuccessHandler, "branchInitSuccessHandler");
        Intrinsics.checkNotNullParameter(branchInitErrorHandler, "branchInitErrorHandler");
        this.activity = activity;
        this.isInitOnNewIntent = z14;
        this.data = uri;
        this.branchInitSuccessHandler = branchInitSuccessHandler;
        this.branchInitErrorHandler = branchInitErrorHandler;
    }

    public static /* synthetic */ BranchSessionInitData copy$default(BranchSessionInitData branchSessionInitData, AppCompatActivity appCompatActivity, boolean z14, Uri uri, Function1 function1, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            appCompatActivity = branchSessionInitData.activity;
        }
        if ((i14 & 2) != 0) {
            z14 = branchSessionInitData.isInitOnNewIntent;
        }
        if ((i14 & 4) != 0) {
            uri = branchSessionInitData.data;
        }
        if ((i14 & 8) != 0) {
            function1 = branchSessionInitData.branchInitSuccessHandler;
        }
        if ((i14 & 16) != 0) {
            function0 = branchSessionInitData.branchInitErrorHandler;
        }
        Function0 function02 = function0;
        Uri uri2 = uri;
        return branchSessionInitData.copy(appCompatActivity, z14, uri2, function1, function02);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AppCompatActivity getActivity() {
        return this.activity;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsInitOnNewIntent() {
        return this.isInitOnNewIntent;
    }

    /* renamed from: component3, reason: from getter */
    public final Uri getData() {
        return this.data;
    }

    @NotNull
    public final Function1<BranchSessionInitResponseData, Unit> component4() {
        return this.branchInitSuccessHandler;
    }

    @NotNull
    public final Function0<Unit> component5() {
        return this.branchInitErrorHandler;
    }

    @NotNull
    public final BranchSessionInitData copy(@NotNull AppCompatActivity activity, boolean isInitOnNewIntent, Uri data, @NotNull Function1<? super BranchSessionInitResponseData, Unit> branchInitSuccessHandler, @NotNull Function0<Unit> branchInitErrorHandler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(branchInitSuccessHandler, "branchInitSuccessHandler");
        Intrinsics.checkNotNullParameter(branchInitErrorHandler, "branchInitErrorHandler");
        return new BranchSessionInitData(activity, isInitOnNewIntent, data, branchInitSuccessHandler, branchInitErrorHandler);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BranchSessionInitData)) {
            return false;
        }
        BranchSessionInitData branchSessionInitData = (BranchSessionInitData) other;
        return Intrinsics.m123810e(this.activity, branchSessionInitData.activity) && this.isInitOnNewIntent == branchSessionInitData.isInitOnNewIntent && Intrinsics.m123810e(this.data, branchSessionInitData.data) && Intrinsics.m123810e(this.branchInitSuccessHandler, branchSessionInitData.branchInitSuccessHandler) && Intrinsics.m123810e(this.branchInitErrorHandler, branchSessionInitData.branchInitErrorHandler);
    }

    @NotNull
    public final AppCompatActivity getActivity() {
        return this.activity;
    }

    @NotNull
    public final Function0<Unit> getBranchInitErrorHandler() {
        return this.branchInitErrorHandler;
    }

    @NotNull
    public final Function1<BranchSessionInitResponseData, Unit> getBranchInitSuccessHandler() {
        return this.branchInitSuccessHandler;
    }

    public final Uri getData() {
        return this.data;
    }

    public int hashCode() {
        int iHashCode = ((this.activity.hashCode() * 31) + Boolean.hashCode(this.isInitOnNewIntent)) * 31;
        Uri uri = this.data;
        return ((((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31) + this.branchInitSuccessHandler.hashCode()) * 31) + this.branchInitErrorHandler.hashCode();
    }

    public final boolean isInitOnNewIntent() {
        return this.isInitOnNewIntent;
    }

    @NotNull
    public String toString() {
        return "BranchSessionInitData(activity=" + this.activity + ", isInitOnNewIntent=" + this.isInitOnNewIntent + ", data=" + this.data + ", branchInitSuccessHandler=" + this.branchInitSuccessHandler + ", branchInitErrorHandler=" + this.branchInitErrorHandler + ")";
    }
}
