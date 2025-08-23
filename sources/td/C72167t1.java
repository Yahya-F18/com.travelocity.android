package td;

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
import td.SocialConnectionsProfileSettingsSuccessFragment;

/* compiled from: SocialConnectionsProfileSettingsSuccessFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltd/t1;", "Lma/a;", "Ltd/q1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltd/q1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltd/q1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: td.t1 */
/* loaded from: classes12.dex */
public final class C72167t1 implements InterfaceC46460a<SocialConnectionsProfileSettingsSuccessFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72167t1 f289422a = new C72167t1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navigationTitle", "saveButton", "sections");

    /* renamed from: c */
    public static final int f289424c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SocialConnectionsProfileSettingsSuccessFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SocialConnectionsProfileSettingsSuccessFragment.SaveButton saveButton = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                saveButton = (SocialConnectionsProfileSettingsSuccessFragment.SaveButton) C46463b.m146339c(C72161r1.f289404a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C72164s1.f289413a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "navigationTitle");
            throw new KotlinNothingValueException();
        }
        if (saveButton == null) {
            C46471f.m146418a(reader, "saveButton");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new SocialConnectionsProfileSettingsSuccessFragment(strFromJson, saveButton, listFromJson);
        }
        C46471f.m146418a(reader, "sections");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SocialConnectionsProfileSettingsSuccessFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navigationTitle");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getNavigationTitle());
        writer.mo193593r0("saveButton");
        C46463b.m146339c(C72161r1.f289404a, true).toJson(writer, customScalarAdapters, value.getSaveButton());
        writer.mo193593r0("sections");
        C46463b.m146337a(C46463b.m146339c(C72164s1.f289413a, true)).toJson(writer, customScalarAdapters, value.m225254c());
    }
}
