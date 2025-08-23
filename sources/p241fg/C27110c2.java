package p241fg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.AndroidPackagesShoppingPathPrimersQuery;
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
import md0.jc3;
import nd0.C54046bs;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidPackagesShoppingPathPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfg/c2;", "Lma/a;", "Leg/b$i1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Leg/b$i1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Leg/b$i1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.c2 */
/* loaded from: classes13.dex */
public final class C27110c2 implements InterfaceC46460a<AndroidPackagesShoppingPathPrimersQuery.ShoppedProduct> {

    /* renamed from: a */
    @NotNull
    public static final C27110c2 f99405a = new C27110c2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("products", "shoppingPath");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidPackagesShoppingPathPrimersQuery.ShoppedProduct fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidPackagesShoppingPathPrimersQuery.Products products = null;
        jc3 jc3VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                products = (AndroidPackagesShoppingPathPrimersQuery.Products) C46463b.m146340d(C27199u1.f99577a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                jc3VarFromJson = C54046bs.f216434a.fromJson(reader, customScalarAdapters);
            }
        }
        if (products == null) {
            C46471f.m146418a(reader, "products");
            throw new KotlinNothingValueException();
        }
        if (jc3VarFromJson != null) {
            return new AndroidPackagesShoppingPathPrimersQuery.ShoppedProduct(products, jc3VarFromJson);
        }
        C46471f.m146418a(reader, "shoppingPath");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidPackagesShoppingPathPrimersQuery.ShoppedProduct value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("products");
        C46463b.m146340d(C27199u1.f99577a, false, 1, null).toJson(writer, customScalarAdapters, value.getProducts());
        writer.mo193593r0("shoppingPath");
        C54046bs.f216434a.toJson(writer, customScalarAdapters, value.getShoppingPath());
    }
}
