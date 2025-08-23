package pd0;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoExperienceCarousalQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/a;", "Lma/a;", "Lod0/a$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.a */
/* loaded from: classes17.dex */
public final class C59884a implements InterfaceC46460a<VideoExperienceCarousalQuery.AffiliateProfile> {

    /* renamed from: a */
    @NotNull
    public static final C59884a f238098a = new C59884a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("interactionAnalytics", "avatar", "shopName", "shopUrl", "avatarAccessibility", "legalDisclaimer", "legalDisclaimerAccessibility", "clickAnalytics");

    /* renamed from: c */
    public static final int f238100c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.AffiliateProfile fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VideoExperienceCarousalQuery.InteractionAnalytics interactionAnalytics = null;
        VideoExperienceCarousalQuery.Avatar avatar = null;
        String strFromJson = null;
        String str = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        VideoExperienceCarousalQuery.ClickAnalytics clickAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    interactionAnalytics = (VideoExperienceCarousalQuery.InteractionAnalytics) C46463b.m146338b(C46463b.m146339c(C59889c0.f238113a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    avatar = (VideoExperienceCarousalQuery.Avatar) C46463b.m146340d(C59888c.f238110a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    clickAnalytics = (VideoExperienceCarousalQuery.ClickAnalytics) C46463b.m146340d(C59904k.f238158a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (avatar == null) {
                        C46471f.m146418a(reader, "avatar");
                        throw new KotlinNothingValueException();
                    }
                    if (clickAnalytics != null) {
                        return new VideoExperienceCarousalQuery.AffiliateProfile(interactionAnalytics, avatar, strFromJson, str, strFromJson2, strFromJson3, strFromJson4, clickAnalytics);
                    }
                    C46471f.m146418a(reader, "clickAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.AffiliateProfile value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("interactionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C59889c0.f238113a, true)).toJson(writer, customScalarAdapters, value.getInteractionAnalytics());
        writer.mo193593r0("avatar");
        C46463b.m146340d(C59888c.f238110a, false, 1, null).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0("shopName");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getShopName());
        writer.mo193593r0("shopUrl");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getShopUrl());
        writer.mo193593r0("avatarAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getAvatarAccessibility());
        writer.mo193593r0("legalDisclaimer");
        c46496r0.toJson(writer, customScalarAdapters, value.getLegalDisclaimer());
        writer.mo193593r0("legalDisclaimerAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getLegalDisclaimerAccessibility());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146340d(C59904k.f238158a, false, 1, null).toJson(writer, customScalarAdapters, value.getClickAnalytics());
    }
}
