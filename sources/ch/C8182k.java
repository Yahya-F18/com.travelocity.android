package ch;

import bh.LegalImportantInfoQuery;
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

/* compiled from: LegalImportantInfoQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lch/k;", "Lma/a;", "Lbh/b$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbh/b$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbh/b$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ch.k */
/* loaded from: classes13.dex */
public final class C8182k implements InterfaceC46460a<LegalImportantInfoQuery.ImportantInfoCollapsibleSection> {

    /* renamed from: a */
    @NotNull
    public static final C8182k f41986a = new C8182k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("content", "graphics", "expandoListItems", "heading", "leadingIcon", "lineItems");

    /* renamed from: c */
    public static final int f41988c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LegalImportantInfoQuery.ImportantInfoCollapsibleSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LegalImportantInfoQuery.Content content = null;
        LegalImportantInfoQuery.Graphics graphics = null;
        List listFromJson = null;
        String strFromJson = null;
        LegalImportantInfoQuery.LeadingIcon leadingIcon = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                content = (LegalImportantInfoQuery.Content) C46463b.m146338b(C46463b.m146339c(C8177f.f41971a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                graphics = (LegalImportantInfoQuery.Graphics) C46463b.m146338b(C46463b.m146339c(C8180i.f41980a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C8179h.f41977a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                leadingIcon = (LegalImportantInfoQuery.LeadingIcon) C46463b.m146338b(C46463b.m146339c(C8184m.f41992a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C8185n.f41995a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "expandoListItems");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new LegalImportantInfoQuery.ImportantInfoCollapsibleSection(content, graphics, listFromJson, strFromJson, leadingIcon, listFromJson2);
        }
        C46471f.m146418a(reader, "lineItems");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LegalImportantInfoQuery.ImportantInfoCollapsibleSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C8177f.f41971a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("graphics");
        C46463b.m146338b(C46463b.m146339c(C8180i.f41980a, true)).toJson(writer, customScalarAdapters, value.getGraphics());
        writer.mo193593r0("expandoListItems");
        C46463b.m146337a(C46463b.m146339c(C8179h.f41977a, true)).toJson(writer, customScalarAdapters, value.m28402b());
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("leadingIcon");
        C46463b.m146338b(C46463b.m146339c(C8184m.f41992a, true)).toJson(writer, customScalarAdapters, value.getLeadingIcon());
        writer.mo193593r0("lineItems");
        C46463b.m146337a(C46463b.m146339c(C8185n.f41995a, true)).toJson(writer, customScalarAdapters, value.m28406f());
    }
}
