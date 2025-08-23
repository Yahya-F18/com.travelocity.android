package jo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import jo.GenericDismissibleDiscoveryDetailedContent;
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

/* compiled from: GenericDismissibleDiscoveryDetailedContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/ea;", "Lma/a;", "Ljo/ca;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/ca;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/ca;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.ea */
/* loaded from: classes14.dex */
public final class C37397ea implements InterfaceC46460a<GenericDismissibleDiscoveryDetailedContent> {

    /* renamed from: a */
    @NotNull
    public static final C37397ea f143628a = new C37397ea();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("button", "sheet", "sheetContent");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GenericDismissibleDiscoveryDetailedContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        GenericDismissibleDiscoveryDetailedContent.Button button = null;
        GenericDismissibleDiscoveryDetailedContent.Sheet sheet = null;
        GenericDismissibleDiscoveryDetailedContent.SheetContent sheetContent = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                button = (GenericDismissibleDiscoveryDetailedContent.Button) C46463b.m146339c(C37385da.f143572a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                sheet = (GenericDismissibleDiscoveryDetailedContent.Sheet) C46463b.m146339c(C37409fa.f143656a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                sheetContent = (GenericDismissibleDiscoveryDetailedContent.SheetContent) C46463b.m146339c(C37421ga.f143691a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (button == null) {
            C46471f.m146418a(reader, "button");
            throw new KotlinNothingValueException();
        }
        if (sheet == null) {
            C46471f.m146418a(reader, "sheet");
            throw new KotlinNothingValueException();
        }
        if (sheetContent != null) {
            return new GenericDismissibleDiscoveryDetailedContent(button, sheet, sheetContent);
        }
        C46471f.m146418a(reader, "sheetContent");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull GenericDismissibleDiscoveryDetailedContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("button");
        C46463b.m146339c(C37385da.f143572a, true).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("sheet");
        C46463b.m146339c(C37409fa.f143656a, true).toJson(writer, customScalarAdapters, value.getSheet());
        writer.mo193593r0("sheetContent");
        C46463b.m146339c(C37421ga.f143691a, true).toJson(writer, customScalarAdapters, value.getSheetContent());
    }
}
