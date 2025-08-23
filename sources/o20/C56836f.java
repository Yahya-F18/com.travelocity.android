package o20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import n20.AppGrowthSheetQuery;
import nd0.C54024b6;
import nd0.C54503o8;
import nd0.C54930zs;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: AppGrowthSheetQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lo20/f;", "", "<init>", "()V", "Lqa/g;", "writer", "Ln20/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ln20/a;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o20.f */
/* loaded from: classes15.dex */
public final class C56836f {

    /* renamed from: a */
    @NotNull
    public static final C56836f f225155a = new C56836f();

    /* renamed from: a */
    public final void m177267a(@NotNull InterfaceC62145g writer, @NotNull AppGrowthSheetQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("socialShareContext");
        C46463b.m146340d(C54930zs.f217330a, false, 1, null).toJson(writer, customScalarAdapters, value.getSocialShareContext());
        writer.mo193593r0("dimensions");
        C46463b.m146340d(C54503o8.f216903a, false, 1, null).toJson(writer, customScalarAdapters, value.getDimensions());
    }
}
