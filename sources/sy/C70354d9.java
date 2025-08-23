package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.m32;
import nd0.C54884yj;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.LodgingStepIndicator;

/* compiled from: LodgingStepIndicatorImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/d9;", "Lma/a;", "Lsy/b9$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/b9$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/b9$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.d9 */
/* loaded from: classes15.dex */
public final class C70354d9 implements InterfaceC46460a<LodgingStepIndicator.Stepper> {

    /* renamed from: a */
    @NotNull
    public static final C70354d9 f281844a = new C70354d9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, "state", "track");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingStepIndicator.Stepper fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingStepIndicator.Text text = null;
        m32 m32VarFromJson = null;
        LodgingStepIndicator.Track track = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                text = (LodgingStepIndicator.Text) C46463b.m146340d(C70428f9.f282095a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                m32VarFromJson = C54884yj.f217284a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                track = (LodgingStepIndicator.Track) C46463b.m146338b(C46463b.m146340d(C70465g9.f282260a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (text == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (m32VarFromJson != null) {
            return new LodgingStepIndicator.Stepper(text, m32VarFromJson, track);
        }
        C46471f.m146418a(reader, "state");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingStepIndicator.Stepper value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146340d(C70428f9.f282095a, false, 1, null).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("state");
        C54884yj.f217284a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("track");
        C46463b.m146338b(C46463b.m146340d(C70465g9.f282260a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTrack());
    }
}
