package jm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jm.UniversalProfileCommunicationPreferencesCheckBoxComponent;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.m30;
import md0.wt4;
import nd0.C54455my;
import nd0.C54648s5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileCommunicationPreferencesCheckBoxComponentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljm/o1;", "Lma/a;", "Ljm/l1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljm/l1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljm/l1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.o1 */
/* loaded from: classes14.dex */
public final class C37166o1 implements InterfaceC46460a<UniversalProfileCommunicationPreferencesCheckBoxComponent> {

    /* renamed from: a */
    @NotNull
    public static final C37166o1 f142795a = new C37166o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "categoryType", "channelType", "universalProfileBasicCheckBox", "commPrefsSMSContactInfo");

    /* renamed from: c */
    public static final int f142797c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileCommunicationPreferencesCheckBoxComponent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        wt4 wt4Var = null;
        m30 m30Var = null;
        UniversalProfileCommunicationPreferencesCheckBoxComponent.UniversalProfileBasicCheckBox universalProfileBasicCheckBox = null;
        UniversalProfileCommunicationPreferencesCheckBoxComponent.CommPrefsSMSContactInfo commPrefsSMSContactInfo = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                wt4Var = (wt4) C46463b.m146338b(C54455my.f216854a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                m30Var = (m30) C46463b.m146338b(C54648s5.f217048a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                universalProfileBasicCheckBox = (UniversalProfileCommunicationPreferencesCheckBoxComponent.UniversalProfileBasicCheckBox) C46463b.m146339c(C37163n1.f142786a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                commPrefsSMSContactInfo = (UniversalProfileCommunicationPreferencesCheckBoxComponent.CommPrefsSMSContactInfo) C46463b.m146338b(C46463b.m146339c(C37160m1.f142777a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (universalProfileBasicCheckBox != null) {
            return new UniversalProfileCommunicationPreferencesCheckBoxComponent(strFromJson, wt4Var, m30Var, universalProfileBasicCheckBox, commPrefsSMSContactInfo);
        }
        C46471f.m146418a(reader, "universalProfileBasicCheckBox");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileCommunicationPreferencesCheckBoxComponent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("categoryType");
        C46463b.m146338b(C54455my.f216854a).toJson(writer, customScalarAdapters, value.getCategoryType());
        writer.mo193593r0("channelType");
        C46463b.m146338b(C54648s5.f217048a).toJson(writer, customScalarAdapters, value.getChannelType());
        writer.mo193593r0("universalProfileBasicCheckBox");
        C46463b.m146339c(C37163n1.f142786a, true).toJson(writer, customScalarAdapters, value.getUniversalProfileBasicCheckBox());
        writer.mo193593r0("commPrefsSMSContactInfo");
        C46463b.m146338b(C46463b.m146339c(C37160m1.f142777a, true)).toJson(writer, customScalarAdapters, value.getCommPrefsSMSContactInfo());
    }
}
