package ud0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import td0.AndroidSecureFieldsUpdateFOPMutation;
import zd0.C87112d;
import zd0.C87131w;

/* compiled from: AndroidSecureFieldsUpdateFOPMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lud0/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Ltd0/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ltd0/a;Lma/c0;Z)V", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ud0.d */
/* loaded from: classes17.dex */
public final class C75476d {

    /* renamed from: a */
    @NotNull
    public static final C75476d f305649a = new C75476d();

    /* renamed from: a */
    public final void m236648a(@NotNull InterfaceC62145g writer, @NotNull AndroidSecureFieldsUpdateFOPMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        if (value.m225318a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("context");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C87112d.f360179a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m225318a());
        }
        writer.mo193593r0("updateFopRequest");
        C46463b.m146340d(C87131w.f360198a, false, 1, null).toJson(writer, customScalarAdapters, value.getUpdateFopRequest());
    }
}
