package ul2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e21.ImageClosed;
import k21.ImagePresented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m21.AdditionalContext;
import m21.Event;
import m21.Experience;
import m21.ImageListItem;
import m21.ImageScrollSelected;
import org.jetbrains.annotations.NotNull;
import p21.ImageSelected;
import tz2.InterfaceC74590v;

/* compiled from: ImageTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u001a9\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\f\u001a1\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ltz2/v;", "tracking", "", "analyticsPayload", "", "galleryPosition", "pageName", "imageId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "g", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul2.a */
/* loaded from: classes2.dex */
public final class C75957a {
    /* renamed from: a */
    public static final void m237970a(@NotNull InterfaceC74590v tracking, String str, int i14, @NotNull String pageName, @NotNull String imageId) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        tracking.track(ImageScrollSelected.INSTANCE.m144888a(new Event(null, null, null, null, 15, null), new Experience(pageName), new AdditionalContext(new ImageListItem[]{new ImageListItem(imageId, i14)})).m144887a(), str);
    }

    /* renamed from: b */
    public static /* synthetic */ void m237971b(InterfaceC74590v interfaceC74590v, String str, int i14, String str2, String str3, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            str2 = "Product Details";
        }
        m237970a(interfaceC74590v, str, i14, str2, str3);
    }

    /* renamed from: c */
    public static final void m237972c(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str, int i14) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        tracking.track(ImageClosed.INSTANCE.m70229a(new e21.Event(null, null, null, null, 15, null), new e21.Experience(pageName), new e21.AdditionalContext(new e21.ImageListItem[]{new e21.ImageListItem(i14)})).m70228a(), str);
    }

    /* renamed from: d */
    public static /* synthetic */ void m237973d(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            str = "Product Details";
        }
        m237972c(interfaceC74590v, str, str2, i14);
    }

    /* renamed from: e */
    public static final void m237974e(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        tracking.track(ImagePresented.INSTANCE.m115487a(new k21.Event(null, null, null, null, 15, null), new k21.Experience(pageName)).m115486a(), str);
    }

    /* renamed from: f */
    public static /* synthetic */ void m237975f(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "Product Details";
        }
        m237974e(interfaceC74590v, str, str2);
    }

    /* renamed from: g */
    public static final void m237976g(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        tracking.track(ImageSelected.INSTANCE.m185776a(new p21.Event(null, null, null, null, 15, null), new p21.Experience(pageName)).m185775a(), str);
    }

    /* renamed from: h */
    public static /* synthetic */ void m237977h(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "Product Details";
        }
        m237976g(interfaceC74590v, str, str2);
    }
}
