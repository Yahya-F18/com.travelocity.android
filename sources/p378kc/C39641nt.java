package p378kc;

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
import p378kc.AffiliatesTransitionButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTransitionButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/nt;", "Lma/a;", "Lkc/mt;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/mt;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/mt;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.nt */
/* loaded from: classes12.dex */
public final class C39641nt implements InterfaceC46460a<AffiliatesTransitionButton> {

    /* renamed from: a */
    @NotNull
    public static final C39641nt f153919a = new C39641nt();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("defaultButton", "transitionButton", "transitionInSecs", "transitionOnRender");

    /* renamed from: c */
    public static final int f153921c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTransitionButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesTransitionButton.DefaultButton defaultButton = null;
        AffiliatesTransitionButton.TransitionButton transitionButton = null;
        Integer numFromJson = null;
        Boolean boolFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                defaultButton = (AffiliatesTransitionButton.DefaultButton) C46463b.m146339c(C39678ot.f154087a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                transitionButton = (AffiliatesTransitionButton.TransitionButton) C46463b.m146339c(C39715pt.f154233a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            }
        }
        if (defaultButton == null) {
            C46471f.m146418a(reader, "defaultButton");
            throw new KotlinNothingValueException();
        }
        if (transitionButton == null) {
            C46471f.m146418a(reader, "transitionButton");
            throw new KotlinNothingValueException();
        }
        if (numFromJson != null) {
            return new AffiliatesTransitionButton(defaultButton, transitionButton, numFromJson.intValue(), boolFromJson);
        }
        C46471f.m146418a(reader, "transitionInSecs");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTransitionButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("defaultButton");
        C46463b.m146339c(C39678ot.f154087a, true).toJson(writer, customScalarAdapters, value.getDefaultButton());
        writer.mo193593r0("transitionButton");
        C46463b.m146339c(C39715pt.f154233a, true).toJson(writer, customScalarAdapters, value.getTransitionButton());
        writer.mo193593r0("transitionInSecs");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getTransitionInSecs()));
        writer.mo193593r0("transitionOnRender");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getTransitionOnRender());
    }
}
