package com.expedia.p125lx.infosite.expandableinfo;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.activityinfo.Content;
import com.expedia.p125lx.infosite.activityinfo.viewmodel.LXEnlistedInfoWidgetViewModel;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXExpandableInfoWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R%\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00180\u00180\u00118\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00180\u00180\u00118\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R%\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\n0\n0\u00118\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R%\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\n0\n0\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R\u001b\u0010&\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010'\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u00060"}, m122960d2 = {"Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", "", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "lxInfositeTracking", "Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;", "expandableInfoWidgetType", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/lx/tracking/LXInfositeTrackingSource;Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "trackLinkLXExpandableWidgetCollapse", "()V", "trackLinkLXExpandableWidgetExpand", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfo;", "kotlin.jvm.PlatformType", "expandableInfoStream", "Lvt3/b;", "getExpandableInfoStream", "()Lvt3/b;", "", "titleStream", "getTitleStream", "contentDescStream", "getContentDescStream", "expandViewClickStream", "getExpandViewClickStream", "collapseViewClickStream", "getCollapseViewClickStream", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "enlistedInfoWidgetViewModel$delegate", "Lkotlin/Lazy;", "getEnlistedInfoWidgetViewModel", "()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "enlistedInfoWidgetViewModel", "expandedContentDescription", "Ljava/lang/String;", "getExpandedContentDescription", "()Ljava/lang/String;", "setExpandedContentDescription", "(Ljava/lang/String;)V", "collapsedContentDescription", "getCollapsedContentDescription", "setCollapsedContentDescription", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXExpandableInfoWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> collapseViewClickStream;
    public String collapsedContentDescription;

    @NotNull
    private final C78332b<String> contentDescStream;

    /* renamed from: enlistedInfoWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy enlistedInfoWidgetViewModel;

    @NotNull
    private final C78332b<Unit> expandViewClickStream;

    @NotNull
    private final C78332b<ExpandableInfo> expandableInfoStream;

    @NotNull
    private final ExpandableInfoWidgetType expandableInfoWidgetType;
    public String expandedContentDescription;

    @NotNull
    private final LXInfositeTrackingSource lxInfositeTracking;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<String> titleStream;

    public LXExpandableInfoWidgetViewModel(@NotNull LXInfositeTrackingSource lxInfositeTracking, @NotNull ExpandableInfoWidgetType expandableInfoWidgetType, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(lxInfositeTracking, "lxInfositeTracking");
        Intrinsics.checkNotNullParameter(expandableInfoWidgetType, "expandableInfoWidgetType");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.lxInfositeTracking = lxInfositeTracking;
        this.expandableInfoWidgetType = expandableInfoWidgetType;
        this.stringSource = stringSource;
        C78332b<ExpandableInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.expandableInfoStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.titleStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.contentDescStream = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.expandViewClickStream = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.collapseViewClickStream = c78332bM246056c5;
        this.enlistedInfoWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXExpandableInfoWidgetViewModel.enlistedInfoWidgetViewModel_delegate$lambda$0();
            }
        });
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.expandableinfo.LXExpandableInfoWidgetViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ExpandableInfo expandableInfo) {
                LXExpandableInfoWidgetViewModel.this.getTitleStream().onNext(expandableInfo.getTitle());
                LXExpandableInfoWidgetViewModel lXExpandableInfoWidgetViewModel = LXExpandableInfoWidgetViewModel.this;
                lXExpandableInfoWidgetViewModel.setExpandedContentDescription(lXExpandableInfoWidgetViewModel.stringSource.fetchWithPhrase(C16007R.string.lx_row_expanded_button_description_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("rowtitle", expandableInfo.getTitle()))));
                LXExpandableInfoWidgetViewModel lXExpandableInfoWidgetViewModel2 = LXExpandableInfoWidgetViewModel.this;
                lXExpandableInfoWidgetViewModel2.setCollapsedContentDescription(lXExpandableInfoWidgetViewModel2.stringSource.fetchWithPhrase(C16007R.string.lx_row_collapsed_button_description_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("rowtitle", expandableInfo.getTitle()))));
                LXExpandableInfoWidgetViewModel.this.getEnlistedInfoWidgetViewModel().getInfoStream().onNext(new Content.EnlistedInfo(expandableInfo.getInfoList(), expandableInfo.getIcon()));
                LXExpandableInfoWidgetViewModel.this.getContentDescStream().onNext(LXExpandableInfoWidgetViewModel.this.getCollapsedContentDescription());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXEnlistedInfoWidgetViewModel enlistedInfoWidgetViewModel_delegate$lambda$0() {
        return new LXEnlistedInfoWidgetViewModel();
    }

    @NotNull
    public final C78332b<Unit> getCollapseViewClickStream() {
        return this.collapseViewClickStream;
    }

    @NotNull
    public final String getCollapsedContentDescription() {
        String str = this.collapsedContentDescription;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("collapsedContentDescription");
        return null;
    }

    @NotNull
    public final C78332b<String> getContentDescStream() {
        return this.contentDescStream;
    }

    @NotNull
    public final LXEnlistedInfoWidgetViewModel getEnlistedInfoWidgetViewModel() {
        return (LXEnlistedInfoWidgetViewModel) this.enlistedInfoWidgetViewModel.getValue();
    }

    @NotNull
    public final C78332b<Unit> getExpandViewClickStream() {
        return this.expandViewClickStream;
    }

    @NotNull
    public final C78332b<ExpandableInfo> getExpandableInfoStream() {
        return this.expandableInfoStream;
    }

    @NotNull
    public final String getExpandedContentDescription() {
        String str = this.expandedContentDescription;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("expandedContentDescription");
        return null;
    }

    @NotNull
    public final C78332b<String> getTitleStream() {
        return this.titleStream;
    }

    public final void setCollapsedContentDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.collapsedContentDescription = str;
    }

    public final void setExpandedContentDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expandedContentDescription = str;
    }

    public final void trackLinkLXExpandableWidgetCollapse() {
        this.lxInfositeTracking.trackLinkLXExpandableWidgetCollapse(this.expandableInfoWidgetType);
    }

    public final void trackLinkLXExpandableWidgetExpand() {
        this.lxInfositeTracking.trackLinkLXExpandableWidgetExpand(this.expandableInfoWidgetType);
    }
}
