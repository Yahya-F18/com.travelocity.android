package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import p237fc.AffiliatesTravelerCollectionItemFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelerCollectionItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/d3;", "Lma/a;", "Lfc/r2$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/r2$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/r2$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.d3 */
/* loaded from: classes12.dex */
public final class C26757d3 implements InterfaceC46460a<AffiliatesTravelerCollectionItemFragment.DescriptionContent> {

    /* renamed from: a */
    @NotNull
    public static final C26757d3 f97957a = new C26757d3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collapseAction", "expandAction", TextNodeElement.JSON_PROPERTY_TEXT, "textControl");

    /* renamed from: c */
    public static final int f97959c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelerCollectionItemFragment.DescriptionContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesTravelerCollectionItemFragment.CollapseAction collapseAction = null;
        AffiliatesTravelerCollectionItemFragment.ExpandAction expandAction = null;
        String strFromJson = null;
        AffiliatesTravelerCollectionItemFragment.TextControl textControl = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                collapseAction = (AffiliatesTravelerCollectionItemFragment.CollapseAction) C46463b.m146339c(C26739b3.f97788a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                expandAction = (AffiliatesTravelerCollectionItemFragment.ExpandAction) C46463b.m146339c(C26775f3.f98011a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                textControl = (AffiliatesTravelerCollectionItemFragment.TextControl) C46463b.m146339c(C26811j3.f98126a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (collapseAction == null) {
            C46471f.m146418a(reader, "collapseAction");
            throw new KotlinNothingValueException();
        }
        if (expandAction == null) {
            C46471f.m146418a(reader, "expandAction");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (textControl != null) {
            return new AffiliatesTravelerCollectionItemFragment.DescriptionContent(collapseAction, expandAction, strFromJson, textControl);
        }
        C46471f.m146418a(reader, "textControl");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelerCollectionItemFragment.DescriptionContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collapseAction");
        C46463b.m146339c(C26739b3.f97788a, true).toJson(writer, customScalarAdapters, value.getCollapseAction());
        writer.mo193593r0("expandAction");
        C46463b.m146339c(C26775f3.f98011a, true).toJson(writer, customScalarAdapters, value.getExpandAction());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("textControl");
        C46463b.m146339c(C26811j3.f98126a, true).toJson(writer, customScalarAdapters, value.getTextControl());
    }
}
