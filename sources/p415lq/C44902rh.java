package p415lq;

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
import md0.yu2;
import nd0.C54704to;
import org.jetbrains.annotations.NotNull;
import p415lq.PriceMatchPromiseToggleCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PriceMatchPromiseToggleCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/rh;", "Lma/a;", "Llq/nh;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/nh;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/nh;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.rh */
/* loaded from: classes14.dex */
public final class C44902rh implements InterfaceC46460a<PriceMatchPromiseToggleCard> {

    /* renamed from: a */
    @NotNull
    public static final C44902rh f180433a = new C44902rh();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("contentSection", "headingSection", "onDisplayAnalytics", "priceMatchPromiseState");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PriceMatchPromiseToggleCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PriceMatchPromiseToggleCard.ContentSection contentSection = null;
        PriceMatchPromiseToggleCard.HeadingSection headingSection = null;
        List listFromJson = null;
        yu2 yu2VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                contentSection = (PriceMatchPromiseToggleCard.ContentSection) C46463b.m146339c(C44845oh.f180167a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                headingSection = (PriceMatchPromiseToggleCard.HeadingSection) C46463b.m146339c(C44864ph.f180262a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C44883qh.f180342a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                yu2VarFromJson = C54704to.f217104a.fromJson(reader, customScalarAdapters);
            }
        }
        if (contentSection == null) {
            C46471f.m146418a(reader, "contentSection");
            throw new KotlinNothingValueException();
        }
        if (headingSection == null) {
            C46471f.m146418a(reader, "headingSection");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "onDisplayAnalytics");
            throw new KotlinNothingValueException();
        }
        if (yu2VarFromJson != null) {
            return new PriceMatchPromiseToggleCard(contentSection, headingSection, listFromJson, yu2VarFromJson);
        }
        C46471f.m146418a(reader, "priceMatchPromiseState");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PriceMatchPromiseToggleCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("contentSection");
        C46463b.m146339c(C44845oh.f180167a, true).toJson(writer, customScalarAdapters, value.getContentSection());
        writer.mo193593r0("headingSection");
        C46463b.m146339c(C44864ph.f180262a, true).toJson(writer, customScalarAdapters, value.getHeadingSection());
        writer.mo193593r0("onDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C44883qh.f180342a, true)).toJson(writer, customScalarAdapters, value.m141302c());
        writer.mo193593r0("priceMatchPromiseState");
        C54704to.f217104a.toJson(writer, customScalarAdapters, value.getPriceMatchPromiseState());
    }
}
