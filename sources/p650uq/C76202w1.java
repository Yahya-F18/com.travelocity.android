package p650uq;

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
import md0.j31;
import nd0.C54582qd;
import org.jetbrains.annotations.NotNull;
import p650uq.SplitTicketSheetFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SplitTicketSheetFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luq/w1;", "Lma/a;", "Luq/r1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luq/r1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luq/r1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.w1 */
/* loaded from: classes14.dex */
public final class C76202w1 implements InterfaceC46460a<SplitTicketSheetFragment> {

    /* renamed from: a */
    @NotNull
    public static final C76202w1 f309036a = new C76202w1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "displayAnalytics", "id", "content", "sheet");

    /* renamed from: c */
    public static final int f309038c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SplitTicketSheetFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SplitTicketSheetFragment.Title title = null;
        List list = null;
        j31 j31VarFromJson = null;
        SplitTicketSheetFragment.Content content = null;
        SplitTicketSheetFragment.Sheet sheet = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                title = (SplitTicketSheetFragment.Title) C46463b.m146338b(C46463b.m146339c(C76205x1.f309045a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76196u1.f309018a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                j31VarFromJson = C54582qd.f216982a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                content = (SplitTicketSheetFragment.Content) C46463b.m146339c(C76193t1.f309009a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                sheet = (SplitTicketSheetFragment.Sheet) C46463b.m146340d(C76199v1.f309027a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (j31VarFromJson == null) {
            C46471f.m146418a(reader, "id");
            throw new KotlinNothingValueException();
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (sheet != null) {
            return new SplitTicketSheetFragment(title, list, j31VarFromJson, content, sheet);
        }
        C46471f.m146418a(reader, "sheet");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SplitTicketSheetFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C76205x1.f309045a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76196u1.f309018a, true))).toJson(writer, customScalarAdapters, value.m238663b());
        writer.mo193593r0("id");
        C54582qd.f216982a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("content");
        C46463b.m146339c(C76193t1.f309009a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("sheet");
        C46463b.m146340d(C76199v1.f309027a, false, 1, null).toJson(writer, customScalarAdapters, value.getSheet());
    }
}
