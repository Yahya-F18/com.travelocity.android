package com.expedia.packages.shared;

import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.packages.search.PackagesSearchHandler;
import com.expedia.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PackageMultiItemSessionInitializer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;", "", "Lcom/expedia/packages/search/PackagesSearchHandler;", "searchHandler", "<init>", "(Lcom/expedia/packages/search/PackagesSearchHandler;)V", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "", "shouldSkipRouting", "", "initiateSearchSession", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Z)V", "Lcom/expedia/packages/search/PackagesSearchHandler;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/a;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "kotlin.jvm.PlatformType", "sessionIdResponseSubject", "Lvt3/a;", "getSessionIdResponseSubject", "()Lvt3/a;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageMultiItemSessionInitializer {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final PackagesSearchHandler searchHandler;

    @NotNull
    private final C78331a<MultiItemSessionData> sessionIdResponseSubject;

    public PackageMultiItemSessionInitializer(@NotNull PackagesSearchHandler searchHandler) {
        Intrinsics.checkNotNullParameter(searchHandler, "searchHandler");
        this.searchHandler = searchHandler;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78331a<MultiItemSessionData> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.sessionIdResponseSubject = c78331aM246046c;
        InterfaceC83962c interfaceC83962cSubscribe = searchHandler.getSessionIdResponseSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.shared.PackageMultiItemSessionInitializer.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<MultiItemSessionData> optional) {
                MultiItemSessionData value = optional.getValue();
                if (value != null) {
                    PackageMultiItemSessionInitializer.this.getSessionIdResponseSubject().onNext(value);
                } else {
                    PackageMultiItemSessionInitializer.this.getSessionIdResponseSubject().onNext(MultiItemSessionData.INSTANCE.m279877default());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    public static /* synthetic */ void initiateSearchSession$default(PackageMultiItemSessionInitializer packageMultiItemSessionInitializer, PackageSearchParams packageSearchParams, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        packageMultiItemSessionInitializer.initiateSearchSession(packageSearchParams, z14);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78331a<MultiItemSessionData> getSessionIdResponseSubject() {
        return this.sessionIdResponseSubject;
    }

    public final void initiateSearchSession(@NotNull PackageSearchParams packageSearchParams, boolean shouldSkipRouting) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        this.searchHandler.initiateSession(packageSearchParams, shouldSkipRouting);
    }
}
