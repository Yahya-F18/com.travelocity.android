package p485oo;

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
import md0.wt0;
import nd0.C54764va;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/h;", "Lma/a;", "Loo/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.h */
/* loaded from: classes14.dex */
public final class C58020h implements InterfaceC46460a<ExperimentalAction> {

    /* renamed from: a */
    @NotNull
    public static final C58020h f230734a = new C58020h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "data", "typeV2");

    /* renamed from: c */
    public static final int f230736c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ExperimentalAction.Analytics analytics = null;
        ExperimentalAction.Data data = null;
        wt0 wt0VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (ExperimentalAction.Analytics) C46463b.m146338b(C46463b.m146339c(C58008f.f230693a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                data = (ExperimentalAction.Data) C46463b.m146339c(C58014g.f230716a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                wt0VarFromJson = C54764va.f217164a.fromJson(reader, customScalarAdapters);
            }
        }
        if (data == null) {
            C46471f.m146418a(reader, "data");
            throw new KotlinNothingValueException();
        }
        if (wt0VarFromJson != null) {
            return new ExperimentalAction(analytics, data, wt0VarFromJson);
        }
        C46471f.m146418a(reader, "typeV2");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C58008f.f230693a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("data");
        C46463b.m146339c(C58014g.f230716a, true).toJson(writer, customScalarAdapters, value.getData());
        writer.mo193593r0("typeV2");
        C54764va.f217164a.toJson(writer, customScalarAdapters, value.getTypeV2());
    }
}
