package re;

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
import re.CompareSectionFragment;

/* compiled from: CompareSectionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/zi;", "Lma/a;", "Lre/wi;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/wi;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/wi;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.zi */
/* loaded from: classes13.dex */
public final class C65286zi implements InterfaceC46460a<CompareSectionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65286zi f261566a = new C65286zi();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("featuresCard", "mediaRow", "compareRows", "viewRow", "removeRow", "accessibilityHeaderRow", "__typename", "propertyIds");

    /* renamed from: c */
    public static final int f261568c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CompareSectionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CompareSectionFragment.FeaturesCard featuresCard = null;
        List list = null;
        List listFromJson = null;
        List list2 = null;
        List list3 = null;
        List listFromJson2 = null;
        String strFromJson = null;
        List list4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    featuresCard = (CompareSectionFragment.FeaturesCard) C46463b.m146338b(C46463b.m146339c(C64100aj.f255656a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C64148bj.f255883a, true)))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146338b(C46463b.m146340d(C65225yi.f261256a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C64238dj.f256408a, true)))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C64199cj.f256148a, true)))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson2 = C46463b.m146337a(C46463b.f186415i).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "compareRows");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "accessibilityHeaderRow");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson != null) {
                        return new CompareSectionFragment(featuresCard, list, listFromJson, list2, list3, listFromJson2, strFromJson, list4);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CompareSectionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("featuresCard");
        C46463b.m146338b(C46463b.m146339c(C64100aj.f255656a, true)).toJson(writer, customScalarAdapters, value.getFeaturesCard());
        writer.mo193593r0("mediaRow");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C64148bj.f255883a, true)))).toJson(writer, customScalarAdapters, value.m203682d());
        writer.mo193593r0("compareRows");
        C46463b.m146337a(C46463b.m146338b(C46463b.m146340d(C65225yi.f261256a, false, 1, null))).toJson(writer, customScalarAdapters, value.m203680b());
        writer.mo193593r0("viewRow");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C64238dj.f256408a, true)))).toJson(writer, customScalarAdapters, value.m203685g());
        writer.mo193593r0("removeRow");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C64199cj.f256148a, true)))).toJson(writer, customScalarAdapters, value.m203684f());
        writer.mo193593r0("accessibilityHeaderRow");
        C46463b.m146337a(C46463b.f186415i).toJson(writer, customScalarAdapters, value.m203679a());
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("propertyIds");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m203683e());
    }
}
