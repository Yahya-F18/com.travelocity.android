package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import p378kc.AffiliatesStatsFailureResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesStatsFailureResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/tp;", "Lma/a;", "Lkc/sp;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/sp;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/sp;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.tp */
/* loaded from: classes12.dex */
public final class C39859tp implements InterfaceC46460a<AffiliatesStatsFailureResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39859tp f154854a = new C39859tp();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "banner", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "getLink", "impressionAnalytics");

    /* renamed from: c */
    public static final int f154856c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesStatsFailureResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesStatsFailureResponse.Banner banner = null;
        AffiliatesStatsFailureResponse.CloseAction closeAction = null;
        AffiliatesStatsFailureResponse.GetLink getLink = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                banner = (AffiliatesStatsFailureResponse.Banner) C46463b.m146339c(C39896up.f154992a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                closeAction = (AffiliatesStatsFailureResponse.CloseAction) C46463b.m146339c(C39933vp.f155169a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                getLink = (AffiliatesStatsFailureResponse.GetLink) C46463b.m146339c(C39970wp.f155362a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C40007xp.f155552a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (banner == null) {
            C46471f.m146418a(reader, "banner");
            throw new KotlinNothingValueException();
        }
        if (closeAction == null) {
            C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
            throw new KotlinNothingValueException();
        }
        if (getLink == null) {
            C46471f.m146418a(reader, "getLink");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AffiliatesStatsFailureResponse(strFromJson, banner, closeAction, getLink, listFromJson);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesStatsFailureResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("banner");
        C46463b.m146339c(C39896up.f154992a, true).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39933vp.f155169a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("getLink");
        C46463b.m146339c(C39970wp.f155362a, true).toJson(writer, customScalarAdapters, value.getGetLink());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C40007xp.f155552a, true)).toJson(writer, customScalarAdapters, value.m119318d());
    }
}
