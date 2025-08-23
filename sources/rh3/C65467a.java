package rh3;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import ih3.CarsDeepLinkParam;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nh3.AbstractC55156b;
import nh3.C55155a;
import nh3.C55157c;
import nh3.EnumC55158d;
import oh3.AbstractC57503a;
import oh3.C57505c;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormsViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lrh3/a;", "Landroidx/lifecycle/d1;", "Loh3/c;", "stateRepository", "Lnh3/a;", "carsRouter", "Lnh3/c;", "searchFormDeepLinkRouter", "<init>", "(Loh3/c;Lnh3/a;Lnh3/c;)V", "Lokhttp3/HttpUrl;", "deepLinkUrl", "Lkotlin/Function1;", "Lnh3/b;", "", "onDone", "r3", "(Lokhttp3/HttpUrl;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "context", "deepLinkParam", "s3", "(Landroid/content/Context;Lnh3/b;)V", "u3", "t3", "(Lokhttp3/HttpUrl;)V", "d", "Loh3/c;", "q3", "()Loh3/c;", "e", "Lnh3/a;", "o3", "()Lnh3/a;", PhoneLaunchActivity.TAG, "Lnh3/c;", "p3", "()Lnh3/c;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rh3.a */
/* loaded from: classes7.dex */
public final class C65467a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C57505c stateRepository;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C55155a carsRouter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C55157c searchFormDeepLinkRouter;

    public C65467a(@NotNull C57505c stateRepository, @NotNull C55155a carsRouter, @NotNull C55157c searchFormDeepLinkRouter) {
        Intrinsics.checkNotNullParameter(stateRepository, "stateRepository");
        Intrinsics.checkNotNullParameter(carsRouter, "carsRouter");
        Intrinsics.checkNotNullParameter(searchFormDeepLinkRouter, "searchFormDeepLinkRouter");
        this.stateRepository = stateRepository;
        this.carsRouter = carsRouter;
        this.searchFormDeepLinkRouter = searchFormDeepLinkRouter;
    }

    @NotNull
    /* renamed from: o3, reason: from getter */
    public final C55155a getCarsRouter() {
        return this.carsRouter;
    }

    @NotNull
    /* renamed from: p3, reason: from getter */
    public final C55157c getSearchFormDeepLinkRouter() {
        return this.searchFormDeepLinkRouter;
    }

    @NotNull
    /* renamed from: q3, reason: from getter */
    public final C57505c getStateRepository() {
        return this.stateRepository;
    }

    /* renamed from: r3 */
    public final void m204797r3(HttpUrl deepLinkUrl, @NotNull Function1<? super AbstractC55156b, Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        m204799t3(deepLinkUrl);
        m204800u3(deepLinkUrl, onDone);
    }

    /* renamed from: s3 */
    public final void m204798s3(@NotNull Context context, @NotNull AbstractC55156b deepLinkParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkParam, "deepLinkParam");
        if (deepLinkParam instanceof AbstractC55156b.Lodging) {
            return;
        }
        if (!(deepLinkParam instanceof AbstractC55156b.Car)) {
            if (!(deepLinkParam instanceof AbstractC55156b.WebView) && !(deepLinkParam instanceof AbstractC55156b.c)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            CarsDeepLinkParam carsDeepLinkParam = this.stateRepository.m179661a().getValue().getCarsDeepLinkParam();
            if (carsDeepLinkParam == null || !carsDeepLinkParam.m103203u()) {
                return;
            }
            this.carsRouter.mo171634a(context, String.valueOf(this.searchFormDeepLinkRouter.getCarsSearchFormParser().m164375b(carsDeepLinkParam)));
        }
    }

    /* renamed from: t3 */
    public final void m204799t3(HttpUrl deepLinkUrl) {
        EnumC55158d enumC55158dM171640b = this.searchFormDeepLinkRouter.m171640b(deepLinkUrl);
        if (enumC55158dM171640b != null) {
            this.stateRepository.m179662b(new AbstractC57503a.UpdateRoute(enumC55158dM171640b));
        }
    }

    /* renamed from: u3 */
    public final void m204800u3(HttpUrl deepLinkUrl, Function1<? super AbstractC55156b, Unit> onDone) {
        AbstractC57503a updateWebViewUrl;
        AbstractC55156b abstractC55156bM171641c = this.searchFormDeepLinkRouter.m171641c(deepLinkUrl);
        if (abstractC55156bM171641c instanceof AbstractC55156b.Lodging) {
            updateWebViewUrl = new AbstractC57503a.UpdateLodgingParam(((AbstractC55156b.Lodging) abstractC55156bM171641c).getParam());
        } else if (abstractC55156bM171641c instanceof AbstractC55156b.Car) {
            updateWebViewUrl = new AbstractC57503a.UpdateCarsDeepLinkParam(((AbstractC55156b.Car) abstractC55156bM171641c).getParam());
        } else if (abstractC55156bM171641c instanceof AbstractC55156b.WebView) {
            updateWebViewUrl = new AbstractC57503a.UpdateWebViewUrl(((AbstractC55156b.WebView) abstractC55156bM171641c).getUrl());
        } else {
            if (!(abstractC55156bM171641c instanceof AbstractC55156b.c)) {
                throw new NoWhenBranchMatchedException();
            }
            updateWebViewUrl = null;
        }
        if (updateWebViewUrl != null) {
            this.stateRepository.m179662b(updateWebViewUrl);
        }
        onDone.invoke(abstractC55156bM171641c);
    }
}
