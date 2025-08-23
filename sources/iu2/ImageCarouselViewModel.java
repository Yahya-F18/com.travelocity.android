package iu2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: ImageCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010#R\u0011\u0010%\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010&\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014¨\u0006'"}, m122960d2 = {"Liu2/j;", "", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "closeSheet", "", "startImageIdentifier", "Liu2/i;", "sheet", "<init>", "(Ltz2/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Liu2/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "", "e", "()I", PhoneLaunchActivity.TAG, "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltz2/v;", "b", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Liu2/i;", "", "Liu2/c;", "()Ljava/util/List;", "items", "title", "navContentDescription", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ImageCarouselViewModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> closeSheet;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startImageIdentifier;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImageCarouselSheet sheet;

    public ImageCarouselViewModel(@NotNull InterfaceC74590v tracking, @NotNull Function0<Unit> closeSheet, @NotNull String startImageIdentifier, @NotNull ImageCarouselSheet sheet) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(closeSheet, "closeSheet");
        Intrinsics.checkNotNullParameter(startImageIdentifier, "startImageIdentifier");
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        this.tracking = tracking;
        this.closeSheet = closeSheet;
        this.startImageIdentifier = startImageIdentifier;
        this.sheet = sheet;
    }

    /* renamed from: a */
    public final void m106328a() {
        C68042r.m213549l(this.tracking, this.sheet.getToolbar().getCloseAnalytics().getClientSideAnalytics());
        this.closeSheet.invoke();
    }

    @NotNull
    /* renamed from: b */
    public final List<GalleryMedia> m106329b() {
        return this.sheet.m106325a();
    }

    @NotNull
    /* renamed from: c */
    public final String m106330c() {
        return this.sheet.getToolbar().getCloseAccessibility();
    }

    @NotNull
    /* renamed from: d */
    public final String m106331d() {
        String title = this.sheet.getToolbar().getTitle();
        return title == null ? "" : title;
    }

    /* renamed from: e */
    public final int m106332e() {
        Integer intOrNull = StringsKt.toIntOrNull(this.startImageIdentifier);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCarouselViewModel)) {
            return false;
        }
        ImageCarouselViewModel imageCarouselViewModel = (ImageCarouselViewModel) other;
        return Intrinsics.m123810e(this.tracking, imageCarouselViewModel.tracking) && Intrinsics.m123810e(this.closeSheet, imageCarouselViewModel.closeSheet) && Intrinsics.m123810e(this.startImageIdentifier, imageCarouselViewModel.startImageIdentifier) && Intrinsics.m123810e(this.sheet, imageCarouselViewModel.sheet);
    }

    /* renamed from: f */
    public final void m106333f() {
        C68042r.m213549l(this.tracking, this.sheet.getPageAnalytics());
    }

    public int hashCode() {
        return (((((this.tracking.hashCode() * 31) + this.closeSheet.hashCode()) * 31) + this.startImageIdentifier.hashCode()) * 31) + this.sheet.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageCarouselViewModel(tracking=" + this.tracking + ", closeSheet=" + this.closeSheet + ", startImageIdentifier=" + this.startImageIdentifier + ", sheet=" + this.sheet + ")";
    }
}
