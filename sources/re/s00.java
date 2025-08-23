package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.LoyaltyIconAndDescription;

/* compiled from: LoyaltyIconAndDescriptionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/s00;", "Lma/a;", "Lre/n00;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/n00;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/n00;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class s00 implements InterfaceC46460a<LoyaltyIconAndDescription> {

    /* renamed from: a */
    @NotNull
    public static final s00 f259750a = new s00();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("iconInfoContentSection", "infoIcon", "analytics", "dialog");

    /* renamed from: c */
    public static final int f259752c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyIconAndDescription fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyIconAndDescription.IconInfoContentSection iconInfoContentSection = null;
        LoyaltyIconAndDescription.InfoIcon infoIcon = null;
        LoyaltyIconAndDescription.Analytics analytics = null;
        LoyaltyIconAndDescription.Dialog dialog = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                iconInfoContentSection = (LoyaltyIconAndDescription.IconInfoContentSection) C46463b.m146339c(q00.f259333a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                infoIcon = (LoyaltyIconAndDescription.InfoIcon) C46463b.m146339c(r00.f259548a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                analytics = (LoyaltyIconAndDescription.Analytics) C46463b.m146338b(C46463b.m146339c(o00.f258805a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                dialog = (LoyaltyIconAndDescription.Dialog) C46463b.m146339c(p00.f259090a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (iconInfoContentSection == null) {
            C46471f.m146418a(reader, "iconInfoContentSection");
            throw new KotlinNothingValueException();
        }
        if (infoIcon == null) {
            C46471f.m146418a(reader, "infoIcon");
            throw new KotlinNothingValueException();
        }
        if (dialog != null) {
            return new LoyaltyIconAndDescription(iconInfoContentSection, infoIcon, analytics, dialog);
        }
        C46471f.m146418a(reader, "dialog");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyIconAndDescription value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("iconInfoContentSection");
        C46463b.m146339c(q00.f259333a, true).toJson(writer, customScalarAdapters, value.getIconInfoContentSection());
        writer.mo193593r0("infoIcon");
        C46463b.m146339c(r00.f259548a, true).toJson(writer, customScalarAdapters, value.getInfoIcon());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(o00.f258805a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("dialog");
        C46463b.m146339c(p00.f259090a, true).toJson(writer, customScalarAdapters, value.getDialog());
    }
}
