package p588ry;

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
import p556qy.BottomBarQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BottomBarQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lry/q;", "Lma/a;", "Lqy/c$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqy/c$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqy/c$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.q */
/* loaded from: classes15.dex */
public final class C66813q implements InterfaceC46460a<BottomBarQuery.PropertyOffers> {

    /* renamed from: a */
    @NotNull
    public static final C66813q f267605a = new C66813q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "stickyBar", "singleUnitOffer", "categorizedListings", "units", "tnlFields", "clickstreamEvents");

    /* renamed from: c */
    public static final int f267607c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BottomBarQuery.PropertyOffers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        BottomBarQuery.StickyBar stickyBar = null;
        BottomBarQuery.SingleUnitOffer singleUnitOffer = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    stickyBar = (BottomBarQuery.StickyBar) C46463b.m146338b(C46463b.m146340d(C66834v.f267660a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    singleUnitOffer = (BottomBarQuery.SingleUnitOffer) C46463b.m146338b(C46463b.m146340d(C66830u.f267650a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66783k.f267523a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66846y.f267690a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66842x.f267680a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new BottomBarQuery.PropertyOffers(strFromJson, stickyBar, singleUnitOffer, list, list2, list3, listFromJson);
                    }
                    C46471f.m146418a(reader, "clickstreamEvents");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BottomBarQuery.PropertyOffers value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("stickyBar");
        C46463b.m146338b(C46463b.m146340d(C66834v.f267660a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStickyBar());
        writer.mo193593r0("singleUnitOffer");
        C46463b.m146338b(C46463b.m146340d(C66830u.f267650a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSingleUnitOffer());
        writer.mo193593r0("categorizedListings");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66783k.f267523a, true))).toJson(writer, customScalarAdapters, value.m197136a());
        writer.mo193593r0("units");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66846y.f267690a, false, 1, null))).toJson(writer, customScalarAdapters, value.m197142g());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66842x.f267680a, true))).toJson(writer, customScalarAdapters, value.m197141f());
        writer.mo193593r0("clickstreamEvents");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m197137b());
    }
}
