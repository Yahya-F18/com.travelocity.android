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
import p378kc.AffiliateCollectionResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliateCollectionResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/y;", "Lma/a;", "Lkc/x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.y */
/* loaded from: classes12.dex */
public final class C40018y implements InterfaceC46460a<AffiliateCollectionResponse> {

    /* renamed from: a */
    @NotNull
    public static final C40018y f155613a = new C40018y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "list", "dismissButton", "createCollectionButton", "createCollectionForm", "impressionAnalytics");

    /* renamed from: c */
    public static final int f155615c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliateCollectionResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        AffiliateCollectionResponse.DismissButton dismissButton = null;
        AffiliateCollectionResponse.CreateCollectionButton createCollectionButton = null;
        AffiliateCollectionResponse.CreateCollectionForm createCollectionForm = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C39281e0.f152359a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                dismissButton = (AffiliateCollectionResponse.DismissButton) C46463b.m146339c(C39208c0.f152041a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                createCollectionButton = (AffiliateCollectionResponse.CreateCollectionButton) C46463b.m146339c(C39135a0.f151761a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                createCollectionForm = (AffiliateCollectionResponse.CreateCollectionForm) C46463b.m146339c(C39172b0.f151895a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C39245d0.f152192a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "list");
            throw new KotlinNothingValueException();
        }
        if (dismissButton == null) {
            C46471f.m146418a(reader, "dismissButton");
            throw new KotlinNothingValueException();
        }
        if (createCollectionButton == null) {
            C46471f.m146418a(reader, "createCollectionButton");
            throw new KotlinNothingValueException();
        }
        if (createCollectionForm == null) {
            C46471f.m146418a(reader, "createCollectionForm");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new AffiliateCollectionResponse(strFromJson, listFromJson, dismissButton, createCollectionButton, createCollectionForm, listFromJson2);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliateCollectionResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("list");
        C46463b.m146337a(C46463b.m146340d(C39281e0.f152359a, false, 1, null)).toJson(writer, customScalarAdapters, value.m119904e());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C39208c0.f152041a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("createCollectionButton");
        C46463b.m146339c(C39135a0.f151761a, true).toJson(writer, customScalarAdapters, value.getCreateCollectionButton());
        writer.mo193593r0("createCollectionForm");
        C46463b.m146339c(C39172b0.f151895a, true).toJson(writer, customScalarAdapters, value.getCreateCollectionForm());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39245d0.f152192a, true)).toJson(writer, customScalarAdapters, value.m119903d());
    }
}
