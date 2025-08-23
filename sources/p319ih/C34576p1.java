package p319ih;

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
import md0.gz0;
import nd0.C54396lc;
import org.jetbrains.annotations.NotNull;
import p319ih.DealsTimeLine;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DealsTimeLineImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lih/p1;", "Lma/a;", "Lih/o1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lih/o1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lih/o1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.p1 */
/* loaded from: classes13.dex */
public final class C34576p1 implements InterfaceC46460a<DealsTimeLine> {

    /* renamed from: a */
    @NotNull
    public static final C34576p1 f131562a = new C34576p1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("start", "end", "primaryMessage", "secondaryMessage", "stops", "theme");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DealsTimeLine fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        DealsTimeLine.Start start = null;
        DealsTimeLine.End end = null;
        DealsTimeLine.PrimaryMessage primaryMessage = null;
        DealsTimeLine.SecondaryMessage secondaryMessage = null;
        gz0 gz0VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                start = (DealsTimeLine.Start) C46463b.m146339c(C34588t1.f131601a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                end = (DealsTimeLine.End) C46463b.m146339c(C34579q1.f131568a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                primaryMessage = (DealsTimeLine.PrimaryMessage) C46463b.m146338b(C46463b.m146339c(C34582r1.f131589a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                secondaryMessage = (DealsTimeLine.SecondaryMessage) C46463b.m146338b(C46463b.m146339c(C34585s1.f131595a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                gz0VarFromJson = C54396lc.f216794a.fromJson(reader, customScalarAdapters);
            }
        }
        if (start == null) {
            C46471f.m146418a(reader, "start");
            throw new KotlinNothingValueException();
        }
        if (end == null) {
            C46471f.m146418a(reader, "end");
            throw new KotlinNothingValueException();
        }
        if (numFromJson == null) {
            C46471f.m146418a(reader, "stops");
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (gz0VarFromJson != null) {
            return new DealsTimeLine(start, end, primaryMessage, secondaryMessage, iIntValue, gz0VarFromJson);
        }
        C46471f.m146418a(reader, "theme");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DealsTimeLine value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("start");
        C46463b.m146339c(C34588t1.f131601a, true).toJson(writer, customScalarAdapters, value.getStart());
        writer.mo193593r0("end");
        C46463b.m146339c(C34579q1.f131568a, true).toJson(writer, customScalarAdapters, value.getEnd());
        writer.mo193593r0("primaryMessage");
        C46463b.m146338b(C46463b.m146339c(C34582r1.f131589a, true)).toJson(writer, customScalarAdapters, value.getPrimaryMessage());
        writer.mo193593r0("secondaryMessage");
        C46463b.m146338b(C46463b.m146339c(C34585s1.f131595a, true)).toJson(writer, customScalarAdapters, value.getSecondaryMessage());
        writer.mo193593r0("stops");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getStops()));
        writer.mo193593r0("theme");
        C54396lc.f216794a.toJson(writer, customScalarAdapters, value.getTheme());
    }
}
