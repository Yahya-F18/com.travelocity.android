package p734xb;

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
import p699wb.ShoppingCompareTableQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingCompareTableQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/tg;", "Lma/a;", "Lwb/g1$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/g1$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/g1$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.tg */
/* loaded from: classes12.dex */
public final class C82309tg implements InterfaceC46460a<ShoppingCompareTableQuery.CompareSection> {

    /* renamed from: a */
    @NotNull
    public static final C82309tg f339858a = new C82309tg();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("content", "error", "impressionAnalytics", "shoppingJoinListContainer", "containers", "__typename");

    /* renamed from: c */
    public static final int f339860c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingCompareTableQuery.CompareSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingCompareTableQuery.Content content = null;
        ShoppingCompareTableQuery.Error error = null;
        ShoppingCompareTableQuery.ImpressionAnalytics impressionAnalytics = null;
        ShoppingCompareTableQuery.ShoppingJoinListContainer shoppingJoinListContainer = null;
        List list = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                content = (ShoppingCompareTableQuery.Content) C46463b.m146338b(C46463b.m146339c(C82366wg.f340023a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                error = (ShoppingCompareTableQuery.Error) C46463b.m146338b(C46463b.m146339c(C82404yg.f340123a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impressionAnalytics = (ShoppingCompareTableQuery.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C82423zg.f340178a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                shoppingJoinListContainer = (ShoppingCompareTableQuery.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146340d(C82032fh.f339111a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82328ug.f339911a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new ShoppingCompareTableQuery.CompareSection(content, error, impressionAnalytics, shoppingJoinListContainer, list, strFromJson);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingCompareTableQuery.CompareSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C82366wg.f340023a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("error");
        C46463b.m146338b(C46463b.m146339c(C82404yg.f340123a, true)).toJson(writer, customScalarAdapters, value.getError());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C82423zg.f340178a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146340d(C82032fh.f339111a, false, 1, null)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("containers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82328ug.f339911a, true))).toJson(writer, customScalarAdapters, value.m248421a());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
