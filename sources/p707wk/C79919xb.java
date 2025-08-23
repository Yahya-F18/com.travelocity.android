package p707wk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p707wk.Offers;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: OffersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/xb;", "Lma/a;", "Lwk/cb$t;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/cb$t;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/cb$t;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.xb */
/* loaded from: classes13.dex */
public final class C79919xb implements InterfaceC46460a<Offers.OnActivityRadioGroupDialog> {

    /* renamed from: a */
    @NotNull
    public static final C79919xb f329858a = new C79919xb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dialog", "doneButton", "heading", "radioGroup", "trigger");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Offers.OnActivityRadioGroupDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Offers.Dialog1 dialog1 = null;
        Offers.DoneButton1 doneButton1 = null;
        Offers.Heading1 heading1 = null;
        Offers.RadioGroup radioGroup = null;
        Offers.Trigger1 trigger1 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dialog1 = (Offers.Dialog1) C46463b.m146339c(C79716ib.f328988a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                doneButton1 = (Offers.DoneButton1) C46463b.m146339c(C79758lb.f329129a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                heading1 = (Offers.Heading1) C46463b.m146338b(C46463b.m146339c(C79828qb.f329514a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                radioGroup = (Offers.RadioGroup) C46463b.m146339c(C79633cc.f328674a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                trigger1 = (Offers.Trigger1) C46463b.m146339c(C79675fc.f328837a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (dialog1 == null) {
            C46471f.m146418a(reader, "dialog");
            throw new KotlinNothingValueException();
        }
        if (doneButton1 == null) {
            C46471f.m146418a(reader, "doneButton");
            throw new KotlinNothingValueException();
        }
        if (radioGroup == null) {
            C46471f.m146418a(reader, "radioGroup");
            throw new KotlinNothingValueException();
        }
        if (trigger1 != null) {
            return new Offers.OnActivityRadioGroupDialog(dialog1, doneButton1, heading1, radioGroup, trigger1);
        }
        C46471f.m146418a(reader, "trigger");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Offers.OnActivityRadioGroupDialog value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dialog");
        C46463b.m146339c(C79716ib.f328988a, true).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("doneButton");
        C46463b.m146339c(C79758lb.f329129a, true).toJson(writer, customScalarAdapters, value.getDoneButton());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C79828qb.f329514a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("radioGroup");
        C46463b.m146339c(C79633cc.f328674a, true).toJson(writer, customScalarAdapters, value.getRadioGroup());
        writer.mo193593r0("trigger");
        C46463b.m146339c(C79675fc.f328837a, true).toJson(writer, customScalarAdapters, value.getTrigger());
    }
}
