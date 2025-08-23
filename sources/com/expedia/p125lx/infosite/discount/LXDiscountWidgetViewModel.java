package com.expedia.p125lx.infosite.discount;

import com.expedia.p125lx.common.discountbadge.LXBadgeViewModel;
import com.expedia.p125lx.dependency.LXDependencySource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityBadge;
import sk.AndroidActivityDetailsActivityInfoQuery;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: LXDiscountWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\n0\n0\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lwk/v;", "badge", "Lsk/i$t;", "likelyToSellOut", "", "shouldShowDiscountWidget", "(Lwk/v;Lsk/i$t;)Z", "Lsk/i$d;", "badges", "", "prepareDiscountWidget", "(Lsk/i$d;Lsk/i$t;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "urgencyMessageStream", "Lvt3/b;", "getUrgencyMessageStream", "()Lvt3/b;", "discountSectionVisibility", "getDiscountSectionVisibility", "Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;", "discountBadgeViewModel$delegate", "Lkotlin/Lazy;", "getDiscountBadgeViewModel", "()Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;", "discountBadgeViewModel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXDiscountWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: discountBadgeViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy discountBadgeViewModel;

    @NotNull
    private final C78332b<Boolean> discountSectionVisibility;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<String> urgencyMessageStream;

    public LXDiscountWidgetViewModel(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.urgencyMessageStream = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.discountSectionVisibility = c78332bM246056c2;
        this.discountBadgeViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.discount.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXDiscountWidgetViewModel.discountBadgeViewModel_delegate$lambda$0(this.f53193d);
            }
        });
        this.compositeDisposable = new C83961b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXBadgeViewModel discountBadgeViewModel_delegate$lambda$0(LXDiscountWidgetViewModel lXDiscountWidgetViewModel) {
        return new LXBadgeViewModel(lXDiscountWidgetViewModel.lxDependencySource.getNamedDrawableFinder());
    }

    private final boolean shouldShowDiscountWidget(ActivityBadge badge, AndroidActivityDetailsActivityInfoQuery.LikelyToSellOut likelyToSellOut) {
        String formatted;
        if (badge == null) {
            return (likelyToSellOut == null || (formatted = likelyToSellOut.getFormatted()) == null || !(StringsKt.m130339n0(formatted) ^ true)) ? false : true;
        }
        return true;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final LXBadgeViewModel getDiscountBadgeViewModel() {
        return (LXBadgeViewModel) this.discountBadgeViewModel.getValue();
    }

    @NotNull
    public final C78332b<Boolean> getDiscountSectionVisibility() {
        return this.discountSectionVisibility;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<String> getUrgencyMessageStream() {
        return this.urgencyMessageStream;
    }

    public final void prepareDiscountWidget(AndroidActivityDetailsActivityInfoQuery.Badges badges, AndroidActivityDetailsActivityInfoQuery.LikelyToSellOut likelyToSellOut) {
        AndroidActivityDetailsActivityInfoQuery.Secondary secondary;
        ActivityBadge activityBadge = (badges == null || (secondary = badges.getSecondary()) == null) ? null : secondary.getActivityBadge();
        if (!shouldShowDiscountWidget(activityBadge, likelyToSellOut)) {
            this.discountSectionVisibility.onNext(Boolean.FALSE);
            return;
        }
        if (activityBadge != null) {
            getDiscountBadgeViewModel().setDiscountInfo(activityBadge);
        }
        C78332b<String> c78332b = this.urgencyMessageStream;
        String formatted = likelyToSellOut != null ? likelyToSellOut.getFormatted() : null;
        if (formatted == null) {
            formatted = "";
        }
        c78332b.onNext(formatted);
        this.discountSectionVisibility.onNext(Boolean.TRUE);
    }
}
