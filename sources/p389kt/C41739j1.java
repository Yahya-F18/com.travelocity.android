package p389kt;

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
import p358jt.HelpCenterTripViewQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: HelpCenterTripViewQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkt/j1;", "Lma/a;", "Ljt/l$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljt/l$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljt/l$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kt.j1 */
/* loaded from: classes14.dex */
public final class C41739j1 implements InterfaceC46460a<HelpCenterTripViewQuery.HelpCenterSignInCTAView> {

    /* renamed from: a */
    @NotNull
    public static final C41739j1 f165821a = new C41739j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dismissButton", "illustration", "signInButton", "heading");

    /* renamed from: c */
    public static final int f165823c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HelpCenterTripViewQuery.HelpCenterSignInCTAView fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        HelpCenterTripViewQuery.DismissButton dismissButton = null;
        HelpCenterTripViewQuery.Illustration1 illustration1 = null;
        HelpCenterTripViewQuery.SignInButton signInButton = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dismissButton = (HelpCenterTripViewQuery.DismissButton) C46463b.m146340d(C41724e1.f165782a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                illustration1 = (HelpCenterTripViewQuery.Illustration1) C46463b.m146339c(C41745l1.f165837a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                signInButton = (HelpCenterTripViewQuery.SignInButton) C46463b.m146340d(C41751n1.f165855a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (dismissButton == null) {
            C46471f.m146418a(reader, "dismissButton");
            throw new KotlinNothingValueException();
        }
        if (illustration1 == null) {
            C46471f.m146418a(reader, "illustration");
            throw new KotlinNothingValueException();
        }
        if (signInButton == null) {
            C46471f.m146418a(reader, "signInButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new HelpCenterTripViewQuery.HelpCenterSignInCTAView(dismissButton, illustration1, signInButton, strFromJson);
        }
        C46471f.m146418a(reader, "heading");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HelpCenterTripViewQuery.HelpCenterSignInCTAView value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dismissButton");
        C46463b.m146340d(C41724e1.f165782a, false, 1, null).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("illustration");
        C46463b.m146339c(C41745l1.f165837a, true).toJson(writer, customScalarAdapters, value.getIllustration());
        writer.mo193593r0("signInButton");
        C46463b.m146340d(C41751n1.f165855a, false, 1, null).toJson(writer, customScalarAdapters, value.getSignInButton());
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
    }
}
