package p707wk;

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
import p707wk.ActivityItineraryCardMultiDayContentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityItineraryCardMultiDayContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/y2;", "Lma/a;", "Lwk/x2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/x2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/x2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.y2 */
/* loaded from: classes13.dex */
public final class C79923y2 implements InterfaceC46460a<ActivityItineraryCardMultiDayContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C79923y2 f329869a = new C79923y2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("stops", "features", "expando", "__typename");

    /* renamed from: c */
    public static final int f329871c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityItineraryCardMultiDayContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        ActivityItineraryCardMultiDayContentFragment.Features features = null;
        ActivityItineraryCardMultiDayContentFragment.Expando expando = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C79610b3.f328512a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                features = (ActivityItineraryCardMultiDayContentFragment.Features) C46463b.m146338b(C46463b.m146339c(C79596a3.f328446a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                expando = (ActivityItineraryCardMultiDayContentFragment.Expando) C46463b.m146338b(C46463b.m146339c(C79936z2.f329921a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "stops");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new ActivityItineraryCardMultiDayContentFragment(listFromJson, features, expando, strFromJson);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityItineraryCardMultiDayContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("stops");
        C46463b.m146337a(C46463b.m146339c(C79610b3.f328512a, true)).toJson(writer, customScalarAdapters, value.m252124c());
        writer.mo193593r0("features");
        C46463b.m146338b(C46463b.m146339c(C79596a3.f328446a, true)).toJson(writer, customScalarAdapters, value.getFeatures());
        writer.mo193593r0("expando");
        C46463b.m146338b(C46463b.m146339c(C79936z2.f329921a, true)).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
