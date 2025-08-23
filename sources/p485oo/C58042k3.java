package p485oo;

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
import md0.iv0;
import md0.kv0;
import md0.nc2;
import nd0.C54175fb;
import nd0.C54212gb;
import nd0.C54774vk;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalModalConfig;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalModalConfigImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/k3;", "Lma/a;", "Loo/j3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/j3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/j3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.k3 */
/* loaded from: classes14.dex */
public final class C58042k3 implements InterfaceC46460a<ExperimentalModalConfig> {

    /* renamed from: a */
    @NotNull
    public static final C58042k3 f230827a = new C58042k3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("fullWidth", "isExpanded", "modalId", "position", "sideSheetLayout", "toolbar", "type");

    /* renamed from: c */
    public static final int f230829c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalModalConfig fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        ExperimentalModalConfig.ModalId modalId = null;
        iv0 iv0VarFromJson = null;
        nc2 nc2VarFromJson = null;
        ExperimentalModalConfig.Toolbar toolbar = null;
        kv0 kv0VarFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    modalId = (ExperimentalModalConfig.ModalId) C46463b.m146339c(C58048l3.f230865a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    iv0VarFromJson = C54175fb.f216567a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    nc2VarFromJson = C54774vk.f217174a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    toolbar = (ExperimentalModalConfig.Toolbar) C46463b.m146338b(C46463b.m146339c(C58054m3.f230883a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    kv0VarFromJson = C54212gb.f216605a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "fullWidth");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (boolFromJson2 == null) {
                        C46471f.m146418a(reader, "isExpanded");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = boolFromJson2.booleanValue();
                    if (modalId == null) {
                        C46471f.m146418a(reader, "modalId");
                        throw new KotlinNothingValueException();
                    }
                    if (iv0VarFromJson == null) {
                        C46471f.m146418a(reader, "position");
                        throw new KotlinNothingValueException();
                    }
                    if (nc2VarFromJson == null) {
                        C46471f.m146418a(reader, "sideSheetLayout");
                        throw new KotlinNothingValueException();
                    }
                    if (kv0VarFromJson != null) {
                        return new ExperimentalModalConfig(zBooleanValue, zBooleanValue2, modalId, iv0VarFromJson, nc2VarFromJson, toolbar, kv0VarFromJson);
                    }
                    C46471f.m146418a(reader, "type");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalModalConfig value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("fullWidth");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getFullWidth()));
        writer.mo193593r0("isExpanded");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsExpanded()));
        writer.mo193593r0("modalId");
        C46463b.m146339c(C58048l3.f230865a, true).toJson(writer, customScalarAdapters, value.getModalId());
        writer.mo193593r0("position");
        C54175fb.f216567a.toJson(writer, customScalarAdapters, value.getPosition());
        writer.mo193593r0("sideSheetLayout");
        C54774vk.f217174a.toJson(writer, customScalarAdapters, value.getSideSheetLayout());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C58054m3.f230883a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("type");
        C54212gb.f216605a.toJson(writer, customScalarAdapters, value.getType());
    }
}
