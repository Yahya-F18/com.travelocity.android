package gn;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import org.jetbrains.annotations.NotNull;
import p244fn.DestinationGuideHeadingQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationGuideHeadingQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgn/d;", "Lma/a;", "Lfn/a$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfn/a$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfn/a$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gn.d */
/* loaded from: classes14.dex */
public final class C30393d implements InterfaceC46460a<DestinationGuideHeadingQuery.DestinationHeading> {

    /* renamed from: a */
    @NotNull
    public static final C30393d f113682a = new C30393d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("button", "title", "description", NotificationMessage.NOTIF_KEY_SUB_TITLE, "destinationBadges", "expandoPeek", "gallery", "impression");

    /* renamed from: c */
    public static final int f113684c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationGuideHeadingQuery.DestinationHeading fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationGuideHeadingQuery.Button button = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        DestinationGuideHeadingQuery.DestinationBadges destinationBadges = null;
        DestinationGuideHeadingQuery.ExpandoPeek expandoPeek = null;
        DestinationGuideHeadingQuery.Gallery gallery = null;
        DestinationGuideHeadingQuery.Impression impression = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    button = (DestinationGuideHeadingQuery.Button) C46463b.m146338b(C46463b.m146339c(C30390a.f113673a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    destinationBadges = (DestinationGuideHeadingQuery.DestinationBadges) C46463b.m146339c(C30392c.f113679a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    expandoPeek = (DestinationGuideHeadingQuery.ExpandoPeek) C46463b.m146338b(C46463b.m146339c(C30394e.f113685a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    gallery = (DestinationGuideHeadingQuery.Gallery) C46463b.m146339c(C30395f.f113688a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    impression = (DestinationGuideHeadingQuery.Impression) C46463b.m146339c(C30396g.f113691a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (destinationBadges == null) {
                        C46471f.m146418a(reader, "destinationBadges");
                        throw new KotlinNothingValueException();
                    }
                    if (gallery == null) {
                        C46471f.m146418a(reader, "gallery");
                        throw new KotlinNothingValueException();
                    }
                    if (impression != null) {
                        return new DestinationGuideHeadingQuery.DestinationHeading(button, strFromJson, strFromJson2, strFromJson3, destinationBadges, expandoPeek, gallery, impression);
                    }
                    C46471f.m146418a(reader, "impression");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationGuideHeadingQuery.DestinationHeading value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C30390a.f113673a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        c46496r0.toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("destinationBadges");
        C46463b.m146339c(C30392c.f113679a, true).toJson(writer, customScalarAdapters, value.getDestinationBadges());
        writer.mo193593r0("expandoPeek");
        C46463b.m146338b(C46463b.m146339c(C30394e.f113685a, true)).toJson(writer, customScalarAdapters, value.getExpandoPeek());
        writer.mo193593r0("gallery");
        C46463b.m146339c(C30395f.f113688a, true).toJson(writer, customScalarAdapters, value.getGallery());
        writer.mo193593r0("impression");
        C46463b.m146339c(C30396g.f113691a, true).toJson(writer, customScalarAdapters, value.getImpression());
    }
}
