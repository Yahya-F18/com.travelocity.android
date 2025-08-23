package p214em;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.cf3;
import nd0.C54266hs;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContentSheetTabsContent;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingProductContentSheetTabsContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lem/t2;", "Lma/a;", "Lem/r2$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lem/r2$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lem/r2$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.t2 */
/* loaded from: classes14.dex */
public final class C25138t2 implements InterfaceC46460a<ShoppingProductContentSheetTabsContent.OnShoppingTabs> {

    /* renamed from: a */
    @NotNull
    public static final C25138t2 f90409a = new C25138t2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navType", "selectedTabId", "tabs");

    /* renamed from: c */
    public static final int f90411c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingProductContentSheetTabsContent.OnShoppingTabs fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        cf3 cf3Var = null;
        String strFromJson = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                cf3Var = (cf3) C46463b.m146338b(C54266hs.f216660a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    return new ShoppingProductContentSheetTabsContent.OnShoppingTabs(cf3Var, strFromJson, list);
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25146v2.f90437a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingProductContentSheetTabsContent.OnShoppingTabs value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navType");
        C46463b.m146338b(C54266hs.f216660a).toJson(writer, customScalarAdapters, value.getNavType());
        writer.mo193593r0("selectedTabId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSelectedTabId());
        writer.mo193593r0("tabs");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25146v2.f90437a, true))).toJson(writer, customScalarAdapters, value.m74684c());
    }
}
