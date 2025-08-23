package cu;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54243h5;
import nd0.C54924zm;
import org.jetbrains.annotations.NotNull;
import p046bu.DiscoveryPackageCollectionQuery;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryPackageCollectionQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcu/a0;", "", "<init>", "()V", "Lqa/g;", "writer", "Lbu/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lbu/c;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cu.a0 */
/* loaded from: classes14.dex */
public final class C20658a0 {

    /* renamed from: a */
    @NotNull
    public static final C20658a0 f71289a = new C20658a0();

    /* renamed from: a */
    public final void m60562a(@NotNull InterfaceC62145g writer, @NotNull DiscoveryPackageCollectionQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("collectionId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCollectionId());
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m30003f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54924zm.f217324a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m30003f());
        }
        writer.mo193593r0("paginationContext");
        C46463b.m146340d(C54243h5.f216637a, false, 1, null).toJson(writer, customScalarAdapters, value.getPaginationContext());
        if (value.m29998a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("collectionGroupsPageSize");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m29998a());
        }
        if (value.m30000c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("collectionItemsPerGroupPageSize");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m30000c());
        }
        if (value.m30002e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("hideCollectionHeaderSubTitle");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m30002e());
        } else if (withDefaultValues) {
            writer.mo193593r0("hideCollectionHeaderSubTitle");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}
