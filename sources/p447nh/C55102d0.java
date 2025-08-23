package p447nh;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p447nh.ShareSocialInteractionElement;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShareSocialInteractionElementImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnh/d0;", "Lma/a;", "Lnh/x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lnh/x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lnh/x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh.d0 */
/* loaded from: classes13.dex */
public final class C55102d0 implements InterfaceC46460a<ShareSocialInteractionElement> {

    /* renamed from: a */
    @NotNull
    public static final C55102d0 f218074a = new C55102d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "count", "primaryIcon", "primaryText", "shareImage", "shareLink", "shareMessage");

    /* renamed from: c */
    public static final int f218076c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShareSocialInteractionElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ShareSocialInteractionElement.Analytics analytics = null;
        Integer numFromJson = null;
        ShareSocialInteractionElement.PrimaryIcon primaryIcon = null;
        String strFromJson2 = null;
        ShareSocialInteractionElement.ShareImage shareImage = null;
        ShareSocialInteractionElement.ShareLink shareLink = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (ShareSocialInteractionElement.Analytics) C46463b.m146338b(C46463b.m146339c(C55125y.f218195a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    primaryIcon = (ShareSocialInteractionElement.PrimaryIcon) C46463b.m146340d(C55096a0.f218056a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    shareImage = (ShareSocialInteractionElement.ShareImage) C46463b.m146338b(C46463b.m146339c(C55098b0.f218062a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shareLink = (ShareSocialInteractionElement.ShareLink) C46463b.m146340d(C55100c0.f218068a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (primaryIcon == null) {
                        C46471f.m146418a(reader, "primaryIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primaryText");
                        throw new KotlinNothingValueException();
                    }
                    if (shareLink == null) {
                        C46471f.m146418a(reader, "shareLink");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new ShareSocialInteractionElement(strFromJson, analytics, numFromJson, primaryIcon, strFromJson2, shareImage, shareLink, listFromJson);
                    }
                    C46471f.m146418a(reader, "shareMessage");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShareSocialInteractionElement value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C55125y.f218195a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("count");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getCount());
        writer.mo193593r0("primaryIcon");
        C46463b.m146340d(C55096a0.f218056a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrimaryIcon());
        writer.mo193593r0("primaryText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimaryText());
        writer.mo193593r0("shareImage");
        C46463b.m146338b(C46463b.m146339c(C55098b0.f218062a, true)).toJson(writer, customScalarAdapters, value.getShareImage());
        writer.mo193593r0("shareLink");
        C46463b.m146340d(C55100c0.f218068a, false, 1, null).toJson(writer, customScalarAdapters, value.getShareLink());
        writer.mo193593r0("shareMessage");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m171513h());
    }
}
