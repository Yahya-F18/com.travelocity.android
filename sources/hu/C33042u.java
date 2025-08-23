package hu;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gu.InsurtechUpdateProductSelectionMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54037bj;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: InsurtechUpdateProductSelectionMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhu/u;", "", "<init>", "()V", "Lqa/g;", "writer", "Lgu/e;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lgu/e;Lma/c0;Z)V", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hu.u */
/* loaded from: classes15.dex */
public final class C33042u {

    /* renamed from: a */
    @NotNull
    public static final C33042u f124553a = new C33042u();

    /* renamed from: a */
    public final void m97976a(@NotNull InterfaceC62145g writer, @NotNull InsurtechUpdateProductSelectionMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        if (value.m91610a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("insuranceContinuationToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m91610a());
        }
        writer.mo193593r0("insurtechUpdateProductSelectionRequest");
        C46463b.m146340d(C54037bj.f216425a, false, 1, null).toJson(writer, customScalarAdapters, value.getInsurtechUpdateProductSelectionRequest());
    }
}
