package p378kc;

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
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCustomLinkForm;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCustomLinkFormImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/w9;", "Lma/a;", "Lkc/v9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/v9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/v9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.w9 */
/* loaded from: classes12.dex */
public final class C39954w9 implements InterfaceC46460a<AffiliatesCustomLinkForm> {

    /* renamed from: a */
    @NotNull
    public static final C39954w9 f155251a = new C39954w9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cancelButton", "customValidationRules", "includeDates", "pageHandle", "saveButton", "serviceFailureError", "title");

    /* renamed from: c */
    public static final int f155253c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCustomLinkForm fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesCustomLinkForm.CancelButton cancelButton = null;
        List listFromJson = null;
        AffiliatesCustomLinkForm.IncludeDates includeDates = null;
        AffiliatesCustomLinkForm.PageHandle pageHandle = null;
        AffiliatesCustomLinkForm.SaveButton saveButton = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    cancelButton = (AffiliatesCustomLinkForm.CancelButton) C46463b.m146339c(C39991x9.f155497a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C40028y9.f155673a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    includeDates = (AffiliatesCustomLinkForm.IncludeDates) C46463b.m146338b(C46463b.m146339c(C40065z9.f155855a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    pageHandle = (AffiliatesCustomLinkForm.PageHandle) C46463b.m146339c(C39145aa.f151806a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    saveButton = (AffiliatesCustomLinkForm.SaveButton) C46463b.m146339c(C39182ba.f151928a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (cancelButton == null) {
                        C46471f.m146418a(reader, "cancelButton");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "customValidationRules");
                        throw new KotlinNothingValueException();
                    }
                    if (pageHandle == null) {
                        C46471f.m146418a(reader, "pageHandle");
                        throw new KotlinNothingValueException();
                    }
                    if (saveButton != null) {
                        return new AffiliatesCustomLinkForm(cancelButton, listFromJson, includeDates, pageHandle, saveButton, strFromJson, strFromJson2);
                    }
                    C46471f.m146418a(reader, "saveButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCustomLinkForm value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cancelButton");
        C46463b.m146339c(C39991x9.f155497a, true).toJson(writer, customScalarAdapters, value.getCancelButton());
        writer.mo193593r0("customValidationRules");
        C46463b.m146337a(C46463b.m146340d(C40028y9.f155673a, false, 1, null)).toJson(writer, customScalarAdapters, value.m119606b());
        writer.mo193593r0("includeDates");
        C46463b.m146338b(C46463b.m146339c(C40065z9.f155855a, true)).toJson(writer, customScalarAdapters, value.getIncludeDates());
        writer.mo193593r0("pageHandle");
        C46463b.m146339c(C39145aa.f151806a, true).toJson(writer, customScalarAdapters, value.getPageHandle());
        writer.mo193593r0("saveButton");
        C46463b.m146339c(C39182ba.f151928a, true).toJson(writer, customScalarAdapters, value.getSaveButton());
        writer.mo193593r0("serviceFailureError");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getServiceFailureError());
        writer.mo193593r0("title");
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
