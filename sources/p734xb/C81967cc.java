package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p699wb.PackageDetailsPrimersQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackageDetailsPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/cc;", "Lma/a;", "Lwb/r0$m0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/r0$m0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/r0$m0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.cc */
/* loaded from: classes12.dex */
public final class C81967cc implements InterfaceC46460a<PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess> {

    /* renamed from: a */
    @NotNull
    public static final C81967cc f338936a = new C81967cc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "primers", "state", "criticalModuleFailureError");

    /* renamed from: c */
    public static final int f338938c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackageDetailsPrimersQuery.Heading heading = null;
        PackageDetailsPrimersQuery.Primers primers = null;
        PackageDetailsPrimersQuery.State state = null;
        PackageDetailsPrimersQuery.CriticalModuleFailureError criticalModuleFailureError = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (PackageDetailsPrimersQuery.Heading) C46463b.m146339c(C82185nb.f339532a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                primers = (PackageDetailsPrimersQuery.Primers) C46463b.m146340d(C82126kc.f339369a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                state = (PackageDetailsPrimersQuery.State) C46463b.m146340d(C82362wc.f340011a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                criticalModuleFailureError = (PackageDetailsPrimersQuery.CriticalModuleFailureError) C46463b.m146339c(C81946bb.f338875a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (primers == null) {
            C46471f.m146418a(reader, "primers");
            throw new KotlinNothingValueException();
        }
        if (state == null) {
            C46471f.m146418a(reader, "state");
            throw new KotlinNothingValueException();
        }
        if (criticalModuleFailureError != null) {
            return new PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess(heading, primers, state, criticalModuleFailureError);
        }
        C46471f.m146418a(reader, "criticalModuleFailureError");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C82185nb.f339532a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("primers");
        C46463b.m146340d(C82126kc.f339369a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrimers());
        writer.mo193593r0("state");
        C46463b.m146340d(C82362wc.f340011a, false, 1, null).toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("criticalModuleFailureError");
        C46463b.m146339c(C81946bb.f338875a, true).toJson(writer, customScalarAdapters, value.getCriticalModuleFailureError());
    }
}
