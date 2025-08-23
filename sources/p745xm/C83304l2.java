package p745xm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationsGalleryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationsGalleryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/l2;", "Lma/a;", "Lwm/k$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/k$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/k$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.l2 */
/* loaded from: classes14.dex */
public final class C83304l2 implements InterfaceC46460a<DestinationsGalleryQuery.Card1> {

    /* renamed from: a */
    @NotNull
    public static final C83304l2 f343645a = new C83304l2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "action", "analytics", "media", "badge", "wishlistButton");

    /* renamed from: c */
    public static final int f343647c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationsGalleryQuery.Card1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationsGalleryQuery.Heading2 heading2 = null;
        DestinationsGalleryQuery.Action action = null;
        DestinationsGalleryQuery.Analytics1 analytics1 = null;
        DestinationsGalleryQuery.Media media = null;
        DestinationsGalleryQuery.Badge badge = null;
        DestinationsGalleryQuery.WishlistButton wishlistButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading2 = (DestinationsGalleryQuery.Heading2) C46463b.m146338b(C46463b.m146339c(C83346s2.f343757a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                action = (DestinationsGalleryQuery.Action) C46463b.m146339c(C83276h2.f343577a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                analytics1 = (DestinationsGalleryQuery.Analytics1) C46463b.m146339c(C83283i2.f343595a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                media = (DestinationsGalleryQuery.Media) C46463b.m146339c(C83235b3.f343476a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                badge = (DestinationsGalleryQuery.Badge) C46463b.m146338b(C46463b.m146340d(C83297k2.f343629a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                wishlistButton = (DestinationsGalleryQuery.WishlistButton) C46463b.m146338b(C46463b.m146339c(C83284i3.f343598a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (action == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (analytics1 == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (media != null) {
            return new DestinationsGalleryQuery.Card1(heading2, action, analytics1, media, badge, wishlistButton);
        }
        C46471f.m146418a(reader, "media");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationsGalleryQuery.Card1 value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C83346s2.f343757a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("action");
        C46463b.m146339c(C83276h2.f343577a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C83283i2.f343595a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("media");
        C46463b.m146339c(C83235b3.f343476a, true).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146340d(C83297k2.f343629a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("wishlistButton");
        C46463b.m146338b(C46463b.m146339c(C83284i3.f343598a, true)).toJson(writer, customScalarAdapters, value.getWishlistButton());
    }
}
