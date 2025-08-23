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
import p709wm.DestinationCategoryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationCategoryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/t;", "Lma/a;", "Lwm/d$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/d$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/d$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.t */
/* loaded from: classes14.dex */
public final class C83349t implements InterfaceC46460a<DestinationCategoryQuery.DestinationCategory> {

    /* renamed from: a */
    @NotNull
    public static final C83349t f343765a = new C83349t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "cards", "impression", "interaction", "backgroundImage");

    /* renamed from: c */
    public static final int f343767c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationCategoryQuery.DestinationCategory fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationCategoryQuery.Heading heading = null;
        List listFromJson = null;
        DestinationCategoryQuery.Impression impression = null;
        DestinationCategoryQuery.Interaction interaction = null;
        DestinationCategoryQuery.BackgroundImage backgroundImage = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (DestinationCategoryQuery.Heading) C46463b.m146339c(C83355u.f343781a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C83337r.f343737a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impression = (DestinationCategoryQuery.Impression) C46463b.m146339c(C83361v.f343797a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                interaction = (DestinationCategoryQuery.Interaction) C46463b.m146339c(C83367w.f343813a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                backgroundImage = (DestinationCategoryQuery.BackgroundImage) C46463b.m146338b(C46463b.m146339c(C83331q.f343720a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "cards");
            throw new KotlinNothingValueException();
        }
        if (impression == null) {
            C46471f.m146418a(reader, "impression");
            throw new KotlinNothingValueException();
        }
        if (interaction != null) {
            return new DestinationCategoryQuery.DestinationCategory(heading, listFromJson, impression, interaction, backgroundImage);
        }
        C46471f.m146418a(reader, "interaction");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationCategoryQuery.DestinationCategory value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C83355u.f343781a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("cards");
        C46463b.m146337a(C46463b.m146339c(C83337r.f343737a, true)).toJson(writer, customScalarAdapters, value.m252472b());
        writer.mo193593r0("impression");
        C46463b.m146339c(C83361v.f343797a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("interaction");
        C46463b.m146339c(C83367w.f343813a, true).toJson(writer, customScalarAdapters, value.getInteraction());
        writer.mo193593r0("backgroundImage");
        C46463b.m146338b(C46463b.m146339c(C83331q.f343720a, true)).toJson(writer, customScalarAdapters, value.getBackgroundImage());
    }
}
