package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.sf2;
import nd0.C54812wl;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.RafLandingFragment;

/* compiled from: RafLandingFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/wb0;", "Lma/a;", "Lre/nb0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/nb0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/nb0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class wb0 implements InterfaceC46460a<RafLandingFragment> {

    /* renamed from: a */
    @NotNull
    public static final wb0 f260803a = new wb0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "title", "body", "subBody", "backgroundImage", "logo", OTUXParamsKeys.OT_UX_LINKS, "revealActions", "legalText");

    /* renamed from: c */
    public static final int f260805c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RafLandingFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        sf2 sf2VarFromJson = null;
        RafLandingFragment.Title title = null;
        List list = null;
        List list2 = null;
        RafLandingFragment.BackgroundImage backgroundImage = null;
        RafLandingFragment.Logo logo = null;
        List list3 = null;
        List list4 = null;
        RafLandingFragment.LegalText legalText = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    sf2VarFromJson = C54812wl.f217212a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    title = (RafLandingFragment.Title) C46463b.m146338b(C46463b.m146339c(ac0.f255615a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(rb0.f259638a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(yb0.f261208a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    backgroundImage = (RafLandingFragment.BackgroundImage) C46463b.m146338b(C46463b.m146340d(pb0.f259183a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    logo = (RafLandingFragment.Logo) C46463b.m146338b(C46463b.m146340d(ub0.f260334a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(tb0.f260084a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(xb0.f261023a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    legalText = (RafLandingFragment.LegalText) C46463b.m146338b(C46463b.m146339c(sb0.f259828a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (sf2VarFromJson != null) {
                        return new RafLandingFragment(sf2VarFromJson, title, list, list2, backgroundImage, logo, list3, list4, legalText);
                    }
                    C46471f.m146418a(reader, "type");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull RafLandingFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54812wl.f217212a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(ac0.f255615a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(rb0.f259638a, true))).toJson(writer, customScalarAdapters, value.m201843b());
        writer.mo193593r0("subBody");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(yb0.f261208a, true))).toJson(writer, customScalarAdapters, value.m201848g());
        writer.mo193593r0("backgroundImage");
        C46463b.m146338b(C46463b.m146340d(pb0.f259183a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBackgroundImage());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146340d(ub0.f260334a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(tb0.f260084a, false, 1, null))).toJson(writer, customScalarAdapters, value.m201845d());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(xb0.f261023a, true))).toJson(writer, customScalarAdapters, value.m201847f());
        writer.mo193593r0("legalText");
        C46463b.m146338b(C46463b.m146339c(sb0.f259828a, true)).toJson(writer, customScalarAdapters, value.getLegalText());
    }
}
