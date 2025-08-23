package p415lq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.h31;
import nd0.C54545pd;
import org.jetbrains.annotations.NotNull;
import p415lq.ChangeFlightDialog;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ChangeFlightDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/h;", "Lma/a;", "Llq/f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.h */
/* loaded from: classes14.dex */
public final class C44689h implements InterfaceC46460a<ChangeFlightDialog> {

    /* renamed from: a */
    @NotNull
    public static final C44689h f179548a = new C44689h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "title", GrowthMobileProviderImpl.MESSAGE, DialogElement.JSON_PROPERTY_ANIMATION, "displayedAnalytics", "actions");

    /* renamed from: c */
    public static final int f179550c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChangeFlightDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        h31 h31VarFromJson = null;
        ChangeFlightDialog.DisplayedAnalytics displayedAnalytics = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                h31VarFromJson = C54545pd.f216945a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                displayedAnalytics = (ChangeFlightDialog.DisplayedAnalytics) C46463b.m146338b(C46463b.m146339c(C44709i.f179675a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C44669g.f179506a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (h31VarFromJson == null) {
            C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_ANIMATION);
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new ChangeFlightDialog(strFromJson, strFromJson2, strFromJson3, h31VarFromJson, displayedAnalytics, listFromJson);
        }
        C46471f.m146418a(reader, "actions");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ChangeFlightDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("title");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        c46496r0.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_ANIMATION);
        C54545pd.f216945a.toJson(writer, customScalarAdapters, value.getAnimation());
        writer.mo193593r0("displayedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44709i.f179675a, true)).toJson(writer, customScalarAdapters, value.getDisplayedAnalytics());
        writer.mo193593r0("actions");
        C46463b.m146337a(C46463b.m146339c(C44669g.f179506a, true)).toJson(writer, customScalarAdapters, value.m140633a());
    }
}
