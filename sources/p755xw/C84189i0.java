package p755xw;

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
import org.jetbrains.annotations.NotNull;
import p755xw.MishopUIDialogTrigger;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: MishopUIDialogTriggerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxw/i0;", "Lma/a;", "Lxw/a0$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxw/a0$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxw/a0$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xw.i0 */
/* loaded from: classes15.dex */
public final class C84189i0 implements InterfaceC46460a<MishopUIDialogTrigger.OnMishopUIDialogPriceLockupTrigger> {

    /* renamed from: a */
    @NotNull
    public static final C84189i0 f346954a = new C84189i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "dialogName", "priceLockup");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MishopUIDialogTrigger.OnMishopUIDialogPriceLockupTrigger fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        MishopUIDialogTrigger.Analytics2 analytics2 = null;
        String strFromJson = null;
        MishopUIDialogTrigger.PriceLockup priceLockup = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics2 = (MishopUIDialogTrigger.Analytics2) C46463b.m146339c(C84161c0.f346896a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                priceLockup = (MishopUIDialogTrigger.PriceLockup) C46463b.m146338b(C46463b.m146340d(C84193j0.f346962a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics2 == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new MishopUIDialogTrigger.OnMishopUIDialogPriceLockupTrigger(analytics2, strFromJson, priceLockup);
        }
        C46471f.m146418a(reader, "dialogName");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MishopUIDialogTrigger.OnMishopUIDialogPriceLockupTrigger value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C84161c0.f346896a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("dialogName");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getDialogName());
        writer.mo193593r0("priceLockup");
        C46463b.m146338b(C46463b.m146340d(C84193j0.f346962a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceLockup());
    }
}
