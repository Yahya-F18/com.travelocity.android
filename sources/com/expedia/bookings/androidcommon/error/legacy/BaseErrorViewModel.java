package com.expedia.bookings.androidcommon.error.legacy;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: BaseErrorViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0015¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR%\u0010 \u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00120\u00120\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R%\u0010%\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010$0$0\u001e8\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R%\u0010'\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010$0$0\u001e8\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R%\u0010)\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010$0$0\u001e8\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#R%\u0010+\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010$0$0\u001e8\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R%\u0010.\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u000b0\u000b0-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R%\u00102\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u000b0\u000b0-8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R%\u00104\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u000b0\u000b0\u001e8\u0006¢\u0006\f\n\u0004\b4\u0010!\u001a\u0004\b5\u0010#R\u0018\u00106\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "Lws3/x;", "", "action", "subscribeActionToButtonPress", "(Lws3/x;)V", "makeDefaultError", "()V", "couldNotConnectToServerError", "", "buttonOneTextRes", "()I", "defaultErrorDrawable", "Lxs3/c;", "getButtonActionSubscription", "()Lxs3/c;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getFetchResources", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lvt3/a;", "kotlin.jvm.PlatformType", "imageObservable", "Lvt3/a;", "getImageObservable", "()Lvt3/a;", "", "buttonOneTextObservable", "getButtonOneTextObservable", "errorMessageObservable", "getErrorMessageObservable", "titleObservable", "getTitleObservable", "subTitleObservable", "getSubTitleObservable", "Lvt3/b;", "errorButtonClickedObservable", "Lvt3/b;", "getErrorButtonClickedObservable", "()Lvt3/b;", "clickBack", "getClickBack", "defaultErrorObservable", "getDefaultErrorObservable", "buttonActionSubscription", "Lxs3/c;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseErrorViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;
    private InterfaceC83962c buttonActionSubscription;

    @NotNull
    private final C78331a<String> buttonOneTextObservable;

    @NotNull
    private final C78332b<Unit> clickBack;

    @NotNull
    private final C78331a<Unit> defaultErrorObservable;

    @NotNull
    private final C78332b<Unit> errorButtonClickedObservable;

    @NotNull
    private final C78331a<String> errorMessageObservable;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final C78331a<Integer> imageObservable;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78331a<String> subTitleObservable;

    @NotNull
    private final C78331a<String> titleObservable;

    public BaseErrorViewModel(@NotNull StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.stringSource = stringSource;
        this.brandNameSource = brandNameSource;
        this.fetchResources = fetchResources;
        C78331a<Integer> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.imageObservable = c78331aM246046c;
        C78331a<String> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.buttonOneTextObservable = c78331aM246046c2;
        C78331a<String> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.errorMessageObservable = c78331aM246046c3;
        C78331a<String> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.titleObservable = c78331aM246046c4;
        C78331a<String> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.subTitleObservable = c78331aM246046c5;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.errorButtonClickedObservable = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.clickBack = c78332bM246056c2;
        C78331a<Unit> c78331aM246046c6 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c6, "create(...)");
        this.defaultErrorObservable = c78331aM246046c6;
    }

    public int buttonOneTextRes() {
        return C10001R.string.retry;
    }

    public final void couldNotConnectToServerError() {
        this.imageObservable.onNext(Integer.valueOf(defaultErrorDrawable()));
        this.errorMessageObservable.onNext(this.stringSource.fetch(C10001R.string.error_server));
        this.buttonOneTextObservable.onNext(this.stringSource.fetch(buttonOneTextRes()));
    }

    public int defaultErrorDrawable() {
        return C10001R.drawable.error_default;
    }

    public final InterfaceC83962c getButtonActionSubscription() {
        return this.buttonActionSubscription;
    }

    @NotNull
    public final C78331a<String> getButtonOneTextObservable() {
        return this.buttonOneTextObservable;
    }

    @NotNull
    public final C78332b<Unit> getClickBack() {
        return this.clickBack;
    }

    @NotNull
    public final C78331a<Unit> getDefaultErrorObservable() {
        return this.defaultErrorObservable;
    }

    @NotNull
    public final C78332b<Unit> getErrorButtonClickedObservable() {
        return this.errorButtonClickedObservable;
    }

    @NotNull
    public final C78331a<String> getErrorMessageObservable() {
        return this.errorMessageObservable;
    }

    @NotNull
    public final IFetchResources getFetchResources() {
        return this.fetchResources;
    }

    @NotNull
    public final C78331a<Integer> getImageObservable() {
        return this.imageObservable;
    }

    @NotNull
    public final C78331a<String> getSubTitleObservable() {
        return this.subTitleObservable;
    }

    @NotNull
    public final C78331a<String> getTitleObservable() {
        return this.titleObservable;
    }

    public void makeDefaultError() {
        this.imageObservable.onNext(Integer.valueOf(defaultErrorDrawable()));
        this.errorMessageObservable.onNext(this.stringSource.template(C10001R.string.error_server_TEMPLATE).put("brand", this.brandNameSource.getBrandName()).format().toString());
        this.buttonOneTextObservable.onNext(this.stringSource.fetch(C10001R.string.retry));
    }

    public final void subscribeActionToButtonPress(@NotNull InterfaceC80856x<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC83962c interfaceC83962c = this.buttonActionSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        this.buttonActionSubscription = ObservableExtensionsKt.subscribeObserver(this.errorButtonClickedObservable, action);
    }
}
