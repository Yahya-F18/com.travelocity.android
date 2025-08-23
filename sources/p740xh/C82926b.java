package p740xh;

import com.expedia.cars.utils.CarsTestingTags;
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
import p740xh.CheckoutMessages;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CheckoutMessagesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxh/b;", "Lma/a;", "Lxh/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxh/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxh/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xh.b */
/* loaded from: classes13.dex */
public final class C82926b implements InterfaceC46460a<CheckoutMessages> {

    /* renamed from: a */
    @NotNull
    public static final C82926b f342260a = new C82926b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CarsTestingTags.CHECKBOX_COMPONENT, "componentNative", "eventName", "name", "showImmediately");

    /* renamed from: c */
    public static final int f342262c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CheckoutMessages fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        CheckoutMessages.Component component = null;
        CheckoutMessages.ComponentNative componentNative = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                component = (CheckoutMessages.Component) C46463b.m146339c(C82928c.f342266a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                componentNative = (CheckoutMessages.ComponentNative) C46463b.m146339c(C82930d.f342272a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            }
        }
        if (component == null) {
            C46471f.m146418a(reader, CarsTestingTags.CHECKBOX_COMPONENT);
            throw new KotlinNothingValueException();
        }
        if (componentNative == null) {
            C46471f.m146418a(reader, "componentNative");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "name");
            throw new KotlinNothingValueException();
        }
        if (boolFromJson != null) {
            return new CheckoutMessages(component, componentNative, strFromJson, strFromJson2, boolFromJson.booleanValue());
        }
        C46471f.m146418a(reader, "showImmediately");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CheckoutMessages value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CarsTestingTags.CHECKBOX_COMPONENT);
        C46463b.m146339c(C82928c.f342266a, true).toJson(writer, customScalarAdapters, value.getComponent());
        writer.mo193593r0("componentNative");
        C46463b.m146339c(C82930d.f342272a, true).toJson(writer, customScalarAdapters, value.getComponentNative());
        writer.mo193593r0("eventName");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEventName());
        writer.mo193593r0("name");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("showImmediately");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getShowImmediately()));
    }
}
