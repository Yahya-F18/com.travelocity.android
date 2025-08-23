package q40;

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
import p40.TripsAttachSavingsSheetQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsAttachSavingsSheetQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lq40/j;", "Lma/a;", "Lp40/b$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lp40/b$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lp40/b$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q40.j */
/* loaded from: classes16.dex */
public final class C61930j implements InterfaceC46460a<TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet> {

    /* renamed from: a */
    @NotNull
    public static final C61930j f246230a = new C61930j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "content", "sheetContent", "sheet", "impressionAnalytics");

    /* renamed from: c */
    public static final int f246232c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsAttachSavingsSheetQuery.Content content = null;
        TripsAttachSavingsSheetQuery.SheetContent sheetContent = null;
        TripsAttachSavingsSheetQuery.Sheet sheet = null;
        TripsAttachSavingsSheetQuery.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                content = (TripsAttachSavingsSheetQuery.Content) C46463b.m146339c(C61927g.f246221a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                sheetContent = (TripsAttachSavingsSheetQuery.SheetContent) C46463b.m146339c(C61932l.f246236a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                sheet = (TripsAttachSavingsSheetQuery.Sheet) C46463b.m146339c(C61931k.f246233a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                impressionAnalytics = (TripsAttachSavingsSheetQuery.ImpressionAnalytics) C46463b.m146339c(C61929i.f246227a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (sheetContent == null) {
            C46471f.m146418a(reader, "sheetContent");
            throw new KotlinNothingValueException();
        }
        if (sheet == null) {
            C46471f.m146418a(reader, "sheet");
            throw new KotlinNothingValueException();
        }
        if (impressionAnalytics != null) {
            return new TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet(strFromJson, content, sheetContent, sheet, impressionAnalytics);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("content");
        C46463b.m146339c(C61927g.f246221a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("sheetContent");
        C46463b.m146339c(C61932l.f246236a, true).toJson(writer, customScalarAdapters, value.getSheetContent());
        writer.mo193593r0("sheet");
        C46463b.m146339c(C61931k.f246233a, true).toJson(writer, customScalarAdapters, value.getSheet());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C61929i.f246227a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
