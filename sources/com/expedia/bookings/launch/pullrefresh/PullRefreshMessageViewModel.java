package com.expedia.bookings.launch.pullrefresh;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PullRefreshMessageViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00140\u00140\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\r0\r0\u00188\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "component1", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "", "onDestroy", "()V", "copy", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "refreshStatusObserver", "Lvt3/b;", "getRefreshStatusObserver", "()Lvt3/b;", "animateMessageObservable", "getAnimateMessageObservable", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PullRefreshMessageViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> animateMessageObservable;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Boolean> refreshStatusObserver;

    @NotNull
    private final StringSource stringSource;

    public PullRefreshMessageViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.refreshStatusObserver = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.animateMessageObservable = c78332bM246056c2;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                PullRefreshMessageViewModel.this.getAnimateMessageObservable().onNext(bool.booleanValue() ? PullRefreshMessageViewModel.this.stringSource.fetch(C9869R.string.you_are_up_to_date) : PullRefreshMessageViewModel.this.stringSource.fetch(C9869R.string.error_refreshing_trip_details));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    /* renamed from: component1, reason: from getter */
    private final StringSource getStringSource() {
        return this.stringSource;
    }

    public static /* synthetic */ PullRefreshMessageViewModel copy$default(PullRefreshMessageViewModel pullRefreshMessageViewModel, StringSource stringSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            stringSource = pullRefreshMessageViewModel.stringSource;
        }
        return pullRefreshMessageViewModel.copy(stringSource);
    }

    @NotNull
    public final PullRefreshMessageViewModel copy(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new PullRefreshMessageViewModel(stringSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PullRefreshMessageViewModel) && Intrinsics.m123810e(this.stringSource, ((PullRefreshMessageViewModel) other).stringSource);
    }

    @NotNull
    public final C78332b<String> getAnimateMessageObservable() {
        return this.animateMessageObservable;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<Boolean> getRefreshStatusObserver() {
        return this.refreshStatusObserver;
    }

    public int hashCode() {
        return this.stringSource.hashCode();
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public String toString() {
        return "PullRefreshMessageViewModel(stringSource=" + this.stringSource + ")";
    }
}
