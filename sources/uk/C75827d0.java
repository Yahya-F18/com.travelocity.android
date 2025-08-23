package uk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import uk.ActivityCardTextListContentFragment;

/* compiled from: ActivityCardTextListContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luk/d0;", "Lma/a;", "Luk/c0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luk/c0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luk/c0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uk.d0 */
/* loaded from: classes13.dex */
public final class C75827d0 implements InterfaceC46460a<ActivityCardTextListContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C75827d0 f307122a = new C75827d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("expando", IconElement.JSON_PROPERTY_ICON, "heading", "list");

    /* renamed from: c */
    public static final int f307124c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityCardTextListContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityCardTextListContentFragment.Expando expando = null;
        ActivityCardTextListContentFragment.Icon icon = null;
        ActivityCardTextListContentFragment.Heading heading = null;
        ActivityCardTextListContentFragment.List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                expando = (ActivityCardTextListContentFragment.Expando) C46463b.m146338b(C46463b.m146339c(C75829e0.f307128a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                icon = (ActivityCardTextListContentFragment.Icon) C46463b.m146338b(C46463b.m146339c(C75833g0.f307140a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                heading = (ActivityCardTextListContentFragment.Heading) C46463b.m146338b(C46463b.m146339c(C75831f0.f307134a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                list = (ActivityCardTextListContentFragment.List) C46463b.m146339c(C75835h0.f307149a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (list != null) {
            return new ActivityCardTextListContentFragment(expando, icon, heading, list);
        }
        C46471f.m146418a(reader, "list");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityCardTextListContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("expando");
        C46463b.m146338b(C46463b.m146339c(C75829e0.f307128a, true)).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C75833g0.f307140a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C75831f0.f307134a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("list");
        C46463b.m146339c(C75835h0.f307149a, true).toJson(writer, customScalarAdapters, value.getList());
    }
}
