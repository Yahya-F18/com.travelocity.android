package p497oy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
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
import p497oy.LodgingSaveItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingSaveItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/x9;", "Lma/a;", "Loy/u9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/u9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/u9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.x9 */
/* loaded from: classes15.dex */
public final class C58929x9 implements InterfaceC46460a<LodgingSaveItem> {

    /* renamed from: a */
    @NotNull
    public static final C58929x9 f234226a = new C58929x9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("initialChecked", "items", "labels", C20312i.f69494e);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingSaveItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        List listFromJson = null;
        LodgingSaveItem.Labels labels = null;
        LodgingSaveItem.Messages messages = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C58895v9.f234122a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                labels = (LodgingSaveItem.Labels) C46463b.m146338b(C46463b.m146340d(C58912w9.f234161a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                messages = (LodgingSaveItem.Messages) C46463b.m146338b(C46463b.m146340d(C58946y9.f234277a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (boolFromJson == null) {
            C46471f.m146418a(reader, "initialChecked");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        if (listFromJson != null) {
            return new LodgingSaveItem(zBooleanValue, listFromJson, labels, messages);
        }
        C46471f.m146418a(reader, "items");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingSaveItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("initialChecked");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getInitialChecked()));
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146340d(C58895v9.f234122a, false, 1, null)).toJson(writer, customScalarAdapters, value.m184183d());
        writer.mo193593r0("labels");
        C46463b.m146338b(C46463b.m146340d(C58912w9.f234161a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLabels());
        writer.mo193593r0(C20312i.f69494e);
        C46463b.m146338b(C46463b.m146340d(C58946y9.f234277a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMessages());
    }
}
