package com.expedia.p125lx.infosite.cleanliness;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.CleanlinessAndSafetyPractices;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXCleanlinessSummaryVM.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR%\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\b0\b0\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00150\u00150\f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00150\u00150\f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00150\u00150\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012R1\u0010\u001e\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001d \u000e*\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u001c0\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012R%\u0010!\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010 0 0\f8\u0006¢\u0006\f\n\u0004\b!\u0010\u0010\u001a\u0004\b\"\u0010\u0012R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryVM;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/lx/tracking/LXInfositeTrackingSource;)V", "", "cleanUp", "()V", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lvt3/b;", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryContent;", "kotlin.jvm.PlatformType", "cleanlinessSummaryContent", "Lvt3/b;", "getCleanlinessSummaryContent", "()Lvt3/b;", "detailRefClickStream", "getDetailRefClickStream", "", "headingStream", "getHeadingStream", "detailsRef", "getDetailsRef", "detailsRefContDescStream", "getDetailsRefContDescStream", "", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryItemContent;", "itemsStream", "getItemsStream", "Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "detailContentStream", "getDetailContentStream", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "content", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryContent;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXCleanlinessSummaryVM {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<LXCleanlinessSummaryContent> cleanlinessSummaryContent;

    @NotNull
    private final C83961b compositeDisposable;
    private LXCleanlinessSummaryContent content;

    @NotNull
    private final C78332b<CleanlinessAndSafetyPractices> detailContentStream;

    @NotNull
    private final C78332b<Unit> detailRefClickStream;

    @NotNull
    private final C78332b<String> detailsRef;

    @NotNull
    private final C78332b<String> detailsRefContDescStream;

    @NotNull
    private final C78332b<String> headingStream;

    @NotNull
    private final LXInfositeTrackingSource infositeTracking;

    @NotNull
    private final C78332b<List<LXCleanlinessSummaryItemContent>> itemsStream;

    public LXCleanlinessSummaryVM(@NotNull final StringSource stringSource, @NotNull LXInfositeTrackingSource infositeTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(infositeTracking, "infositeTracking");
        this.infositeTracking = infositeTracking;
        C78332b<LXCleanlinessSummaryContent> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.cleanlinessSummaryContent = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.detailRefClickStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.headingStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.detailsRef = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.detailsRefContDescStream = c78332bM246056c5;
        C78332b<List<LXCleanlinessSummaryItemContent>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.itemsStream = c78332bM246056c6;
        C78332b<CleanlinessAndSafetyPractices> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.detailContentStream = c78332bM246056c7;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.cleanliness.LXCleanlinessSummaryVM.1
            @Override // zs3.InterfaceC88517g
            public final void accept(LXCleanlinessSummaryContent lXCleanlinessSummaryContent) {
                LXCleanlinessSummaryVM.this.content = lXCleanlinessSummaryContent;
                LXCleanlinessSummaryVM.this.getHeadingStream().onNext(lXCleanlinessSummaryContent.getHeading());
                LXCleanlinessSummaryVM.this.getDetailsRef().onNext(lXCleanlinessSummaryContent.getDetailRefText());
                LXCleanlinessSummaryVM.this.getItemsStream().onNext(lXCleanlinessSummaryContent.getItems());
                LXCleanlinessSummaryVM.this.getDetailsRefContDescStream().onNext(stringSource.fetchWithPhrase(C16007R.string.lx_read_more_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("section_title", lXCleanlinessSummaryContent.getHeading()))));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.cleanliness.LXCleanlinessSummaryVM.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                if (LXCleanlinessSummaryVM.this.content != null) {
                    LXCleanlinessSummaryContent lXCleanlinessSummaryContent = LXCleanlinessSummaryVM.this.content;
                    if ((lXCleanlinessSummaryContent != null ? lXCleanlinessSummaryContent.getDetailContent() : null) != null) {
                        LXCleanlinessSummaryVM.this.infositeTracking.trackCleanlinessSeeMore();
                        C78332b<CleanlinessAndSafetyPractices> detailContentStream = LXCleanlinessSummaryVM.this.getDetailContentStream();
                        LXCleanlinessSummaryContent lXCleanlinessSummaryContent2 = LXCleanlinessSummaryVM.this.content;
                        CleanlinessAndSafetyPractices detailContent = lXCleanlinessSummaryContent2 != null ? lXCleanlinessSummaryContent2.getDetailContent() : null;
                        Intrinsics.m123812g(detailContent);
                        detailContentStream.onNext(detailContent);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
    }

    public final void cleanUp() {
        this.compositeDisposable.m264282e();
    }

    @NotNull
    public final C78332b<LXCleanlinessSummaryContent> getCleanlinessSummaryContent() {
        return this.cleanlinessSummaryContent;
    }

    @NotNull
    public final C78332b<CleanlinessAndSafetyPractices> getDetailContentStream() {
        return this.detailContentStream;
    }

    @NotNull
    public final C78332b<Unit> getDetailRefClickStream() {
        return this.detailRefClickStream;
    }

    @NotNull
    public final C78332b<String> getDetailsRef() {
        return this.detailsRef;
    }

    @NotNull
    public final C78332b<String> getDetailsRefContDescStream() {
        return this.detailsRefContDescStream;
    }

    @NotNull
    public final C78332b<String> getHeadingStream() {
        return this.headingStream;
    }

    @NotNull
    public final C78332b<List<LXCleanlinessSummaryItemContent>> getItemsStream() {
        return this.itemsStream;
    }
}
