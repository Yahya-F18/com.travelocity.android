package jm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jm.UniversalProfileCategoryChannelsResponse;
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

/* compiled from: UniversalProfileCategoryChannelsResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljm/w0;", "Lma/a;", "Ljm/t0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljm/t0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljm/t0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.w0 */
/* loaded from: classes14.dex */
public final class C37189w0 implements InterfaceC46460a<UniversalProfileCategoryChannelsResponse> {

    /* renamed from: a */
    @NotNull
    public static final C37189w0 f142899a = new C37189w0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "title", "categoryChannels", "formSubmitConfirmationDialog", "updateButton");

    /* renamed from: c */
    public static final int f142901c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileCategoryChannelsResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        UniversalProfileCategoryChannelsResponse.FormSubmitConfirmationDialog formSubmitConfirmationDialog = null;
        UniversalProfileCategoryChannelsResponse.UpdateButton updateButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C37183u0.f142881a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                formSubmitConfirmationDialog = (UniversalProfileCategoryChannelsResponse.FormSubmitConfirmationDialog) C46463b.m146338b(C46463b.m146339c(C37186v0.f142890a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                updateButton = (UniversalProfileCategoryChannelsResponse.UpdateButton) C46463b.m146339c(C37192x0.f142921a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "categoryChannels");
            throw new KotlinNothingValueException();
        }
        if (updateButton != null) {
            return new UniversalProfileCategoryChannelsResponse(strFromJson, strFromJson2, listFromJson, formSubmitConfirmationDialog, updateButton);
        }
        C46471f.m146418a(reader, "updateButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileCategoryChannelsResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("categoryChannels");
        C46463b.m146337a(C46463b.m146339c(C37183u0.f142881a, true)).toJson(writer, customScalarAdapters, value.m111259a());
        writer.mo193593r0("formSubmitConfirmationDialog");
        C46463b.m146338b(C46463b.m146339c(C37186v0.f142890a, true)).toJson(writer, customScalarAdapters, value.getFormSubmitConfirmationDialog());
        writer.mo193593r0("updateButton");
        C46463b.m146339c(C37192x0.f142921a, true).toJson(writer, customScalarAdapters, value.getUpdateButton());
    }
}
