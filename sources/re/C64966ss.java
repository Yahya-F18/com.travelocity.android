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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.kl0;
import nd0.C54541p9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.EgdsCreditCardApplicationBasicCheckBox;

/* compiled from: EgdsCreditCardApplicationBasicCheckBoxImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/ss;", "Lma/a;", "Lre/rs;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/rs;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/rs;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ss */
/* loaded from: classes13.dex */
public final class C64966ss implements InterfaceC46460a<EgdsCreditCardApplicationBasicCheckBox> {

    /* renamed from: a */
    @NotNull
    public static final C64966ss f259924a = new C64966ss();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "egdsElementId", "enabled", "errorMessage", "egdsText", "name", "needed", "state");

    /* renamed from: c */
    public static final int f259926c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsCreditCardApplicationBasicCheckBox fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        Boolean boolFromJson2 = null;
        String strFromJson3 = null;
        EgdsCreditCardApplicationBasicCheckBox.EgdsText egdsText = null;
        String strFromJson4 = null;
        kl0 kl0VarFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    bool = boolFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    egdsText = (EgdsCreditCardApplicationBasicCheckBox.EgdsText) C46463b.m146340d(C65010ts.f260158a, false, 1, null).fromJson(reader, customScalarAdapters);
                    boolFromJson = boolFromJson;
                    boolFromJson2 = boolFromJson2;
                    continue;
                case 5:
                    bool = boolFromJson;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson;
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson;
                    kl0VarFromJson = C54541p9.f216941a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "enabled");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson2;
                    boolean zBooleanValue = bool2.booleanValue();
                    if (egdsText == null) {
                        C46471f.m146418a(reader, "egdsText");
                        throw new KotlinNothingValueException();
                    }
                    if (bool3 == null) {
                        C46471f.m146418a(reader, "needed");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = bool3.booleanValue();
                    if (kl0VarFromJson != null) {
                        return new EgdsCreditCardApplicationBasicCheckBox(strFromJson, strFromJson2, zBooleanValue, strFromJson3, egdsText, strFromJson4, zBooleanValue2, kl0VarFromJson);
                    }
                    C46471f.m146418a(reader, "state");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsCreditCardApplicationBasicCheckBox value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("egdsElementId");
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("enabled");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabled()));
        writer.mo193593r0("errorMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("egdsText");
        C46463b.m146340d(C65010ts.f260158a, false, 1, null).toJson(writer, customScalarAdapters, value.getEgdsText());
        writer.mo193593r0("name");
        c46496r0.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("needed");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getNeeded()));
        writer.mo193593r0("state");
        C54541p9.f216941a.toJson(writer, customScalarAdapters, value.getState());
    }
}
