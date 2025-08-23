package p189du;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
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
import p189du.CollectionMediaOfferTile;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CollectionMediaOfferTileImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldu/n;", "Lma/a;", "Ldu/k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldu/k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldu/k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.n */
/* loaded from: classes14.dex */
public final class C23208n implements InterfaceC46460a<CollectionMediaOfferTile> {

    /* renamed from: a */
    @NotNull
    public static final C23208n f80923a = new C23208n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("media", "content", "details", AppsFlyerConstants.PRICE, "cardLink", "action");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionMediaOfferTile fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CollectionMediaOfferTile.Media media = null;
        CollectionMediaOfferTile.Content content = null;
        CollectionMediaOfferTile.Details details = null;
        CollectionMediaOfferTile.Price price = null;
        CollectionMediaOfferTile.CardLink cardLink = null;
        CollectionMediaOfferTile.Action action = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                media = (CollectionMediaOfferTile.Media) C46463b.m146339c(C23217q.f80941a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                content = (CollectionMediaOfferTile.Content) C46463b.m146340d(C23211o.f80929a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                details = (CollectionMediaOfferTile.Details) C46463b.m146338b(C46463b.m146339c(C23214p.f80935a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                price = (CollectionMediaOfferTile.Price) C46463b.m146339c(C23220r.f80954a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                cardLink = (CollectionMediaOfferTile.CardLink) C46463b.m146339c(C23205m.f80917a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                action = (CollectionMediaOfferTile.Action) C46463b.m146338b(C46463b.m146339c(C23202l.f80895a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (media == null) {
            C46471f.m146418a(reader, "media");
            throw new KotlinNothingValueException();
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (price == null) {
            C46471f.m146418a(reader, AppsFlyerConstants.PRICE);
            throw new KotlinNothingValueException();
        }
        if (cardLink != null) {
            return new CollectionMediaOfferTile(media, content, details, price, cardLink, action);
        }
        C46471f.m146418a(reader, "cardLink");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionMediaOfferTile value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("media");
        C46463b.m146339c(C23217q.f80941a, true).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("content");
        C46463b.m146340d(C23211o.f80929a, false, 1, null).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("details");
        C46463b.m146338b(C46463b.m146339c(C23214p.f80935a, true)).toJson(writer, customScalarAdapters, value.getDetails());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146339c(C23220r.f80954a, true).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("cardLink");
        C46463b.m146339c(C23205m.f80917a, true).toJson(writer, customScalarAdapters, value.getCardLink());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C23202l.f80895a, true)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
