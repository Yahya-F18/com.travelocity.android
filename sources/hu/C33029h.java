package hu;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gu.InsurtechPrimingCardQuery;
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
import md0.gu1;
import nd0.C54587qi;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechPrimingCardQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhu/h;", "Lma/a;", "Lgu/c$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgu/c$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgu/c$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hu.h */
/* loaded from: classes15.dex */
public final class C33029h implements InterfaceC46460a<InsurtechPrimingCardQuery.Card> {

    /* renamed from: a */
    @NotNull
    public static final C33029h f124521a = new C33029h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayAnalytics", "header", "description", "graphic", "viewType");

    /* renamed from: c */
    public static final int f124523c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechPrimingCardQuery.Card fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        InsurtechPrimingCardQuery.Header header = null;
        String strFromJson = null;
        InsurtechPrimingCardQuery.Graphic graphic = null;
        gu1 gu1VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C33031j.f124527a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                header = (InsurtechPrimingCardQuery.Header) C46463b.m146338b(C46463b.m146339c(C33033l.f124533a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                graphic = (InsurtechPrimingCardQuery.Graphic) C46463b.m146338b(C46463b.m146339c(C33032k.f124530a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                gu1VarFromJson = C54587qi.f216987a.fromJson(reader, customScalarAdapters);
            }
        }
        if (gu1VarFromJson != null) {
            return new InsurtechPrimingCardQuery.Card(list, header, strFromJson, graphic, gu1VarFromJson);
        }
        C46471f.m146418a(reader, "viewType");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechPrimingCardQuery.Card value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C33031j.f124527a, true))).toJson(writer, customScalarAdapters, value.m91591b());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C33033l.f124533a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("description");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C33032k.f124530a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("viewType");
        C54587qi.f216987a.toJson(writer, customScalarAdapters, value.getViewType());
    }
}
