package p785yq;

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
import md0.r92;
import nd0.C54478nk;
import org.jetbrains.annotations.NotNull;
import p749xq.PackagesStaticCrossSellQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackagesStaticCrossSellQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lyq/h;", "Lma/a;", "Lxq/b$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxq/b$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxq/b$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq.h */
/* loaded from: classes14.dex */
public final class C85895h implements InterfaceC46460a<PackagesStaticCrossSellQuery.CrossSell1> {

    /* renamed from: a */
    @NotNull
    public static final C85895h f354217a = new C85895h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("theme", "themeProvider", "border", "header", "messageItems", "graphic", "action", "actionBar");

    /* renamed from: c */
    public static final int f354219c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagesStaticCrossSellQuery.CrossSell1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        r92 r92Var = null;
        PackagesStaticCrossSellQuery.ThemeProvider themeProvider = null;
        Boolean boolFromJson = null;
        PackagesStaticCrossSellQuery.Header header = null;
        List listFromJson = null;
        PackagesStaticCrossSellQuery.Graphic graphic = null;
        PackagesStaticCrossSellQuery.Action action = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    r92Var = (r92) C46463b.m146338b(C54478nk.f216878a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    themeProvider = (PackagesStaticCrossSellQuery.ThemeProvider) C46463b.m146338b(C46463b.m146339c(C85904q.f354244a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    header = (PackagesStaticCrossSellQuery.Header) C46463b.m146339c(C85899l.f354229a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C85901n.f354235a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    graphic = (PackagesStaticCrossSellQuery.Graphic) C46463b.m146338b(C46463b.m146339c(C85898k.f354226a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    action = (PackagesStaticCrossSellQuery.Action) C46463b.m146339c(C85893f.f354211a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C85894g.f354214a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (header == null) {
                        C46471f.m146418a(reader, "header");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "messageItems");
                        throw new KotlinNothingValueException();
                    }
                    if (action != null) {
                        return new PackagesStaticCrossSellQuery.CrossSell1(r92Var, themeProvider, boolFromJson, header, listFromJson, graphic, action, list);
                    }
                    C46471f.m146418a(reader, "action");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagesStaticCrossSellQuery.CrossSell1 value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("theme");
        C46463b.m146338b(C54478nk.f216878a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("themeProvider");
        C46463b.m146338b(C46463b.m146339c(C85904q.f354244a, true)).toJson(writer, customScalarAdapters, value.getThemeProvider());
        writer.mo193593r0("border");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getBorder());
        writer.mo193593r0("header");
        C46463b.m146339c(C85899l.f354229a, true).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("messageItems");
        C46463b.m146337a(C46463b.m146339c(C85901n.f354235a, true)).toJson(writer, customScalarAdapters, value.m263472f());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C85898k.f354226a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("action");
        C46463b.m146339c(C85893f.f354211a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("actionBar");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C85894g.f354214a, true))).toJson(writer, customScalarAdapters, value.m263468b());
    }
}
