package com.expedia.p125lx.infosite.activityinfo.viewmodel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.activityinfo.ActivityContent;
import com.expedia.p125lx.infosite.activityinfo.ActivityInfoWidgetType;
import com.expedia.p125lx.infosite.activityinfo.Content;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXActivityInfoWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR%\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\f0\f0\u001b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R%\u0010!\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u000e0\u000e0\u001b8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R%\u0010#\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\f0\f0\u001b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R%\u0010%\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\f0\f0\u001b8\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 R%\u0010'\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\b0\b0\u001b8\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010 R%\u0010*\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010)0)0\u001b8\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010 R%\u0010,\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010)0)0\u001b8\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 R%\u0010.\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\b0\b0\u001b8\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u0010 R%\u00100\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\f0\f0\u001b8\u0006¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010 R\u001b\u00107\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010:\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u00106R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;", "activityInfoWidgetType", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;)V", "", "trackLXLinkReadMore", "()V", "trackLXLinkActivityInfoPopUpDone", "", "content", "", "getHtmlContent", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "", "isMoreButtonImportantForAccessibility", "()Z", "Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/b;", "kotlin.jvm.PlatformType", "infoTitleStream", "Lvt3/b;", "getInfoTitleStream", "()Lvt3/b;", "infoDescriptionStream", "getInfoDescriptionStream", "seeMoreTextStream", "getSeeMoreTextStream", "seeMoreContDescStream", "getSeeMoreContDescStream", "seeMoreClickStream", "getSeeMoreClickStream", "Lcom/expedia/lx/infosite/activityinfo/ActivityContent;", "activityInfoStream", "getActivityInfoStream", "showDescriptiveInfoStream", "getShowDescriptiveInfoStream", "showEnlistedInfoStream", "getShowEnlistedInfoStream", "prepareEnlistedInfoDialogStream", "getPrepareEnlistedInfoDialogStream", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "enlistedInfoWidgetViewModel$delegate", "Lkotlin/Lazy;", "getEnlistedInfoWidgetViewModel", "()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "enlistedInfoWidgetViewModel", "enlistedInfoDialogViewModel$delegate", "getEnlistedInfoDialogViewModel", "enlistedInfoDialogViewModel", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXActivityInfoWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<ActivityContent> activityInfoStream;

    @NotNull
    private final ActivityInfoWidgetType activityInfoWidgetType;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: enlistedInfoDialogViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy enlistedInfoDialogViewModel;

    /* renamed from: enlistedInfoWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy enlistedInfoWidgetViewModel;

    @NotNull
    private final C78332b<CharSequence> infoDescriptionStream;

    @NotNull
    private final C78332b<String> infoTitleStream;

    @NotNull
    private final LXInfositeTrackingSource infositeTracking;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<String> prepareEnlistedInfoDialogStream;

    @NotNull
    private final C78332b<Unit> seeMoreClickStream;

    @NotNull
    private final C78332b<String> seeMoreContDescStream;

    @NotNull
    private final C78332b<String> seeMoreTextStream;

    @NotNull
    private final C78332b<ActivityContent> showDescriptiveInfoStream;

    @NotNull
    private final C78332b<Unit> showEnlistedInfoStream;

    @NotNull
    private final StringSource stringSource;

    public LXActivityInfoWidgetViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull ActivityInfoWidgetType activityInfoWidgetType) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(activityInfoWidgetType, "activityInfoWidgetType");
        this.lxDependencySource = lxDependencySource;
        this.activityInfoWidgetType = activityInfoWidgetType;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.infoTitleStream = c78332bM246056c;
        C78332b<CharSequence> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.infoDescriptionStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.seeMoreTextStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.seeMoreContDescStream = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.seeMoreClickStream = c78332bM246056c5;
        C78332b<ActivityContent> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.activityInfoStream = c78332bM246056c6;
        C78332b<ActivityContent> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.showDescriptiveInfoStream = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.showEnlistedInfoStream = c78332bM246056c8;
        C78332b<String> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.prepareEnlistedInfoDialogStream = c78332bM246056c9;
        this.enlistedInfoWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.activityinfo.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXActivityInfoWidgetViewModel.enlistedInfoWidgetViewModel_delegate$lambda$0();
            }
        });
        this.enlistedInfoDialogViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.activityinfo.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXActivityInfoWidgetViewModel.enlistedInfoDialogViewModel_delegate$lambda$1();
            }
        });
        this.stringSource = lxDependencySource.getStringSource();
        this.infositeTracking = lxDependencySource.getLxInfositeTracking();
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c6.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.viewmodel.LXActivityInfoWidgetViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ActivityContent activityContent) {
                LXActivityInfoWidgetViewModel.this.getInfoTitleStream().onNext(activityContent.getTitle());
                LXActivityInfoWidgetViewModel.this.getSeeMoreContDescStream().onNext(LXActivityInfoWidgetViewModel.this.stringSource.fetchWithPhrase(C16007R.string.lx_read_more_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("section_title", activityContent.getTitle()))));
                Content content = activityContent.getContent();
                if (content instanceof Content.DescriptiveInfo) {
                    LXActivityInfoWidgetViewModel.this.getShowDescriptiveInfoStream().onNext(activityContent);
                    LXActivityInfoWidgetViewModel.this.getInfoDescriptionStream().onNext(LXActivityInfoWidgetViewModel.this.stringSource.stripHtml(((Content.DescriptiveInfo) activityContent.getContent()).getDescription()));
                    return;
                }
                if (!(content instanceof Content.EnlistedInfo)) {
                    throw new NoWhenBranchMatchedException();
                }
                LXActivityInfoWidgetViewModel.this.getShowEnlistedInfoStream().onNext(Unit.f159932a);
                List<String> infoList = ((Content.EnlistedInfo) activityContent.getContent()).getInfoList();
                if (infoList.size() <= 3) {
                    LXActivityInfoWidgetViewModel.this.getEnlistedInfoWidgetViewModel().getInfoStream().onNext(activityContent.getContent());
                    LXActivityInfoWidgetViewModel.this.getSeeMoreTextStream().onNext("");
                } else {
                    LXActivityInfoWidgetViewModel.this.getEnlistedInfoWidgetViewModel().getInfoStream().onNext(new Content.EnlistedInfo(infoList.subList(0, 3), null, 2, null));
                    LXActivityInfoWidgetViewModel.this.getPrepareEnlistedInfoDialogStream().onNext(activityContent.getTitle());
                    LXActivityInfoWidgetViewModel.this.getSeeMoreTextStream().onNext(activityContent.getSeeMoreText());
                    LXActivityInfoWidgetViewModel.this.getEnlistedInfoDialogViewModel().getInfoStream().onNext(new Content.EnlistedInfo(infoList, null, 2, null));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = c78332bM246056c5.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.viewmodel.LXActivityInfoWidgetViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXActivityInfoWidgetViewModel.this.trackLXLinkReadMore();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXEnlistedInfoWidgetViewModel enlistedInfoDialogViewModel_delegate$lambda$1() {
        return new LXEnlistedInfoWidgetViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXEnlistedInfoWidgetViewModel enlistedInfoWidgetViewModel_delegate$lambda$0() {
        return new LXEnlistedInfoWidgetViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackLXLinkReadMore() {
        this.infositeTracking.trackLXLinkActivityInfoReadMore(this.activityInfoWidgetType);
    }

    @NotNull
    public final C78332b<ActivityContent> getActivityInfoStream() {
        return this.activityInfoStream;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final LXEnlistedInfoWidgetViewModel getEnlistedInfoDialogViewModel() {
        return (LXEnlistedInfoWidgetViewModel) this.enlistedInfoDialogViewModel.getValue();
    }

    @NotNull
    public final LXEnlistedInfoWidgetViewModel getEnlistedInfoWidgetViewModel() {
        return (LXEnlistedInfoWidgetViewModel) this.enlistedInfoWidgetViewModel.getValue();
    }

    @NotNull
    public final CharSequence getHtmlContent(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return this.lxDependencySource.getStringSource().fromHtml(content);
    }

    @NotNull
    public final C78332b<CharSequence> getInfoDescriptionStream() {
        return this.infoDescriptionStream;
    }

    @NotNull
    public final C78332b<String> getInfoTitleStream() {
        return this.infoTitleStream;
    }

    @NotNull
    public final C78332b<String> getPrepareEnlistedInfoDialogStream() {
        return this.prepareEnlistedInfoDialogStream;
    }

    @NotNull
    public final C78332b<Unit> getSeeMoreClickStream() {
        return this.seeMoreClickStream;
    }

    @NotNull
    public final C78332b<String> getSeeMoreContDescStream() {
        return this.seeMoreContDescStream;
    }

    @NotNull
    public final C78332b<String> getSeeMoreTextStream() {
        return this.seeMoreTextStream;
    }

    @NotNull
    public final C78332b<ActivityContent> getShowDescriptiveInfoStream() {
        return this.showDescriptiveInfoStream;
    }

    @NotNull
    public final C78332b<Unit> getShowEnlistedInfoStream() {
        return this.showEnlistedInfoStream;
    }

    public final boolean isMoreButtonImportantForAccessibility() {
        ActivityInfoWidgetType activityInfoWidgetType = this.activityInfoWidgetType;
        return activityInfoWidgetType == ActivityInfoWidgetType.HIGHLIGHTS || activityInfoWidgetType == ActivityInfoWidgetType.ABOUT_THE_ACTIVITY;
    }

    public final void trackLXLinkActivityInfoPopUpDone() {
        this.infositeTracking.trackLXLinkActivityInfoPopUpDone(this.activityInfoWidgetType);
    }
}
