package p296hp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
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
import md0.bm0;
import md0.sn3;
import md0.tn3;
import nd0.C54652s9;
import nd0.C54746ut;
import nd0.C54783vt;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailEgdsTextFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailEgdsTextFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhp/m1;", "Lma/a;", "Lhp/j1$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhp/j1$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhp/j1$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.m1 */
/* loaded from: classes14.dex */
public final class C32628m1 implements InterfaceC46460a<FlightsDetailEgdsTextFragment.OnEGDSStylizedText> {

    /* renamed from: a */
    @NotNull
    public static final C32628m1 f122635a = new C32628m1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("decorative", TextNodeElement.JSON_PROPERTY_TEXT, "theme", TextElement.JSON_PROPERTY_WEIGHT, "stylizedSize");

    /* renamed from: c */
    public static final int f122637c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailEgdsTextFragment.OnEGDSStylizedText fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        bm0 bm0Var = null;
        String strFromJson = null;
        sn3 sn3Var = null;
        tn3 tn3Var = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bm0Var = (bm0) C46463b.m146338b(C54652s9.f217052a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                sn3Var = (sn3) C46463b.m146338b(C54746ut.f217146a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                tn3Var = (tn3) C46463b.m146338b(C54783vt.f217183a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new FlightsDetailEgdsTextFragment.OnEGDSStylizedText(bm0Var, strFromJson, sn3Var, tn3Var, strFromJson2);
        }
        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailEgdsTextFragment.OnEGDSStylizedText value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("decorative");
        C46463b.m146338b(C54652s9.f217052a).toJson(writer, customScalarAdapters, value.getDecorative());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54746ut.f217146a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0(TextElement.JSON_PROPERTY_WEIGHT);
        C46463b.m146338b(C54783vt.f217183a).toJson(writer, customScalarAdapters, value.getWeight());
        writer.mo193593r0("stylizedSize");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getStylizedSize());
    }
}
