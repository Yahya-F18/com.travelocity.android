package com.expedia.bookings.androidcommon.cookiemanagement.webview;

import android.annotation.SuppressLint;
import androidx.webkit.InterfaceC4871b;
import androidx.webkit.InterfaceC4872c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebkitProfileStoreInstanceWrapper.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/WebkitProfileStoreInstanceWrapper;", "Landroidx/webkit/c;", "<init>", "()V", "instance", "()Landroidx/webkit/c;", "", "name", "Landroidx/webkit/b;", "getOrCreateProfile", "(Ljava/lang/String;)Landroidx/webkit/b;", "getProfile", "", "getAllProfileNames", "()Ljava/util/List;", "", "deleteProfile", "(Ljava/lang/String;)Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"RequiresFeature"})
/* loaded from: classes3.dex */
public final class WebkitProfileStoreInstanceWrapper implements InterfaceC4872c {
    public static final int $stable = 0;

    private final InterfaceC4872c instance() {
        InterfaceC4872c interfaceC4872cM23256a = InterfaceC4872c.m23256a();
        Intrinsics.checkNotNullExpressionValue(interfaceC4872cM23256a, "getInstance(...)");
        return interfaceC4872cM23256a;
    }

    @Override // androidx.webkit.InterfaceC4872c
    public boolean deleteProfile(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return instance().deleteProfile(name);
    }

    @Override // androidx.webkit.InterfaceC4872c
    @NotNull
    public List<String> getAllProfileNames() {
        List<String> allProfileNames = instance().getAllProfileNames();
        Intrinsics.checkNotNullExpressionValue(allProfileNames, "getAllProfileNames(...)");
        return allProfileNames;
    }

    @Override // androidx.webkit.InterfaceC4872c
    @NotNull
    public InterfaceC4871b getOrCreateProfile(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC4871b orCreateProfile = instance().getOrCreateProfile(name);
        Intrinsics.checkNotNullExpressionValue(orCreateProfile, "getOrCreateProfile(...)");
        return orCreateProfile;
    }

    @Override // androidx.webkit.InterfaceC4872c
    public InterfaceC4871b getProfile(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return instance().getProfile(name);
    }
}
