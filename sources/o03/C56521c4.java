package o03;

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
import o03.IdentityResendButton;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityResendButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/c4;", "Lma/a;", "Lo03/z3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/z3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/z3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.c4 */
/* loaded from: classes3.dex */
public final class C56521c4 implements InterfaceC46460a<IdentityResendButton> {

    /* renamed from: a */
    @NotNull
    public static final C56521c4 f224024a = new C56521c4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "buttonElement", "egdsElementId", "maxTimerInSeconds", "infoText", "timerText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityResendButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        IdentityResendButton.Action action = null;
        IdentityResendButton.ButtonElement buttonElement = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (IdentityResendButton.Action) C46463b.m146339c(C56495a4.f223908a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                buttonElement = (IdentityResendButton.ButtonElement) C46463b.m146339c(C56508b4.f223969a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (action == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (buttonElement == null) {
            C46471f.m146418a(reader, "buttonElement");
            throw new KotlinNothingValueException();
        }
        if (numFromJson == null) {
            C46471f.m146418a(reader, "maxTimerInSeconds");
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (strFromJson3 != null) {
            return new IdentityResendButton(action, buttonElement, strFromJson, iIntValue, strFromJson2, strFromJson3);
        }
        C46471f.m146418a(reader, "timerText");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityResendButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146339c(C56495a4.f223908a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("buttonElement");
        C46463b.m146339c(C56508b4.f223969a, true).toJson(writer, customScalarAdapters, value.getButtonElement());
        writer.mo193593r0("egdsElementId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("maxTimerInSeconds");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxTimerInSeconds()));
        writer.mo193593r0("infoText");
        c46496r0.toJson(writer, customScalarAdapters, value.getInfoText());
        writer.mo193593r0("timerText");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTimerText());
    }
}
