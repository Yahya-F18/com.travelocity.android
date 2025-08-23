package sr;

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
import p584rr.FlightListingsLoadedQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightListingsLoadedQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsr/h;", "Lma/a;", "Lrr/a$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrr/a$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrr/a$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sr.h */
/* loaded from: classes14.dex */
public final class C69606h implements InterfaceC46460a<FlightListingsLoadedQuery.PageTitle> {

    /* renamed from: a */
    @NotNull
    public static final C69606h f278996a = new C69606h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "disclaimerSubTitle", "date");

    /* renamed from: c */
    public static final int f278998c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightListingsLoadedQuery.PageTitle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightListingsLoadedQuery.Title title = null;
        FlightListingsLoadedQuery.DisclaimerSubTitle disclaimerSubTitle = null;
        FlightListingsLoadedQuery.Date date = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                title = (FlightListingsLoadedQuery.Title) C46463b.m146340d(C69607i.f278999a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                disclaimerSubTitle = (FlightListingsLoadedQuery.DisclaimerSubTitle) C46463b.m146338b(C46463b.m146340d(C69602d.f278984a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                date = (FlightListingsLoadedQuery.Date) C46463b.m146338b(C46463b.m146340d(C69600b.f278978a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (title != null) {
            return new FlightListingsLoadedQuery.PageTitle(title, disclaimerSubTitle, date);
        }
        C46471f.m146418a(reader, "title");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightListingsLoadedQuery.PageTitle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.m146340d(C69607i.f278999a, false, 1, null).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("disclaimerSubTitle");
        C46463b.m146338b(C46463b.m146340d(C69602d.f278984a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDisclaimerSubTitle());
        writer.mo193593r0("date");
        C46463b.m146338b(C46463b.m146340d(C69600b.f278978a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDate());
    }
}
