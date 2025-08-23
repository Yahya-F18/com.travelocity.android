package rd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qd2.GalleryData;
import tz2.InterfaceC74590v;

/* compiled from: LodgingImageAnalytics.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JM\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lrd2/c;", "", "", "id", "Ltz2/v;", "tracking", "Lqd2/a;", "galleryData", "", "cardIndex", "indexAmongCards", "imageIndex", "Lrd2/b;", "analyticsType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ltz2/v;Lqd2/a;ILjava/lang/Integer;ILrd2/b;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rd2.c */
/* loaded from: classes19.dex */
public interface InterfaceC64059c {

    /* compiled from: LodgingImageAnalytics.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd2.c$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m199230a(InterfaceC64059c interfaceC64059c, String str, InterfaceC74590v interfaceC74590v, GalleryData galleryData, int i14, Integer num, int i15, EnumC64058b enumC64058b, int i16, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSrpAnalyticsEvents");
            }
            if ((i16 & 16) != 0) {
                num = null;
            }
            Integer num2 = num;
            if ((i16 & 32) != 0) {
                i15 = 0;
            }
            interfaceC64059c.mo199229a(str, interfaceC74590v, galleryData, i14, num2, i15, enumC64058b);
        }
    }

    /* renamed from: a */
    void mo199229a(@NotNull String id4, @NotNull InterfaceC74590v tracking, @NotNull GalleryData galleryData, int cardIndex, Integer indexAmongCards, int imageIndex, @NotNull EnumC64058b analyticsType);
}
