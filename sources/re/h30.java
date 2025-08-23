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
import md0.jb2;
import nd0.C54589qk;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.MishopUIPlacardNotification;

/* compiled from: MishopUIPlacardNotificationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/h30;", "Lma/a;", "Lre/c30;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/c30;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/c30;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class h30 implements InterfaceC46460a<MishopUIPlacardNotification> {

    /* renamed from: a */
    @NotNull
    public static final h30 f257214a = new h30();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("multiItemPriceToken", "placardType", "priceDetailsOptions", "shoppedProducts");

    /* renamed from: c */
    public static final int f257216c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MishopUIPlacardNotification fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        jb2 jb2VarFromJson = null;
        MishopUIPlacardNotification.PriceDetailsOptions priceDetailsOptions = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                jb2VarFromJson = C54589qk.f216989a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                priceDetailsOptions = (MishopUIPlacardNotification.PriceDetailsOptions) C46463b.m146338b(C46463b.m146340d(k30.f257862a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146340d(n30.f258585a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (jb2VarFromJson == null) {
            C46471f.m146418a(reader, "placardType");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new MishopUIPlacardNotification(strFromJson, jb2VarFromJson, priceDetailsOptions, listFromJson);
        }
        C46471f.m146418a(reader, "shoppedProducts");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MishopUIPlacardNotification value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("multiItemPriceToken");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getMultiItemPriceToken());
        writer.mo193593r0("placardType");
        C54589qk.f216989a.toJson(writer, customScalarAdapters, value.getPlacardType());
        writer.mo193593r0("priceDetailsOptions");
        C46463b.m146338b(C46463b.m146340d(k30.f257862a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceDetailsOptions());
        writer.mo193593r0("shoppedProducts");
        C46463b.m146337a(C46463b.m146340d(n30.f258585a, false, 1, null)).toJson(writer, customScalarAdapters, value.m199636d());
    }
}
