package mp;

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
import md0.g31;
import md0.j31;
import mp.FlightsBagSheetTypeFragment;
import nd0.C54508od;
import nd0.C54582qd;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBagSheetTypeFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/t1;", "Lma/a;", "Lmp/r1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/r1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/r1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.t1 */
/* loaded from: classes14.dex */
public final class C52834t1 implements InterfaceC46460a<FlightsBagSheetTypeFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52834t1 f211626a = new C52834t1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "title", "initialState", "sheet", "content");

    /* renamed from: c */
    public static final int f211628c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBagSheetTypeFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        j31 j31VarFromJson = null;
        FlightsBagSheetTypeFragment.Title title = null;
        g31 g31Var = null;
        FlightsBagSheetTypeFragment.Sheet sheet = null;
        FlightsBagSheetTypeFragment.Content content = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                j31VarFromJson = C54582qd.f216982a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                title = (FlightsBagSheetTypeFragment.Title) C46463b.m146338b(C46463b.m146339c(C52848v1.f211676a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                g31Var = (g31) C46463b.m146338b(C54508od.f216908a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                sheet = (FlightsBagSheetTypeFragment.Sheet) C46463b.m146339c(C52841u1.f211655a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                content = (FlightsBagSheetTypeFragment.Content) C46463b.m146339c(C52827s1.f211604a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (j31VarFromJson == null) {
            C46471f.m146418a(reader, "id");
            throw new KotlinNothingValueException();
        }
        if (sheet == null) {
            C46471f.m146418a(reader, "sheet");
            throw new KotlinNothingValueException();
        }
        if (content != null) {
            return new FlightsBagSheetTypeFragment(j31VarFromJson, title, g31Var, sheet, content);
        }
        C46471f.m146418a(reader, "content");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBagSheetTypeFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C54582qd.f216982a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C52848v1.f211676a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("initialState");
        C46463b.m146338b(C54508od.f216908a).toJson(writer, customScalarAdapters, value.getInitialState());
        writer.mo193593r0("sheet");
        C46463b.m146339c(C52841u1.f211655a, true).toJson(writer, customScalarAdapters, value.getSheet());
        writer.mo193593r0("content");
        C46463b.m146339c(C52827s1.f211604a, true).toJson(writer, customScalarAdapters, value.getContent());
    }
}
