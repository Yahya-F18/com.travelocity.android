package ne2;

import aa1.QuickPreviewViewed;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m91.PropertyFavouriteApplied;
import o91.PropertyFavouriteRemoved;
import org.jetbrains.annotations.NotNull;
import rb1.SeeDetailsSelected;
import y91.QuickPreviewClosed;
import z91.AdditionalContext;
import z91.Event;
import z91.Experience;
import z91.ImageListItem;
import z91.ProductListItem;
import z91.QuickPreviewImageSelected;

/* compiled from: QuickPreviewAnalytics.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lne2/a;", "", "<init>", "()V", "", "propertyId", "pageName", "Ly91/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ly91/d;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lz91/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/lang/String;Ljava/lang/String;)Lz91/f;", "Lrb1/d;", "b", "(Ljava/lang/String;Ljava/lang/String;)Lrb1/d;", "Lo91/d;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lo91/d;", "Lm91/d;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lm91/d;", "Laa1/d;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;)Laa1/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ne2.a */
/* loaded from: classes19.dex */
public final class C54989a {

    /* renamed from: a */
    @NotNull
    public static final C54989a f217533a = new C54989a();

    @NotNull
    /* renamed from: a */
    public final QuickPreviewImageSelected m171148a(int index, @NotNull String propertyId, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return QuickPreviewImageSelected.INSTANCE.m272920a(new Event(null, null, null, "quick_preview", null, 23, null), new Experience(pageName)).m272917a(new AdditionalContext(new ImageListItem[]{new ImageListItem(Integer.valueOf(index))})).m272919c(new ProductListItem[]{new ProductListItem(propertyId)}).m272918b();
    }

    @NotNull
    /* renamed from: b */
    public final SeeDetailsSelected m171149b(@NotNull String propertyId, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return SeeDetailsSelected.INSTANCE.m199162a(new rb1.Event(null, null, null, "quick_preview", null, 23, null), new rb1.Experience(pageName)).m199161b(new rb1.ProductListItem[]{new rb1.ProductListItem(propertyId)}).m199160a();
    }

    @NotNull
    /* renamed from: c */
    public final QuickPreviewClosed m171150c(@NotNull String propertyId, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return QuickPreviewClosed.INSTANCE.m267620a(new y91.Event(null, null, null, "quick_preview", null, 23, null), new y91.Experience(pageName)).m267619b(new y91.ProductListItem[]{new y91.ProductListItem(propertyId)}).m267618a();
    }

    @NotNull
    /* renamed from: d */
    public final PropertyFavouriteApplied m171151d(@NotNull String propertyId, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return PropertyFavouriteApplied.INSTANCE.m146239a(new m91.Event(null, null, null, "quick_preview", null, 23, null), new m91.Experience(pageName)).m146238b(new m91.ProductListItem[]{new m91.ProductListItem(propertyId)}).m146237a();
    }

    @NotNull
    /* renamed from: e */
    public final PropertyFavouriteRemoved m171152e(@NotNull String propertyId, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return PropertyFavouriteRemoved.INSTANCE.m178325a(new o91.Event(null, null, null, "quick_preview", null, 23, null), new o91.Experience(pageName)).m178324b(new o91.ProductListItem[]{new o91.ProductListItem(propertyId)}).m178323a();
    }

    @NotNull
    /* renamed from: f */
    public final QuickPreviewViewed m171153f(@NotNull String propertyId, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return QuickPreviewViewed.INSTANCE.m1214a(new aa1.Event(null, null, null, "quick_preview", null, 23, null), new aa1.Experience(pageName)).m1213b(new aa1.ProductListItem[]{new aa1.ProductListItem(propertyId)}).m1212a();
    }
}
