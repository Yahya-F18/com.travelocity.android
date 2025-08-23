package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.xk3;
import nd0.C54083ct;
import org.jetbrains.annotations.NotNull;
import p813zj.SortAndFilterSignalEmitter;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SortAndFilterSignalEmitterImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/uc;", "Lma/a;", "Lzj/mc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/mc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/mc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.uc */
/* loaded from: classes13.dex */
public final class C87809uc implements InterfaceC46460a<SortAndFilterSignalEmitter> {

    /* renamed from: a */
    @NotNull
    public static final C87809uc f363490a = new C87809uc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("signalId", ConditionalElement.JSON_PROPERTY_CONDITION, "payload");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SortAndFilterSignalEmitter fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        xk3 xk3VarFromJson = null;
        SortAndFilterSignalEmitter.Payload payload = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                xk3VarFromJson = C54083ct.f216472a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                payload = (SortAndFilterSignalEmitter.Payload) C46463b.m146339c(C87794tc.f363460a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "signalId");
            throw new KotlinNothingValueException();
        }
        if (xk3VarFromJson == null) {
            C46471f.m146418a(reader, ConditionalElement.JSON_PROPERTY_CONDITION);
            throw new KotlinNothingValueException();
        }
        if (payload != null) {
            return new SortAndFilterSignalEmitter(strFromJson, xk3VarFromJson, payload);
        }
        C46471f.m146418a(reader, "payload");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SortAndFilterSignalEmitter value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("signalId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getSignalId());
        writer.mo193593r0(ConditionalElement.JSON_PROPERTY_CONDITION);
        C54083ct.f216472a.toJson(writer, customScalarAdapters, value.getCondition());
        writer.mo193593r0("payload");
        C46463b.m146339c(C87794tc.f363460a, true).toJson(writer, customScalarAdapters, value.getPayload());
    }
}
