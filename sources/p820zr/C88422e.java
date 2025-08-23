package p820zr;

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
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidSeatMapDetailsLoadedQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzr/e;", "Lma/a;", "Lyr/b$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lyr/b$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lyr/b$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zr.e */
/* loaded from: classes14.dex */
public final class C88422e implements InterfaceC46460a<AndroidSeatMapDetailsLoadedQuery.Content> {

    /* renamed from: a */
    @NotNull
    public static final C88422e f366031a = new C88422e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "travelerInfo", "journeySelectionDropDown", "legendButton", "journeySeatMapCabinSections");

    /* renamed from: c */
    public static final int f366033c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidSeatMapDetailsLoadedQuery.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AndroidSeatMapDetailsLoadedQuery.TravelerInfo travelerInfo = null;
        AndroidSeatMapDetailsLoadedQuery.JourneySelectionDropDown journeySelectionDropDown = null;
        AndroidSeatMapDetailsLoadedQuery.LegendButton legendButton = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                travelerInfo = (AndroidSeatMapDetailsLoadedQuery.TravelerInfo) C46463b.m146338b(C46463b.m146339c(C88450z.f366113a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                journeySelectionDropDown = (AndroidSeatMapDetailsLoadedQuery.JourneySelectionDropDown) C46463b.m146339c(C88437m.f366074a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                legendButton = (AndroidSeatMapDetailsLoadedQuery.LegendButton) C46463b.m146339c(C88438n.f366077a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C88436l.f366071a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (journeySelectionDropDown == null) {
            C46471f.m146418a(reader, "journeySelectionDropDown");
            throw new KotlinNothingValueException();
        }
        if (legendButton == null) {
            C46471f.m146418a(reader, "legendButton");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AndroidSeatMapDetailsLoadedQuery.Content(strFromJson, travelerInfo, journeySelectionDropDown, legendButton, listFromJson);
        }
        C46471f.m146418a(reader, "journeySeatMapCabinSections");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidSeatMapDetailsLoadedQuery.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("travelerInfo");
        C46463b.m146338b(C46463b.m146339c(C88450z.f366113a, true)).toJson(writer, customScalarAdapters, value.getTravelerInfo());
        writer.mo193593r0("journeySelectionDropDown");
        C46463b.m146339c(C88437m.f366074a, true).toJson(writer, customScalarAdapters, value.getJourneySelectionDropDown());
        writer.mo193593r0("legendButton");
        C46463b.m146339c(C88438n.f366077a, true).toJson(writer, customScalarAdapters, value.getLegendButton());
        writer.mo193593r0("journeySeatMapCabinSections");
        C46463b.m146337a(C46463b.m146339c(C88436l.f366071a, true)).toJson(writer, customScalarAdapters, value.m269983a());
    }
}
