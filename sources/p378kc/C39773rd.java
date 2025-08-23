package p378kc;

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
import p378kc.AffiliatesHighlightedReviews;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesHighlightedReviewsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/rd;", "Lma/a;", "Lkc/qd;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/qd;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/qd;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.rd */
/* loaded from: classes12.dex */
public final class C39773rd implements InterfaceC46460a<AffiliatesHighlightedReviews> {

    /* renamed from: a */
    @NotNull
    public static final C39773rd f154497a = new C39773rd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "criticalReview", "infoButton", "infoDialog", "positiveReview", "title");

    /* renamed from: c */
    public static final int f154499c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesHighlightedReviews fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesHighlightedReviews.CriticalReview criticalReview = null;
        AffiliatesHighlightedReviews.InfoButton infoButton = null;
        AffiliatesHighlightedReviews.InfoDialog infoDialog = null;
        AffiliatesHighlightedReviews.PositiveReview positiveReview = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                criticalReview = (AffiliatesHighlightedReviews.CriticalReview) C46463b.m146338b(C46463b.m146339c(C39810sd.f154657a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                infoButton = (AffiliatesHighlightedReviews.InfoButton) C46463b.m146339c(C39847td.f154817a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                infoDialog = (AffiliatesHighlightedReviews.InfoDialog) C46463b.m146339c(C39884ud.f154956a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                positiveReview = (AffiliatesHighlightedReviews.PositiveReview) C46463b.m146338b(C46463b.m146339c(C39921vd.f155090a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (infoButton == null) {
            C46471f.m146418a(reader, "infoButton");
            throw new KotlinNothingValueException();
        }
        if (infoDialog == null) {
            C46471f.m146418a(reader, "infoDialog");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new AffiliatesHighlightedReviews(strFromJson, criticalReview, infoButton, infoDialog, positiveReview, strFromJson2);
        }
        C46471f.m146418a(reader, "title");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesHighlightedReviews value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("criticalReview");
        C46463b.m146338b(C46463b.m146339c(C39810sd.f154657a, true)).toJson(writer, customScalarAdapters, value.getCriticalReview());
        writer.mo193593r0("infoButton");
        C46463b.m146339c(C39847td.f154817a, true).toJson(writer, customScalarAdapters, value.getInfoButton());
        writer.mo193593r0("infoDialog");
        C46463b.m146339c(C39884ud.f154956a, true).toJson(writer, customScalarAdapters, value.getInfoDialog());
        writer.mo193593r0("positiveReview");
        C46463b.m146338b(C46463b.m146339c(C39921vd.f155090a, true)).toJson(writer, customScalarAdapters, value.getPositiveReview());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
