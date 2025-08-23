package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.OneKeyUniversalOnboardingBrandAssetCollection;

/* compiled from: OneKeyUniversalOnboardingBrandAssetCollectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/d60;", "Lma/a;", "Lre/w50;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/w50;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/w50;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class d60 implements InterfaceC46460a<OneKeyUniversalOnboardingBrandAssetCollection> {

    /* renamed from: a */
    @NotNull
    public static final d60 f256265a = new d60();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("alternateTitleImage", "titleImage", "brandLogos");

    /* renamed from: c */
    public static final int f256267c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OneKeyUniversalOnboardingBrandAssetCollection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OneKeyUniversalOnboardingBrandAssetCollection.AlternateTitleImage alternateTitleImage = null;
        OneKeyUniversalOnboardingBrandAssetCollection.TitleImage titleImage = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                alternateTitleImage = (OneKeyUniversalOnboardingBrandAssetCollection.AlternateTitleImage) C46463b.m146339c(b60.f255793a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                titleImage = (OneKeyUniversalOnboardingBrandAssetCollection.TitleImage) C46463b.m146339c(e60.f256521a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(c60.f256053a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (alternateTitleImage == null) {
            C46471f.m146418a(reader, "alternateTitleImage");
            throw new KotlinNothingValueException();
        }
        if (titleImage == null) {
            C46471f.m146418a(reader, "titleImage");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new OneKeyUniversalOnboardingBrandAssetCollection(alternateTitleImage, titleImage, listFromJson);
        }
        C46471f.m146418a(reader, "brandLogos");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OneKeyUniversalOnboardingBrandAssetCollection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("alternateTitleImage");
        C46463b.m146339c(b60.f255793a, true).toJson(writer, customScalarAdapters, value.getAlternateTitleImage());
        writer.mo193593r0("titleImage");
        C46463b.m146339c(e60.f256521a, true).toJson(writer, customScalarAdapters, value.getTitleImage());
        writer.mo193593r0("brandLogos");
        C46463b.m146337a(C46463b.m146339c(c60.f256053a, true)).toJson(writer, customScalarAdapters, value.m203566b());
    }
}
