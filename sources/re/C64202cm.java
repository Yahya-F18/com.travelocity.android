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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.CreditCardApplicationFormScreen;

/* compiled from: CreditCardApplicationFormScreenImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/cm;", "Lma/a;", "Lre/am;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/am;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/am;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.cm */
/* loaded from: classes13.dex */
public final class C64202cm implements InterfaceC46460a<CreditCardApplicationFormScreen> {

    /* renamed from: a */
    @NotNull
    public static final C64202cm f256180a = new C64202cm();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("toolbarTitle", "title", "subtitles", "requiredLabel", "header", "modules", "inactivityAndTimeout", "earlyExitDialog", "consentAndCta");

    /* renamed from: c */
    public static final int f256182c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationFormScreen fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        CreditCardApplicationFormScreen.RequiredLabel requiredLabel = null;
        CreditCardApplicationFormScreen.Header header = null;
        List listFromJson = null;
        CreditCardApplicationFormScreen.InactivityAndTimeout inactivityAndTimeout = null;
        CreditCardApplicationFormScreen.EarlyExitDialog earlyExitDialog = null;
        CreditCardApplicationFormScreen.ConsentAndCta consentAndCta = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    requiredLabel = (CreditCardApplicationFormScreen.RequiredLabel) C46463b.m146339c(C64437hm.f257352a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    header = (CreditCardApplicationFormScreen.Header) C46463b.m146338b(C46463b.m146339c(C64293em.f256645a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C64386gm.f257096a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    inactivityAndTimeout = (CreditCardApplicationFormScreen.InactivityAndTimeout) C46463b.m146339c(C64340fm.f256839a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    earlyExitDialog = (CreditCardApplicationFormScreen.EarlyExitDialog) C46463b.m146339c(C64241dm.f256417a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    consentAndCta = (CreditCardApplicationFormScreen.ConsentAndCta) C46463b.m146339c(C64151bm.f255892a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "toolbarTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (requiredLabel == null) {
                        C46471f.m146418a(reader, "requiredLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "modules");
                        throw new KotlinNothingValueException();
                    }
                    if (inactivityAndTimeout == null) {
                        C46471f.m146418a(reader, "inactivityAndTimeout");
                        throw new KotlinNothingValueException();
                    }
                    if (earlyExitDialog == null) {
                        C46471f.m146418a(reader, "earlyExitDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (consentAndCta != null) {
                        return new CreditCardApplicationFormScreen(strFromJson, strFromJson2, list, requiredLabel, header, listFromJson, inactivityAndTimeout, earlyExitDialog, consentAndCta);
                    }
                    C46471f.m146418a(reader, "consentAndCta");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationFormScreen value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("toolbarTitle");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getToolbarTitle());
        writer.mo193593r0("title");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("subtitles");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m199351g());
        writer.mo193593r0("requiredLabel");
        C46463b.m146339c(C64437hm.f257352a, true).toJson(writer, customScalarAdapters, value.getRequiredLabel());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C64293em.f256645a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("modules");
        C46463b.m146337a(C46463b.m146339c(C64386gm.f257096a, true)).toJson(writer, customScalarAdapters, value.m199349e());
        writer.mo193593r0("inactivityAndTimeout");
        C46463b.m146339c(C64340fm.f256839a, true).toJson(writer, customScalarAdapters, value.getInactivityAndTimeout());
        writer.mo193593r0("earlyExitDialog");
        C46463b.m146339c(C64241dm.f256417a, true).toJson(writer, customScalarAdapters, value.getEarlyExitDialog());
        writer.mo193593r0("consentAndCta");
        C46463b.m146339c(C64151bm.f255892a, true).toJson(writer, customScalarAdapters, value.getConsentAndCta());
    }
}
