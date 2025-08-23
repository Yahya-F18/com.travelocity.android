package p378kc;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import p378kc.AffiliatesInitiateAccountLinkFailureResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesInitiateAccountLinkFailureResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/cf;", "Lma/a;", "Lkc/bf;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/bf;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/bf;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.cf */
/* loaded from: classes12.dex */
public final class C39223cf implements InterfaceC46460a<AffiliatesInitiateAccountLinkFailureResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39223cf f152121a = new C39223cf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(DialogElement.JSON_PROPERTY_CLOSE_ACTION, "heading", IconElement.JSON_PROPERTY_ICON, "impressionAnalytics", GrowthMobileProviderImpl.MESSAGE);

    /* renamed from: c */
    public static final int f152123c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesInitiateAccountLinkFailureResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesInitiateAccountLinkFailureResponse.CloseAction closeAction = null;
        String strFromJson = null;
        AffiliatesInitiateAccountLinkFailureResponse.Icon icon = null;
        List listFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                closeAction = (AffiliatesInitiateAccountLinkFailureResponse.CloseAction) C46463b.m146339c(C39260df.f152280a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                icon = (AffiliatesInitiateAccountLinkFailureResponse.Icon) C46463b.m146339c(C39296ef.f152413a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C39333ff.f152553a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (closeAction == null) {
            C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (icon == null) {
            C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new AffiliatesInitiateAccountLinkFailureResponse(closeAction, strFromJson, icon, listFromJson, strFromJson2);
        }
        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesInitiateAccountLinkFailureResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39260df.f152280a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("heading");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C39296ef.f152413a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39333ff.f152553a, true)).toJson(writer, customScalarAdapters, value.m117079d());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
    }
}
